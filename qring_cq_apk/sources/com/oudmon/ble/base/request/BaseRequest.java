package com.oudmon.ble.base.request;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseRequest {
    public boolean a;
    public UUID b;
    public UUID c;

    public BaseRequest(UUID uuid, UUID uuid2) {
        this.b = uuid;
        this.c = uuid2;
    }

    public abstract boolean execute(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic);

    public UUID getCharUuid() {
        return this.c;
    }

    public UUID getServiceUuid() {
        return this.b;
    }

    public boolean needInitCharacteristic() {
        return true;
    }
}
