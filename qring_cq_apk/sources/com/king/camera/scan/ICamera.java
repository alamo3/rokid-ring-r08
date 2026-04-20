package com.king.camera.scan;

import androidx.annotation.Nullable;
import androidx.camera.core.Camera;

/* JADX INFO: loaded from: classes4.dex */
public interface ICamera {
    @Nullable
    Camera getCamera();

    void release();

    void startCamera();

    void stopCamera();
}
