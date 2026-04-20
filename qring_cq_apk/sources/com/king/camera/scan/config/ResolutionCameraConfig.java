package com.king.camera.scan.config;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import com.king.logx.LogX;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class ResolutionCameraConfig extends CameraConfig {
    public Size a;

    public ResolutionCameraConfig(Context context) {
        this(context, 1080);
    }

    private void initTargetResolutionSize(Context context, int i) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        LogX.d("displayMetrics: %dx%d", Integer.valueOf(i2), Integer.valueOf(i3));
        if (i2 < i3) {
            float f = i3 / i2;
            int iMin = Math.min(i2, i);
            if (Math.abs(f - 1.3333334f) < Math.abs(f - 1.7777778f)) {
                this.a = new Size(iMin, Math.round(iMin * 1.3333334f));
            } else {
                this.a = new Size(iMin, Math.round(iMin * 1.7777778f));
            }
        } else {
            int iMin2 = Math.min(i3, i);
            float f2 = i2 / i3;
            if (Math.abs(f2 - 1.3333334f) < Math.abs(f2 - 1.7777778f)) {
                this.a = new Size(Math.round(iMin2 * 1.3333334f), iMin2);
            } else {
                this.a = new Size(Math.round(iMin2 * 1.7777778f), iMin2);
            }
        }
        LogX.d("targetSize: " + this.a, new Object[0]);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public CameraSelector options(@NonNull CameraSelector.Builder builder) {
        return super.options(builder);
    }

    public ResolutionCameraConfig(Context context, int i) {
        initTargetResolutionSize(context, i);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public Preview options(@NonNull Preview.Builder builder) {
        return super.options(builder);
    }

    @Override // com.king.camera.scan.config.CameraConfig
    @NonNull
    public ImageAnalysis options(@NonNull ImageAnalysis.Builder builder) {
        builder.setTargetResolution(this.a);
        return super.options(builder);
    }
}
