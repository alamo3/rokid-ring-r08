package com.qcwireless.smart.ui.config.supdia.auto;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;

/* JADX INFO: loaded from: classes4.dex */
public class AutoLayoutConfig {
    public static AutoLayoutConfig f;
    public int a;
    public int b;
    public int c = 1080;
    public int d = 1920;
    public float e;

    private AutoLayoutConfig() {
    }

    private void checkParams() {
        if (this.d <= 0 || this.c <= 0) {
            throw new RuntimeException("you must set design_width and design_height > 0");
        }
    }

    public static AutoLayoutConfig getInstance() {
        AutoLayoutConfig autoLayoutConfig = f;
        if (autoLayoutConfig != null) {
            return autoLayoutConfig;
        }
        throw new IllegalStateException("Must init before using.");
    }

    private void getMetaData(Context context) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("design_width") || !applicationInfo.metaData.containsKey("design_height")) {
                return;
            }
            this.c = ((Integer) applicationInfo.metaData.get("design_width")).intValue();
            this.d = ((Integer) applicationInfo.metaData.get("design_height")).intValue();
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static void init(Context context) {
        if (f == null) {
            AutoLayoutConfig autoLayoutConfig = new AutoLayoutConfig();
            f = autoLayoutConfig;
            autoLayoutConfig.initInternal(context, new AutoScaleAdapter(context));
        }
    }

    private void initInternal(Context context, AutoScaleAdapter autoScaleAdapter) {
        getMetaData(context);
        checkParams();
        int[] realScreenSize = AutoUtils.getRealScreenSize(context);
        int i = realScreenSize[0];
        this.a = i;
        int i2 = realScreenSize[1];
        this.b = i2;
        if (i > i2) {
            int i3 = i + i2;
            int i4 = i3 - i2;
            this.b = i4;
            this.a = i3 - i4;
        }
        int i5 = this.b;
        int i6 = this.a;
        float f2 = i5 / i6;
        int i7 = this.d;
        int i8 = this.c;
        if (f2 <= i7 / i8) {
            this.e = i5 / i7;
        } else {
            this.e = i6 / i8;
        }
        if (autoScaleAdapter != null) {
            this.e = autoScaleAdapter.adapt(this.e, i6, i5);
        }
    }

    public float getScale() {
        return this.e;
    }
}
