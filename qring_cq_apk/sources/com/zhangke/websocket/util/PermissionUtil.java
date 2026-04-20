package com.zhangke.websocket.util;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class PermissionUtil {
    public static boolean checkPermission(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }
}
