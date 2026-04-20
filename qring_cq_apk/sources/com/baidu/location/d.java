package com.baidu.location;

import com.baidu.location.h.s;

/* JADX INFO: loaded from: classes2.dex */
class d extends Thread {
    final /* synthetic */ LocationClient a;

    public d(LocationClient locationClient) {
        this.a = locationClient;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            if (this.a.I != null) {
                if (s.h(this.a.f) > 0) {
                    this.a.I.a();
                }
                this.a.I.c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
