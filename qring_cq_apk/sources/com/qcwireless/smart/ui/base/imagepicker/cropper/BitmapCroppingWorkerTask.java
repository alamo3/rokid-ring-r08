package com.qcwireless.smart.ui.base.imagepicker.cropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import com.qcwireless.smart.ui.base.imagepicker.cropper.BitmapUtils;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class BitmapCroppingWorkerTask extends AsyncTask<Void, Void, Result> {
    public final WeakReference a;
    public final Bitmap b;
    public final Uri c;
    public final Context d;
    public final float[] e;
    public final int f;
    public final int g;
    public final int h;
    public final boolean i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final CropImageView.RequestSizeOptions n;
    public final Uri o;
    public final Bitmap.CompressFormat p;
    public final int q;

    public BitmapCroppingWorkerTask(CropImageView cropImageView, Bitmap bitmap, float[] fArr, int i, boolean z, int i2, int i3, int i4, int i5, CropImageView.RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i6) {
        this.a = new WeakReference(cropImageView);
        this.d = cropImageView.getContext();
        this.b = bitmap;
        this.e = fArr;
        this.c = null;
        this.f = i;
        this.i = z;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = i5;
        this.n = requestSizeOptions;
        this.o = uri;
        this.p = compressFormat;
        this.q = i6;
        this.g = 0;
        this.h = 0;
    }

    public Uri getUri() {
        return this.c;
    }

    @Override // android.os.AsyncTask
    public Result doInBackground(Void... voidArr) {
        BitmapUtils.BitmapSampled bitmapSampledCropBitmapObjectHandleOOM;
        try {
            if (isCancelled()) {
                return null;
            }
            Uri uri = this.c;
            if (uri != null) {
                bitmapSampledCropBitmapObjectHandleOOM = BitmapUtils.cropBitmap(this.d, uri, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
            } else {
                Bitmap bitmap = this.b;
                if (bitmap == null) {
                    return new Result((Bitmap) null, 1);
                }
                bitmapSampledCropBitmapObjectHandleOOM = BitmapUtils.cropBitmapObjectHandleOOM(bitmap, this.e, this.f, this.i, this.j, this.k);
            }
            Bitmap bitmapResizeBitmap = BitmapUtils.resizeBitmap(bitmapSampledCropBitmapObjectHandleOOM.a, this.l, this.m, this.n);
            Uri uri2 = this.o;
            if (uri2 == null) {
                return new Result(bitmapResizeBitmap, bitmapSampledCropBitmapObjectHandleOOM.b);
            }
            BitmapUtils.writeBitmapToUri(this.d, bitmapResizeBitmap, uri2, this.p, this.q);
            if (bitmapResizeBitmap != null) {
                bitmapResizeBitmap.recycle();
            }
            return new Result(this.o, bitmapSampledCropBitmapObjectHandleOOM.b);
        } catch (Exception e) {
            return new Result(e, this.o != null);
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Result result) {
        CropImageView cropImageView;
        if (result != null) {
            if (!isCancelled() && (cropImageView = (CropImageView) this.a.get()) != null) {
                cropImageView.onImageCroppingAsyncComplete(result);
                return;
            }
            Bitmap bitmap = result.a;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public static final class Result {
        public final Bitmap a;
        public final Uri b;
        public final Exception c;
        public final boolean d;
        public final int e;

        public Result(Bitmap bitmap, int i) {
            this.a = bitmap;
            this.b = null;
            this.c = null;
            this.d = false;
            this.e = i;
        }

        public Result(Uri uri, int i) {
            this.a = null;
            this.b = uri;
            this.c = null;
            this.d = true;
            this.e = i;
        }

        public Result(Exception exc, boolean z) {
            this.a = null;
            this.b = null;
            this.c = exc;
            this.d = z;
            this.e = 1;
        }
    }

    public BitmapCroppingWorkerTask(CropImageView cropImageView, Uri uri, float[] fArr, int i, int i2, int i3, boolean z, int i4, int i5, int i6, int i7, CropImageView.RequestSizeOptions requestSizeOptions, Uri uri2, Bitmap.CompressFormat compressFormat, int i8) {
        this.a = new WeakReference(cropImageView);
        this.d = cropImageView.getContext();
        this.c = uri;
        this.e = fArr;
        this.f = i;
        this.i = z;
        this.j = i4;
        this.k = i5;
        this.g = i2;
        this.h = i3;
        this.l = i6;
        this.m = i7;
        this.n = requestSizeOptions;
        this.o = uri2;
        this.p = compressFormat;
        this.q = i8;
        this.b = null;
    }
}
