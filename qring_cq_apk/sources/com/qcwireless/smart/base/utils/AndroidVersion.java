package com.qcwireless.smart.base.utils;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class AndroidVersion {
    public static boolean isAndroid10() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean isAndroid11() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean isAndroid12() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean isAndroid5_1() {
        return true;
    }

    public static boolean isAndroid6() {
        return true;
    }

    public static boolean isAndroid8() {
        return true;
    }

    public static boolean isAndroid9() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
