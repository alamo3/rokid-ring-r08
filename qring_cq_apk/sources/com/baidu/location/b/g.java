package com.baidu.location.b;

/* JADX INFO: loaded from: classes2.dex */
class g implements Runnable {
    final /* synthetic */ e a;

    public g(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.baidu.location.h.s.j(com.baidu.location.f.getServiceContext())) {
            this.a.c();
        } else {
            this.a.j();
        }
    }
}
