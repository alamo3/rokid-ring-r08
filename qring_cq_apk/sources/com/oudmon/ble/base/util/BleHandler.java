package com.oudmon.ble.base.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class BleHandler extends Handler {
    public static BleHandler a;

    private BleHandler(Looper looper) {
        super(Looper.myLooper());
    }

    public static BleHandler of() {
        BleHandler bleHandler;
        synchronized (BleHandler.class) {
            try {
                if (a == null) {
                    HandlerThread handlerThread = new HandlerThread("handler thread");
                    handlerThread.start();
                    a = new BleHandler(handlerThread.getLooper());
                }
                bleHandler = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bleHandler;
    }
}
