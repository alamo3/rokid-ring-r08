package com.qcwireless.smart.ui.newy.kpswitch.util;

import android.content.Context;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class StatusBarHeightUtil {
    public static boolean a = false;
    public static int b = 50;

    public static synchronized int getStatusBarHeight(Context context) {
        int identifier;
        try {
            if (!a && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                b = dimensionPixelSize;
                a = true;
                Log.d("StatusBarHeightUtil", String.format("Get status bar height %d", Integer.valueOf(dimensionPixelSize)));
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }
}
