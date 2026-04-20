package com.baidu.location.e;

import com.baidu.location.BDLocation;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
class j implements Callable<BDLocation> {
    final /* synthetic */ String[] a;
    final /* synthetic */ i b;

    public j(i iVar, String[] strArr) {
        this.b = iVar;
        this.a = strArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0050 A[EXC_TOP_SPLITTER, PHI: r0 r2
  0x0050: PHI (r0v10 android.database.Cursor) = (r0v6 android.database.Cursor), (r0v9 android.database.Cursor), (r0v15 android.database.Cursor) binds: [B:27:0x0061, B:16:0x004e, B:44:0x008f] A[DONT_GENERATE, DONT_INLINE]
  0x0050: PHI (r2v6 com.baidu.location.BDLocation) = (r2v13 com.baidu.location.BDLocation), (r2v5 com.baidu.location.BDLocation), (r2v15 com.baidu.location.BDLocation) binds: [B:27:0x0061, B:16:0x004e, B:44:0x008f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.baidu.location.BDLocation call() throws java.lang.Throwable {
        /*
            r11 = this;
            com.baidu.location.BDLocation r0 = new com.baidu.location.BDLocation
            r0.<init>()
            java.lang.String[] r1 = r11.a
            int r1 = r1.length
            if (r1 <= 0) goto La1
            com.baidu.location.e.i r0 = r11.b
            com.baidu.location.e.f r0 = com.baidu.location.e.i.a(r0)
            java.lang.String[] r0 = r0.o()
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
        L18:
            int r5 = r0.length
            if (r3 >= r5) goto L31
            android.content.Context r4 = com.baidu.location.e.i.p()     // Catch: java.lang.Exception -> L2a
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Exception -> L2a
            r5 = r0[r3]     // Catch: java.lang.Exception -> L2a
            android.content.pm.ProviderInfo r4 = r4.resolveContentProvider(r5, r1)     // Catch: java.lang.Exception -> L2a
            goto L2b
        L2a:
            r4 = r2
        L2b:
            if (r4 == 0) goto L2e
            goto L31
        L2e:
            int r3 = r3 + 1
            goto L18
        L31:
            if (r4 == 0) goto L66
            android.content.Context r0 = com.baidu.location.e.i.p()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            android.content.ContentResolver r5 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String r0 = r4.authority     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            android.net.Uri r6 = com.baidu.location.e.i.b(r0)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            java.lang.String[] r7 = r11.a     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            r9 = 0
            r10 = 0
            r8 = 0
            android.database.Cursor r0 = r5.query(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L57 java.lang.Exception -> L59
            com.baidu.location.BDLocation r2 = com.baidu.location.e.k.a(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L61
            if (r0 == 0) goto L64
        L50:
            r0.close()     // Catch: java.lang.Exception -> L64
            goto L64
        L54:
            r1 = move-exception
            r2 = r0
            goto L5b
        L57:
            r1 = move-exception
            goto L5b
        L59:
            r0 = r2
            goto L61
        L5b:
            if (r2 == 0) goto L60
            r2.close()     // Catch: java.lang.Exception -> L60
        L60:
            throw r1
        L61:
            if (r0 == 0) goto L64
            goto L50
        L64:
            r0 = r2
            goto L92
        L66:
            com.baidu.location.e.k$a r0 = new com.baidu.location.e.k$a
            java.lang.String[] r1 = r11.a
            r0.<init>(r1)
            com.baidu.location.e.i r1 = r11.b     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L87
            com.baidu.location.e.c r1 = com.baidu.location.e.i.b(r1)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L87
            android.database.Cursor r0 = r1.a(r0)     // Catch: java.lang.Throwable -> L85 java.lang.Exception -> L87
            com.baidu.location.BDLocation r1 = com.baidu.location.e.k.a(r0)     // Catch: java.lang.Throwable -> L82 java.lang.Exception -> L8f
            if (r0 == 0) goto L80
            r0.close()     // Catch: java.lang.Exception -> L80
        L80:
            r0 = r1
            goto L92
        L82:
            r1 = move-exception
            r2 = r0
            goto L89
        L85:
            r1 = move-exception
            goto L89
        L87:
            r0 = r2
            goto L8f
        L89:
            if (r2 == 0) goto L8e
            r2.close()     // Catch: java.lang.Exception -> L8e
        L8e:
            throw r1
        L8f:
            if (r0 == 0) goto L64
            goto L50
        L92:
            if (r0 == 0) goto La1
            int r1 = r0.getLocType()
            r2 = 67
            if (r1 == r2) goto La1
            r1 = 66
            r0.setLocType(r1)
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.e.j.call():com.baidu.location.BDLocation");
    }
}
