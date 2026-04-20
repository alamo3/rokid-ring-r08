package com.alamo2.rokidringr08

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.hardware.input.InputManager
import android.os.Bundle
import android.provider.Settings
import android.util.Log
import android.view.InputDevice
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.focus.FocusManager
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import android.view.KeyEvent
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.core.content.ContextCompat
import com.alamo2.rokidringr08.ui.theme.*
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity(), InputManager.InputDeviceListener {

    private var isRingConnected by mutableStateOf(false)
    private lateinit var inputManager: InputManager
    private lateinit var keyEventReceiver: BroadcastReceiver

    private var pairedPhoneName by mutableStateOf<String?>(null)
    private var btTxState by mutableStateOf("Disconnected")

    private val requestBtPermissions =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { grants ->
            Log.d("MainActivity", "BT permissions: $grants")
        }

    private val requestPermissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            Log.d("MainActivity", "Camera permission ${if (isGranted) "granted" else "denied"}")
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        inputManager = getSystemService(Context.INPUT_SERVICE) as InputManager
        checkCameraPermission()
        requestBluetoothPermissions()

        setContent {
            RokidRingR08Theme {
                var showDevicePicker by remember { mutableStateOf(false) }
                var devicePickerList by remember { mutableStateOf<List<BluetoothDevice>>(emptyList()) }

                LaunchedEffect(Unit) {
                    while (true) {
                        updateRingConnectionStatus()
                        refreshBtTxState()
                        delay(2000)
                    }
                }

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = TerminalBlack
                ) {
                    Dashboard(
                        isRingConnected = isRingConnected,
                        pairedPhoneName = pairedPhoneName,
                        btTxState = btTxState,
                        onSelectPhone = {
                            if (!hasBtConnectPermission()) {
                                requestBluetoothPermissions()
                            } else {
                                @Suppress("MissingPermission")
                                devicePickerList = BluetoothAdapter.getDefaultAdapter()
                                    ?.bondedDevices?.toList() ?: emptyList()
                                showDevicePicker = true
                            }
                        },
                        onOpenAccessibility = {
                            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS))
                        }
                    )

                    if (showDevicePicker) {
                        DevicePickerDialog(
                            devices = devicePickerList,
                            onDeviceSelected = { device ->
                                getSharedPreferences(RingEventProtocol.PREF_NAME, Context.MODE_PRIVATE).edit()
                                    .putString(RingEventProtocol.PREF_PHONE_ADDRESS, device.address)
                                    .apply()
                                sendBroadcast(Intent(BluetoothSerialTx.ACTION_RECONNECT).setPackage(packageName))
                                showDevicePicker = false
                                refreshBtTxState()
                            },
                            onDismiss = { showDevicePicker = false }
                        )
                    }
                }
            }
        }

        keyEventReceiver = object : BroadcastReceiver() {
            override fun onReceive(context: Context, intent: Intent) {
                if (intent.action == RingAccessibilityService.ACTION_SEND_KEY_TO_GLASSES) {
                    val keyCode = intent.getIntExtra(RingAccessibilityService.EXTRA_MAPPED_KEY_CODE, -1)
                    if (keyCode != -1) Log.d("MainActivity", "Received keycode $keyCode")
                }
            }
        }
        ContextCompat.registerReceiver(
            this, keyEventReceiver,
            IntentFilter(RingAccessibilityService.ACTION_SEND_KEY_TO_GLASSES),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )
    }

    private fun requestBluetoothPermissions() {
        requestBtPermissions.launch(arrayOf(Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_SCAN))
    }

    private fun checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            requestPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    private fun refreshBtTxState() {
        val prefs = getSharedPreferences(RingEventProtocol.PREF_NAME, Context.MODE_PRIVATE)
        val addr = prefs.getString(RingEventProtocol.PREF_PHONE_ADDRESS, null)
        btTxState = when (prefs.getString(RingEventProtocol.PREF_TX_STATE, null)) {
            "CONNECTED"  -> "Connected ✓"
            "CONNECTING" -> "Connecting…"
            else         -> "Disconnected"
        }
        if (addr != null && hasBtConnectPermission()) {
            @Suppress("MissingPermission")
            pairedPhoneName = BluetoothAdapter.getDefaultAdapter()?.getRemoteDevice(addr)?.name ?: addr
        } else {
            pairedPhoneName = null
        }
    }

    private fun hasBtConnectPermission() =
        ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_GRANTED

    override fun onResume() {
        super.onResume()
        inputManager.registerInputDeviceListener(this, null)
        updateRingConnectionStatus()
        refreshBtTxState()
    }

    override fun onPause() {
        super.onPause()
        inputManager.unregisterInputDeviceListener(this)
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(keyEventReceiver)
    }

    private fun isRingDeviceConnected(): Boolean {
        return InputDevice.getDeviceIds().any { id ->
            InputDevice.getDevice(id)?.name?.startsWith("R08_", ignoreCase = true) == true
        }
    }

    private fun updateRingConnectionStatus() { isRingConnected = isRingDeviceConnected() }
    override fun onInputDeviceAdded(deviceId: Int) { updateRingConnectionStatus() }
    override fun onInputDeviceRemoved(deviceId: Int) { updateRingConnectionStatus() }
    override fun onInputDeviceChanged(deviceId: Int) { updateRingConnectionStatus() }
}


