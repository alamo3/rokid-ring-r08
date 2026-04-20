package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.impl.ImageReaderProxy;
import androidx.camera.core.impl.utils.TransformUtils;
import androidx.camera.core.internal.compat.ImageWriterCompat;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
abstract class ImageAnalysisAbstractAnalyzer implements ImageReaderProxy.OnImageAvailableListener {
    public ImageAnalysis.Analyzer a;
    public volatile int b;
    public volatile int c;
    public volatile boolean e;
    public volatile boolean f;
    public Executor g;
    public SafeCloseImageReaderProxy h;
    public ImageWriter i;
    public ByteBuffer n;
    public ByteBuffer o;
    public ByteBuffer p;
    public ByteBuffer q;
    public volatile int d = 1;
    public Rect j = new Rect();
    public Rect k = new Rect();
    public Matrix l = new Matrix();
    public Matrix m = new Matrix();
    public final Object r = new Object();
    public boolean s = true;

    @GuardedBy("mAnalyzerLock")
    private void createHelperBuffer(@NonNull ImageProxy imageProxy) {
        if (this.d != 1) {
            if (this.d == 2 && this.n == null) {
                this.n = ByteBuffer.allocateDirect(imageProxy.getWidth() * imageProxy.getHeight() * 4);
                return;
            }
            return;
        }
        if (this.o == null) {
            this.o = ByteBuffer.allocateDirect(imageProxy.getWidth() * imageProxy.getHeight());
        }
        this.o.position(0);
        if (this.p == null) {
            this.p = ByteBuffer.allocateDirect((imageProxy.getWidth() * imageProxy.getHeight()) / 4);
        }
        this.p.position(0);
        if (this.q == null) {
            this.q = ByteBuffer.allocateDirect((imageProxy.getWidth() * imageProxy.getHeight()) / 4);
        }
        this.q.position(0);
    }

    @NonNull
    private static SafeCloseImageReaderProxy createImageReaderProxy(int i, int i2, int i3, int i4, int i5) {
        boolean z = i3 == 90 || i3 == 270;
        int i6 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        return new SafeCloseImageReaderProxy(ImageReaderProxys.createIsolatedReader(i6, i, i4, i5));
    }

