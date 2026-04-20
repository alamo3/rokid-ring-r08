package com.alamo2.rokidringr08.phone

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.bluetooth.BluetoothHidDevice
import android.bluetooth.BluetoothHidDeviceAppSdpSettings
import android.bluetooth.BluetoothProfile
import android.bluetooth.BluetoothServerSocket
import android.bluetooth.BluetoothSocket
import android.content.Context
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.UUID
import java.util.concurrent.Executor

/**
 * Foreground service that:
 *  1. Opens an RFCOMM SPP server socket and waits for the glasses app to connect.
 *  2. Reads 1-byte ring event codes from the socket.
 *  3. Sends the corresponding HID keyboard report back to the glasses via BluetoothHidDevice.
 */
class PhoneBridgeService : Service() {

    // ── State exposed to UI ──────────────────────────────────────────────────

    enum class SppState { WAITING, CONNECTED, ERROR }
    enum class HidState { UNREGISTERED, REGISTERED, CONNECTED_TO_HOST }

    @Volatile var sppState: SppState = SppState.WAITING; private set
    @Volatile var hidState: HidState = HidState.UNREGISTERED; private set
    @Volatile var glassesDevice: BluetoothDevice? = null; private set

    // Binder for Activity
    inner class LocalBinder : Binder() { fun service() = this@PhoneBridgeService }
    override fun onBind(intent: Intent): IBinder = LocalBinder()

    // ── Internals ────────────────────────────────────────────────────────────

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var sppJob: Job? = null

    private var hidDevice: BluetoothHidDevice? = null
    private var hidHostDevice: BluetoothDevice? = null

    private val hidCallback = object : BluetoothHidDevice.Callback() {
        override fun onAppStatusChanged(pluggedDevice: BluetoothDevice?, registered: Boolean) {
            Log.d(TAG, "HID app registered=$registered device=$pluggedDevice")
            hidState = if (registered) HidState.REGISTERED else HidState.UNREGISTERED
            // After registration, connect HID to the glasses
            if (registered && glassesDevice != null) {
                connectHidToGlasses()
            }
        }

        override fun onConnectionStateChanged(device: BluetoothDevice, state: Int) {
            Log.d(TAG, "HID connection state=$state for ${device.address}")
            hidHostDevice = if (state == BluetoothProfile.STATE_CONNECTED) {
                hidState = HidState.CONNECTED_TO_HOST
                device
            } else {
                hidState = HidState.REGISTERED
                null
            }
        }
    }

    // ── Lifecycle ────────────────────────────────────────────────────────────

    override fun onCreate() {
        super.onCreate()
        startForeground(NOTIFICATION_ID, buildNotification())
        registerHidProfile()
        startSppServer()
    }

    override fun onDestroy() {
        sppJob?.cancel()
        unregisterHidProfile()
        super.onDestroy()
        Log.d(TAG, "Service destroyed")
    }

    // ── HID setup ────────────────────────────────────────────────────────────

    private fun registerHidProfile() {
        val adapter = BluetoothAdapter.getDefaultAdapter() ?: return
        @Suppress("MissingPermission")
        adapter.getProfileProxy(this, object : BluetoothProfile.ServiceListener {
            override fun onServiceConnected(profile: Int, proxy: BluetoothProfile) {
                hidDevice = proxy as BluetoothHidDevice
                val sdp = BluetoothHidDeviceAppSdpSettings(
                    "Rokid Ring Bridge",
                    "Ring-to-glasses keyboard bridge",
                    "Antigravity",
                    BluetoothHidDevice.SUBCLASS1_KEYBOARD,
                    HidKeyboard.DESCRIPTOR
                )
                @Suppress("MissingPermission")
                hidDevice?.registerApp(sdp, null, null, mainExecutor as Executor, hidCallback)
                Log.d(TAG, "HID profile proxy obtained, registering app…")
            }
            override fun onServiceDisconnected(profile: Int) {
                hidDevice = null
                hidState = HidState.UNREGISTERED
                Log.d(TAG, "HID profile proxy disconnected")
            }
        }, BluetoothProfile.HID_DEVICE)
    }

    private fun unregisterHidProfile() {
        @Suppress("MissingPermission")
        hidDevice?.unregisterApp()
    }

    /** Initiate the HID connection to the glasses device. */
    @Suppress("MissingPermission")
    private fun connectHidToGlasses() {
        val device = glassesDevice ?: return
        val hid = hidDevice ?: return
        Log.d(TAG, "Connecting HID to glasses: ${device.address}")
        hid.connect(device)
    }

    // ── SPP server ───────────────────────────────────────────────────────────

    private fun startSppServer() {
        sppJob?.cancel()
        sppJob = scope.launch { sppServerLoop() }
    }

