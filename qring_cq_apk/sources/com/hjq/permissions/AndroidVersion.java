package com.hjq.permissions;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"AnnotateVersionCheck"})
final class AndroidVersion {
    public static int getAndroidVersionCode() {
        return Build.VERSION.SDK_INT;
    }

    public static int getTargetSdkVersionCode(Context context) {
        return context.getApplicationInfo().targetSdkVersion;
    }

    public static boolean isAndroid10() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean isAndroid11() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean isAndroid12() {
        return Build.VERSION.SDK_INT >= 31;
    }

    public static boolean isAndroid13() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean isAndroid4() {
        return true;
    }

    public static boolean isAndroid4_2() {
        return true;
    }

    public static boolean isAndroid4_3() {
        return true;
    }

    public static boolean isAndroid4_4() {
        return true;
    }

    public static boolean isAndroid5() {
        return true;
    }

    public static boolean isAndroid5_1() {
        return true;
    }

    public static boolean isAndroid6() {
        return true;
    }

    public static boolean isAndroid7() {
        return true;
    }

    public static boolean isAndroid7_1() {
        return true;
    }

    public static boolean isAndroid8() {
        return true;
    }

    public static boolean isAndroid9() {
        return Build.VERSION.SDK_INT >= 28;
    }
}
