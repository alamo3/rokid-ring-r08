package com.baidu.lbsapi.auth;

/* JADX INFO: loaded from: classes2.dex */
class h implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ g e;

    public h(g gVar, String str, int i, String str2, String str3) {
        this.e = gVar;
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        g gVar = this.e;
        gVar.a(gVar.b, this.a, this.b, this.c, this.d);
    }
}
