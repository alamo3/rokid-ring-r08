package com.realsil.sdk.core.bluetooth.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import com.realsil.sdk.core.d.f;
import com.realsil.sdk.core.d.j;
import com.realsil.sdk.core.e.a;
import com.realsil.sdk.core.e.c;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class LeScannerPresenter extends f {
    public final c t;
    public final j u;

    public LeScannerPresenter(Context context) {
        this(context, null, null, null);
    }

    @Override // com.realsil.sdk.core.d.f
    public final boolean a(BluetoothDevice bluetoothDevice) {
        int type = bluetoothDevice.getType();
        if (this.e.getScanMode() != 18 || type == 2) {
            return true;
        }
        if (!this.b) {
            return false;
        }
        Locale locale = Locale.US;
        ZLogger.v("filter, invalid type: " + type + ", expect type is 2");
        return false;
    }

    @Override // com.realsil.sdk.core.d.f
    public final boolean b() {
        c cVar = this.t;
        synchronized (cVar) {
            a aVar = cVar.a;
            if (aVar != null) {
                aVar.g = null;
            }
        }
        if (this.t.a.e) {
            ZLogger.v(this.b, "stop the le scan process");
            if (!this.t.a.b()) {
                ZLogger.w("scanLeDevice failed");
                return false;
            }
        }
        a(0);
        return true;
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

    @Override // com.realsil.sdk.core.d.f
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

    @Override // com.realsil.sdk.core.d.f
    public boolean startScanImpl() {
        c cVar = this.t;
        j jVar = this.u;
        synchronized (cVar) {
            a aVar = cVar.a;
            if (aVar != null) {
                aVar.g = jVar;
            }
        }
        c cVar2 = this.t;
        ScannerParams scannerParams = this.e;
        a aVar2 = cVar2.a;
        if (aVar2.a()) {
            return aVar2.a(scannerParams);
        }
        ZLogger.d("BT Adapter is not enable");
        return false;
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

    public LeScannerPresenter(Context context, ScannerParams scannerParams, ScannerCallback scannerCallback) {
        this(context, null, scannerParams, scannerCallback);
    }

    @Override // com.realsil.sdk.core.d.f
    public /* bridge */ /* synthetic */ List getPairedDevices(int i) {
        return super.getPairedDevices(i);
    }

    public LeScannerPresenter(Context context, Handler handler, ScannerParams scannerParams, ScannerCallback scannerCallback) {
        this.u = new j(this);
        this.d = context.getApplicationContext();
        this.h = handler;
        this.e = scannerParams;
        this.f = scannerCallback;
        if (super.a()) {
            this.t = new c(this.d, Build.VERSION.SDK_INT);
        }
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
