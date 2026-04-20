package com.baidu.location.b;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
class q extends Thread {
    final /* synthetic */ o a;

    public q(o oVar) {
        this.a = oVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.a.a(new File(com.baidu.location.h.s.h() + "/baidu/tempdata", "intime.dat"), "https://itsdata.map.baidu.com/long-conn-gps/sdk.php");
    }
}
