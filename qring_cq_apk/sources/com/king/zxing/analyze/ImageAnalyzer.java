package com.king.zxing.analyze;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageProxy;
import com.google.zxing.Result;
import com.king.camera.scan.AnalyzeResult;
import com.king.camera.scan.FrameMetadata;
import com.king.camera.scan.analyze.Analyzer;
import com.king.camera.scan.util.ImageUtils;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImageAnalyzer implements Analyzer<Result> {
    public final Queue a = new ConcurrentLinkedQueue();
    public final AtomicBoolean b = new AtomicBoolean(false);

    @Nullable
    public abstract Result analyze(byte[] bArr, int i, int i2);

    @Override // com.king.camera.scan.analyze.Analyzer
    public void analyze(@NonNull ImageProxy imageProxy, @NonNull Analyzer.OnAnalyzeListener<Result> onAnalyzeListener) {
        Result resultAnalyze;
        if (!this.b.get()) {
            int width = imageProxy.getWidth() * imageProxy.getHeight();
            this.a.add(new byte[width + ((width / 4) * 2)]);
            this.b.set(true);
        }
        byte[] bArr = (byte[]) this.a.poll();
        if (bArr == null) {
            return;
        }
        try {
            int rotationDegrees = imageProxy.getImageInfo().getRotationDegrees();
            int width2 = imageProxy.getWidth();
            int height = imageProxy.getHeight();
            ImageUtils.yuv_420_888toNv21(imageProxy, bArr);
            if (rotationDegrees == 90 || rotationDegrees == 270) {
                byte[] bArr2 = new byte[bArr.length];
                for (int i = 0; i < height; i++) {
                    for (int i2 = 0; i2 < width2; i2++) {
                        bArr2[(((i2 * height) + height) - i) - 1] = bArr[(i * width2) + i2];
                    }
                }
                resultAnalyze = analyze(bArr2, height, width2);
            } else {
                resultAnalyze = analyze(bArr, width2, height);
            }
            if (resultAnalyze == null) {
                this.a.add(bArr);
                onAnalyzeListener.onFailure(null);
            } else {
                FrameMetadata frameMetadata = new FrameMetadata(width2, height, rotationDegrees);
                this.b.set(false);
                onAnalyzeListener.onSuccess(new AnalyzeResult<>(bArr, 17, frameMetadata, resultAnalyze));
            }
        } catch (Exception unused) {
            this.a.add(bArr);
            onAnalyzeListener.onFailure(null);
        }
    }
}
