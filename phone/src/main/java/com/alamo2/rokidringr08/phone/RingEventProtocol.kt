package com.alamo2.rokidringr08.phone

/**
 * Shared 1-byte event protocol between the glasses app and the phone companion app.
 * Must be kept in sync with the copy in the :app module.
 */
object RingEventProtocol {
    const val EVENT_CENTER: Byte = 0x01
    const val EVENT_BACK: Byte   = 0x02
    const val EVENT_UP: Byte     = 0x03
    const val EVENT_DOWN: Byte   = 0x04
    const val EVENT_RIGHT: Byte  = 0x05
    const val EVENT_LEFT: Byte   = 0x06

    const val SPP_UUID           = "00001101-0000-1000-8000-00805F9B34FB"
    const val PREF_NAME          = "phone_bridge_prefs"
    const val PREF_GLASSES_ADDR  = "glasses_bt_address"
}
