package androidx.health.platform.client.impl.permission.token;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes2.dex */
public final class PermissionTokenManager {
    private PermissionTokenManager() {
    }

    public static String getCurrentToken(Context context) {
        return getSharedPreferences(context).getString("token", null);
    }

    private static SharedPreferences getSharedPreferences(Context context) {
        return context.getSharedPreferences("PermissionTokenManager.healthdata", 0);
    }

    public static void setCurrentToken(Context context, String str) {
        getSharedPreferences(context).edit().putString("token", str).commit();
    }
}
