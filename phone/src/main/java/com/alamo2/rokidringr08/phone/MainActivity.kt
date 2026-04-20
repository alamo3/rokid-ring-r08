package com.alamo2.rokidringr08.phone

import android.Manifest
import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothDevice
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.IBinder
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {

    private var bridgeService: PhoneBridgeService? = null
    private var serviceBound = false

    // Observed state (polled from service)
    private var sppState by mutableStateOf("Waiting…")
    private var hidState by mutableStateOf("Unregistered")
    private var glassesName by mutableStateOf<String?>(null)

    private val serviceConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName, binder: IBinder) {
            bridgeService = (binder as PhoneBridgeService.LocalBinder).service()
            serviceBound = true
            Log.d(TAG, "Bound to PhoneBridgeService")
        }
        override fun onServiceDisconnected(name: ComponentName) {
            bridgeService = null
            serviceBound = false
        }
    }

    private val requestBtPermissions =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { grants ->
            Log.d(TAG, "BT permissions: $grants")
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        requestBluetooth()
        startBridgeService()

        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var showPicker by remember { mutableStateOf(false) }
                    var pairedDevices by remember { mutableStateOf<List<BluetoothDevice>>(emptyList()) }

                    // Poll service state every 2 s
                    LaunchedEffect(Unit) {
                        while (true) {
                            refreshServiceState()
                            delay(2_000)
                        }
                    }

                    Scaffold { padding ->
                        BridgeScreen(
                            modifier = Modifier.padding(padding),
                            sppState = sppState,
                            hidState = hidState,
                            glassesName = glassesName,
                            onSelectGlasses = {
                                if (!hasBtConnect()) { requestBluetooth(); return@BridgeScreen }
                                @Suppress("MissingPermission")
                                pairedDevices = BluetoothAdapter.getDefaultAdapter()
                                    ?.bondedDevices?.toList() ?: emptyList()
                                showPicker = true
                            }
                        )

                        if (showPicker) {
                            AlertDialog(
                                onDismissRequest = { showPicker = false },
                                title = { Text("Select Glasses Device") },
                                text = {
                                    LazyColumn {
                                        items(pairedDevices) { device ->
                                            @Suppress("MissingPermission")
                                            Row(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clickable {
                                                        saveGlassesAddress(device.address)
                                                        showPicker = false
                                                    }
                                                    .padding(vertical = 12.dp)
                                            ) {
                                                Text(
                                                    "${device.name ?: "Unknown"}\n${device.address}",
                                                    fontSize = 14.sp
                                                )
                                            }
                                            HorizontalDivider()
                                        }
                                    }
                                },
                                confirmButton = {},
                                dismissButton = {
                                    TextButton(onClick = { showPicker = false }) { Text("Cancel") }
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Intent(this, PhoneBridgeService::class.java).also {
            bindService(it, serviceConnection, Context.BIND_AUTO_CREATE)
        }
    }

    override fun onStop() {
        super.onStop()
        if (serviceBound) { unbindService(serviceConnection); serviceBound = false }
    }

    private fun startBridgeService() {
        val intent = Intent(this, PhoneBridgeService::class.java)
        ContextCompat.startForegroundService(this, intent)
    }

    private fun saveGlassesAddress(address: String) {
        getSharedPreferences(RingEventProtocol.PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(RingEventProtocol.PREF_GLASSES_ADDR, address).apply()
        Log.d(TAG, "Glasses address saved: $address")
    }

    @Suppress("MissingPermission")
    private fun refreshServiceState() {
        val svc = bridgeService
        if (svc == null) {
            sppState = "Service not bound"
            return
        }
        sppState = when (svc.sppState) {
            PhoneBridgeService.SppState.WAITING   -> "Waiting for glasses…"
            PhoneBridgeService.SppState.CONNECTED -> "Glasses connected"
            PhoneBridgeService.SppState.ERROR     -> "Error"
        }
        hidState = when (svc.hidState) {
            PhoneBridgeService.HidState.UNREGISTERED     -> "HID: Unregistered"
            PhoneBridgeService.HidState.REGISTERED       -> "HID: Registered (not connected)"
            PhoneBridgeService.HidState.CONNECTED_TO_HOST -> "HID: Connected to glasses ✓"
        }
        val dev = svc.glassesDevice
        glassesName = if (dev != null && hasBtConnect()) dev.name ?: dev.address else null
    }

    private fun hasBtConnect() =
        ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) ==
                PackageManager.PERMISSION_GRANTED

    private fun requestBluetooth() {
        requestBtPermissions.launch(
            arrayOf(
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_SCAN
            )
        )
    }

    companion object { private const val TAG = "PhoneMainActivity" }
}

@Composable
fun BridgeScreen(
    modifier: Modifier = Modifier,
    sppState: String,
    hidState: String,
    glassesName: String?,
    onSelectGlasses: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Rokid Ring Bridge", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(24.dp))

        Text("SPP: $sppState", fontSize = 14.sp,
            color = if (sppState.contains("connected", ignoreCase = true)) Color(0xFF4CAF50) else Color.Gray)

        Spacer(Modifier.height(8.dp))

        Text(hidState, fontSize = 14.sp,
            color = if (hidState.contains("✓")) Color(0xFF4CAF50) else Color.Gray)

        Spacer(Modifier.height(8.dp))

        if (glassesName != null) {
            Text("Glasses: $glassesName", fontSize = 13.sp, color = Color(0xFF2196F3))
        }

        Spacer(Modifier.height(24.dp))

        Button(onClick = onSelectGlasses) {
            Text(if (glassesName == null) "Select Glasses Device" else "Change Glasses Device")
        }

        Spacer(Modifier.height(8.dp))

        Text(
            "Keep this app open to bridge ring events to the glasses.",
            fontSize = 11.sp,
            color = Color.Gray,
            modifier = Modifier.padding(horizontal = 32.dp)
        )
    }
}
