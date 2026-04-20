package com.baidu.location.b;

import com.baidu.location.b.k;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
class m extends TimerTask {
    final /* synthetic */ Timer a;
    final /* synthetic */ k.b b;

    public m(k.b bVar, Timer timer) {
        this.b = bVar;
        this.a = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        k.b bVar = this.b;
        if (!bVar.d) {
            bVar.c();
        }
        this.a.cancel();
        this.a.purge();
    }
}
