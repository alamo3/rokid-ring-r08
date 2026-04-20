package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.CropParameters;
import com.yalantis.ucrop.model.ExifInfo;
import com.yalantis.ucrop.model.ImageState;
import com.yalantis.ucrop.util.BitmapLoadUtils;
import com.yalantis.ucrop.util.FileUtils;
import com.yalantis.ucrop.util.ImageHeaderParser;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {
    public final WeakReference a;
    public Bitmap b;
    public final RectF c;
    public final RectF d;
    public float e;
    public float f;
    public final int g;
    public final int h;
    public final Bitmap.CompressFormat i;
    public final int j;
    public final String k;
    public final String l;
    public final Uri m;
    public final Uri n;
    public final ExifInfo o;
    public final BitmapCropCallback p;
    public int q;
    public int r;
    public int s;
    public int t;

    public BitmapCropTask(@NonNull Context context, @Nullable Bitmap bitmap, @NonNull ImageState imageState, @NonNull CropParameters cropParameters, @Nullable BitmapCropCallback bitmapCropCallback) {
        this.a = new WeakReference(context);
        this.b = bitmap;
        this.c = imageState.getCropRect();
        this.d = imageState.getCurrentImageRect();
        this.e = imageState.getCurrentScale();
        this.f = imageState.getCurrentAngle();
        this.g = cropParameters.getMaxResultImageSizeX();
        this.h = cropParameters.getMaxResultImageSizeY();
        this.i = cropParameters.getCompressFormat();
        this.j = cropParameters.getCompressQuality();
        this.k = cropParameters.getImageInputPath();
        this.l = cropParameters.getImageOutputPath();
        this.m = cropParameters.getContentImageInputUri();
        this.n = cropParameters.getContentImageOutputUri();
        this.o = cropParameters.getExifInfo();
        this.p = bitmapCropCallback;
    }

    private void checkValidityCropBounds() {
        if (this.s < 0) {
            this.s = 0;
            this.q = this.b.getWidth();
        }
        if (this.t < 0) {
            this.t = 0;
            this.r = this.b.getHeight();
        }
    }

    private void copyExifForOutputFile(Context context) throws Throwable {
        boolean zHasContentScheme = BitmapLoadUtils.hasContentScheme(this.m);
        boolean zHasContentScheme2 = BitmapLoadUtils.hasContentScheme(this.n);
        if (zHasContentScheme && zHasContentScheme2) {
            ImageHeaderParser.copyExif(context, this.q, this.r, this.m, this.n);
            return;
        }
        if (zHasContentScheme) {
            ImageHeaderParser.copyExif(context, this.q, this.r, this.m, this.l);
        } else if (zHasContentScheme2) {
            ImageHeaderParser.copyExif(context, new ExifInterface(this.k), this.q, this.r, this.n);
        } else {
            ImageHeaderParser.copyExif(new ExifInterface(this.k), this.q, this.r, this.l);
        }
    }

    private boolean crop() throws Throwable {
        Context context = (Context) this.a.get();
        if (context == null) {
            return false;
        }
        if (this.g > 0 && this.h > 0) {
            float fWidth = this.c.width() / this.e;
            float fHeight = this.c.height() / this.e;
            int i = this.g;
            if (fWidth > i || fHeight > this.h) {
                float fMin = Math.min(i / fWidth, this.h / fHeight);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(this.b, Math.round(r3.getWidth() * fMin), Math.round(this.b.getHeight() * fMin), false);
                Bitmap bitmap = this.b;
                if (bitmap != bitmapCreateScaledBitmap) {
                    bitmap.recycle();
                }
                this.b = bitmapCreateScaledBitmap;
                this.e /= fMin;
            }
        }
        if (this.f != 0.0f) {
            Matrix matrix = new Matrix();
            matrix.setRotate(this.f, this.b.getWidth() / 2, this.b.getHeight() / 2);
            Bitmap bitmap2 = this.b;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), this.b.getHeight(), matrix, true);
            Bitmap bitmap3 = this.b;
            if (bitmap3 != bitmapCreateBitmap) {
                bitmap3.recycle();
            }
            this.b = bitmapCreateBitmap;
        }
        this.s = Math.round((this.c.left - this.d.left) / this.e);
        this.t = Math.round((this.c.top - this.d.top) / this.e);
        this.q = Math.round(this.c.width() / this.e);
        int iRound = Math.round(this.c.height() / this.e);
        this.r = iRound;
        boolean zShouldCrop = shouldCrop(this.q, iRound);
        Log.i("BitmapCropTask", "Should crop: " + zShouldCrop);
        if (!zShouldCrop) {
            if (Build.VERSION.SDK_INT < 29 || !FileUtils.isContent(this.k)) {
                FileUtils.copyFile(this.k, this.l);
            } else {
                FileUtils.writeFileFromIS(context.getContentResolver().openInputStream(Uri.parse(this.k)), new FileOutputStream(this.l));
            }
            return false;
        }
        checkValidityCropBounds();
        saveImage(Bitmap.createBitmap(this.b, this.s, this.t, this.q, this.r));
        if (!this.i.equals(Bitmap.CompressFormat.JPEG)) {
            return true;
        }
        copyExifForOutputFile(context);
        return true;
    }

    private void saveImage(@NonNull Bitmap bitmap) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        OutputStream outputStreamOpenOutputStream;
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        OutputStream outputStream = null;
        try {
            outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(this.n);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (IOException e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (IOException e2) {
            e = e2;
            byteArrayOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
        }
        try {
            bitmap.compress(this.i, this.j, byteArrayOutputStream);
            outputStreamOpenOutputStream.write(byteArrayOutputStream.toByteArray());
            bitmap.recycle();
            BitmapLoadUtils.close(outputStreamOpenOutputStream);
        } catch (IOException e3) {
            e = e3;
            outputStream = outputStreamOpenOutputStream;
            try {
                Log.e("BitmapCropTask", e.getLocalizedMessage());
                BitmapLoadUtils.close(outputStream);
            } catch (Throwable th3) {
                th = th3;
                BitmapLoadUtils.close(outputStream);
                BitmapLoadUtils.close(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStream = outputStreamOpenOutputStream;
            BitmapLoadUtils.close(outputStream);
            BitmapLoadUtils.close(byteArrayOutputStream);
            throw th;
        }
        BitmapLoadUtils.close(byteArrayOutputStream);
    }

    private boolean shouldCrop(int i, int i2) {
        int iRound = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.g > 0 && this.h > 0) {
            return true;
        }
        float f = iRound;
        return Math.abs(this.c.left - this.d.left) > f || Math.abs(this.c.top - this.d.top) > f || Math.abs(this.c.bottom - this.d.bottom) > f || Math.abs(this.c.right - this.d.right) > f || this.f != 0.0f;
    }

    @Override // android.os.AsyncTask
    @Nullable
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.d.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        if (this.n == null) {
            return new NullPointerException("ImageOutputUri is null");
        }
        try {
            crop();
            this.b = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(@Nullable Throwable th) {
        BitmapCropCallback bitmapCropCallback = this.p;
        if (bitmapCropCallback != null) {
            if (th == null) {
                this.p.onBitmapCropped(BitmapLoadUtils.hasContentScheme(this.n) ? this.n : Uri.fromFile(new File(this.l)), this.s, this.t, this.q, this.r);
            } else {
                bitmapCropCallback.onCropFailure(th);
            }
        }
    }
}
