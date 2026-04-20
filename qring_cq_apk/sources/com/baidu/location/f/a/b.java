package com.baidu.location.f.a;

import com.baidu.location.f.k;

/* JADX INFO: loaded from: classes2.dex */
class b implements Runnable {
    final /* synthetic */ a a;

    public b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.g();
            synchronized (this.a.I) {
                try {
                    this.a.I.notifyAll();
                    if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                        k.i().a("update mCellInfo completed");
                    }
                } finally {
                }
            }
        } catch (Exception e) {
            if (com.baidu.location.f.b.a.c && com.baidu.location.f.b.a.d) {
                k.i().a("handleCellInfo error = " + e);
            }
        }
    }
}