// ═══════════════════════════════════════════════════════════════════════════════
//  Dashboard Composable — green-on-black terminal style
// ═══════════════════════════════════════════════════════════════════════════════

@Composable
fun Dashboard(
    isRingConnected: Boolean,
    pairedPhoneName: String?,
    btTxState: String,
    onSelectPhone: () -> Unit,
    onOpenAccessibility: () -> Unit
) {
    // Observe ring BLE state from the accessibility service's static reference
    val ble = RingAccessibilityService.bleKeepAlive
    val connState by ble?.connectionState?.collectAsState() ?: remember { mutableStateOf(RingBleKeepAlive.ConnectionState.DISCONNECTED) }
    val battery by ble?.batteryLevel?.collectAsState() ?: remember { mutableStateOf(-1) }
    val charging by ble?.isCharging?.collectAsState() ?: remember { mutableStateOf(false) }
    val hr by ble?.heartRate?.collectAsState() ?: remember { mutableStateOf(-1) }
    val measuringHR by ble?.measuringHR?.collectAsState() ?: remember { mutableStateOf(false) }
    val ringName by ble?.ringName?.collectAsState() ?: remember { mutableStateOf<String?>(null) }

    // DPAD navigation: collect ring key events to emulate native keystrokes
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(TerminalBlack)
            .padding(16.dp)
            .onPreviewKeyEvent { event ->
                val code = event.nativeKeyEvent.keyCode
                val isDown = event.nativeKeyEvent.action == KeyEvent.ACTION_DOWN
                
                // Block UP/DOWN completely
                if (code == KeyEvent.KEYCODE_DPAD_UP || code == KeyEvent.KEYCODE_DPAD_DOWN) {
                    return@onPreviewKeyEvent true
                }
                
                // Map LEFT/RIGHT to Tab sequential navigation because geometric 2D search
                // fails natively inside a vertical Column layout.
                if (code == KeyEvent.KEYCODE_DPAD_RIGHT) {
                    if (isDown) focusManager.moveFocus(FocusDirection.Next)
                    return@onPreviewKeyEvent true
                }
                if (code == KeyEvent.KEYCODE_DPAD_LEFT) {
                    if (isDown) focusManager.moveFocus(FocusDirection.Previous)
                    return@onPreviewKeyEvent true
                }
                
                false // Let CENTER or anything else pass through normally
            },
    ) {
        // ── Header ──
        Text(
            text = "R08 RING",
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold,
            fontSize = 20.sp,
            color = TerminalGreen,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))
        HorizontalDivider(color = TerminalDimGreen, thickness = 1.dp)
        Spacer(modifier = Modifier.height(12.dp))

        // ── Connection Status ──
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            StatusLabel("BLE", connState.name)
            StatusLabel("HID", if (isRingConnected) "ON" else "OFF")
        }

        if (ringName != null) {
            Text(
                text = ringName ?: "",
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                color = TerminalDimGreen,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ── Stats Grid ──
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            StatBox(
                label = "BATTERY",
                value = if (battery >= 0) "$battery%" else "--",
                subtext = if (charging) "⚡ CHG" else "",
                color = when {
                    battery < 0 -> TerminalDimGreen
                    battery <= 20 -> TerminalAmber
                    else -> TerminalGreen
                }
            )
            StatBox(
                label = "HEART",
                value = if (hr >= 0) "$hr" else "--",
                subtext = if (measuringHR) "measuring…" else "bpm",
                color = if (measuringHR) TerminalAmber else TerminalGreen
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // ── Action Buttons ──
        val firstButtonFocus = remember { FocusRequester() }

        GlassesButton(
            text = if (measuringHR) "⏹ STOP HR" else "♥ MEASURE HEART RATE",
            onClick = {
                if (measuringHR) ble?.stopHeartRateMeasurement()
                else ble?.startHeartRateMeasurement()
            },
            enabled = connState == RingBleKeepAlive.ConnectionState.CONNECTED,
            focusRequester = firstButtonFocus
        )

        LaunchedEffect(Unit) {
            firstButtonFocus.requestFocus()
        }

        Spacer(modifier = Modifier.height(8.dp))

        GlassesButton(
            text = if (pairedPhoneName == null) "📱 SELECT PHONE" else "📱 $pairedPhoneName",
            onClick = onSelectPhone
        )

        Spacer(modifier = Modifier.height(8.dp))

        GlassesButton(
            text = "⚙ ACCESSIBILITY",
            onClick = onOpenAccessibility
        )

        Spacer(modifier = Modifier.weight(1f))

        // ── Footer ──
        Text(
            text = "Phone TX: $btTxState",
            fontFamily = FontFamily.Monospace,
            fontSize = 10.sp,
            color = TerminalDimGreen,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )
    }
}


// ═══════════════════════════════════════════════════════════════════════════════
//  Components
// ═══════════════════════════════════════════════════════════════════════════════

@Composable
fun StatusLabel(label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "$label: ",
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            color = TerminalDimGreen
        )
        Text(
            text = value,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            color = TerminalGreen
        )
    }
}

