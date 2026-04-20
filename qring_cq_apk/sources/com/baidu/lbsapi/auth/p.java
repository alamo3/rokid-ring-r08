package com.baidu.lbsapi.auth;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
class p extends Thread {
    public Handler a;
    public Object b;
    public boolean c;

    public p() {
        this.a = null;
        this.b = new Object();
        this.c = false;
    }

    public void a() {
        if (b.a) {
            b.a("Looper thread quit()");
        }
        Handler handler = this.a;
        if (handler == null || handler.getLooper() == null) {
            return;
        }
        this.a.getLooper().quit();
    }

    public void b() {
        synchronized (this.b) {
            try {
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (!this.c) {
                this.b.wait();
            }
        }
    }

    public void c() {
        synchronized (this.b) {
            this.c = true;
            this.b.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        Looper.prepare();
        this.a = new Handler();
        if (b.a) {
            b.a("new Handler() finish!!");
        }
        Looper.loop();
        if (b.a) {
            b.a("LooperThread run() thread id:" + String.valueOf(Thread.currentThread().getId()));
        }
    }

    public p(String str) {
        super(str);
        this.a = null;
        this.b = new Object();
        this.c = false;
    }
}
