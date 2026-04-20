package com.luck.picture.lib.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public class DoubleUtils {
    public static long a;

    public static boolean isFastDoubleClick() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - a < 600) {
            return true;
        }
        a = jElapsedRealtime;
        return false;
    }
}
