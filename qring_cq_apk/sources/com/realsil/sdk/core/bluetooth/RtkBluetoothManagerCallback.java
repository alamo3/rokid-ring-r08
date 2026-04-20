package com.realsil.sdk.core.bluetooth;

import android.bluetooth.BluetoothDevice;

/* JADX INFO: loaded from: classes4.dex */
public abstract class RtkBluetoothManagerCallback {
    public void onAclConnectionStateChanged(BluetoothDevice bluetoothDevice, boolean z) {
    }

    public void onBleAclConnectionStateChanged(BluetoothDevice bluetoothDevice, boolean z) {
    }

    public void onBluetoothStateChanged(int i) {
    }

    public void onBondStateChanged(BluetoothDevice bluetoothDevice, int i) {
    }

    public void onPairingRequestNotify(BluetoothDevice bluetoothDevice, int i) {
    }
}
