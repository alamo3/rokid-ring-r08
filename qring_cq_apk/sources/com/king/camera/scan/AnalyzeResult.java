package com.king.camera.scan;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.king.camera.scan.util.BitmapUtils;

/* JADX INFO: loaded from: classes4.dex */
public class AnalyzeResult<T> {
    public final byte[] a;
    public final int b;
    public final FrameMetadata c;
    public Bitmap d;
    public final Object e;

    public AnalyzeResult(@NonNull byte[] bArr, int i, @NonNull FrameMetadata frameMetadata, @NonNull T t) {
        this.a = bArr;
        this.b = i;
        this.c = frameMetadata;
        this.e = t;
    }

    @Nullable
    public Bitmap getBitmap() {
        if (this.b != 17) {
            throw new IllegalArgumentException("only support ImageFormat.NV21 for now.");
        }
        if (this.d == null) {
            this.d = BitmapUtils.getBitmap(this.a, this.c);
        }
        return this.d;
    }

    @Deprecated
    public int getBitmapHeight() {
        return getImageHeight();
    }

    @Deprecated
    public int getBitmapWidth() {
        return getImageWidth();
    }

    @NonNull
    public FrameMetadata getFrameMetadata() {
        return this.c;
    }

    @NonNull
    public byte[] getImageData() {
        return this.a;
    }

    public int getImageFormat() {
        return this.b;
    }

    public int getImageHeight() {
        return this.c.getRotation() % 180 == 0 ? this.c.getHeight() : this.c.getWidth();
    }

    public int getImageWidth() {
        return this.c.getRotation() % 180 == 0 ? this.c.getWidth() : this.c.getHeight();
    }

    @NonNull
    public T getResult() {
        return (T) this.e;
    }
}