    @NonNull
    @VisibleForTesting
    public static Matrix getAdditionalTransformMatrixAppliedByProcessor(int i, int i2, int i3, int i4, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED, to = 359) int i5) {
        Matrix matrix = new Matrix();
        if (i5 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, i, i2), TransformUtils.a, Matrix.ScaleToFit.FILL);
            matrix.postRotate(i5);
            matrix.postConcat(TransformUtils.getNormalizedToBuffer(new RectF(0.0f, 0.0f, i3, i4)));
        }
        return matrix;
    }

    @NonNull
    public static Rect getUpdatedCropRect(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$analyzeImage$0(ImageProxy imageProxy, Matrix matrix, ImageProxy imageProxy2, Rect rect, ImageAnalysis.Analyzer analyzer, CallbackToFutureAdapter.Completer completer) {
        if (!this.s) {
            completer.setException(new OperationCanceledException("ImageAnalysis is detached"));
            return;
        }
        SettableImageProxy settableImageProxy = new SettableImageProxy(imageProxy2, ImmutableImageInfo.create(imageProxy.getImageInfo().getTagBundle(), imageProxy.getImageInfo().getTimestamp(), this.e ? 0 : this.b, matrix));
        if (!rect.isEmpty()) {
            settableImageProxy.setCropRect(rect);
        }
        analyzer.analyze(settableImageProxy);
        completer.set(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$analyzeImage$1(Executor executor, final ImageProxy imageProxy, final Matrix matrix, final ImageProxy imageProxy2, final Rect rect, final ImageAnalysis.Analyzer analyzer, final CallbackToFutureAdapter.Completer completer) throws Exception {
        executor.execute(new Runnable() { // from class: androidx.camera.core.c
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$analyzeImage$0(imageProxy, matrix, imageProxy2, rect, analyzer, completer);
            }
        });
        return "analyzeImage";
    }

    @GuardedBy("mAnalyzerLock")
    private void recalculateTransformMatrixAndCropRect(int i, int i2, int i3, int i4) {
        Matrix additionalTransformMatrixAppliedByProcessor = getAdditionalTransformMatrixAppliedByProcessor(i, i2, i3, i4, this.b);
        this.k = getUpdatedCropRect(this.j, additionalTransformMatrixAppliedByProcessor);
        this.m.setConcat(this.l, additionalTransformMatrixAppliedByProcessor);
    }

    @GuardedBy("mAnalyzerLock")
    private void recreateImageReaderProxy(@NonNull ImageProxy imageProxy, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED, to = 359) int i) {
        SafeCloseImageReaderProxy safeCloseImageReaderProxy = this.h;
        if (safeCloseImageReaderProxy == null) {
            return;
        }
        safeCloseImageReaderProxy.safeClose();
        this.h = createImageReaderProxy(imageProxy.getWidth(), imageProxy.getHeight(), i, this.h.getImageFormat(), this.h.getMaxImages());
        if (this.d == 1) {
            ImageWriter imageWriter = this.i;
            if (imageWriter != null) {
                ImageWriterCompat.close(imageWriter);
            }
            this.i = ImageWriterCompat.newInstance(this.h.getSurface(), this.h.getMaxImages());
        }
    }

    @Nullable
    public abstract ImageProxy acquireImage(@NonNull ImageReaderProxy imageReaderProxy);

    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.google.common.util.concurrent.ListenableFuture<java.lang.Void> analyzeImage(@androidx.annotation.NonNull final androidx.camera.core.ImageProxy r15) {
        /*
            r14 = this;
            boolean r0 = r14.e
            r1 = 0
            if (r0 == 0) goto L8
            int r0 = r14.b
            goto L9
        L8:
            r0 = r1
        L9:
            java.lang.Object r2 = r14.r
            monitor-enter(r2)
            java.util.concurrent.Executor r9 = r14.g     // Catch: java.lang.Throwable -> L1b
            androidx.camera.core.ImageAnalysis$Analyzer r10 = r14.a     // Catch: java.lang.Throwable -> L1b
            boolean r3 = r14.e     // Catch: java.lang.Throwable -> L1b
            r11 = 1
            if (r3 == 0) goto L1e
            int r3 = r14.c     // Catch: java.lang.Throwable -> L1b
            if (r0 == r3) goto L1e
            r12 = r11
            goto L1f
        L1b:
            r15 = move-exception
            goto Lc5
        L1e:
            r12 = r1
        L1f:
            if (r12 == 0) goto L24
            r14.recreateImageReaderProxy(r15, r0)     // Catch: java.lang.Throwable -> L1b
        L24:
            boolean r3 = r14.e     // Catch: java.lang.Throwable -> L1b
            if (r3 == 0) goto L2b
            r14.createHelperBuffer(r15)     // Catch: java.lang.Throwable -> L1b
        L2b:
            androidx.camera.core.SafeCloseImageReaderProxy r3 = r14.h     // Catch: java.lang.Throwable -> L1b
            android.media.ImageWriter r4 = r14.i     // Catch: java.lang.Throwable -> L1b
            java.nio.ByteBuffer r5 = r14.n     // Catch: java.lang.Throwable -> L1b
            java.nio.ByteBuffer r6 = r14.o     // Catch: java.lang.Throwable -> L1b
            java.nio.ByteBuffer r7 = r14.p     // Catch: java.lang.Throwable -> L1b
            java.nio.ByteBuffer r8 = r14.q     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            if (r10 == 0) goto Lb9
            if (r9 == 0) goto Lb9
            boolean r2 = r14.s
            if (r2 == 0) goto Lb9
            if (r3 == 0) goto L6b
            int r2 = r14.d
            r13 = 2
            if (r2 != r13) goto L4e
            boolean r2 = r14.f
            androidx.camera.core.ImageProxy r2 = androidx.camera.core.ImageProcessingUtil.convertYUVToRGB(r15, r3, r5, r0, r2)
            goto L6c
        L4e:
            int r2 = r14.d
            if (r2 != r11) goto L6b
            boolean r2 = r14.f
            if (r2 == 0) goto L59
            androidx.camera.core.ImageProcessingUtil.applyPixelShiftForYUV(r15)
        L59:
            if (r4 == 0) goto L6b
            if (r6 == 0) goto L6b
            if (r7 == 0) goto L6b
            if (r8 == 0) goto L6b
            r2 = r15
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r0
            androidx.camera.core.ImageProxy r2 = androidx.camera.core.ImageProcessingUtil.rotateYUV(r2, r3, r4, r5, r6, r7, r8)
            goto L6c
        L6b:
            r2 = 0
        L6c:
            if (r2 != 0) goto L6f
            r1 = r11
        L6f:
            if (r1 == 0) goto L73
            r8 = r15
            goto L74
        L73:
            r8 = r2
        L74:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            java.lang.Object r3 = r14.r
            monitor-enter(r3)
            if (r12 == 0) goto L9b
            if (r1 != 0) goto L9b
            int r1 = r15.getWidth()     // Catch: java.lang.Throwable -> L99
            int r4 = r15.getHeight()     // Catch: java.lang.Throwable -> L99
            int r5 = r8.getWidth()     // Catch: java.lang.Throwable -> L99
            int r6 = r8.getHeight()     // Catch: java.lang.Throwable -> L99
            r14.recalculateTransformMatrixAndCropRect(r1, r4, r5, r6)     // Catch: java.lang.Throwable -> L99
            goto L9b
        L99:
            r15 = move-exception
            goto Lb7
        L9b:
            r14.c = r0     // Catch: java.lang.Throwable -> L99
            android.graphics.Rect r0 = r14.k     // Catch: java.lang.Throwable -> L99
            r2.set(r0)     // Catch: java.lang.Throwable -> L99
            android.graphics.Matrix r0 = r14.m     // Catch: java.lang.Throwable -> L99
            r7.set(r0)     // Catch: java.lang.Throwable -> L99
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L99
            androidx.camera.core.d r0 = new androidx.camera.core.d
            r3 = r0
            r4 = r14
            r5 = r9
            r6 = r15
            r9 = r2
            r3.<init>()
            com.google.common.util.concurrent.ListenableFuture r15 = androidx.concurrent.futures.CallbackToFutureAdapter.getFuture(r0)
            goto Lc4
        Lb7:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L99
            throw r15
        Lb9:
            androidx.core.os.OperationCanceledException r15 = new androidx.core.os.OperationCanceledException
            java.lang.String r0 = "No analyzer or executor currently set."
            r15.<init>(r0)
            com.google.common.util.concurrent.ListenableFuture r15 = androidx.camera.core.impl.utils.futures.Futures.immediateFailedFuture(r15)
        Lc4:
            return r15
        Lc5:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L1b
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.ImageAnalysisAbstractAnalyzer.analyzeImage(androidx.camera.core.ImageProxy):com.google.common.util.concurrent.ListenableFuture");
    }

    public void attach() {
        this.s = true;
    }

    public abstract void clearCache();

    public void detach() {
        this.s = false;
        clearCache();
    }

    @Override // androidx.camera.core.impl.ImageReaderProxy.OnImageAvailableListener
    public void onImageAvailable(@NonNull ImageReaderProxy imageReaderProxy) {
        try {
            ImageProxy imageProxyAcquireImage = acquireImage(imageReaderProxy);
            if (imageProxyAcquireImage != null) {
                onValidImageAvailable(imageProxyAcquireImage);
            }
        } catch (IllegalStateException e) {
            Logger.e("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }

    public abstract void onValidImageAvailable(@NonNull ImageProxy imageProxy);

    public void setAnalyzer(@Nullable Executor executor, @Nullable ImageAnalysis.Analyzer analyzer) {
        if (analyzer == null) {
            clearCache();
        }
        synchronized (this.r) {
            this.a = analyzer;
            this.g = executor;
        }
    }

    public void setOnePixelShiftEnabled(boolean z) {
        this.f = z;
    }

    public void setOutputImageFormat(int i) {
        this.d = i;
    }

    public void setOutputImageRotationEnabled(boolean z) {
        this.e = z;
    }

    public void setProcessedImageReaderProxy(@NonNull SafeCloseImageReaderProxy safeCloseImageReaderProxy) {
        synchronized (this.r) {
            this.h = safeCloseImageReaderProxy;
        }
    }

    public void setRelativeRotation(int i) {
        this.b = i;
    }

    public void setSensorToBufferTransformMatrix(@NonNull Matrix matrix) {
        synchronized (this.r) {
            this.l = matrix;
            this.m = new Matrix(this.l);
        }
    }

    public void setViewPortCropRect(@NonNull Rect rect) {
        synchronized (this.r) {
            this.j = rect;
            this.k = new Rect(this.j);
        }
    }
}
