package com.alamo2.rokidringr08

import android.bluetooth.BluetoothAdapter
import android.bluetooth.BluetoothSocket
import android.content.Context
import android.util.Log
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.onFailure
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.IOException
import java.util.UUID

/**
 * Manages an outbound Classic Bluetooth SPP (RFCOMM) connection from the glasses to the
 * phone companion app.  The phone acts as the **server** (always listening); this class
 * is the **client** that dials in.
 *
 * Usage:
 *   val tx = BluetoothSerialTx(context)
 *   tx.connect()          // call once; auto-reconnects on failure
 *   tx.send(EVENT_CENTER) // fire-and-forget from any thread
 *   tx.disconnect()       // clean up when the service is destroyed
 */
class BluetoothSerialTx(private val context: Context) {

    enum class State { DISCONNECTED, CONNECTING, CONNECTED }

    @Volatile var state: State = State.DISCONNECTED
        private set

    private val scope = CoroutineScope(Dispatchers.IO + SupervisorJob())
    private var connectJob: Job? = null

    /**
     * Bounded channel: capacity 4, DROP_OLDEST overflow.
     * A single writer coroutine drains this sequentially so writes are never concurrent.
     * If ring events arrive faster than BT can send them, the oldest undelivered event
     * is dropped instead of queuing up a burst that fires later.
     */
    private val sendChannel = Channel<Byte>(capacity = 4, onBufferOverflow =
        kotlinx.coroutines.channels.BufferOverflow.DROP_OLDEST)

    @Volatile private var socket: BluetoothSocket? = null

    // ---------- public API ----------

    /** Start (or restart) the connection loop. Safe to call multiple times. */
    fun connect() {
        val address = getSavedPhoneAddress() ?: run {
            Log.d(TAG, "No phone address saved; skipping connect")
            return
        }
        connectJob?.cancel()
        connectJob = scope.launch {
            // Writer coroutine: drains sendChannel sequentially on the IO dispatcher
            val writerJob = launch { writerLoop() }
            connectionLoop(address)
            writerJob.cancel()
        }
    }

    /** Persist a new phone BT address and immediately (re)connect. */
    fun setPhoneAddress(address: String) {
        context.getSharedPreferences(RingEventProtocol.PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(RingEventProtocol.PREF_PHONE_ADDRESS, address).apply()
        disconnect()
        connect()
    }

    /** Get the currently saved phone address, or null. */
    fun getSavedPhoneAddress(): String? =
        context.getSharedPreferences(RingEventProtocol.PREF_NAME, Context.MODE_PRIVATE)
            .getString(RingEventProtocol.PREF_PHONE_ADDRESS, null)

    /**
     * Queue a single event byte for delivery to the phone.
     * Drops the oldest queued byte if the channel is full (prevents burst-fire backlog).
     * No-op if not connected.
     */
    fun send(eventByte: Byte) {
        if (socket == null) return  // not connected, drop
        sendChannel.trySend(eventByte).onFailure {
            Log.w(TAG, "Send channel full, dropping oldest event")
        }
    }

    /** Stop the connection loop and close the socket. */
    fun disconnect() {
        connectJob?.cancel()
        safeClose()
        state = State.DISCONNECTED
        persistState()
        Log.d(TAG, "Disconnected")
    }

    // ---------- internals ----------

    private suspend fun connectionLoop(address: String) {
        val adapter = BluetoothAdapter.getDefaultAdapter()
        if (adapter == null) {
            Log.e(TAG, "Bluetooth not available")
            return
        }
        while (currentCoroutineContext().isActive) {
            state = State.CONNECTING; persistState()
            Log.d(TAG, "Connecting to $address …")
            try {
                @Suppress("MissingPermission")
                val device = adapter.getRemoteDevice(address)
                adapter.cancelDiscovery()
                @Suppress("MissingPermission")
                val s = device.createRfcommSocketToServiceRecord(UUID.fromString(RingEventProtocol.SPP_UUID))
                s.connect()
                socket = s
                state = State.CONNECTED; persistState()
                Log.d(TAG, "Connected to phone")

                // Stay alive while the socket is open
                while (currentCoroutineContext().isActive && s.isConnected) {
                    delay(KEEPALIVE_INTERVAL_MS)
                }
                Log.d(TAG, "Socket closed, will reconnect")
            } catch (e: CancellationException) {
                break
            } catch (e: IOException) {
                Log.w(TAG, "Connection error: ${e.message}, retrying in ${RECONNECT_DELAY_MS}ms")
            } finally {
                safeClose()
            }
            if (currentCoroutineContext().isActive) delay(RECONNECT_DELAY_MS)
        }
        state = State.DISCONNECTED; persistState()
    }

    private fun safeClose() {
        try { socket?.close() } catch (_: IOException) {}
        socket = null
    }

    /** Single writer: consumes sendChannel one byte at a time, in order, no concurrency. */
    private suspend fun writerLoop() {
        for (eventByte in sendChannel) {
            val s = socket ?: continue  // dropped if socket went away between queue and drain
            try {
                s.outputStream.write(byteArrayOf(eventByte))
                Log.d(TAG, "Sent event 0x${eventByte.toInt().and(0xFF).toString(16)}")
            } catch (e: IOException) {
                Log.w(TAG, "Send failed: ${e.message}")
                safeClose()
            }
        }
    }

    /** Write the current state string to SharedPreferences so the UI can poll it. */
    private fun persistState() {
        context.getSharedPreferences(RingEventProtocol.PREF_NAME, Context.MODE_PRIVATE)
            .edit().putString(RingEventProtocol.PREF_TX_STATE, state.name).apply()
    }

    companion object {
        private const val TAG = "BluetoothSerialTx"
        private const val RECONNECT_DELAY_MS = 3_000L
        private const val KEEPALIVE_INTERVAL_MS = 1_000L

        /** Broadcast this action (local) to tell the service's instance to reconnect. */
        const val ACTION_RECONNECT = "com.alamo2.rokidringr08.BT_SERIAL_RECONNECT"
    }
}
