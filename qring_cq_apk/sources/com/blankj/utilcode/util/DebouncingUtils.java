package com.blankj.utilcode.util;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class DebouncingUtils {
    public static final Map a = new ConcurrentHashMap(64);

    private DebouncingUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static void clearIfNecessary(long j) {
        Map map = a;
        if (map.size() < 64) {
            return;
        }
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (j >= ((Long) ((Map.Entry) it.next()).getValue()).longValue()) {
                it.remove();
            }
        }
    }

    public static boolean isValid(@NonNull View view) {
        if (view != null) {
            return isValid(view, 1000L);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean isValid(@NonNull View view, long j) {
        if (view != null) {
            return isValid(String.valueOf(view.hashCode()), j);
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean isValid(@NonNull String str, long j) {
        if (str != null) {
            if (TextUtils.isEmpty(str)) {
                throw new IllegalArgumentException("The key is null.");
            }
            if (j >= 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                clearIfNecessary(jElapsedRealtime);
                Map map = a;
                Long l = (Long) map.get(str);
                if (l != null && jElapsedRealtime < l.longValue()) {
                    return false;
                }
                map.put(str, Long.valueOf(jElapsedRealtime + j));
                return true;
            }
            throw new IllegalArgumentException("The duration is less than 0.");
        }
        throw new NullPointerException("Argument 'key' of type String (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
