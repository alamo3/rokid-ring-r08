package com.oudmon.ble.base.bluetooth;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.oudmon.ble.base.communication.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class QCBluetoothCallbackReceiver extends BroadcastReceiver {
    public void connectStatue(BluetoothDevice bluetoothDevice, boolean z) {
        if (bluetoothDevice != null) {
            DeviceManager.getInstance().setDeviceName(bluetoothDevice.getName());
            DeviceManager.getInstance().setDeviceAddress(bluetoothDevice.getAddress());
        }
    }

    public void onCharacteristicChange(String str, String str2, byte[] bArr) {
        if (bArr == null || bArr.length != Constants.l || !QCDataParser.checkCrc(bArr) || QCDataParser.parserAndDispatchReqData(bArr)) {
            return;
        }
        QCDataParser.parserAndDispatchNotifyData(BleOperateManager.getInstance().getNotifySparseArray(), bArr);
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
                connectStatue(null, false);
                break;
            case "com.swatchdevice.pro.characteristic_write_qc":
                onCommandSend(intent.getByteArrayExtra("DATA"));
                break;
            case "com.swatchdevice.pro.characteristic_changed_qc":
                onCharacteristicChange(intent.getStringExtra("ADDRESS"), intent.getStringExtra("CHARACTER_UUID"), intent.getByteArrayExtra("VALUE"));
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
