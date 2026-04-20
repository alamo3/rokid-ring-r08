package com.alamo2.rokidringr08

import android.accessibilityservice.AccessibilityService
import android.content.BroadcastReceiver
import android.content.ContentValues
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.media.session.MediaSession
import android.media.session.PlaybackState
import android.os.Build
import android.provider.MediaStore
import android.util.Log
import android.view.KeyEvent
import android.view.accessibility.AccessibilityEvent
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class RingAccessibilityService : AccessibilityService(), LifecycleOwner {

    private val lifecycleRegistry = LifecycleRegistry(this)

    override val lifecycle: Lifecycle
        get() = lifecycleRegistry

    private val serviceScope = CoroutineScope(Dispatchers.Main)
    private var centerTapJob: Job? = null
    private var tapCount = 0

    /** Transmits 1-byte ring event codes to the phone companion app over BT SPP. */
    private lateinit var btSerialTx: BluetoothSerialTx

    /** Keeps the R08 ring awake by periodically toggling its sleep-time setting over BLE. */
    private lateinit var ringBleKeepAlive: RingBleKeepAlive


    /**
     * MediaSession kept active so Android routes ring media-key events HERE instead of to
     * whatever media app is in the background — especially important when the screen is off,
     * because in that state Android bypasses AccessibilityService.onKeyEvent entirely and
     * sends media keys directly to the active MediaSession.
     */
    private lateinit var mediaSession: MediaSession

    /**
     * Listens for ACTION_RECONNECT sent by MainActivity when the user picks a new phone device.
     * Re-calls connect() on THIS service's instance — avoids a competing BluetoothSerialTx instance.
     */
    private val reconnectReceiver = object : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (intent.action == BluetoothSerialTx.ACTION_RECONNECT) {
                Log.d(TAG, "Received reconnect request — reconnecting BT serial TX")
                btSerialTx.connect()
            }
        }
    }

    override fun onCreate() {
        super.onCreate()
        // Manually move the lifecycle to RESUMED so CameraX stays active in the background
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE)
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START)
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME)

        // Start BT serial TX to phone
        btSerialTx = BluetoothSerialTx(this)
        btSerialTx.connect()

        // Start BLE keepalive — periodically toggles the ring sleep-time setting
        // (4↔5 minutes) to prevent the ring from auto-sleeping after 5 minutes idle.
        ringBleKeepAlive = RingBleKeepAlive(this)
        bleKeepAlive = ringBleKeepAlive
        ringBleKeepAlive.start()

        // Listen for address-change signals from MainActivity
        ContextCompat.registerReceiver(
            this, reconnectReceiver,
            IntentFilter(BluetoothSerialTx.ACTION_RECONNECT),
            ContextCompat.RECEIVER_NOT_EXPORTED
        )

        // Claim an active MediaSession so ring media-key events come here when screen is off.
        // Set PlaybackState=PLAYING so Android routes media buttons to us over any music app.
        mediaSession = MediaSession(this, "RokidRingBridge")
        mediaSession.setPlaybackState(
            PlaybackState.Builder()
                .setActions(
                    PlaybackState.ACTION_PLAY_PAUSE or
                    PlaybackState.ACTION_SKIP_TO_NEXT or
                    PlaybackState.ACTION_SKIP_TO_PREVIOUS
                )
                .setState(PlaybackState.STATE_PLAYING, 0, 1.0f)
                .build()
        )
        mediaSession.isActive = true
        mediaSession.setCallback(object : MediaSession.Callback() {
            override fun onMediaButtonEvent(mediaButtonEvent: Intent): Boolean {
                // Screen-on: AccessibilityService.onKeyEvent already handles it.
                val pm = getSystemService(android.os.PowerManager::class.java)
                if (pm.isInteractive) return true

                val ke: KeyEvent? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    mediaButtonEvent.getParcelableExtra(Intent.EXTRA_KEY_EVENT, KeyEvent::class.java)
                } else {
                    @Suppress("DEPRECATION")
                    mediaButtonEvent.getParcelableExtra(Intent.EXTRA_KEY_EVENT)
                }
                // Ignore up events and key repeats (held-key repeats would multi-trigger)
                if (ke == null || ke.action != KeyEvent.ACTION_DOWN || ke.repeatCount > 0) return true
                Log.d(TAG, "MediaSession key: ${ke.keyCode} (screen-off path)")
                when (ke.keyCode) {
                    KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE,
                    KeyEvent.KEYCODE_SPACE -> handleCenterTap()
                    KeyEvent.KEYCODE_MEDIA_NEXT     -> btSerialTx.send(RingEventProtocol.EVENT_RIGHT)
                    KeyEvent.KEYCODE_MEDIA_PREVIOUS -> btSerialTx.send(RingEventProtocol.EVENT_LEFT)
                }
                return true
            }
        })
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Not needed for this implementation
    }

    override fun onInterrupt() {
        Log.d(TAG, "Service interrupted")
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.d(TAG, "Service connected")

        // Ensure BLE keepalive is running — handles the case where
        // accessibility was already enabled but the ring wasn't connected yet
        if (!::ringBleKeepAlive.isInitialized) {
            Log.d(TAG, "BLE keepalive not initialized in onServiceConnected, creating now")
            ringBleKeepAlive = RingBleKeepAlive(this)
            bleKeepAlive = ringBleKeepAlive
            ringBleKeepAlive.start()
        } else if (ringBleKeepAlive.connectionState.value == RingBleKeepAlive.ConnectionState.DISCONNECTED) {
            Log.d(TAG, "BLE keepalive disconnected, restarting")
            ringBleKeepAlive.start()
        }
    }

    /**
     * Swipe throttle: each swipe direction (LEFT/RIGHT) is gated by a minimum
     * interval.  If a new swipe arrives before the gate opens, it is silently
     * dropped.  This prevents the ring firmware's rapid duplicate key events
     * AND user rapid-fire swipes from queuing up a burst of commands.
     */
    private var lastSwipeTime = 0L
    private val SWIPE_GATE_MS = 350L

    override fun onKeyEvent(event: KeyEvent): Boolean {
        val device = event.device
        if (device != null && device.name.startsWith("R08_", ignoreCase = true)) {
            if (event.action == KeyEvent.ACTION_DOWN && event.repeatCount == 0) {
                Log.d(TAG, "Ring key event received: ${event.keyCode}")

                val mappedKeyCode = when (event.keyCode) {
                    KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, KeyEvent.KEYCODE_SPACE -> KeyEvent.KEYCODE_DPAD_CENTER
                    KeyEvent.KEYCODE_MEDIA_NEXT -> KeyEvent.KEYCODE_DPAD_RIGHT
                    KeyEvent.KEYCODE_MEDIA_PREVIOUS -> KeyEvent.KEYCODE_DPAD_LEFT
                    else -> null
                }

                if (mappedKeyCode != null) {
                    // Gate swipe events — drop if too soon after the last one
                    if (mappedKeyCode == KeyEvent.KEYCODE_DPAD_LEFT || mappedKeyCode == KeyEvent.KEYCODE_DPAD_RIGHT) {
                        val now = System.currentTimeMillis()
                        if (now - lastSwipeTime < SWIPE_GATE_MS) {
                            Log.d(TAG, "Swipe gated (${now - lastSwipeTime}ms < ${SWIPE_GATE_MS}ms)")
                            return true  // consume and discard
                        }
                        lastSwipeTime = now
                    }

                    when (mappedKeyCode) {
                        KeyEvent.KEYCODE_DPAD_CENTER -> handleCenterTap()
                        KeyEvent.KEYCODE_DPAD_RIGHT -> btSerialTx.send(RingEventProtocol.EVENT_RIGHT)
                        KeyEvent.KEYCODE_DPAD_LEFT  -> btSerialTx.send(RingEventProtocol.EVENT_LEFT)
                    }
                }
            }
            return true
        }
        return super.onKeyEvent(event)
    }


    private fun handleCenterTap() {
        centerTapJob?.cancel()
        tapCount++

        if (tapCount == 3) {
            Log.d(TAG, "Triple tap detected, triggering CAMERA")

            triggercamera()
            tapCount = 0
            return
        }

        centerTapJob = serviceScope.launch {
            delay(DOUBLE_TAP_TIMEOUT)
            when (tapCount) {
                1 -> {
                    Log.d(TAG, "Single tap confirmed, triggering DPAD_CENTER")
                    btSerialTx.send(RingEventProtocol.EVENT_CENTER)
                }
                2 -> {
                    Log.d(TAG, "Double tap confirmed, triggering BACK")
                    btSerialTx.send(RingEventProtocol.EVENT_BACK)
                    performGlobalAction(GLOBAL_ACTION_BACK)
                }
            }
            tapCount = 0
        }
    }

    private fun triggercamera() {
        val cameraProviderFuture = ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({
            val cameraProvider: ProcessCameraProvider = cameraProviderFuture.get()

            val imageCapture = ImageCapture.Builder()
                .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                .build()

            val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA

            try {
                // Unbind use cases before rebinding
                cameraProvider.unbindAll()

                // Bind to 'this' (the service) which is now a LifecycleOwner
                cameraProvider.bindToLifecycle(
                    this,
                    cameraSelector,
                    imageCapture
                )

                // Give it a tiny moment to ensure the camera is ready after binding
                serviceScope.launch {
                    delay(100) 
                    takePhoto(imageCapture, cameraProvider)
                }

            } catch (exc: Exception) {
                Log.e(TAG, "Use case binding failed", exc)
            }

        }, ContextCompat.getMainExecutor(this))
    }

    private fun takePhoto(imageCapture: ImageCapture, cameraProvider: ProcessCameraProvider) {
        val name = SimpleDateFormat(FILENAME_FORMAT, Locale.US)
            .format(System.currentTimeMillis())
        val contentValues = ContentValues().apply {
            put(MediaStore.MediaColumns.DISPLAY_NAME, name)
            put(MediaStore.MediaColumns.MIME_TYPE, "image/jpeg")
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.P) {
                put(MediaStore.Images.Media.RELATIVE_PATH, "Pictures/RokidRing")
            }
        }

        val outputOptions = ImageCapture.OutputFileOptions
            .Builder(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues)
            .build()

        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageSavedCallback {
                override fun onError(exc: ImageCaptureException) {
                    Log.e(TAG, "Photo capture failed: ${exc.message}", exc)
                    // Unbind all use cases to release the camera and hide the indicator
                    cameraProvider.unbindAll()
                }

                override fun onImageSaved(output: ImageCapture.OutputFileResults) {
                    val msg = "Photo capture succeeded: ${output.savedUri}"
                    Log.d(TAG, msg)
                    // Unbind all use cases to release the camera and hide the indicator
                    cameraProvider.unbindAll()
                }
            }
        )
    }

    override fun onDestroy() {
        ringBleKeepAlive.stop()
        bleKeepAlive = null
        mediaSession.isActive = false
        mediaSession.release()
        unregisterReceiver(reconnectReceiver)
        btSerialTx.disconnect()
        lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        super.onDestroy()
        Log.d(TAG, "Service destroyed")
    }

    companion object {
        private const val TAG = "RingAccessibilityService"
        const val ACTION_SEND_KEY_TO_GLASSES = "com.alamo2.rokidringr08.SEND_KEY_TO_GLASSES"
        const val EXTRA_MAPPED_KEY_CODE = "mapped_keycode"
        private const val DOUBLE_TAP_TIMEOUT = 300L
        private const val FILENAME_FORMAT = "yyyy-MM-dd-HH-mm-ss-SSS"

        /** Static reference so MainActivity can observe the ring's StateFlows. */
        var bleKeepAlive: RingBleKeepAlive? = null
            private set

        /**
         * SharedFlow that emits mapped DPAD key codes from ring gestures.
         * MainActivity collects from this to drive Compose focus navigation.
         */
        val ringKeyEvents = kotlinx.coroutines.flow.MutableSharedFlow<Int>(
            extraBufferCapacity = 10
        )
    }
}
