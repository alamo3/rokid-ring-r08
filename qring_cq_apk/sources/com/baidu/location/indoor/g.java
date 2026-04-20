package com.baidu.location.indoor;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
class g extends ScanCallback {
    final /* synthetic */ f a;

    public g(f fVar) {
        this.a = fVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int i, ScanResult scanResult) {
        long jElapsedRealtimeNanos;
        boolean z;
        if (this.a.e == null || scanResult.getDevice() == null || TextUtils.isEmpty(scanResult.getDevice().getAddress()) || scanResult.getRssi() <= -90) {
            return;
        }
        this.a.b = System.currentTimeMillis();
        this.a.e.put(scanResult.getDevice().getAddress(), scanResult);
        long jCurrentTimeMillis = System.currentTimeMillis() - this.a.s;
        if (jCurrentTimeMillis > 800 || jCurrentTimeMillis < -100) {
            this.a.e.values().size();
            this.a.s = System.currentTimeMillis();
            long timestampNanos = scanResult.getTimestampNanos() / 1000000;
            try {
                jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000000;
            } catch (Error unused) {
                jElapsedRealtimeNanos = 0;
            }
            Iterator it = this.a.e.entrySet().iterator();
            while (it.hasNext()) {
                ScanResult scanResult2 = (ScanResult) ((Map.Entry) it.next()).getValue();
                if (timestampNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                    it.remove();
                    z = true;
                } else {
                    z = false;
                }
                if (jElapsedRealtimeNanos != 0 && !z && jElapsedRealtimeNanos - (scanResult2.getTimestampNanos() / 1000000) > 2500) {
                    it.remove();
                }
            }
            this.a.e.values().size();
            this.a.j();
        }
    }
}
