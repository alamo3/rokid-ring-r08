package com.oudmon.ble.base.scan;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanResult;
import androidx.annotation.RequiresApi;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface ScanWrapperCallback {
    void onBatchScanResults(List<ScanResult> list);

    void onLeScan(BluetoothDevice bluetoothDevice, int i, byte[] bArr, ScanResult scanResult);

    @RequiresApi(api = 21)
    void onParsedData(BluetoothDevice bluetoothDevice, ScanRecord scanRecord);

    void onScanFailed(int i);

    void onStart();

    void onStop();
}
