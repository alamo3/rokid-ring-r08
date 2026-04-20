package com.baidu.lbsapi.auth;

/* JADX INFO: loaded from: classes2.dex */
class f implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ e e;

    public f(e eVar, String str, int i, String str2, String str3) {
        this.e = eVar;
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        b.a("postWithHttps start Thread id = " + String.valueOf(Thread.currentThread().getId()));
        this.e.a(new i(this.e.a).a(this.e.b, this.a, this.b, this.c, this.d));
    }
}
