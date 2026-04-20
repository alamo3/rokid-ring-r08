package com.qcwireless.smart.ui.config.supdia.acp.os;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;

/* JADX INFO: loaded from: classes4.dex */
public final class OsHelper {
    public static final String a = Build.MANUFACTURER;

    private OsHelper() {
    }

    public static Intent getIntentNative(Context context) {
        return new Native(context).createIntent();
    }

    public static boolean isActivityExported(Context context, Intent intent) throws PackageManager.NameNotFoundException {
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(intent.getComponent(), ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
        return activityInfo != null && activityInfo.exported;
    }

    public static boolean isAndroidL() {
        return false;
    }

    public static boolean isIntentAvailable(Context context, Intent intent) {
        return intent != null && context.getPackageManager().queryIntentActivities(intent, ArrayPool.STANDARD_BUFFER_SIZE_BYTES).size() > 0;
    }

    public static void startSetting(Activity activity, int i) {
        Intent intentNative = null;
        try {
            String str = a;
            intentNative = ("HUAWEI".equalsIgnoreCase(str) ? new HuaWei(activity) : "Oppo".equalsIgnoreCase(str) ? new Oppo(activity) : "vivo".equalsIgnoreCase(str) ? new Vivo(activity) : "XiaoMi".equalsIgnoreCase(str) ? new XiaoMi(activity) : "meizu".equalsIgnoreCase(str) ? new MeiZu(activity) : null).createIntent();
        } catch (Exception e) {
            Log.e("acp", "OsHelper startSetting " + a + " " + e.getMessage());
        }
        if (intentNative == null) {
            intentNative = getIntentNative(activity);
        }
        try {
            activity.startActivityForResult(intentNative, i);
        } catch (Exception e2) {
            Log.e("acp", "OsHelper startActivityForResult " + a + " " + e2.getMessage());
            activity.startActivityForResult(new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS"), i);
        }
    }
}
