package com.zhangke.websocket.util;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadUtil {
    public static Handler a;

    private static void checkMainHandlerIsNull() {
        if (a == null) {
            a = new Handler(Looper.getMainLooper());
        }
    }

    public static boolean checkMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    public static void runOnMainThread(Runnable runnable) {
        checkMainHandlerIsNull();
        a.post(runnable);
    }
}
