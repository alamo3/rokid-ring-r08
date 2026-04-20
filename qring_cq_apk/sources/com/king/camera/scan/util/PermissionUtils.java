package com.king.camera.scan.util;

import android.app.Activity;
import android.content.Context;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.king.logx.LogX;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PermissionUtils {
    private PermissionUtils() {
        throw new AssertionError();
    }

    public static boolean checkPermission(@NonNull Context context, @NonNull String str) {
        return ContextCompat.checkSelfPermission(context, str) == 0;
    }

    public static void requestPermission(@NonNull Activity activity, @NonNull String str, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        requestPermissions(activity, new String[]{str}, i);
    }

    public static void requestPermissions(@NonNull Activity activity, @NonNull String[] strArr, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        LogX.d("requestPermissions: %s", Arrays.toString(strArr));
        ActivityCompat.requestPermissions(activity, strArr, i);
    }

    public static boolean requestPermissionsResult(@NonNull String str, @NonNull String[] strArr, @NonNull int[] iArr) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (str.equals(strArr[i]) && iArr[i] == 0) {
                return true;
            }
        }
        return false;
    }

    public static void requestPermission(@NonNull Fragment fragment, @NonNull String str, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        requestPermissions(fragment, new String[]{str}, i);
    }

    public static void requestPermissions(@NonNull Fragment fragment, @NonNull String[] strArr, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        LogX.d("requestPermissions: %s", Arrays.toString(strArr));
        fragment.requestPermissions(strArr, i);
    }

    public static boolean requestPermissionsResult(@NonNull String[] strArr, @NonNull String[] strArr2, @NonNull int[] iArr) {
        int length = strArr2.length;
        for (int i = 0; i < length; i++) {
            for (String str : strArr) {
                if (str.equals(strArr2[i]) && iArr[i] != 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
