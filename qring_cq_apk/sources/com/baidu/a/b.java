package com.baidu.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public EnumC0016b a;
    public final a b;
    public ArrayList c;
    public ArrayList d;

    public enum a {
        BDHttpDnsResolveOK,
        BDHttpDnsInputError,
        BDHttpDnsResolveErrorCacheMiss,
        BDHttpDnsResolveErrorDnsResolve
    }

    /* JADX INFO: renamed from: com.baidu.a.b$b, reason: collision with other inner class name */
    public enum EnumC0016b {
        RESOLVE_NONE,
        RESOLVE_NONEED,
        RESOLVE_FROM_HTTPDNS_CACHE,
        RESOLVE_FROM_HTTPDNS_EXPIRED_CACHE,
        RESOLVE_FROM_DNS_CACHE,
        RESOLVE_FROM_DNS
    }

    public b(a aVar) {
        this.a = EnumC0016b.RESOLVE_NONE;
        this.b = aVar;
    }

    public EnumC0016b a() {
        return this.a;
    }

    public a b() {
        return this.b;
    }

    public ArrayList<String> c() {
        return this.c;
    }

    public ArrayList<String> d() {
        return this.d;
    }

    public b(EnumC0016b enumC0016b, a aVar, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        EnumC0016b enumC0016b2 = EnumC0016b.RESOLVE_NONE;
        this.a = enumC0016b;
        this.b = aVar;
        this.c = arrayList;
        this.d = arrayList2;
    }
}
