package com.realsil.sdk.core.bluetooth.gatt;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public final class RtkGattBearInterfaceImpl extends RtkGattBearInterface {
    @Override // com.realsil.sdk.core.bluetooth.gatt.RtkGattBearInterface
    public BluetoothGatt connect(Context context, BluetoothDevice bluetoothDevice, boolean z, int i, int i2, BluetoothGattCallback bluetoothGattCallback) {
        return bluetoothDevice.connectGatt(context, z, bluetoothGattCallback, i, i2);
    }
}
