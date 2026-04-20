package com.alamo2.rokidringr08

import android.annotation.SuppressLint
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothGatt
import android.bluetooth.BluetoothGattCallback
import android.bluetooth.BluetoothGattCharacteristic
import android.bluetooth.BluetoothGattDescriptor
import android.bluetooth.BluetoothProfile
import android.bluetooth.le.ScanCallback
import android.bluetooth.le.ScanResult
import android.bluetooth.le.ScanSettings
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.PowerManager
import android.util.Log
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.UUID

/**
 * Manages the full BLE lifecycle of the R08 ring:
 *   1. Auto-scans and bonds if no R08 is paired yet
 *   2. Connects GATT, subscribes to notifications
 *   3. Activates Music mode (appType=1) to enable touch + BT Classic HID
 *   4. Keeps the ring awake by toggling sleepTime every 30 s
 *   5. Reads battery level periodically
 *   6. Triggers and reads heart rate measurements on demand
 *
 * Protocol decoded from the decompiled QRing APK (com.oudmon.ble).
 */
@SuppressLint("MissingPermission")
class RingBleKeepAlive(private val context: Context) {

    companion object {
        private const val TAG = "RingBleKeepAlive"

        // ── GATT identifiers (custom ring service) ──
        private val SERVICE_UUID     = UUID.fromString("6e40fff0-b5a3-f393-e0a9-e50e24dcca9e")
        private val WRITE_CHAR_UUID  = UUID.fromString("6e400002-b5a3-f393-e0a9-e50e24dcca9e")
        private val NOTIFY_CHAR_UUID = UUID.fromString("6e400003-b5a3-f393-e0a9-e50e24dcca9e")
        private val CCCD_UUID        = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb")

        // ── GATT identifiers (Large Data service) ──
        private val LARGE_DATA_SERVICE_UUID = UUID.fromString("de5bf728-d711-4e47-af26-65e3012a5dc7")
        private val LARGE_DATA_NOTIFY_UUID  = UUID.fromString("de5bf729-d711-4e47-af26-65e3012a5dc7")
        private val LARGE_DATA_WRITE_UUID   = UUID.fromString("de5bf72a-d711-4e47-af26-65e3012a5dc7")

        // ── Command opcodes ──
        private const val OPCODE_SET_TIME: Byte      = 0x01
        private const val OPCODE_BATTERY: Byte       = 0x03  //  3 — battery read (from QRing)
        private const val OPCODE_STEP_SYNC: Byte     = 0x13  // 19
        private const val OPCODE_TOUCH_CONTROL: Byte = 0x3B  // 59
        private const val OPCODE_HR_START: Byte      = 0x69  // 105 — start/stop HR measurement

        private const val PACKET_SIZE = 16
        private const val APP_TYPE_MUSIC: Byte = 1

        // ── Intervals ──
        private const val KEEPALIVE_INTERVAL_MS = 3_000L
        private const val BATTERY_POLL_INTERVAL_MS = 60_000L
        private const val SCAN_TIMEOUT_MS = 30_000L
        private const val RESCAN_DELAY_MS = 60_000L
        private const val RECONNECT_DELAY_MS = 5_000L
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Observable state (consumed by the UI)
    // ══════════════════════════════════════════════════════════════════════════

    enum class ConnectionState { DISCONNECTED, SCANNING, BONDING, CONNECTING, CONNECTED }

    private val _connectionState = MutableStateFlow(ConnectionState.DISCONNECTED)
    val connectionState: StateFlow<ConnectionState> = _connectionState

    private val _batteryLevel = MutableStateFlow(-1)    // -1 = unknown
    val batteryLevel: StateFlow<Int> = _batteryLevel

    private val _isCharging = MutableStateFlow(false)
    val isCharging: StateFlow<Boolean> = _isCharging

    private val _heartRate = MutableStateFlow(-1)       // -1 = no reading
    val heartRate: StateFlow<Int> = _heartRate

    private val _measuringHR = MutableStateFlow(false)
    val measuringHR: StateFlow<Boolean> = _measuringHR

    private val _ringName = MutableStateFlow<String?>(null)
    val ringName: StateFlow<String?> = _ringName

    // ══════════════════════════════════════════════════════════════════════════
    //  Internal state
    // ══════════════════════════════════════════════════════════════════════════

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var keepAliveJob: Job? = null
    private var batteryJob: Job? = null
    private var scanJob: Job? = null
    private var hrTimeoutJob: Job? = null
    private var reconnectJob: Job? = null
    private var gatt: BluetoothGatt? = null
    private var writeChar: BluetoothGattCharacteristic? = null
    private var notifyChar: BluetoothGattCharacteristic? = null
    private var largeDataNotifyChar: BluetoothGattCharacteristic? = null
    private var largeDataWriteChar: BluetoothGattCharacteristic? = null
    private var connected = false

    /**
     * Partial WakeLock: keeps the CPU awake so coroutine delay() timers fire
     * reliably even when the display is off / device is in Doze mode.
     */
    private val wakeLock: PowerManager.WakeLock =
        (context.getSystemService(Context.POWER_SERVICE) as PowerManager)
            .newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "RokidRing::BleKeepAlive")
            .apply { setReferenceCounted(false) }
            
