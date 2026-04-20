package com.baidu.geofence.a;

/* JADX INFO: loaded from: classes2.dex */
class d implements Runnable {
    public final /* synthetic */ b a;

    public d(b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.e0 != null) {
            this.a.e0.onGeoFenceCreateFinished(null, 9, null);
        }
    }
}
