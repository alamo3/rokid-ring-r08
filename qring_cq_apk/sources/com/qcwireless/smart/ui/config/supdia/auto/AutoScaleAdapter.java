package com.qcwireless.smart.ui.config.supdia.auto;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
class AutoScaleAdapter {
    public Context a;

    public AutoScaleAdapter(Context context) {
        this.a = context;
    }

    public float adapt(float f, int i, int i2) {
        if (i < 720 || i2 < 720) {
            return f * ((i <= 480 || i2 <= 480) ? 1.2f : AutoUtils.getDevicePhysicalSize(this.a) < 4.0d ? 1.3f : 1.05f);
        }
        return f;
    }
}
