package com.alamo2.rokidringr08.phone

/**
 * Standard USB HID keyboard report descriptor and helper to build 8-byte key reports.
 *
 * Report format (8 bytes, Report ID = 1):
 *   [0] Modifier bitmask (Shift, Ctrl, Alt, …)
 *   [1] Reserved (always 0x00)
 *   [2..7] Key array — up to 6 simultaneous keys by USB HID usage code
 */
object HidKeyboard {

    val DESCRIPTOR: ByteArray = byteArrayOf(
        // ── Report ID 1: Standard keyboard ──────────────────────────────────────
        0x05, 0x01,        // Usage Page (Generic Desktop)
        0x09, 0x06,        // Usage (Keyboard)
        0xA1.toByte(), 0x01, // Collection (Application)
        0x85.toByte(), 0x01, //   Report ID (1)
        // Modifier keys (8 bits)
        0x05, 0x07,        //   Usage Page (Key Codes)
        0x19, 0xE0.toByte(), // Usage Minimum (Left Control = 224)
        0x29, 0xE7.toByte(), // Usage Maximum (Right GUI = 231)
        0x15, 0x00,        //   Logical Minimum (0)
        0x25, 0x01,        //   Logical Maximum (1)
        0x75, 0x01,        //   Report Size (1)
        0x95.toByte(), 0x08, // Report Count (8)
        0x81.toByte(), 0x02, // Input (Data, Variable, Absolute)
        // Reserved byte
        0x95.toByte(), 0x01, // Report Count (1)
        0x75, 0x08,        //   Report Size (8)
        0x81.toByte(), 0x01, // Input (Constant)
        // LED output (5 bits)
        0x95.toByte(), 0x05, // Report Count (5)
        0x75, 0x01,        //   Report Size (1)
        0x05, 0x08,        //   Usage Page (LEDs)
        0x19, 0x01,        //   Usage Minimum (Num Lock)
        0x29, 0x05,        //   Usage Maximum (Kana)
        0x91.toByte(), 0x02, // Output (Data, Variable, Absolute)
        0x95.toByte(), 0x01, // Report Count (1)
        0x75, 0x03,        //   Report Size (3 — padding)
        0x91.toByte(), 0x01, // Output (Constant)
        // Key array (6 keys)
        0x95.toByte(), 0x06, // Report Count (6)
        0x75, 0x08,        //   Report Size (8)
        0x15, 0x00,        //   Logical Minimum (0)
        0x26, 0xFF.toByte(), 0x00, // Logical Maximum (255)
        0x05, 0x07,        //   Usage Page (Key Codes)
        0x19, 0x00,        //   Usage Minimum (0)
        0x29, 0xFF.toByte(), // Usage Maximum (255)
        0x81.toByte(), 0x00, // Input (Data, Array)
        0xC0.toByte(),     // End Collection (keyboard)

        // ── Report ID 2: Consumer Controls (for Android Back, Home, etc.) ───────
        0x05, 0x0C,        // Usage Page (Consumer)
        0x09, 0x01,        // Usage (Consumer Control)
        0xA1.toByte(), 0x01, // Collection (Application)
        0x85.toByte(), 0x02, //   Report ID (2)
        0x15, 0x00,        //   Logical Minimum (0)
        0x26, 0xFF.toByte(), 0x03, // Logical Maximum (1023)
        0x19, 0x00,        //   Usage Minimum (0)
        0x2A.toByte(), 0xFF.toByte(), 0x03, // Usage Maximum (1023)
        0x75, 0x10,        //   Report Size (16 bits)
        0x95.toByte(), 0x01, //   Report Count (1)
        0x81.toByte(), 0x00, // Input (Data, Array)
        0xC0.toByte()      // End Collection (consumer)
    )

    // ── USB HID keyboard key codes (Report ID 1) ──
    const val KEY_ENTER:  Byte = 0x28
    const val KEY_ESCAPE: Byte = 0x29
    const val KEY_UP:     Byte = 0x52
    const val KEY_DOWN:   Byte = 0x51
    const val KEY_LEFT:   Byte = 0x50
    const val KEY_RIGHT:  Byte = 0x4F

    const val MOD_NONE: Byte = 0x00
    const val REPORT_ID_KEYBOARD: Int = 1
    const val REPORT_ID_CONSUMER: Int = 2

    // ── HID Consumer Control usages (Report ID 2) ──
    // Android maps AC Back (0x0224) → KEYCODE_BACK
    const val CONSUMER_BACK: Short = 0x0224.toShort()
    const val CONSUMER_NONE: Short = 0x0000

    /** Build an 8-byte key-press report with one or more keys held simultaneously (Report ID 1). */
    fun keyDownMultiple(modifier: Byte = MOD_NONE, keys: ByteArray): ByteArray {
        val report = ByteArray(8)
        report[0] = modifier
        report[1] = 0x00  // reserved
        keys.forEachIndexed { i, k -> if (i < 6) report[i + 2] = k }
        return report
    }

    /** Build an 8-byte all-keys-released report (keyboard, Report ID 1). */
    fun keyUp(): ByteArray =
        byteArrayOf(0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00, 0x00)

    /** Build a 2-byte consumer control press report (Report ID 2, little-endian usage). */
    fun consumerPress(usage: Short): ByteArray =
        byteArrayOf((usage.toInt() and 0xFF).toByte(), ((usage.toInt() shr 8) and 0xFF).toByte())

    /** Build a 2-byte consumer control release report (Report ID 2). */
    fun consumerRelease(): ByteArray = byteArrayOf(0x00, 0x00)

    /**
     * Maps a ring event to the HID keys to send (in order, sequentially).
     * Multi-key events (RIGHT, LEFT) are sent one at a time in rapid succession,
     * not simultaneously — avoids compound HID report causing multiple OS actions.
     */
    fun keysForEvent(event: Byte): ByteArray = when (event) {
        RingEventProtocol.EVENT_CENTER -> byteArrayOf(KEY_ENTER)
        RingEventProtocol.EVENT_UP     -> byteArrayOf(KEY_UP)
        RingEventProtocol.EVENT_DOWN   -> byteArrayOf(KEY_DOWN)
        RingEventProtocol.EVENT_RIGHT  -> byteArrayOf(KEY_DOWN, KEY_RIGHT) // right swipe → down
        RingEventProtocol.EVENT_LEFT   -> byteArrayOf(KEY_UP, KEY_LEFT)    // left swipe  → up
        else                           -> byteArrayOf()
    }

    /**
     * Returns a Consumer Control usage for events that map better as consumer codes.
     * Returns CONSUMER_NONE if the event should use the keyboard report instead.
     */
    fun consumerForEvent(event: Byte): Short = when (event) {
        RingEventProtocol.EVENT_BACK -> CONSUMER_BACK   // AC Back → Android KEYCODE_BACK
        else                         -> CONSUMER_NONE
    }
}
