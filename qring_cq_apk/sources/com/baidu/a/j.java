package com.baidu.a;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
final class j {
    public static boolean a = false;

    public static void a(String str, Object... objArr) {
        if (a) {
            Log.v("BDHttpDns", String.format(str, objArr));
        }
    }
}
