package com.baidu.location.c;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
class i extends Handler {
    final /* synthetic */ h a;

    public i(h hVar) {
        this.a = hVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        this.a.d();
    }
}
