package com.qcwireless.smart.ui.config.agentweb;

import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
public class AgentWebPermissions {
    public static String[] a = {"android.permission.CAMERA"};
    public static String[] b = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
    public static String[] c;

    static {
        if (Build.VERSION.SDK_INT >= 33) {
            c = new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_IMAGES"};
        } else {
            c = new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
        }
    }

    public static void dontAskUnnecessaryPermissions() {
        if (Build.VERSION.SDK_INT >= 29) {
            emptyMediaPermission();
            emptyCameraPermission();
        }
    }

    private static void emptyCameraPermission() {
        a = new String[0];
    }

    private static void emptyMediaPermission() {
        c = new String[0];
    }
}
