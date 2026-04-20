package com.realsil.sdk.core.bluetooth.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Handler;
import com.realsil.sdk.core.d.i;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class LegacyScannerPresenter extends i {
    public LegacyScannerPresenter(Context context, Handler handler, ScannerParams scannerParams, ScannerCallback scannerCallback) {
        super(context, handler, scannerParams, scannerCallback);
    }

    public BluetoothAdapter getBluetoothAdapter() {
        return this.i;
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ BluetoothDevice getPairedDevice(String str) {
        return super.getPairedDevice(str);
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ List getPairedDevices() {
        return super.getPairedDevices();
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ List getPairedDevicesByProfile(int i) {
        return super.getPairedDevicesByProfile(i);
    }

    public int getState() {
        return this.j;
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ boolean isBluetoothEnabled() {
        return super.isBluetoothEnabled();
    }

    public boolean isBluetoothSupported() {
        return this.i != null;
    }

    @Override // com.realsil.sdk.core.d.f
    public boolean isScanning() {
        int i = this.j;
        return i == 2 || i == 1;
    }

    @Override // com.realsil.sdk.core.d.i, com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    public boolean scanDevice(boolean z) {
        synchronized (this) {
            try {
                if (z) {
                    return startScan();
                }
                return stopScan();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setScanMode(int i) {
        ScannerParams scannerParams = this.e;
        if (scannerParams != null) {
            scannerParams.setScanMode(i);
        }
    }

    public void setScannerCallback(ScannerCallback scannerCallback) {
        this.f = scannerCallback;
        if (scannerCallback == null) {
            ZLogger.v(this.b, "callback is null");
        }
    }

    public void setScannerParams(ScannerParams scannerParams) {
        this.e = scannerParams;
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ boolean startScan() {
        return super.startScan();
    }

    @Override // com.realsil.sdk.core.d.i, com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ boolean startScanImpl() {
        return super.startScanImpl();
    }

    @Override // com.realsil.sdk.core.d.f
    public boolean stopScan() {
        synchronized (this) {
            this.q = false;
            if (!this.k) {
                ZLogger.w("presenter not initialized");
                return false;
            }
            Handler handler = this.h;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            return b();
        }
    }

    public LegacyScannerPresenter(Context context) {
        super(context, null, null, null);
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ List getPairedDevices(int i) {
        return super.getPairedDevices(i);
    }

    public LegacyScannerPresenter(Context context, ScannerParams scannerParams, ScannerCallback scannerCallback) {
        super(context, null, scannerParams, scannerCallback);
    }

    public boolean scanDevice(boolean z, boolean z2) {
        synchronized (this) {
            try {
                if (z) {
                    return startScan();
                }
                return stopScan();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
