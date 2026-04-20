package com.baidu.geofence.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class i implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ f c;

    public i(f fVar, int i, ArrayList arrayList) {
        this.c = fVar;
        this.a = i;
        this.b = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.c.o0 != null) {
            this.c.o0.a(this.a, this.b);
        }
    }
}
