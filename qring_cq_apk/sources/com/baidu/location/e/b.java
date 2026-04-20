package com.baidu.location.e;

/* JADX INFO: loaded from: classes2.dex */
class b implements Runnable {
    final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.baidu.location.f.isServing) {
            this.a.e();
        }
    }
}
