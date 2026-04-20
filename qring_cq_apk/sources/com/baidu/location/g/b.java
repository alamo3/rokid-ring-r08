package com.baidu.location.g;

import android.util.Log;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
class b implements Runnable {
    final /* synthetic */ WeakReference a;
    final /* synthetic */ a b;

    public b(a aVar, WeakReference weakReference) {
        this.b = aVar;
        this.a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = (a) this.a.get();
        if (aVar == null || aVar.h != 3) {
            return;
        }
        Log.d("baidu_location_service", "baidu location service force stopped ...");
        aVar.i = false;
        aVar.d();
    }
}
