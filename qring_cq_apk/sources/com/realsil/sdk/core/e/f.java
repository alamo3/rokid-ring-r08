package com.realsil.sdk.core.e;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import com.realsil.sdk.core.bluetooth.scanner.ScannerParams;
import com.realsil.sdk.core.bluetooth.utils.BluetoothHelper;
import com.realsil.sdk.core.d.j;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends ScanCallback {
    public final /* synthetic */ g a;

    public f(g gVar) {
        this.a = gVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i) {
        super.onScanFailed(i);
        ZLogger.w(this.a.a, "scan failed with " + i);
        g gVar = this.a;
        j jVar = gVar.g;
        if (jVar == null) {
            ZLogger.v(gVar.b, "no listeners register");
            return;
        }
        ZLogger.v(jVar.a.b, "onLeScanFailed:" + i);
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i, ScanResult scanResult) {
        super.onScanResult(i, scanResult);
        g gVar = this.a;
        if (gVar.e) {
            ScannerParams scannerParams = gVar.f;
            if (scannerParams == null || !scannerParams.isConnectable() || scanResult.isConnectable()) {
                if (this.a.c) {
                    StringBuilder sb = new StringBuilder("ScanResult {");
                    BluetoothDevice device = scanResult.getDevice();
                    if (device != null) {
                        sb.append("\n\t" + BluetoothHelper.dumpBluetoothDevice(device));
                    }
                    if (scanResult.getScanRecord() != null) {
                        sb.append("\n\t");
                        sb.append(b.a(scanResult.getScanRecord()));
                    }
                    sb.append("\n\trssi=");
                    sb.append(scanResult.getRssi());
                    sb.append("\t,timestampNanos=");
                    sb.append(scanResult.getTimestampNanos());
                    sb.append("\n\tconnectable=" + scanResult.isConnectable());
                    sb.append(", isLegacy=");
                    sb.append(scanResult.isLegacy());
                    Locale locale = Locale.US;
                    sb.append(", primaryPhy=" + scanResult.getPrimaryPhy() + ",secondaryPhy=" + scanResult.getSecondaryPhy());
                    sb.append("\t,advertisingSid=");
                    sb.append(scanResult.getAdvertisingSid());
                    sb.append("\t,txPower=");
                    sb.append(scanResult.getTxPower());
                    sb.append("\t,periodicAdvertisingInterval=");
                    sb.append(scanResult.getPeriodicAdvertisingInterval());
                    sb.append("\n}");
                    ZLogger.v(sb.toString());
                }
                ScanRecord scanRecord = scanResult.getScanRecord();
                g gVar2 = this.a;
                BluetoothDevice device2 = scanResult.getDevice();
                int rssi = scanResult.getRssi();
                byte[] bytes = scanRecord != null ? scanRecord.getBytes() : new byte[0];
                j jVar = gVar2.g;
                if (jVar != null) {
                    jVar.a.a(device2, rssi, bytes);
                } else {
                    ZLogger.v(gVar2.b, "notifyLeScan, no listeners register");
                }
            }
        }
    }
}