    private var toggleValue = false
    private var scanning = false

    private var batteryPending = false
    private var ringAppType: Byte = 1
    private var ringSleepTime: Byte = 5
    private var readComplete = false

    private var bondReceiver: BroadcastReceiver? = null
    private var pendingBondDevice: BluetoothDevice? = null

    // ══════════════════════════════════════════════════════════════════════════
    //  Public API
    // ══════════════════════════════════════════════════════════════════════════

    fun start() {
        if (gatt != null || scanning) {
            Log.d(TAG, "Already started")
            return
        }
        val adapter = BluetoothAdapter.getDefaultAdapter() ?: run {
            Log.w(TAG, "No BluetoothAdapter")
            return
        }
        val ring = adapter.bondedDevices?.firstOrNull { dev ->
            dev.name?.startsWith("R08_", ignoreCase = true) == true
        }
        if (ring != null) {
            Log.d(TAG, "R08 already bonded: ${ring.name} (${ring.address})")
            _ringName.value = ring.name
            _connectionState.value = ConnectionState.CONNECTING
            connectGatt(ring)
        } else {
            Log.d(TAG, "R08 not bonded — starting BLE scan…")
            _connectionState.value = ConnectionState.SCANNING
            startScan(adapter)
        }
    }

    fun stop() {
        stopScan()
        keepAliveJob?.cancel()
        keepAliveJob = null
        batteryJob?.cancel()
        batteryJob = null
        scanJob?.cancel()
        scanJob = null
        hrTimeoutJob?.cancel()
        hrTimeoutJob = null
        reconnectJob?.cancel()
        reconnectJob = null
        gatt?.close()
        gatt = null
        writeChar = null
        notifyChar = null
        largeDataWriteChar = null
        largeDataNotifyChar = null
        connected = false
        readComplete = false
        _connectionState.value = ConnectionState.DISCONNECTED
        _measuringHR.value = false
        unregisterBondReceiver()
        releaseWakeLock()
        Log.d(TAG, "Stopped")
    }

    /** Start a heart rate measurement. Result arrives via heartRate StateFlow. */
    fun startHeartRateMeasurement() {
        if (!connected) return
        _measuringHR.value = true
        _heartRate.value = -1
        sendStartHeartRate()
        // Auto-stop after 30s if no result
        hrTimeoutJob?.cancel()
        hrTimeoutJob = scope.launch {
            delay(30_000)
            if (_measuringHR.value) {
                Log.w(TAG, "HR measurement timeout")
                sendStopHeartRate()
                _measuringHR.value = false
            }
        }
    }