    private suspend fun sppServerLoop() {
        val adapter = BluetoothAdapter.getDefaultAdapter() ?: return
        while (currentCoroutineContext().isActive) {
            var serverSocket: BluetoothServerSocket? = null
            var clientSocket: BluetoothSocket? = null
            try {
                sppState = SppState.WAITING
                Log.d(TAG, "SPP server: listening…")
                @Suppress("MissingPermission")
                serverSocket = adapter.listenUsingRfcommWithServiceRecord(
                    "RokidRingBridge",
                    UUID.fromString(RingEventProtocol.SPP_UUID)
                )
                @Suppress("MissingPermission")
                clientSocket = serverSocket.accept()  // blocks until glasses connects
                serverSocket.close()
                serverSocket = null

                glassesDevice = clientSocket.remoteDevice
                sppState = SppState.CONNECTED
                Log.d(TAG, "SPP: glasses connected (${clientSocket.remoteDevice.address})")

                // Once we know which device is the glasses, connect HID to it too
                if (hidState == HidState.REGISTERED) connectHidToGlasses()

                // Read event bytes
                val input = clientSocket.inputStream
                val buf = ByteArray(1)
                while (currentCoroutineContext().isActive && clientSocket.isConnected) {
                    val n = input.read(buf)
                    if (n <= 0) break
                    handleRingEvent(buf[0])
                }
            } catch (e: CancellationException) {
                break
            } catch (e: IOException) {
                Log.w(TAG, "SPP error: ${e.message}")
            } finally {
                try { clientSocket?.close() } catch (_: IOException) {}
                try { serverSocket?.close() } catch (_: IOException) {}
                glassesDevice = null
                sppState = SppState.WAITING
            }
            if (currentCoroutineContext().isActive) delay(2_000)
        }
    }

    // ── Ring event → HID keystroke ────────────────────────────────────────────

    private suspend fun handleRingEvent(event: Byte) {
        val hex = event.toInt().and(0xFF).toString(16)
        // Consumer controls first (e.g. Back → AC Back)
        val consumerUsage = HidKeyboard.consumerForEvent(event)
        if (consumerUsage != HidKeyboard.CONSUMER_NONE) {
            Log.d(TAG, "Ring event 0x$hex → Consumer usage 0x${consumerUsage.toInt().and(0xFFFF).toString(16)}")
            sendConsumerKey(consumerUsage)
            return
        }
        // Keyboard keys (may be compound — pressed simultaneously in one report)
        val keys = HidKeyboard.keysForEvent(event)
        if (keys.isEmpty()) {
            Log.w(TAG, "Unknown event byte 0x$hex, ignoring")
            return
        }
        Log.d(TAG, "Ring event 0x$hex → HID keys [${keys.joinToString { "0x${it.toInt().and(0xFF).toString(16)}" }}]")
        sendHidKeys(keys)
    }

    @Suppress("MissingPermission")
    private suspend fun sendHidKeys(keys: ByteArray) {
        val hid = hidDevice ?: return
        val host = hidHostDevice ?: glassesDevice ?: return
        // Send each key as its own press+release in rapid succession (not simultaneously).
        // 10ms duration is well below Android's ~50ms key-repeat threshold.
        for (key in keys) {
            hid.sendReport(host, HidKeyboard.REPORT_ID_KEYBOARD,
                HidKeyboard.keyDownMultiple(HidKeyboard.MOD_NONE, byteArrayOf(key)))
            delay(KEY_PRESS_DURATION_MS)
            hid.sendReport(host, HidKeyboard.REPORT_ID_KEYBOARD, HidKeyboard.keyUp())
        }
    }

    @Suppress("MissingPermission")
    private suspend fun sendConsumerKey(usage: Short) {
        val hid = hidDevice ?: return
        val host = hidHostDevice ?: glassesDevice ?: return
        hid.sendReport(host, HidKeyboard.REPORT_ID_CONSUMER, HidKeyboard.consumerPress(usage))
        delay(KEY_PRESS_DURATION_MS)
        hid.sendReport(host, HidKeyboard.REPORT_ID_CONSUMER, HidKeyboard.consumerRelease())
    }

    // ── Notification ──────────────────────────────────────────────────────────

    private fun buildNotification(): Notification {
        val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nm.createNotificationChannel(
            NotificationChannel(CHANNEL_ID, "Ring Bridge", NotificationManager.IMPORTANCE_LOW)
        )
        return Notification.Builder(this, CHANNEL_ID)
            .setContentTitle("Rokid Ring Bridge")
            .setContentText("Waiting for glasses connection…")
            .setSmallIcon(android.R.drawable.stat_sys_data_bluetooth)
            .build()
    }

    companion object {
        private const val TAG = "PhoneBridgeService"
        private const val NOTIFICATION_ID = 1001
        private const val CHANNEL_ID = "ring_bridge"
        private const val KEY_PRESS_DURATION_MS = 5L   // below Android key-repeat (~50ms)
    }
}
