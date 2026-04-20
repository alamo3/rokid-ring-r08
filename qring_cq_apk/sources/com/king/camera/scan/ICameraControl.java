package com.king.camera.scan;

import androidx.annotation.FloatRange;

/* JADX INFO: loaded from: classes4.dex */
public interface ICameraControl {
    void enableTorch(boolean z);

    boolean hasFlashUnit();

    boolean isTorchEnabled();

    void lineZoomIn();

    void lineZoomOut();

    void lineZoomTo(@FloatRange(from = 0.0d, to = 1.0d) float f);

    void zoomIn();

    void zoomOut();

    void zoomTo(float f);
}