    /** Stop an in-progress heart rate measurement. */
    fun stopHeartRateMeasurement() {
        if (!connected) return
        hrTimeoutJob?.cancel()
        sendStopHeartRate()
        _measuringHR.value = false
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  BLE Scanning
    // ══════════════════════════════════════════════════════════════════════════

    private fun startScan(adapter: BluetoothAdapter) {
        val scanner = adapter.bluetoothLeScanner ?: run {
            Log.w(TAG, "BLE scanner not available")
            return
        }
        val settings = ScanSettings.Builder()
            .setScanMode(ScanSettings.SCAN_MODE_LOW_LATENCY)
            .build()
        scanning = true
        scanner.startScan(null, settings, bleScanCallback)
        Log.d(TAG, "BLE scan started (looking for R08_* devices)")

        scanJob = scope.launch {
            delay(SCAN_TIMEOUT_MS)
            if (scanning) {
                Log.d(TAG, "Scan timeout — retrying in ${RESCAN_DELAY_MS / 1000}s")
                stopScan()
                delay(RESCAN_DELAY_MS)
                if (gatt == null && !scanning) start()
            }
        }
    }

    private fun stopScan() {
        if (!scanning) return
        scanning = false
        BluetoothAdapter.getDefaultAdapter()?.bluetoothLeScanner?.stopScan(bleScanCallback)
        Log.d(TAG, "BLE scan stopped")
    }

    private val bleScanCallback = object : ScanCallback() {
        override fun onScanResult(callbackType: Int, result: ScanResult) {
            val device = result.device ?: return
            val name = device.name ?: return
            if (!name.startsWith("R08_", ignoreCase = true)) return
            Log.d(TAG, "Found R08: $name (${device.address}) RSSI=${result.rssi}")
            stopScan()
            _ringName.value = name

            if (device.bondState == BluetoothDevice.BOND_BONDED) {
                _connectionState.value = ConnectionState.CONNECTING
                connectGatt(device)
            } else {
                _connectionState.value = ConnectionState.BONDING
                initiateBond(device)
            }
        }

        override fun onScanFailed(errorCode: Int) {
            Log.e(TAG, "BLE scan failed: $errorCode")
            scanning = false
            _connectionState.value = ConnectionState.DISCONNECTED
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Bonding
    // ══════════════════════════════════════════════════════════════════════════

    private fun initiateBond(device: BluetoothDevice) {
        pendingBondDevice = device
        bondReceiver = object : BroadcastReceiver() {
            override fun onReceive(ctx: Context, intent: Intent) {
                if (intent.action != BluetoothDevice.ACTION_BOND_STATE_CHANGED) return
                val dev = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                    intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE, BluetoothDevice::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
                } ?: return
                if (dev.address != pendingBondDevice?.address) return
                when (intent.getIntExtra(BluetoothDevice.EXTRA_BOND_STATE, BluetoothDevice.BOND_NONE)) {
                    BluetoothDevice.BOND_BONDED -> {
                        Log.d(TAG, "Bond complete!")
                        unregisterBondReceiver()
                        _connectionState.value = ConnectionState.CONNECTING
                        connectGatt(dev)
                    }
                    BluetoothDevice.BOND_NONE -> {
                        Log.w(TAG, "Bond failed")
                        unregisterBondReceiver()
                        _connectionState.value = ConnectionState.DISCONNECTED
                        scope.launch { delay(RESCAN_DELAY_MS); if (gatt == null) start() }
                    }
                }
            }
        }
        context.registerReceiver(bondReceiver, IntentFilter(BluetoothDevice.ACTION_BOND_STATE_CHANGED))
        device.createBond()
    }

    private fun unregisterBondReceiver() {
        bondReceiver?.let { try { context.unregisterReceiver(it) } catch (_: Exception) {} }
        bondReceiver = null
        pendingBondDevice = null
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  GATT Connection
    // ══════════════════════════════════════════════════════════════════════════

    private fun connectGatt(device: BluetoothDevice) {
        Log.d(TAG, "Connecting GATT to ${device.name} (${device.address})")
        gatt = device.connectGatt(context, true, gattCallback, BluetoothDevice.TRANSPORT_LE)
    }

    private val gattCallback = object : BluetoothGattCallback() {

        override fun onConnectionStateChange(g: BluetoothGatt, status: Int, newState: Int) {
            if (newState == BluetoothProfile.STATE_CONNECTED) {
                Log.d(TAG, "GATT connected — discovering services…")
                g.discoverServices()
            } else if (newState == BluetoothProfile.STATE_DISCONNECTED) {
                Log.w(TAG, "GATT disconnected (status=$status)")
                connected = false
                readComplete = false
                writeChar = null
                notifyChar = null
                keepAliveJob?.cancel()
                batteryJob?.cancel()
                _connectionState.value = ConnectionState.DISCONNECTED
                _measuringHR.value = false

                // Auto-reconnect after a delay
                reconnectJob?.cancel()
                reconnectJob = scope.launch {
                    delay(RECONNECT_DELAY_MS)
                    Log.d(TAG, "Auto-reconnecting after GATT disconnect…")
                    g.close()  // close the old GATT before reconnecting
                    gatt = null
                    start()  // re-scan / re-connect
                }
            }
        }

        override fun onServicesDiscovered(g: BluetoothGatt, status: Int) {
            if (status != BluetoothGatt.GATT_SUCCESS) {
                Log.w(TAG, "Service discovery failed: $status")
                return
            }
            val svc = g.getService(SERVICE_UUID) ?: run {
                Log.w(TAG, "Ring service not found")
                return
            }
            writeChar = svc.getCharacteristic(WRITE_CHAR_UUID)
            notifyChar = svc.getCharacteristic(NOTIFY_CHAR_UUID)

            val largeSvc = g.getService(LARGE_DATA_SERVICE_UUID)
            if (largeSvc != null) {
                largeDataWriteChar = largeSvc.getCharacteristic(LARGE_DATA_WRITE_UUID)
                largeDataNotifyChar = largeSvc.getCharacteristic(LARGE_DATA_NOTIFY_UUID)
                Log.d(TAG, "Large Data service found")
            }

            if (writeChar == null) {
                Log.w(TAG, "Write characteristic not found")
                return
            }
            connected = true
            _connectionState.value = ConnectionState.CONNECTED

            // Subscribe to notifications on the custom ring service
            val nc = notifyChar
            if (nc != null) {
                g.setCharacteristicNotification(nc, true)
                val cccd = nc.getDescriptor(CCCD_UUID)
                if (cccd != null) {
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                        g.writeDescriptor(cccd, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE)
                    } else {
                        @Suppress("DEPRECATION")
                        cccd.value = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
                        @Suppress("DEPRECATION")
                        g.writeDescriptor(cccd)
                    }
                    Log.d(TAG, "Subscribed to notifications")
                }
            }

            // Subscribe to Large Data notifications if available
            largeDataNotifyChar?.let { lnc ->
                g.setCharacteristicNotification(lnc, true)
                lnc.getDescriptor(CCCD_UUID)?.let { cccd ->
                    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                        g.writeDescriptor(cccd, BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE)
                    } else {
                        @Suppress("DEPRECATION")
                        cccd.value = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE
                        @Suppress("DEPRECATION")
                        g.writeDescriptor(cccd)
                    }
                    Log.d(TAG, "Subscribed to Large Data notifications")
                }
            }

            // Init sequence
            scope.launch {
                delay(500)
                sendReadCommand()
                delay(1000)
                if (!readComplete) Log.w(TAG, "No READ response, proceeding with defaults")
                
                // Configure Music Mode (App=1, Sleep=5 mins)
                sendTouchConfig(1, 5)
                delay(300)
                // Disable Gesture Mode (App=0, Strength=0)
                sendGestureConfig(0, 0)
                delay(300)

                sendBatteryRead()
                delay(500)
                startKeepaliveLoop()
                startBatteryPolling()
            }
        }

        override fun onDescriptorWrite(g: BluetoothGatt, descriptor: BluetoothGattDescriptor, status: Int) {
            Log.d(TAG, "Descriptor write ${if (status == BluetoothGatt.GATT_SUCCESS) "OK" else "FAIL($status)"}")
        }

        override fun onCharacteristicWrite(g: BluetoothGatt, characteristic: BluetoothGattCharacteristic, status: Int) {
            Log.d(TAG, "Write ${if (status == BluetoothGatt.GATT_SUCCESS) "OK" else "FAIL($status)"}")
        }

        @Suppress("DEPRECATION")
        override fun onCharacteristicChanged(g: BluetoothGatt, characteristic: BluetoothGattCharacteristic) {
            val data = characteristic.value ?: return
            handleNotification(data)
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Notification handler
    // ══════════════════════════════════════════════════════════════════════════

    private fun handleNotification(data: ByteArray) {
        if (data.isEmpty()) return
        val opcode = data[0].toInt() and 0xFF

        // Filter out sensor data spam (0x73) and high-frequency HR/PPG packets (0x69)
        if (opcode != 0x73 && opcode != 0x69) {
            Log.d(TAG, "Notification: ${data.joinToString(" ") { "0x%02X".format(it) }}")
        }

        when (opcode) {
            0x03 -> handleBatteryResponse(data)
            0x3B -> handleTouchControlResponse(data)
            0x69 -> handleHRNotification(data)
            0xBC, 0x54 -> Log.d(TAG, "Large Data Notification: opcode=0x${"%02X".format(opcode)} size=${data.size}")
        }
    }

    private fun handleTouchControlResponse(data: ByteArray) {
        val subType = data[1].toInt() and 0xFF
        if (subType == 0x01 && data.size >= 5) {
            val isTouch = data[2].toInt() == 0
            ringAppType = data[3]
            if (isTouch) ringSleepTime = data[4]
            readComplete = true
            Log.d(TAG, "READ response: appType=$ringAppType sleepTime=$ringSleepTime isTouch=$isTouch")
        } else if (subType == 0x02) {
            Log.d(TAG, "WRITE response acknowledged")
        }
    }

    /**
     * Battery response from opcode 0x03:
     *   [0x03, batteryLevel, isCharging, 0x00, ..., CRC]
     * batteryLevel = byte[1] (0-100)
     * isCharging   = byte[2] (1 = charging)
     */
    private fun handleBatteryResponse(data: ByteArray) {
        if (data.size < 3) return
        val level = data[1].toInt() and 0xFF
        val charging = data[2].toInt() == 1
        if (level in 0..100) {
            _batteryLevel.value = level
            _isCharging.value = charging
            Log.d(TAG, "Battery: $level% ${if (charging) "(charging)" else ""}")
        } else {
            Log.w(TAG, "Battery level out of range: $level")
        }
    }

    /**
     * HR notifications come on opcode 0x69 with:
     *   [0x69, subType, 0x00, hrValue, ...]
     * subType=0x06 → realtime HR measurement, hrValue at byte[3]
     * subType=0x01 → PPG data + computed HR: initially hrValue=0 (PPG only),
     *                 later hrValue>0 as the ring computes the HR from PPG data
     * Both carry the final HR value at byte[3] when available.
     */
    private fun handleHRNotification(data: ByteArray) {
        if (data.size < 4) return
        val subType = data[1].toInt() and 0xFF
        val hrValue = data[3].toInt() and 0xFF

        // Accept HR from both subType 0x06 (realtime) and 0x01 (PPG+HR)
        if (hrValue > 0 && (subType == 0x06 || subType == 0x01)) {
            _heartRate.value = hrValue
            Log.d(TAG, "Heart rate: $hrValue bpm (subType=0x%02X)".format(subType))
        }
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Commands
    // ══════════════════════════════════════════════════════════════════════════

    private fun sendReadCommand() {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_TOUCH_CONTROL
        pkt[1] = 0x01
        pkt[2] = 0x01
        addCrc(pkt)
        Log.d(TAG, "Sending READ command")
        writePacket(g, chr, pkt)
    }

    private fun sendBatteryRead() {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_BATTERY
        addCrc(pkt)
        Log.d(TAG, "Sending battery read (opcode 0x03)")
        writePacket(g, chr, pkt)
    }

    private fun sendStartHeartRate() {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_HR_START
        pkt[1] = 0x06 // realtime HR type
        pkt[2] = 0x01 // start
        addCrc(pkt)
        Log.d(TAG, "Sending HR start")
        writePacket(g, chr, pkt)
    }

    private fun sendStopHeartRate() {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_HR_START
        pkt[1] = 0x01 // HR type
        pkt[2] = 0x00 // stop
        addCrc(pkt)
        Log.d(TAG, "Sending HR stop")
        writePacket(g, chr, pkt)
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Loops
    // ══════════════════════════════════════════════════════════════════════════

    private fun startKeepaliveLoop() {
        keepAliveJob?.cancel()
        acquireWakeLock()
        keepAliveJob = scope.launch {
            try {
                var pingCount = 0
                while (isActive && connected) {
                    // Layer 1: TpSleep Wake command (Keep touch sensor alive)
                    sendTpSleepWake(1, 1)
                    
                    // Layer 2: Time Sync every 2 minutes (Keep firmware in active/sync state)
                    if (pingCount % 4 == 0) {
                        sendTimeSync()
                    }

                    // Layer 3: Step Sync every 5 minutes
                    if (pingCount % 10 == 0) {
                        sendStepSync()
                    }

                    pingCount++
                    delay(30_000L) // Cycle every 30s
                }
            } finally {
                // Don't release here — releaseWakeLock() is called in stop()
            }
        }
    }

    private fun startBatteryPolling() {
        batteryJob?.cancel()
        batteryJob = scope.launch {
            while (isActive && connected) {
                delay(BATTERY_POLL_INTERVAL_MS)
                sendBatteryRead()
            }
        }
    }

    private fun sendTpSleepWake(category: Byte, state: Byte) {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_TOUCH_CONTROL
        pkt[1] = 0x02
        pkt[2] = 0x02
        pkt[3] = category
        pkt[4] = state
        addCrc(pkt)
        Log.d(TAG, "Keepalive Ping (TpSleep Wake): cat=$category state=$state")
        writePacket(g, chr, pkt)
    }

    private fun sendTimeSync() {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_SET_TIME
        
        val cal = java.util.Calendar.getInstance()
        pkt[1] = decimalToBCD(cal.get(java.util.Calendar.YEAR) % 2000)
        pkt[2] = decimalToBCD(cal.get(java.util.Calendar.MONTH) + 1)
        pkt[3] = decimalToBCD(cal.get(java.util.Calendar.DAY_OF_MONTH))
        pkt[4] = decimalToBCD(cal.get(java.util.Calendar.HOUR_OF_DAY))
        pkt[5] = decimalToBCD(cal.get(java.util.Calendar.MINUTE))
        pkt[6] = decimalToBCD(cal.get(java.util.Calendar.SECOND))
        pkt[7] = 1 // Language: English
        
        addCrc(pkt)
        Log.d(TAG, "Keepalive Ping (Time Sync)")
        writePacket(g, chr, pkt)
    }

    private fun sendStepSync() {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_STEP_SYNC
        // SubData for StepSync in ReadBandSportReq is usually 0 (current day)
        addCrc(pkt)
        Log.d(TAG, "Keepalive Ping (Step Sync)")
        writePacket(g, chr, pkt)
    }

    private fun decimalToBCD(decimal: Int): Byte {
        return (((decimal / 10) shl 4) or (decimal % 10)).toByte()
    }

    private fun sendTouchConfig(appType: Byte, sleepMins: Int) {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_TOUCH_CONTROL
        pkt[1] = 0x02
        pkt[2] = 0x00
        pkt[3] = appType
        pkt[4] = sleepMins.toByte()
        addCrc(pkt)
        Log.d(TAG, "Configuring Touch mode: appType=$appType sleepTime=$sleepMins")
        writePacket(g, chr, pkt)
    }

    private fun sendGestureConfig(appType: Byte, strength: Byte) {
        val chr = writeChar ?: return
        val g = gatt ?: return
        val pkt = ByteArray(PACKET_SIZE)
        pkt[0] = OPCODE_TOUCH_CONTROL
        pkt[1] = 0x02
        pkt[2] = 0x01
        pkt[3] = appType
        pkt[4] = strength
        addCrc(pkt)
        Log.d(TAG, "Configuring Gesture mode: appType=$appType strength=$strength")
        writePacket(g, chr, pkt)
    }

    // ══════════════════════════════════════════════════════════════════════════
    //  Helpers
    // ══════════════════════════════════════════════════════════════════════════

    private fun addCrc(pkt: ByteArray) {
        var crc = 0
        for (i in 0 until pkt.size - 1) crc += pkt[i]
        pkt[pkt.size - 1] = (crc and 0xFF).toByte()
    }

    private fun calcCrc16(data: ByteArray): Int {
        if (data.isEmpty()) return 0xFFFF
        var crc = 0xFFFF
        for (b in data) {
            crc = crc xor (b.toInt() and 0xFF)
            for (i in 0 until 8) {
                crc = if ((crc and 1) != 0) (crc shr 1) xor 0xA001 else crc shr 1
            }
        }
        return crc and 0xFFFF
    }

    private fun writePacket(g: BluetoothGatt, chr: BluetoothGattCharacteristic, pkt: ByteArray) {
        chr.writeType = BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            g.writeCharacteristic(chr, pkt, BluetoothGattCharacteristic.WRITE_TYPE_DEFAULT)
        } else {
            @Suppress("DEPRECATION")
            chr.value = pkt
            @Suppress("DEPRECATION")
            g.writeCharacteristic(chr)
        }
    }

    private fun acquireWakeLock() {
        if (!wakeLock.isHeld) {
            wakeLock.acquire()
            Log.d(TAG, "WakeLock acquired")
        }
    }

    private fun releaseWakeLock() {
        if (wakeLock.isHeld) {
            wakeLock.release()
            Log.d(TAG, "WakeLock released")
        }
    }
}
