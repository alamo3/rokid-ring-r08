package com.qcwireless.smart.ui.config.agentweb;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
class LogUtils {
    public static void e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    public static void i(String str, String str2) {
        if (isDebug()) {
            Log.i("agentweb-".concat(str), str2);
        }
    }

    public static boolean isDebug() {
        return AgentWebConfig.c;
    }

    public static void safeCheckCrash(String str, String str2, Throwable th) {
        if (!isDebug()) {
            Log.e("agentweb-".concat(str), str2, th);
            return;
        }
        throw new RuntimeException("agentweb-".concat(str) + " " + str2, th);
    }

    public static void v(String str, String str2) {
        if (isDebug()) {
            Log.v("agentweb-".concat(str), str2);
        }
    }

    public static void e(String str, String str2) {
        if (isDebug()) {
            Log.e("agentweb-".concat(str), str2);
        }
    }
}
