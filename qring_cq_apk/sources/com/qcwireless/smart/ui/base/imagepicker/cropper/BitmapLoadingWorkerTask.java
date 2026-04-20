package com.qcwireless.smart.ui.base.imagepicker.cropper;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.DisplayMetrics;
import com.qcwireless.smart.ui.base.imagepicker.cropper.BitmapUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
final class BitmapLoadingWorkerTask extends AsyncTask<Void, Void, Result> {
    public final WeakReference a;
    public final Uri b;
    public final Context c;
    public final int d;
    public final int e;

    public BitmapLoadingWorkerTask(CropImageView cropImageView, Uri uri) {
        this.b = uri;
        this.a = new WeakReference(cropImageView);
        this.c = cropImageView.getContext();
        DisplayMetrics displayMetrics = cropImageView.getResources().getDisplayMetrics();
        double d = displayMetrics.density > 1.0f ? 1.0f / r6 : 1.0d;
        this.d = (int) (((double) displayMetrics.widthPixels) * d);
        this.e = (int) (((double) displayMetrics.heightPixels) * d);
    }

    public Uri getUri() {
        return this.b;
    }

    @Override // android.os.AsyncTask
    public Result doInBackground(Void... voidArr) throws Throwable {
        try {
            if (isCancelled()) {
                return null;
            }
            BitmapUtils.BitmapSampled bitmapSampledDecodeSampledBitmap = BitmapUtils.decodeSampledBitmap(this.c, this.b, this.d, this.e);
            if (isCancelled()) {
                return null;
            }
            BitmapUtils.RotateBitmapResult rotateBitmapResultRotateBitmapByExif = BitmapUtils.rotateBitmapByExif(bitmapSampledDecodeSampledBitmap.a, this.c, this.b);
            return new Result(this.b, rotateBitmapResultRotateBitmapByExif.a, bitmapSampledDecodeSampledBitmap.b, rotateBitmapResultRotateBitmapByExif.b);
        } catch (Exception e) {
            return new Result(this.b, e);
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Result result) {
        CropImageView cropImageView;
        if (result != null) {
            if (!isCancelled() && (cropImageView = (CropImageView) this.a.get()) != null) {
                cropImageView.onSetImageUriAsyncComplete(result);
                return;
            }
            Bitmap bitmap = result.b;
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
    }

    public static final class Result {
        public final Uri a;
        public final Bitmap b;
        public final int c;
        public final int d;
        public final Exception e;

        public Result(Uri uri, Bitmap bitmap, int i, int i2) {
            this.a = uri;
            this.b = bitmap;
            this.c = i;
            this.d = i2;
            this.e = null;
        }

        public Result(Uri uri, Exception exc) {
            this.a = uri;
            this.b = null;
            this.c = 0;
            this.d = 0;
            this.e = exc;
        }
    }
}
