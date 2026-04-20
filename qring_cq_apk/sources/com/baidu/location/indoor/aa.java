package com.baidu.location.indoor;

import com.baidu.location.BDLocation;

/* JADX INFO: loaded from: classes2.dex */
class aa implements Runnable {
    final /* synthetic */ y a;

    public aa(y yVar) {
        this.a = yVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.j != null && this.a.a != null) {
            BDLocation bDLocation = new BDLocation(this.a.c);
            bDLocation.setLatitude(this.a.j.getLatitude());
            bDLocation.setLongitude(this.a.j.getLongitude());
            this.a.a.a(bDLocation);
        }
        this.a.m.postDelayed(this.a.o, this.a.b);
    }
}
