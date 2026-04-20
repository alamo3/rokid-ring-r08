package com.baidu.location.e;

import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.baidu.location.BDLocation;
import com.baidu.location.h.s;
import java.io.File;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    static final String a = "http://ofloc.map.baidu.com/offline_loc";
    private static Context b;
    private static volatile i c;
    private static Object d = new Object();
    private final File e;
    private final l f;
    private final com.baidu.location.e.c g;
    private final m h;
    private final f i;
    private ExecutorService j = null;

    public enum a {
        NEED_TO_LOG,
        NO_NEED_TO_LOG
    }

    public enum b {
        IS_MIX_MODE,
        IS_NOT_MIX_MODE
    }

    public enum c {
        NETWORK_UNKNOWN,
        NETWORK_WIFI,
        NETWORK_2G,
        NETWORK_3G,
        NETWORK_4G
    }

    private i() {
        File file;
        File file2 = null;
        try {
            file = new File(b.getFilesDir(), "ofld");
            try {
                if (!file.exists()) {
                    file.mkdir();
                }
            } catch (Exception unused) {
                file2 = file;
                file = file2;
            }
        } catch (Exception unused2) {
        }
        this.e = file;
        com.baidu.location.e.c cVar = new com.baidu.location.e.c(this);
        this.g = cVar;
        this.f = new l(cVar.a());
        f fVar = new f(this, cVar.a());
        this.i = fVar;
        this.h = new m(this, cVar.a(), fVar.n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Uri c(String str) {
        return Uri.parse(String.format("content://%s/", str));
    }

    private void q() {
        this.i.g();
    }

    private boolean r() {
        String packageName = b.getPackageName();
        ProviderInfo providerInfoResolveContentProvider = null;
        for (String str : this.i.o()) {
            try {
                providerInfoResolveContentProvider = b.getPackageManager().resolveContentProvider(str, 0);
            } catch (Exception unused) {
                providerInfoResolveContentProvider = null;
            }
            if (providerInfoResolveContentProvider != null) {
                break;
            }
        }
        return providerInfoResolveContentProvider == null || packageName.equals(providerInfoResolveContentProvider.packageName);
    }

    public long a(String str) {
        return this.i.a(str);
    }

    public Context b() {
        return b;
    }

    public boolean d() {
        return this.i.h();
    }

    public boolean e() {
        return this.i.i();
    }

    public boolean f() {
        return this.i.j();
    }

    public boolean g() {
        return this.i.k();
    }

    public boolean h() {
        return this.i.m();
    }

    public void i() {
        if (s.b()) {
            return;
        }
        this.f.a();
    }

    public l j() {
        return this.f;
    }

    public m k() {
        return this.h;
    }

    public f l() {
        return this.i;
    }

    public void m() {
        if (!r() || s.b()) {
            return;
        }
        this.g.b();
    }

    public void n() {
    }

    public double o() {
        NetworkInfo activeNetworkInfo;
        c cVar;
        try {
            activeNetworkInfo = ((ConnectivityManager) b.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            th.printStackTrace();
            activeNetworkInfo = null;
        }
        c cVar2 = c.NETWORK_UNKNOWN;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            cVar = cVar2;
        } else {
            cVar = activeNetworkInfo.getType() == 1 ? c.NETWORK_WIFI : cVar2;
            if (activeNetworkInfo.getType() == 0) {
                int subtype = activeNetworkInfo.getSubtype();
                if (subtype == 1 || subtype == 2 || subtype == 4 || subtype == 7 || subtype == 11) {
                    cVar = c.NETWORK_2G;
                } else if (subtype == 3 || subtype == 5 || subtype == 6 || subtype == 8 || subtype == 9 || subtype == 10 || subtype == 12 || subtype == 14 || subtype == 15) {
                    cVar = c.NETWORK_3G;
                } else if (subtype == 13) {
                    cVar = c.NETWORK_4G;
                }
            }
        }
        if (cVar == cVar2) {
            return this.i.b();
        }
        if (cVar == c.NETWORK_WIFI) {
            return this.i.c();
        }
        if (cVar == c.NETWORK_2G) {
            return this.i.d();
        }
        if (cVar == c.NETWORK_3G) {
            return this.i.e();
        }
        if (cVar == c.NETWORK_4G) {
            return this.i.f();
        }
        return 0.0d;
    }

    public BDLocation a(com.baidu.location.f.a aVar, com.baidu.location.f.p pVar, BDLocation bDLocation, b bVar, a aVar2) {
        String strE;
        int iA;
        if (bVar == b.IS_MIX_MODE) {
            iA = this.i.a();
            strE = com.baidu.location.h.b.a().e() + "&mixMode=1";
        } else {
            strE = com.baidu.location.h.b.a().e();
            iA = 0;
        }
        String[] strArrA = k.a(aVar, pVar, bDLocation, strE, (aVar2 == a.NEED_TO_LOG ? Boolean.TRUE : Boolean.FALSE).booleanValue(), iA);
        if (strArrA.length <= 0) {
            return null;
        }
        BDLocation bDLocationA = a(strArrA);
        if (bDLocationA == null) {
            return bDLocationA;
        }
        bDLocationA.getLocType();
        return bDLocationA;
    }

    public File c() {
        return this.e;
    }

    private BDLocation a(String[] strArr) {
        new BDLocation();
        if (this.j == null) {
            this.j = Executors.newSingleThreadExecutor();
        }
        FutureTask futureTask = (FutureTask) this.j.submit(new j(this, strArr));
        try {
            return (BDLocation) futureTask.get(2000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException unused) {
            futureTask.cancel(true);
            return null;
        }
    }

    public static i a() {
        i iVar;
        synchronized (d) {
            try {
                if (c == null) {
                    if (b == null) {
                        a(com.baidu.location.f.getServiceContext());
                    }
                    c = new i();
                }
                c.q();
                iVar = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVar;
    }

    public static void a(Context context) {
        if (b == null) {
            b = context;
            com.baidu.location.h.b.a().a(b);
        }
    }
}
