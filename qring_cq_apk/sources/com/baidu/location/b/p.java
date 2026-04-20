package com.baidu.location.b;

import android.location.Location;

/* JADX INFO: loaded from: classes2.dex */
class p implements Runnable {
    final /* synthetic */ Location a;
    final /* synthetic */ o b;

    public p(o oVar, Location location) {
        this.b = oVar;
        this.a = location;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.b(this.a);
    }
}
