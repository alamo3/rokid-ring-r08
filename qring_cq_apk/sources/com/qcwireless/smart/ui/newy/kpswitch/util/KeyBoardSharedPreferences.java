package com.qcwireless.smart.ui.newy.kpswitch.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes4.dex */
class KeyBoardSharedPreferences {
    public static volatile SharedPreferences a;

    public static int get(Context context, int i) {
        return with(context).getInt("sp.key.keyboard.height", i);
    }

    public static boolean save(Context context, int i) {
        return with(context).edit().putInt("sp.key.keyboard.height", i).commit();
    }

    private static SharedPreferences with(Context context) {
        if (a == null) {
            synchronized (KeyBoardSharedPreferences.class) {
                try {
                    if (a == null) {
                        a = context.getSharedPreferences("keyboard.common", 0);
                    }
                } finally {
                }
            }
        }
        return a;
    }
}
