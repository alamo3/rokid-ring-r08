package com.realsil.sdk.core.e;

import android.content.Context;
import com.realsil.sdk.core.d.j;
import com.realsil.sdk.core.logger.ZLogger;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends a {
    public final d h;

    public e(Context context) {
        super(context);
        this.h = new d(this);
        ZLogger.v(this.b, "LeScannerV19 init");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    @Override // com.realsil.sdk.core.e.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.realsil.sdk.core.bluetooth.scanner.ScannerParams r6) {
        /*
            r5 = this;
            boolean r0 = r5.a()
            r1 = 0
            if (r0 != 0) goto Ld
            java.lang.String r6 = "BT Adapter is not turned ON"
            com.realsil.sdk.core.logger.ZLogger.w(r6)
            return r1
        Ld:
            boolean r0 = r5.b
            java.lang.String r2 = "LeScanner--startScan"
            com.realsil.sdk.core.logger.ZLogger.v(r0, r2)
            com.realsil.sdk.core.d.j r0 = r5.g
            if (r0 == 0) goto L19
            goto L20
        L19:
            boolean r0 = r5.b
            java.lang.String r2 = "no listeners register"
            com.realsil.sdk.core.logger.ZLogger.v(r0, r2)
        L20:
            r0 = 1
            r5.e = r0
            r5.f = r6
            java.util.List r6 = r6.getScanFilters()
            if (r6 == 0) goto L97
            int r0 = r6.size()
            if (r0 <= 0) goto L97
            boolean r0 = r5.b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "contains "
            r2.<init>(r3)
            int r3 = r6.size()
            r2.append(r3)
            java.lang.String r3 = " filters"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.realsil.sdk.core.logger.ZLogger.v(r0, r2)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L56:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L77
            java.lang.Object r2 = r6.next()
            com.realsil.sdk.core.bluetooth.scanner.compat.CompatScanFilter r2 = (com.realsil.sdk.core.bluetooth.scanner.compat.CompatScanFilter) r2
            java.lang.String r3 = r2.toString()
            com.realsil.sdk.core.logger.ZLogger.v(r3)
            android.os.ParcelUuid r3 = r2.getServiceUuid()
            if (r3 == 0) goto L56
            android.os.ParcelUuid r2 = r2.getServiceUuid()
            r0.add(r2)
            goto L56
        L77:
            int r6 = r0.size()
            if (r6 <= 0) goto L97
            java.util.UUID[] r2 = new java.util.UUID[r6]
            r3 = r1
        L80:
            if (r3 >= r6) goto L98
            java.lang.Object r4 = r0.get(r3)
            if (r4 == 0) goto L94
            java.lang.Object r4 = r0.get(r3)
            android.os.ParcelUuid r4 = (android.os.ParcelUuid) r4
            java.util.UUID r4 = r4.getUuid()
            r2[r3] = r4
        L94:
            int r3 = r3 + 1
            goto L80
        L97:
            r2 = 0
        L98:
            android.bluetooth.BluetoothAdapter r6 = r5.d     // Catch: java.lang.Exception -> La1
            com.realsil.sdk.core.e.d r0 = r5.h     // Catch: java.lang.Exception -> La1
            boolean r6 = r6.startLeScan(r2, r0)     // Catch: java.lang.Exception -> La1
            return r6
        La1:
            r6 = move-exception
            java.lang.String r6 = r6.toString()
            com.realsil.sdk.core.logger.ZLogger.w(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.realsil.sdk.core.e.e.a(com.realsil.sdk.core.bluetooth.scanner.ScannerParams):boolean");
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
        try {
            this.d.stopLeScan(this.h);
            return true;
        } catch (Exception e) {
            ZLogger.w(e.toString());
            return false;
        }
    }
}
