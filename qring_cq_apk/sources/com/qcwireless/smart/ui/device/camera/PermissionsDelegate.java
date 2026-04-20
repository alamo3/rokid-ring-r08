package com.qcwireless.smart.ui.device.camera;

import android.app.Activity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes4.dex */
class PermissionsDelegate {
    public final Activity a;

    public PermissionsDelegate(Activity activity) {
        this.a = activity;
    }

    public boolean hasCameraPermission() {
        return ContextCompat.checkSelfPermission(this.a, "android.permission.CAMERA") == 0;
    }

    public void requestCameraPermission() {
        ActivityCompat.requestPermissions(this.a, new String[]{"android.permission.CAMERA"}, 10);
    }

    public boolean resultGranted(int i, String[] strArr, int[] iArr) {
        if (i != 10 || iArr.length < 1 || !strArr[0].equals("android.permission.CAMERA")) {
            return false;
        }
        if (iArr[0] == 0) {
            return true;
        }
        requestCameraPermission();
        return false;
    }
}
