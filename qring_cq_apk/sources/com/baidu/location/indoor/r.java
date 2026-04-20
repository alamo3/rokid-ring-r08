package com.baidu.location.indoor;

/* JADX INFO: loaded from: classes2.dex */
class r implements Runnable {
    final /* synthetic */ float[] a;
    final /* synthetic */ n b;

    public r(n nVar, float[] fArr) {
        this.b = nVar;
        this.a = fArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        m.a(this.a[0], System.currentTimeMillis());
    }
}
