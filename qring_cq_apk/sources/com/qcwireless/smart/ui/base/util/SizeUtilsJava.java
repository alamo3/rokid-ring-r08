package com.qcwireless.smart.ui.base.util;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class SizeUtilsJava {
    public static float dp2px(Context context, float f) {
        return (f * context.getResources().getDisplayMetrics().density) + 0.5f;
    }

    public static float px2dp(Context context, float f) {
        return (f / context.getResources().getDisplayMetrics().density) + 0.5f;
    }
}
