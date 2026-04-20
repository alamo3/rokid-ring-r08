package com.baidu.a;

import android.content.Context;
import android.content.IntentFilter;
import com.baidu.a.b;
import com.baidu.a.f;
import com.baidu.a.g;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static volatile a k;
    public c e;
    public final Context f;
    public long h;
    public long i;
    public int j;
    public final g a = g.a();
    public final e b = e.a();
    public final f c = new f("DNS", true);
    public final f d = new f("HTTPDNS", false);
    public EnumC0015a g = EnumC0015a.POLICY_TOLERANT;

    /* JADX INFO: renamed from: com.baidu.a.a$a, reason: collision with other inner class name */
    public enum EnumC0015a {
        POLICY_AGGRESSIVE,
        POLICY_TOLERANT,
        POLICY_STRICT
    }

    private a(Context context) {
        this.f = context;
        f();
        this.e.a();
        this.i = System.currentTimeMillis();
    }

    public static a a(Context context) {
        if (k == null) {
            synchronized (a.class) {
                try {
                    if (k == null) {
                        k = new a(context);
                    }
                } finally {
                }
            }
        }
        return k;
    }

    private void f() {
        this.e = new c();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        this.f.registerReceiver(this.e, intentFilter);
    }

    public f b() {
        return this.c;
    }

    public EnumC0015a c() {
        return this.g;
    }

    public g d() {
        return this.a;
    }

    public int e() {
        return this.j;
    }

    public b a(String str, boolean z) {
        if (d.a(str)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(str);
            return new b(b.EnumC0016b.RESOLVE_NONEED, b.a.BDHttpDnsResolveOK, arrayList, null);
        }
        if (d.b(str)) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str.replaceAll("[\\[\\]]", ""));
            return new b(b.EnumC0016b.RESOLVE_NONEED, b.a.BDHttpDnsResolveOK, null, arrayList2);
        }
        b.EnumC0016b enumC0016b = b.EnumC0016b.RESOLVE_NONE;
        f.a aVarA = this.d.a(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList<String> arrayList3 = new ArrayList<>();
        if (a(jCurrentTimeMillis)) {
            if (aVarA == null) {
                arrayList3.add(str);
            } else if (aVarA.a()) {
                this.a.a(str);
            }
            if (b(jCurrentTimeMillis)) {
                arrayList3.addAll(this.a.c());
            }
            this.a.a(arrayList3, new i(this.f));
        } else {
            j.a("please wait a moment to send request for %s, until preResolve finished or has passed 1000ms ", str);
        }
        if (aVarA != null) {
            b.EnumC0016b enumC0016b2 = aVarA.a() ? b.EnumC0016b.RESOLVE_FROM_HTTPDNS_EXPIRED_CACHE : b.EnumC0016b.RESOLVE_FROM_HTTPDNS_CACHE;
            j.a("Sync resolve successful, host(%s) ipv4List(%s) ipv6List(%s) resolveType(%s)", str, aVarA.b() != null ? aVarA.b().toString() : null, aVarA.c() != null ? aVarA.c().toString() : null, enumC0016b2.toString());
            return new b(enumC0016b2, b.a.BDHttpDnsResolveOK, aVarA.b(), aVarA.c());
        }
        if (aVarA == null && z) {
            j.a("Sync resolve failed, host(%s), find no httpdns cache entry and cacheOnly is true", str);
            return new b(enumC0016b, b.a.BDHttpDnsResolveErrorCacheMiss, null, null);
        }
        f.a aVarA2 = this.c.a(str);
        if (aVarA2 != null) {
            b.EnumC0016b enumC0016b3 = b.EnumC0016b.RESOLVE_FROM_DNS_CACHE;
            j.a("Sync resolve successful, host(%s) ipv4List(%s) ipv6List(%s) resolveType(%s)", str, aVarA2.b() != null ? aVarA2.b().toString() : null, aVarA2.c() != null ? aVarA2.c().toString() : null, enumC0016b3.toString());
            return new b(enumC0016b3, b.a.BDHttpDnsResolveOK, aVarA2.b(), aVarA2.c());
        }
        b bVarA = this.b.a(str);
        if (bVarA.b() == b.a.BDHttpDnsResolveOK) {
            f.a aVar = new f.a();
            aVar.a(60L);
            aVar.b(System.currentTimeMillis() / 1000);
            aVar.a(bVarA.c());
            aVar.b(bVarA.d());
            this.c.a(str, aVar);
            j.a("Sync resolve successful, host(%s) ipList(%s) ipv6List(%s) resolveType(%s)", str, aVar.b() != null ? aVar.b().toString() : null, aVar.c() != null ? aVar.c().toString() : null, bVarA.a().toString());
        } else {
            j.a("Sync resolve failed, host(%s), dns resolve failed", str);
        }
        return bVarA;
    }

    public void b(String str) {
        int length = str.length();
        if (length > 64 || length < 8) {
            throw new IllegalArgumentException("secret length(" + str.length() + ") check failed");
        }
        this.a.d(str);
        String strSubstring = str.substring(0, 3);
        for (int i = 0; i < length - 6; i++) {
            strSubstring = strSubstring + String.valueOf('*');
        }
        j.a("Set secret to %s", strSubstring + str.substring(length - 3));
    }

    private boolean b(long j) {
        if (j - this.i <= 60000) {
            return false;
        }
        this.i = j;
        return true;
    }

    public f a() {
        return this.d;
    }

    public void a(EnumC0015a enumC0015a) {
        f fVar;
        boolean z;
        this.g = enumC0015a;
        if (enumC0015a == EnumC0015a.POLICY_STRICT) {
            fVar = this.d;
            z = true;
        } else {
            fVar = this.d;
            z = false;
        }
        fVar.a(z);
        j.a("Set cache policy to %s", enumC0015a.name());
    }

    public void a(String str) {
        if (str.length() <= 64) {
            this.a.c(str);
            j.a("Set account id to %s", str);
        } else {
            throw new IllegalArgumentException("accountID length(" + str.length() + ") is bigger than 64");
        }
    }

    public void a(ArrayList<String> arrayList) {
        if (arrayList.size() <= 0) {
            j.a("Set pre resolve hosts error, get empty hosts", new Object[0]);
            return;
        }
        ArrayList arrayList2 = new ArrayList(new HashSet(arrayList));
        int iD = this.a.d();
        if (arrayList2.size() > iD) {
            j.a("The current number of hosts is %d, and the max supported size is %s.Please reduce it to %s or less.", Integer.valueOf(arrayList2.size()), Integer.valueOf(iD), Integer.valueOf(iD));
            return;
        }
        int i = this.j + 1;
        this.j = i;
        if (i > 1) {
            j.a("You have already set PreResolveHosts, it is best to set it only once.", new Object[0]);
        }
        this.h = System.currentTimeMillis();
        String str = "";
        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
            str = str + ((String) arrayList2.get(i2)) + ",";
        }
        if (str == null || str.isEmpty()) {
            return;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        j.a("Set pre resolve hosts: %s", strSubstring);
        this.a.a(strSubstring, g.d.DNLIST_HOSTS, new i(this.f));
    }

    public void a(boolean z) {
        this.a.a(z);
        j.a("Set https enabled to %b", Boolean.valueOf(z));
    }

    public void a(boolean z, boolean z2) {
        this.e.a(z);
        this.e.b(z2);
        j.a("Set network change policy, clearCache(%b), httpDnsPrefetch(%b)", Boolean.valueOf(z), Boolean.valueOf(z2));
    }

    private boolean a(long j) {
        return this.a.f() || j - this.h > 1000;
    }
}
