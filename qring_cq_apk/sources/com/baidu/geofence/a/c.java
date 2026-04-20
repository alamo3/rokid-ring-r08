package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes2.dex */
class c implements Runnable {
    public final /* synthetic */ b a;

    public c(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.e0 != null) {
            this.a.e0.onGeoFenceCreateFinished(null, 10, null);
        }
    }
}
