package com.realsil.sdk.core.d;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.ParcelUuid;
import com.realsil.sdk.core.bluetooth.scanner.DispatcherFilter;
import com.realsil.sdk.core.bluetooth.scanner.ScannerCallback;
import com.realsil.sdk.core.bluetooth.scanner.ScannerParams;
import com.realsil.sdk.core.compat.RtkContextCompat;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class i extends f {
    public final h t;

    public i(Context context, Handler handler, ScannerParams scannerParams, ScannerCallback scannerCallback) {
        h hVar = new h(this);
        this.t = hVar;
        this.d = context.getApplicationContext();
        this.h = handler;
        this.e = scannerParams;
        this.f = scannerCallback;
        if (super.a()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.UUID");
            RtkContextCompat.registerReceiver(this.d, hVar, intentFilter);
            ZLogger.v(this.b, "scanner initialized");
        }
    }

    @Override // com.realsil.sdk.core.d.f
    public final boolean a(BluetoothDevice bluetoothDevice) {
        ZLogger.v(this.b, "filterDevice: mScannerParams=" + this.e.toString());
        int type = bluetoothDevice.getType();
        if (this.e.getScanMode() == 33 && type != 1) {
            if (this.b) {
                Locale locale = Locale.US;
                ZLogger.v("invalid type: " + type + ", expect type is 1");
            }
            return false;
        }
        List<DispatcherFilter> dispatchFilters = this.e.getDispatchFilters();
        if (dispatchFilters != null && !dispatchFilters.isEmpty()) {
            ParcelUuid[] uuids = bluetoothDevice.getUuids();
            Iterator<DispatcherFilter> it = dispatchFilters.iterator();
            while (it.hasNext()) {
                if (!it.next().matchesSupportedUuids(uuids)) {
                    if (this.b) {
                        ZLogger.v("supportedFeaturesUuids filter failed");
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.realsil.sdk.core.d.f
    public final boolean b() {
        if (this.i.isDiscovering()) {
            ZLogger.v(this.b, "cancelDiscovery");
            if (!this.i.cancelDiscovery()) {
                ZLogger.d("cancelDiscovery failed");
                return false;
            }
        }
        a(0);
        return true;
    }

    @Override // com.realsil.sdk.core.d.f
    public void onDestroy() {
        Context context = this.d;
        if (context != null) {
            try {
                context.unregisterReceiver(this.t);
            } catch (Exception e) {
                ZLogger.w(this.b, e.toString());
            }
        }
        super.onDestroy();
    }

    @Override // com.realsil.sdk.core.d.f
    public boolean startScanImpl() {
        if (this.i.isDiscovering()) {
            this.i.cancelDiscovery();
        }
        return this.i.startDiscovery();
    }
}