@Composable
fun StatBox(label: String, value: String, subtext: String, color: Color) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(120.dp)
            .background(TerminalBlack)
            .padding(8.dp)
    ) {
        Text(
            text = label,
            fontFamily = FontFamily.Monospace,
            fontSize = 10.sp,
            color = TerminalDimGreen
        )
        Text(
            text = value,
            fontFamily = FontFamily.Monospace,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = color
        )
        if (subtext.isNotEmpty()) {
            Text(
                text = subtext,
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                color = TerminalDimGreen
            )
        }
    }
}

/**
 * DPAD-friendly button: green border when unfocused, filled green when focused.
 * Uses a custom Box with explicit Modifier.focusable() so DPAD traversal works
 * properly — OutlinedButton's internal focus target doesn't participate in
 * standard DPAD up/down navigation within a Column.
 */
@Composable
fun GlassesButton(
    text: String,
    onClick: () -> Unit,
    enabled: Boolean = true,
    focusRequester: FocusRequester? = null,
    modifier: Modifier = Modifier
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()

    val shape = RoundedCornerShape(4.dp)
    val borderColor = if (!enabled) TerminalDarkGreen
                      else if (isFocused) TerminalGreen
                      else TerminalDimGreen
    val bgColor = if (isFocused && enabled) TerminalGreen else Color.Transparent
    val textColor = if (!enabled) TerminalDarkGreen
                    else if (isFocused) TerminalBlack
                    else TerminalGreen

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .fillMaxWidth()
            .height(44.dp)
            .then(if (focusRequester != null) Modifier.focusRequester(focusRequester) else Modifier)
            .clip(shape)
            .clickable(enabled = enabled, interactionSource = interactionSource, indication = null) { onClick() }
            .border(
                width = if (isFocused) 2.dp else 1.dp,
                color = borderColor,
                shape = shape
            )
            .background(color = bgColor, shape = shape)
    ) {
        Text(
            text = text,
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            fontWeight = if (isFocused) FontWeight.Bold else FontWeight.Normal,
            color = textColor
        )
    }
}


// ═══════════════════════════════════════════════════════════════════════════════
//  Device Picker Dialog (green themed)
// ═══════════════════════════════════════════════════════════════════════════════

@Composable
fun DevicePickerDialog(
    devices: List<BluetoothDevice>,
    onDeviceSelected: (BluetoothDevice) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = TerminalBlack,
        titleContentColor = TerminalGreen,
        title = {
            Text(
                "SELECT PHONE",
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            LazyColumn {
                items(devices) { device ->
                    @Suppress("MissingPermission")
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onDeviceSelected(device) }
                            .padding(vertical = 12.dp)
                    ) {
                        Text(
                            text = "${device.name ?: "Unknown"}\n${device.address}",
                            fontFamily = FontFamily.Monospace,
                            fontSize = 12.sp,
                            color = TerminalGreen
                        )
                    }
                    HorizontalDivider(color = TerminalDarkGreen)
                }
            }
        },
        confirmButton = {},
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("CANCEL", fontFamily = FontFamily.Monospace, color = TerminalDimGreen)
            }
        }
    )
}
