package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes2.dex */
class g implements Runnable {
    public final /* synthetic */ f a;

    public g(f fVar) {
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.k0 != null) {
            this.a.k0.onGeoFenceCreateFinished(null, 10, this.a.l0);
        }
    }
}
