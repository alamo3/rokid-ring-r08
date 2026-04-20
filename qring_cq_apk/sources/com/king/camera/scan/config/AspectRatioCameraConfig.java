package com.king.camera.scan.config;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import com.king.logx.LogX;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AspectRatioCameraConfig extends CameraConfig {
    public int a;

    public AspectRatioCameraConfig(Context context) {
        initTargetAspectRatio(context);
    }

    private void initTargetAspectRatio(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        LogX.d("displayMetrics: %dx%d", Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        float fMax = Math.max(r0, r4) / Math.min(r0, r4);
        if (Math.abs(fMax - 1.3333334f) < Math.abs(fMax - 1.7777778f)) {
            this.a = 0;
        } else {
            this.a = 1;
        }
        LogX.d("aspectRatio: %d", Integer.valueOf(this.a));
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public CameraSelector options(@NonNull CameraSelector.Builder builder) {
        return super.options(builder);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public Preview options(@NonNull Preview.Builder builder) {
        return super.options(builder);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public ImageAnalysis options(@NonNull ImageAnalysis.Builder builder) {
        builder.setTargetAspectRatio(this.a);
        return super.options(builder);
    }
}
