package com.king.camera.scan.analyze;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageProxy;
import com.king.camera.scan.AnalyzeResult;

/* JADX INFO: loaded from: classes4.dex */
public interface Analyzer<T> {

    public interface OnAnalyzeListener<T> {
        void onFailure(@Nullable Exception exc);

        void onSuccess(@NonNull AnalyzeResult<T> analyzeResult);
    }

    void analyze(@NonNull ImageProxy imageProxy, @NonNull OnAnalyzeListener<T> onAnalyzeListener);
}
