package com.oudmon.ble.base.request;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes4.dex */
public class ReadRssiRequest extends BaseRequest {
    public static ReadRssiRequest d = new ReadRssiRequest();

    private ReadRssiRequest() {
        super(null, null);
    }

    public static ReadRssiRequest getInstance() {
        return d;
    }

    @Override // com.oudmon.ble.base.request.BaseRequest
    public boolean execute(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return bluetoothGatt.readRemoteRssi();
    }

    @Override // com.oudmon.ble.base.request.BaseRequest
    public boolean needInitCharacteristic() {
        return false;
    }
}
