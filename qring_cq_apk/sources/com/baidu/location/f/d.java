package com.baidu.location.f;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
class d extends TimerTask {
    final /* synthetic */ c a;

    public d(c cVar) {
        this.a = cVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.b();
    }
}
