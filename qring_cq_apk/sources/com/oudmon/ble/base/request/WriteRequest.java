package com.oudmon.ble.base.request;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class WriteRequest extends BaseRequest {
    public byte[] d;
    public boolean e;

    public WriteRequest(UUID uuid, UUID uuid2) {
        super(uuid, uuid2);
        this.e = false;
        this.a = true;
    }

    public static WriteRequest getNoRspInstance(UUID uuid, UUID uuid2) {
        return new WriteRequest(uuid, uuid2, true);
    }

    @Override // com.oudmon.ble.base.request.BaseRequest
    public boolean execute(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (this.d == null) {
            return false;
        }
        try {
            bluetoothGattCharacteristic.setWriteType(this.e ? 1 : 2);
            if (bluetoothGattCharacteristic.setValue(this.d)) {
                return bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic);
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public byte[] getValue() {
        return this.d;
    }

    public void setValue(byte[] bArr) {
        this.d = bArr;
    }

    private WriteRequest(UUID uuid, UUID uuid2, boolean z) {
        super(uuid, uuid2);
        this.e = z;
        this.a = true;
    }
}
