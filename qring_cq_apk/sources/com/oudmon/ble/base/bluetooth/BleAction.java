package com.oudmon.ble.base.bluetooth;

import android.content.IntentFilter;

/* JADX INFO: loaded from: classes4.dex */
public class BleAction {
    public static IntentFilter getDeviceIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.INPUT_METHOD_CHANGED");
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
        intentFilter.addAction("android.intent.action.CAMERA_BUTTON");
        intentFilter.addAction("android.intent.action.DATE_CHANGED");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        return intentFilter;
    }

    public static IntentFilter getIntentFilter() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.not_supported");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.no_bt_adapter");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.status_abnormal");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.gatt_connected");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.gatt_disconnected");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.service_discovered");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.characteristic_read");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.characteristic_notification_qc");
        intentFilter.addAction("com.swatchdevice.pro.characteristic_write_qc");
        intentFilter.addAction("com.swatchdevice.pro.characteristic_changed_qc");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.start_connect");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.BLE_NO_CALLBACK");
        intentFilter.addAction("com.swatchdevice.pro.sdk.ble.BLE_STATUS");
        return intentFilter;
    }
}
