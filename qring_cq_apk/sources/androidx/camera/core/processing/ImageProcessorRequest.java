package androidx.camera.core.processing;

import androidx.annotation.NonNull;
import androidx.camera.core.ImageProcessor;
import androidx.camera.core.ImageProxy;

/* JADX INFO: loaded from: classes.dex */
public class ImageProcessorRequest implements ImageProcessor.Request {
    public final ImageProxy a;
    public final int b;

    public ImageProcessorRequest(@NonNull ImageProxy imageProxy, int i) {
        this.a = imageProxy;
        this.b = i;
    }

    @Override // androidx.camera.core.ImageProcessor.Request
    @NonNull
    public ImageProxy getInputImage() {
        return this.a;
    }

    @Override // androidx.camera.core.ImageProcessor.Request
    public int getOutputFormat() {
        return this.b;
    }
}
