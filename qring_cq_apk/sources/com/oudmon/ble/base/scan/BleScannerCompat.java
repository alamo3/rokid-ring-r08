package com.oudmon.ble.base.scan;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BleScannerCompat {
    public static BleScannerCompat d;
    public BluetoothAdapter a = BluetoothAdapter.getDefaultAdapter();
    public ScanWrapperCallback b;
    public boolean c;

    public static BleScannerCompat getScanner(Context context) {
        BleScannerCompat bleScannerCompat = d;
        if (bleScannerCompat != null) {
            return bleScannerCompat;
        }
        BluetoothScannerImplLollipop bluetoothScannerImplLollipop = new BluetoothScannerImplLollipop(context);
        d = bluetoothScannerImplLollipop;
        return bluetoothScannerImplLollipop;
    }

    public boolean isScanning() {
        return this.c;
    }

    public void startScan(ScanWrapperCallback scanWrapperCallback) {
        this.c = true;
        this.b = scanWrapperCallback;
        scanWrapperCallback.onStart();
    }

    public void stopScan() {
        this.c = false;
        ScanWrapperCallback scanWrapperCallback = this.b;
        if (scanWrapperCallback != null) {
            scanWrapperCallback.onStop();
        }
    }
}
