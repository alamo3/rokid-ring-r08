package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes2.dex */
class e implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;

    public e(b bVar, int i) {
        this.b = bVar;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.b.f0 != null) {
            this.b.f0.a(this.a);
        }
    }
}
