package com.baidu.location.h;

/* JADX INFO: loaded from: classes2.dex */
class o implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ h b;

    public o(h hVar, String str) {
        this.b = hVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.a(this.a);
    }
}
