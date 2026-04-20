package com.king.camera.scan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.Camera;
import com.king.camera.scan.analyze.Analyzer;
import com.king.camera.scan.config.CameraConfig;

/* JADX INFO: loaded from: classes4.dex */
public abstract class CameraScan<T> implements ICamera, ICameraControl {
    public static String c = "SCAN_RESULT";
    public boolean a = true;
    public Bundle b;

    public interface OnScanResultCallback<T> {
        void onScanResultCallback(@NonNull AnalyzeResult<T> analyzeResult);

        default void onScanResultFailure() {
        }
    }

    @Nullable
    public static String parseScanResult(Intent intent) {
        if (intent != null) {
            return intent.getStringExtra(c);
        }
        return null;
    }

    public abstract CameraScan<T> bindFlashlightView(@Nullable View view);

    public abstract /* synthetic */ void enableTorch(boolean z);

    @Override // com.king.camera.scan.ICamera
    @Nullable
    public abstract /* synthetic */ Camera getCamera();

    @NonNull
    public Bundle getExtras() {
        if (this.b == null) {
            this.b = new Bundle();
        }
        return this.b;
    }

    public abstract /* synthetic */ boolean hasFlashUnit();

    public boolean isNeedTouchZoom() {
        return this.a;
    }

    public abstract /* synthetic */ boolean isTorchEnabled();

    public abstract /* synthetic */ void lineZoomIn();

    public abstract /* synthetic */ void lineZoomOut();

    public abstract /* synthetic */ void lineZoomTo(@FloatRange(from = 0.0d, to = 1.0d) float f);

    @Override // com.king.camera.scan.ICamera
    public abstract /* synthetic */ void release();

    public abstract CameraScan<T> setAnalyzeImage(boolean z);

    public abstract CameraScan<T> setAnalyzer(Analyzer<T> analyzer);

    public abstract CameraScan<T> setAutoStopAnalyze(boolean z);

    public abstract CameraScan<T> setBrightLightLux(float f);

    public abstract CameraScan<T> setCameraConfig(CameraConfig cameraConfig);

    public abstract CameraScan<T> setDarkLightLux(float f);

    public CameraScan<T> setNeedTouchZoom(boolean z) {
        this.a = z;
        return this;
    }

    public abstract CameraScan<T> setOnScanResultCallback(OnScanResultCallback<T> onScanResultCallback);

    public abstract CameraScan<T> setPlayBeep(boolean z);

    public abstract CameraScan<T> setVibrate(boolean z);

    @Override // com.king.camera.scan.ICamera
    public abstract /* synthetic */ void startCamera();

    @Override // com.king.camera.scan.ICamera
    public abstract /* synthetic */ void stopCamera();

    public abstract /* synthetic */ void zoomIn();

    public abstract /* synthetic */ void zoomOut();

    public abstract /* synthetic */ void zoomTo(float f);
}
