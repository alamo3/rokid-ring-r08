package com.realsil.sdk.core.bluetooth.connection;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BluetoothClientCallback {
    public static final int ABORTED = 1;
    public static final int FAILURE = 2;
    public static final int SUCCESS = 0;

    @Deprecated
    public void onConnectionStateChanged(BluetoothClient bluetoothClient, boolean z, int i) {
    }

    public void onDataReceive(BluetoothClient bluetoothClient, byte[] bArr) {
    }

    @Deprecated
    public void onError(int i) {
    }

    public void onConnectionStateChanged(BluetoothClient bluetoothClient, int i, int i2) {
        if (i2 == 0) {
            onConnectionStateChanged(bluetoothClient, true, i);
        } else {
            onConnectionStateChanged(bluetoothClient, false, i);
        }
    }
}
