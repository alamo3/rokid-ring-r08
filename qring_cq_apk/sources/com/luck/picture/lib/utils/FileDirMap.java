package com.luck.picture.lib.utils;

import android.content.Context;
import android.os.Environment;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class FileDirMap {
    public static final HashMap a = new HashMap();

    public static void clear() {
        a.clear();
    }

    public static String getFileDirPath(Context context, int i) {
        HashMap map = a;
        String str = (String) map.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        init(context);
        return (String) map.get(Integer.valueOf(i));
    }

    public static void init(Context context) {
        if (ActivityCompatHelper.assertValidRequest(context)) {
            HashMap map = a;
            if (map.get(1) == null) {
                map.put(1, context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getPath());
            }
            if (map.get(2) == null) {
                map.put(2, context.getExternalFilesDir(Environment.DIRECTORY_MOVIES).getPath());
            }
            if (map.get(3) == null) {
                map.put(3, context.getExternalFilesDir(Environment.DIRECTORY_MUSIC).getPath());
            }
        }
    }
}
