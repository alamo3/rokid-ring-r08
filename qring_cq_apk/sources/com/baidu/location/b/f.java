package com.baidu.location.b;

import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
class f implements Runnable {
    final /* synthetic */ e a;

    public f(e eVar) {
        this.a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ExecutorService executorServiceC = al.a().c();
        if (executorServiceC != null) {
            this.a.a(executorServiceC, com.baidu.location.h.e.f);
        } else {
            this.a.e(com.baidu.location.h.e.f);
        }
    }
}
