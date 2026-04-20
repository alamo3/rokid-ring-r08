package com.qcwireless.smart.ui.newy.router.util;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class RLog {
    public static boolean a = false;

    public static void e(String str) {
        if (!a || str == null) {
            return;
        }
        Log.e("Router", str);
    }

    public static void i(String str) {
        if (!a || str == null) {
            return;
        }
        Log.i("Router", str);
    }

    public static void showLog(boolean z) {
        a = z;
    }

    public static void w(String str) {
        if (!a || str == null) {
            return;
        }
        Log.w("Router", str);
    }

    public static void e(String str, Throwable th) {
        if (a) {
            Log.e("Router", str, th);
        }
    }

    public static void i(String str, String str2) {
        if (!a || str2 == null) {
            return;
        }
        Log.i(str, str2);
    }
}
