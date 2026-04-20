package com.alamo2.rokidringr08

/**
 * Shared 1-byte event codes sent from the glasses app to the phone companion app
 * over a Classic Bluetooth SPP (RFCOMM) connection.
 */
object RingEventProtocol {
    const val EVENT_CENTER: Byte = 0x01  // Single tap → confirm / click
    const val EVENT_BACK: Byte   = 0x02  // Double tap → back
    const val EVENT_UP: Byte     = 0x03  // Ring next → navigate up
    const val EVENT_DOWN: Byte   = 0x04  // Ring prev → navigate down
    const val EVENT_RIGHT: Byte  = 0x05  // Navigate right
    const val EVENT_LEFT: Byte   = 0x06  // Navigate left

    // SPP UUID shared by both sides (standard Serial Port Profile UUID)
    const val SPP_UUID = "00001101-0000-1000-8000-00805F9B34FB"

    // SharedPreferences keys
    const val PREF_NAME          = "ring_bt_prefs"
    const val PREF_PHONE_ADDRESS = "phone_bt_address"
    const val PREF_TX_STATE      = "bt_tx_state"  // persisted by BluetoothSerialTx for UI polling
}
