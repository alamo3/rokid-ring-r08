package com.oudmon.ble.base.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public class QCBluetoothCallbackCloneReceiver extends BroadcastReceiver {
    public void bleStatus(int i, int i2) {
    }

    public void connectStatue(BluetoothDevice bluetoothDevice, boolean z) {
    }

    public void onCharacteristicChange(String str, String str2, byte[] bArr) {
    }

    public void onCharacteristicChangeFilter(String str, String str2, byte[] bArr) {
    }

    public void onCharacteristicRead(String str, byte[] bArr) {
    }

    public void onCommandSend(byte[] bArr) {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "com.swatchdevice.pro.sdk.ble.BLE_NO_CALLBACK":
            case "com.swatchdevice.pro.sdk.ble.gatt_disconnected":
                connectStatue((BluetoothDevice) intent.getParcelableExtra("DEVICE"), false);
                break;
            case "com.swatchdevice.pro.characteristic_write_qc":
                onCommandSend(intent.getByteArrayExtra("DATA"));
                break;
            case "com.swatchdevice.pro.sdk.ble.BLE_STATUS":
                bleStatus(intent.getIntExtra("EXTRA_STATUS", 99), intent.getIntExtra("EXTRA_BLE_NEW_STATE", 99));
                break;
            case "com.swatchdevice.pro.characteristic_changed_qc":
                onCharacteristicChange(intent.getStringExtra("ADDRESS"), intent.getStringExtra("CHARACTER_UUID"), intent.getByteArrayExtra("VALUE"));
                break;
            case "com.swatchdevice.pro.sdk.ble.characteristic_read":
                onCharacteristicRead(intent.getStringExtra("CHARACTER_UUID"), intent.getByteArrayExtra("VALUE"));
                break;
            case "com.swatchdevice.pro.sdk.ble.gatt_connected":
                connectStatue((BluetoothDevice) intent.getParcelableExtra("DEVICE"), true);
                break;
            case "com.swatchdevice.pro.sdk.ble.service_discovered":
                onServiceDiscovered();
                break;
        }
    }

    public void onServiceDiscovered() {
    }
}
