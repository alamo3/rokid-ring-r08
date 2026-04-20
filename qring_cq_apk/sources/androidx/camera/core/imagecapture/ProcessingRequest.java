package androidx.camera.core.imagecapture;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.ImageProxy;
import androidx.camera.core.impl.CaptureBundle;
import androidx.camera.core.impl.CaptureStage;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class ProcessingRequest {
    public final int a;
    public final ImageCapture.OutputFileOptions b;
    public final Rect c;
    public final int d;
    public final int e;
    public final Matrix f;
    public final TakePictureCallback g;
    public final String h;
    public final List i;
    public final ListenableFuture j;
    public int k;

    public ProcessingRequest(@NonNull CaptureBundle captureBundle, @Nullable ImageCapture.OutputFileOptions outputFileOptions, @NonNull Rect rect, int i, int i2, @NonNull Matrix matrix, @NonNull TakePictureCallback takePictureCallback, @NonNull ListenableFuture<Void> listenableFuture) {
        this(captureBundle, outputFileOptions, rect, i, i2, matrix, takePictureCallback, listenableFuture, 0);
    }

    @NonNull
    public ListenableFuture<Void> getCaptureFuture() {
        return this.j;
    }

    @NonNull
    public Rect getCropRect() {
        return this.c;
    }

    public int getJpegQuality() {
        return this.e;
    }

    @Nullable
    public ImageCapture.OutputFileOptions getOutputFileOptions() {
        return this.b;
    }

    public int getRequestId() {
        return this.a;
    }

    public int getRotationDegrees() {
        return this.d;
    }

    @NonNull
    public Matrix getSensorToBufferTransform() {
        return this.f;
    }

    @NonNull
    public List<Integer> getStageIds() {
        return this.i;
    }

    @NonNull
    public String getTagBundleKey() {
        return this.h;
    }

    public boolean isAborted() {
        return this.g.isAborted();
    }

    public boolean isInMemoryCapture() {
        return getOutputFileOptions() == null;
    }

    @MainThread
    public void onCaptureFailure(@NonNull ImageCaptureException imageCaptureException) {
        this.g.onCaptureFailure(imageCaptureException);
    }

    @MainThread
    public void onCaptureProcessProgressed(int i) {
        if (this.k != i) {
            this.k = i;
            this.g.onCaptureProcessProgressed(i);
        }
    }

    @MainThread
    public void onCaptureStarted() {
        this.g.onCaptureStarted();
    }

    @MainThread
    public void onFinalResult(@NonNull ImageCapture.OutputFileResults outputFileResults) {
        this.g.onFinalResult(outputFileResults);
    }

    @MainThread
    public void onImageCaptured() {
        if (this.k != -1) {
            onCaptureProcessProgressed(100);
        }
        this.g.onImageCaptured();
    }

    public void onPostviewBitmapAvailable(@NonNull Bitmap bitmap) {
        this.g.onPostviewBitmapAvailable(bitmap);
    }

    @MainThread
    public void onProcessFailure(@NonNull ImageCaptureException imageCaptureException) {
        this.g.onProcessFailure(imageCaptureException);
    }

    public ProcessingRequest(@NonNull CaptureBundle captureBundle, @Nullable ImageCapture.OutputFileOptions outputFileOptions, @NonNull Rect rect, int i, int i2, @NonNull Matrix matrix, @NonNull TakePictureCallback takePictureCallback, @NonNull ListenableFuture<Void> listenableFuture, int i3) {
        this.k = -1;
        this.a = i3;
        this.b = outputFileOptions;
        this.e = i2;
        this.d = i;
        this.c = rect;
        this.f = matrix;
        this.g = takePictureCallback;
        this.h = String.valueOf(captureBundle.hashCode());
        this.i = new ArrayList();
        List<CaptureStage> captureStages = captureBundle.getCaptureStages();
        Objects.requireNonNull(captureStages);
        Iterator<CaptureStage> it = captureStages.iterator();
        while (it.hasNext()) {
            this.i.add(Integer.valueOf(it.next().getId()));
        }
        this.j = listenableFuture;
    }

    @MainThread
    public void onFinalResult(@NonNull ImageProxy imageProxy) {
        this.g.onFinalResult(imageProxy);
    }
}
