package com.realsil.sdk.core.e;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Build;
import com.realsil.sdk.core.bluetooth.scanner.ScannerParams;
import com.realsil.sdk.core.bluetooth.scanner.compat.CompatScanFilter;
import com.realsil.sdk.core.d.j;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends a {
    public BluetoothLeScanner h;
    public final f i;

    public g(Context context) {
        super(context);
        this.i = new f(this);
        ZLogger.v(this.b, "LeScannerV21 init");
        BluetoothAdapter bluetoothAdapter = this.d;
        if (bluetoothAdapter != null) {
            this.h = bluetoothAdapter.getBluetoothLeScanner();
        }
        if (this.h == null) {
            ZLogger.d("mBluetoothLeScanner == null");
        }
    }

    @Override // com.realsil.sdk.core.e.a
    public final boolean a(ScannerParams scannerParams) {
        if (!a()) {
            ZLogger.w("BT Adapter is not turned ON");
            ZLogger.w("startScan failed");
            return false;
        }
        ZLogger.v(this.b, "LeScanner--startScan");
        if (this.g == null) {
            ZLogger.v(this.b, "no listeners register");
        }
        this.e = true;
        this.f = scannerParams;
        if (this.h == null) {
            ZLogger.d("getBluetoothLeScanner...");
            this.h = this.d.getBluetoothLeScanner();
        }
        if (this.h == null) {
            ZLogger.w("mBluetoothLeScanner is null");
            b();
            return false;
        }
        ArrayList arrayList = new ArrayList();
        List<CompatScanFilter> scanFilters = scannerParams.getScanFilters();
        if (scanFilters != null && !scanFilters.isEmpty()) {
            ZLogger.v(this.b, "contains " + scanFilters.size() + " filters");
            for (CompatScanFilter compatScanFilter : scanFilters) {
                ScanFilter.Builder builder = new ScanFilter.Builder();
                builder.setDeviceAddress(compatScanFilter.getDeviceAddress()).setDeviceName(compatScanFilter.getDeviceName()).setManufacturerData(compatScanFilter.getManufacturerId(), compatScanFilter.getManufacturerData(), compatScanFilter.getManufacturerDataMask());
                if (compatScanFilter.getServiceDataMask() != null) {
                    builder.setServiceUuid(compatScanFilter.getServiceUuid(), compatScanFilter.getServiceUuidMask());
                } else {
                    builder.setServiceUuid(compatScanFilter.getServiceUuid());
                }
                if (compatScanFilter.getServiceDataUuid() != null) {
                    builder.setServiceData(compatScanFilter.getServiceDataUuid(), compatScanFilter.getServiceData());
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    builder.setServiceSolicitationUuid(compatScanFilter.getServiceSolicitationUuid());
                }
                arrayList.add(builder.build());
                ZLogger.v(this.b, compatScanFilter.toString());
            }
        }
        ScanSettings.Builder scanMode = new ScanSettings.Builder().setScanMode(2);
        scanMode.setPhy(scannerParams.getPhy()).setLegacy(false);
        try {
            this.h.startScan(arrayList, scanMode.build(), this.i);
            return true;
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return false;
        }
    }

    @Override // com.realsil.sdk.core.e.a
    public final boolean b() {
        j jVar = this.g;
        if (jVar != null) {
            ZLogger.v(jVar.a.b, "onLeScanStop");
            jVar.a.a(3);
        } else {
            ZLogger.v(this.b, "no listeners register");
        }
        this.e = false;
        if (!a()) {
            ZLogger.w("BT Adapter is not turned ON");
            return false;
        }
        if (this.h == null) {
            ZLogger.w("BluetoothLeScanner has not been initialized");
            return false;
        }
        try {
            ZLogger.v("stop LE Scan");
            this.h.stopScan(this.i);
            return true;
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return false;
        }
    }
}
