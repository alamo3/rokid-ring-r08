package com.oudmon.ble.base.scan;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import android.os.ParcelUuid;
import androidx.core.content.ContextCompat;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.util.AppUtil;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(21)
class BluetoothScannerImplLollipop extends BleScannerCompat {
    public BluetoothLeScanner e;
    public ScanSettings f;
    public Context h;
    public List g = new ArrayList();
    public ScanCallback i = new ScanCallback() { // from class: com.oudmon.ble.base.scan.BluetoothScannerImplLollipop.1
        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            ScanWrapperCallback scanWrapperCallback;
            if (list == null || list.size() <= 0 || (scanWrapperCallback = BluetoothScannerImplLollipop.this.b) == null) {
                return;
            }
            scanWrapperCallback.onBatchScanResults(list);
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            XLog.e("Scan Failed Error Code: " + i);
            ScanWrapperCallback scanWrapperCallback = BluetoothScannerImplLollipop.this.b;
            if (scanWrapperCallback != null) {
                scanWrapperCallback.onScanFailed(i);
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, ScanResult scanResult) {
            ScanWrapperCallback scanWrapperCallback;
            BluetoothDevice device = scanResult.getDevice();
            byte[] bytes = scanResult.getScanRecord().getBytes();
            ScanWrapperCallback scanWrapperCallback2 = BluetoothScannerImplLollipop.this.b;
            if (scanWrapperCallback2 != null) {
                scanWrapperCallback2.onLeScan(device, scanResult.getRssi(), bytes, scanResult);
            }
            ScanRecord fromBytes = ScanRecord.parseFromBytes(bytes);
            if (fromBytes == null || (scanWrapperCallback = BluetoothScannerImplLollipop.this.b) == null) {
                return;
            }
            scanWrapperCallback.onParsedData(device, fromBytes);
        }
    };

    public BluetoothScannerImplLollipop(Context context) {
        this.h = context;
    }

    private void setScanSettings() {
        boolean zIsBackground = AppUtil.isBackground(this.h);
        boolean zIsApplicationBroughtToBackground = AppUtil.isApplicationBroughtToBackground(this.h);
        if (!zIsBackground && !zIsApplicationBroughtToBackground) {
            this.g.clear();
            this.f = new ScanSettings.Builder().setScanMode(2).build();
            return;
        }
        this.g.add(new ScanFilter.Builder().setServiceUuid(ParcelUuid.fromString("0000fee7-0000-1000-8000-00805f9b34fb")).build());
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(0);
        builder.setMatchMode(1);
        builder.setCallbackType(1);
        this.f = builder.build();
    }

    @Override // com.oudmon.ble.base.scan.BleScannerCompat
    public void startScan(ScanWrapperCallback scanWrapperCallback) {
        super.startScan(scanWrapperCallback);
        this.c = true;
        if (this.e == null) {
            this.e = this.a.getBluetoothLeScanner();
        }
        if (BluetoothUtils.isEnabledBluetooth(this.h)) {
            setScanSettings();
            if (this.e != null) {
                if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this.h, "android.permission.BLUETOOTH_SCAN") == 0) {
                    this.e.startScan(this.g, this.f, this.i);
                }
            }
        }
    }

    @Override // com.oudmon.ble.base.scan.BleScannerCompat
    public void stopScan() {
        super.stopScan();
        this.c = false;
        if (BluetoothUtils.isEnabledBluetooth(this.h)) {
            if (this.e == null) {
                this.e = this.a.getBluetoothLeScanner();
            }
            if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this.h, "android.permission.BLUETOOTH_SCAN") == 0) {
                this.e.stopScan(this.i);
            }
        }
    }
}
