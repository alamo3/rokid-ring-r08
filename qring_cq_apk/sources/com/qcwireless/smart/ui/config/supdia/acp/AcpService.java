package com.qcwireless.smart.ui.config.supdia.acp;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.PermissionChecker;

/* JADX INFO: loaded from: classes4.dex */
final class AcpService {
    private AcpService() {
    }

    public static int checkSelfPermission(Context context, String str) {
        try {
            if (context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.targetSdkVersion < 23) {
                return PermissionChecker.checkSelfPermission(context, str);
            }
            Log.i("AcpService", "targetSdkVersion >= Build.VERSION_CODES.M");
            return ContextCompat.checkSelfPermission(context, str);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return ContextCompat.checkSelfPermission(context, str);
        }
    }

    public static void requestPermissions(Activity activity, String[] strArr, int i) {
        ActivityCompat.requestPermissions(activity, strArr, i);
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity, String str) {
        boolean zShouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale(activity, str);
        Log.i("AcpService", "shouldShowRational = " + zShouldShowRequestPermissionRationale);
        return zShouldShowRequestPermissionRationale;
    }
}
