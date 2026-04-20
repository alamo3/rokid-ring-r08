package com.baidu.location.f.a;

import com.baidu.location.f.a.d;
import com.baidu.location.f.k;

/* JADX INFO: loaded from: classes2.dex */
class f implements Runnable {
    final /* synthetic */ d.b a;

    public f(d.b bVar) {
        this.a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d.this.j();
        synchronized (d.this.p) {
            try {
                d.this.p.notifyAll();
                if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                    k.i().a("WifiScan finished, in callback.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
