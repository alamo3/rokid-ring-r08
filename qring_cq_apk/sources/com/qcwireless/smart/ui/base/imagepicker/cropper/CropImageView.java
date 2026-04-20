package com.qcwireless.smart.ui.base.imagepicker.cropper;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.qcwireless.smart.R;
import com.qcwireless.smart.ui.base.imagepicker.cropper.BitmapCroppingWorkerTask;
import com.qcwireless.smart.ui.base.imagepicker.cropper.BitmapLoadingWorkerTask;
import com.qcwireless.smart.ui.base.imagepicker.cropper.BitmapUtils;
import com.qcwireless.smart.ui.base.imagepicker.cropper.CropOverlayView;
import java.lang.ref.WeakReference;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class CropImageView extends FrameLayout {
    public RectF A;
    public boolean B;
    public WeakReference C;
    public WeakReference D;
    public final ImageView a;
    public final CropOverlayView b;
    public final Matrix c;
    public final Matrix d;
    public final ProgressBar e;
    public final float[] f;
    public CropImageAnimation g;
    public Bitmap h;
    public int i;
    public int j;
    public int k;
    public int l;
    public ScaleType m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public OnSetImageUriCompleteListener r;
    public OnCropImageCompleteListener s;
    public OnGetCroppedImageCompleteListener t;
    public OnSaveCroppedImageCompleteListener u;
    public Uri v;
    public int w;
    public float x;
    public float y;
    public float z;

    public static class CropResult {
        public final Bitmap a;
        public final Uri b;
        public final Exception c;
        public final float[] d;
        public final Rect e;
        public final int f;
        public final int g;

        public CropResult(Bitmap bitmap, Uri uri, Exception exc, float[] fArr, Rect rect, int i, int i2) {
            this.a = bitmap;
            this.b = uri;
            this.c = exc;
            this.d = fArr;
            this.e = rect;
            this.f = i;
            this.g = i2;
        }

        public Bitmap getBitmap() {
            return this.a;
        }

        public float[] getCropPoints() {
            return this.d;
        }

        public Rect getCropRect() {
            return this.e;
        }

        public Exception getError() {
            return this.c;
        }

        public int getRotation() {
            return this.f;
        }

        public int getSampleSize() {
            return this.g;
        }

        public Uri getUri() {
            return this.b;
        }

        public boolean isSuccessful() {
            return this.c == null;
        }
    }

    public enum CropShape {
        RECTANGLE,
        OVAL
    }

    public enum Guidelines {
        OFF,
        ON_TOUCH,
        ON
    }

    public interface OnCropImageCompleteListener {
        void onCropImageComplete(CropImageView cropImageView, CropResult cropResult);
    }

    @Deprecated
    public interface OnGetCroppedImageCompleteListener {
        void onGetCroppedImageComplete(CropImageView cropImageView, Bitmap bitmap, Exception exc);
    }

    @Deprecated
    public interface OnSaveCroppedImageCompleteListener {
        void onSaveCroppedImageComplete(CropImageView cropImageView, Uri uri, Exception exc);
    }

    public interface OnSetImageUriCompleteListener {
        void onSetImageUriComplete(CropImageView cropImageView, Uri uri, Exception exc);
    }

    public enum RequestSizeOptions {
        NONE,
        SAMPLING,
        RESIZE_INSIDE,
        RESIZE_FIT,
        RESIZE_EXACT
    }

    public enum ScaleType {
        FIT_CENTER,
        CENTER,
        CENTER_CROP,
        CENTER_INSIDE
    }

    public CropImageView(Context context) {
        this(context, null);
    }

    private void applyImageMatrix(float f, float f2, boolean z, boolean z2) {
        if (this.h != null) {
            if (f <= 0.0f || f2 <= 0.0f) {
                return;
            }
            this.c.invert(this.d);
            RectF cropWindowRect = this.b.getCropWindowRect();
            this.d.mapRect(cropWindowRect);
            this.c.reset();
            this.c.postTranslate((f - this.h.getWidth()) / 2.0f, (f2 - this.h.getHeight()) / 2.0f);
            mapImagePointsByImageMatrix();
            int i = this.i;
            if (i > 0) {
                this.c.postRotate(i, BitmapUtils.getRectCenterX(this.f), BitmapUtils.getRectCenterY(this.f));
                mapImagePointsByImageMatrix();
            }
            float fMin = Math.min(f / BitmapUtils.getRectWidth(this.f), f2 / BitmapUtils.getRectHeight(this.f));
            ScaleType scaleType = this.m;
            if (scaleType == ScaleType.FIT_CENTER || ((scaleType == ScaleType.CENTER_INSIDE && fMin < 1.0f) || (fMin > 1.0f && this.p))) {
                this.c.postScale(fMin, fMin, BitmapUtils.getRectCenterX(this.f), BitmapUtils.getRectCenterY(this.f));
                mapImagePointsByImageMatrix();
            }
            Matrix matrix = this.c;
            float f3 = this.x;
            matrix.postScale(f3, f3, BitmapUtils.getRectCenterX(this.f), BitmapUtils.getRectCenterY(this.f));
            mapImagePointsByImageMatrix();
            this.c.mapRect(cropWindowRect);
            if (z) {
                this.y = f > BitmapUtils.getRectWidth(this.f) ? 0.0f : Math.max(Math.min((f / 2.0f) - cropWindowRect.centerX(), -BitmapUtils.getRectLeft(this.f)), getWidth() - BitmapUtils.getRectRight(this.f)) / this.x;
                this.z = f2 <= BitmapUtils.getRectHeight(this.f) ? Math.max(Math.min((f2 / 2.0f) - cropWindowRect.centerY(), -BitmapUtils.getRectTop(this.f)), getHeight() - BitmapUtils.getRectBottom(this.f)) / this.x : 0.0f;
            } else {
                float fMin2 = Math.min(Math.max(this.y * this.x, -cropWindowRect.left), (-cropWindowRect.right) + f);
                float f4 = this.x;
                this.y = fMin2 / f4;
                this.z = Math.min(Math.max(this.z * f4, -cropWindowRect.top), (-cropWindowRect.bottom) + f2) / this.x;
            }
            Matrix matrix2 = this.c;
            float f5 = this.y;
            float f6 = this.x;
            matrix2.postTranslate(f5 * f6, this.z * f6);
            float f7 = this.y;
            float f8 = this.x;
            cropWindowRect.offset(f7 * f8, this.z * f8);
            this.b.setCropWindowRect(cropWindowRect);
            mapImagePointsByImageMatrix();
            if (z2) {
                this.g.setEndState(this.f, this.c);
                this.a.startAnimation(this.g);
            } else {
                this.a.setImageMatrix(this.c);
            }
            updateImageBounds(false);
        }
    }

    private void clearImageInt() {
        Bitmap bitmap = this.h;
        if (bitmap != null && (this.l > 0 || this.v != null)) {
            bitmap.recycle();
        }
        this.h = null;
        this.l = 0;
        this.v = null;
        this.w = 1;
        this.i = 0;
        this.x = 1.0f;
        this.y = 0.0f;
        this.z = 0.0f;
        this.c.reset();
        this.a.setImageBitmap(null);
        setCropOverlayVisibility();
    }

    private static int getOnMeasureSpec(int i, int i2, int i3) {
        return i == 1073741824 ? i2 : i == Integer.MIN_VALUE ? Math.min(i3, i2) : i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleCropWindowChanged(boolean r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView.handleCropWindowChanged(boolean, boolean):void");
    }

    private void mapImagePointsByImageMatrix() {
        float[] fArr = this.f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = this.h.getWidth();
        float[] fArr2 = this.f;
        fArr2[3] = 0.0f;
        fArr2[4] = this.h.getWidth();
        this.f[5] = this.h.getHeight();
        float[] fArr3 = this.f;
        fArr3[6] = 0.0f;
        fArr3[7] = this.h.getHeight();
        this.c.mapPoints(this.f);
    }

    private void setBitmap(Bitmap bitmap) {
        setBitmap(bitmap, 0, null, 1, 0);
    }

    private void setCropOverlayVisibility() {
        CropOverlayView cropOverlayView = this.b;
        if (cropOverlayView != null) {
            cropOverlayView.setVisibility((!this.n || this.h == null) ? 4 : 0);
        }
    }

    private void setProgressBarVisibility() {
        this.e.setVisibility(this.o && ((this.h == null && this.C != null) || this.D != null) ? 0 : 4);
    }

    private void updateImageBounds(boolean z) {
        if (this.h != null && !z) {
            this.b.setCropWindowLimits(getWidth(), getHeight(), (r0.getWidth() * this.w) / BitmapUtils.getRectWidth(this.f), (this.h.getHeight() * this.w) / BitmapUtils.getRectHeight(this.f));
        }
        this.b.setBounds(z ? null : this.f, getWidth(), getHeight());
    }

    public void clearAspectRatio() {
        this.b.setAspectRatioX(1);
        this.b.setAspectRatioY(1);
        setFixedAspectRatio(false);
    }

    public void clearImage() {
        clearImageInt();
        this.b.setInitialCropWindowRect(null);
    }

    public Pair<Integer, Integer> getAspectRatio() {
        return new Pair<>(Integer.valueOf(this.b.getAspectRatioX()), Integer.valueOf(this.b.getAspectRatioY()));
    }

    public float[] getCropPoints() {
        RectF cropWindowRect = this.b.getCropWindowRect();
        float[] fArr = new float[8];
        float f = cropWindowRect.left;
        fArr[0] = f;
        float f2 = cropWindowRect.top;
        fArr[1] = f2;
        float f3 = cropWindowRect.right;
        fArr[2] = f3;
        fArr[3] = f2;
        fArr[4] = f3;
        float f4 = cropWindowRect.bottom;
        fArr[5] = f4;
        fArr[6] = f;
        fArr[7] = f4;
        this.c.invert(this.d);
        this.d.mapPoints(fArr);
        for (int i = 0; i < 8; i++) {
            fArr[i] = fArr[i] * this.w;
        }
        return fArr;
    }

    public Rect getCropRect() {
        if (this.h == null) {
            return null;
        }
        return BitmapUtils.getRectFromPoints(getCropPoints(), this.w * this.h.getWidth(), this.w * this.h.getHeight(), this.b.isFixAspectRatio(), this.b.getAspectRatioX(), this.b.getAspectRatioY());
    }

    public CropShape getCropShape() {
        return this.b.getCropShape();
    }

    public Bitmap getCroppedImage() {
        return getCroppedImage(0, 0, RequestSizeOptions.NONE);
    }

    public void getCroppedImageAsync() {
        getCroppedImageAsync(0, 0, RequestSizeOptions.NONE);
    }

    public Guidelines getGuidelines() {
        return this.b.getGuidelines();
    }

    public int getImageResource() {
        return this.l;
    }

    public Uri getImageUri() {
        return this.v;
    }

    public int getMaxZoom() {
        return this.q;
    }

    public int getRotatedDegrees() {
        return this.i;
    }

    public ScaleType getScaleType() {
        return this.m;
    }

    public boolean isAutoZoomEnabled() {
        return this.p;
    }

    public boolean isFixAspectRatio() {
        return this.b.isFixAspectRatio();
    }

    public boolean isShowCropOverlay() {
        return this.n;
    }

    public boolean isShowProgressBar() {
        return this.o;
    }

    public void onImageCroppingAsyncComplete(BitmapCroppingWorkerTask.Result result) {
        this.D = null;
        setProgressBarVisibility();
        OnCropImageCompleteListener onCropImageCompleteListener = this.s;
        if (onCropImageCompleteListener != null) {
            onCropImageCompleteListener.onCropImageComplete(this, new CropResult(result.a, result.b, result.c, getCropPoints(), getCropRect(), getRotatedDegrees(), result.e));
        }
        if (result.d) {
            OnSaveCroppedImageCompleteListener onSaveCroppedImageCompleteListener = this.u;
            if (onSaveCroppedImageCompleteListener != null) {
                onSaveCroppedImageCompleteListener.onSaveCroppedImageComplete(this, result.b, result.c);
                return;
            }
            return;
        }
        OnGetCroppedImageCompleteListener onGetCroppedImageCompleteListener = this.t;
        if (onGetCroppedImageCompleteListener != null) {
            onGetCroppedImageCompleteListener.onGetCroppedImageComplete(this, result.a, result.c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.j <= 0 || this.k <= 0) {
            updateImageBounds(true);
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = this.j;
        layoutParams.height = this.k;
        setLayoutParams(layoutParams);
        if (this.h == null) {
            updateImageBounds(true);
            return;
        }
        applyImageMatrix(i3 - i, i4 - i2, true, false);
        RectF rectF = this.A;
        if (rectF == null) {
            if (this.B) {
                this.B = false;
                handleCropWindowChanged(false, false);
                return;
            }
            return;
        }
        this.c.mapRect(rectF);
        this.b.setCropWindowRect(this.A);
        handleCropWindowChanged(false, false);
        this.b.fixCurrentCropWindowRect();
        this.A = null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int width;
        int height;
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        Bitmap bitmap = this.h;
        if (bitmap == null) {
            setMeasuredDimension(size, size2);
            return;
        }
        if (size2 == 0) {
            size2 = bitmap.getHeight();
        }
        double width2 = size < this.h.getWidth() ? ((double) size) / ((double) this.h.getWidth()) : Double.POSITIVE_INFINITY;
        double height2 = size2 < this.h.getHeight() ? ((double) size2) / ((double) this.h.getHeight()) : Double.POSITIVE_INFINITY;
        if (width2 == Double.POSITIVE_INFINITY && height2 == Double.POSITIVE_INFINITY) {
            width = this.h.getWidth();
            height = this.h.getHeight();
        } else if (width2 <= height2) {
            height = (int) (((double) this.h.getHeight()) * width2);
            width = size;
        } else {
            width = (int) (((double) this.h.getWidth()) * height2);
            height = size2;
        }
        int onMeasureSpec = getOnMeasureSpec(mode, size, width);
        int onMeasureSpec2 = getOnMeasureSpec(mode2, size2, height);
        this.j = onMeasureSpec;
        this.k = onMeasureSpec2;
        setMeasuredDimension(onMeasureSpec, onMeasureSpec2);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (this.C == null && this.v == null && this.h == null && this.l == 0) {
            Uri uri = (Uri) bundle.getParcelable("LOADED_IMAGE_URI");
            if (uri != null) {
                String string = bundle.getString("LOADED_IMAGE_STATE_BITMAP_KEY");
                if (string != null) {
                    Pair pair = BitmapUtils.g;
                    Bitmap bitmap = (pair == null || !((String) pair.first).equals(string)) ? null : (Bitmap) ((WeakReference) BitmapUtils.g.second).get();
                    if (bitmap != null && !bitmap.isRecycled()) {
                        BitmapUtils.g = null;
                        setBitmap(bitmap, uri, bundle.getInt("LOADED_SAMPLE_SIZE"), 0);
                    }
                }
                if (this.v == null) {
                    setImageUriAsync(uri);
                }
            } else {
                int i = bundle.getInt("LOADED_IMAGE_RESOURCE");
                if (i > 0) {
                    setImageResource(i);
                } else {
                    Bitmap bitmap2 = (Bitmap) bundle.getParcelable("SET_BITMAP");
                    if (bitmap2 != null) {
                        setBitmap(bitmap2);
                    } else {
                        Uri uri2 = (Uri) bundle.getParcelable("LOADING_IMAGE_URI");
                        if (uri2 != null) {
                            setImageUriAsync(uri2);
                        }
                    }
                }
            }
            this.i = bundle.getInt("DEGREES_ROTATED");
            this.b.setInitialCropWindowRect((Rect) bundle.getParcelable("INITIAL_CROP_RECT"));
            this.A = (RectF) bundle.getParcelable("CROP_WINDOW_RECT");
            this.b.setCropShape(CropShape.valueOf(bundle.getString("CROP_SHAPE")));
            this.p = bundle.getBoolean("CROP_AUTO_ZOOM_ENABLED");
            this.q = bundle.getInt("CROP_MAX_ZOOM");
        }
        super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        BitmapLoadingWorkerTask bitmapLoadingWorkerTask;
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putParcelable("LOADED_IMAGE_URI", this.v);
        bundle.putInt("LOADED_IMAGE_RESOURCE", this.l);
        if (this.v == null && this.l < 1) {
            bundle.putParcelable("SET_BITMAP", this.h);
        }
        if (this.v != null && this.h != null) {
            String string = UUID.randomUUID().toString();
            BitmapUtils.g = new Pair(string, new WeakReference(this.h));
            bundle.putString("LOADED_IMAGE_STATE_BITMAP_KEY", string);
        }
        WeakReference weakReference = this.C;
        if (weakReference != null && (bitmapLoadingWorkerTask = (BitmapLoadingWorkerTask) weakReference.get()) != null) {
            bundle.putParcelable("LOADING_IMAGE_URI", bitmapLoadingWorkerTask.getUri());
        }
        bundle.putInt("LOADED_SAMPLE_SIZE", this.w);
        bundle.putInt("DEGREES_ROTATED", this.i);
        bundle.putParcelable("INITIAL_CROP_RECT", this.b.getInitialCropWindowRect());
        RectF rectF = BitmapUtils.c;
        rectF.set(this.b.getCropWindowRect());
        this.c.invert(this.d);
        this.d.mapRect(rectF);
        bundle.putParcelable("CROP_WINDOW_RECT", rectF);
        bundle.putString("CROP_SHAPE", this.b.getCropShape().name());
        bundle.putBoolean("CROP_AUTO_ZOOM_ENABLED", this.p);
        bundle.putInt("CROP_MAX_ZOOM", this.q);
        return bundle;
    }

    public void onSetImageUriAsyncComplete(BitmapLoadingWorkerTask.Result result) {
        this.C = null;
        setProgressBarVisibility();
        if (result.e == null) {
            setBitmap(result.b, result.a, result.c, result.d);
        }
        OnSetImageUriCompleteListener onSetImageUriCompleteListener = this.r;
        if (onSetImageUriCompleteListener != null) {
            onSetImageUriCompleteListener.onSetImageUriComplete(this, result.a, result.e);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.B = i3 > 0 && i4 > 0;
    }

    public void resetCropRect() {
        this.x = 1.0f;
        this.y = 0.0f;
        this.z = 0.0f;
        this.i = 0;
        applyImageMatrix(getWidth(), getHeight(), false, false);
        this.b.resetCropWindowRect();
    }

    public void rotateImage(int i) {
        if (this.h != null) {
            int i2 = i < 0 ? (i % 360) + 360 : i % 360;
            boolean z = !this.b.isFixAspectRatio() && ((i2 > 45 && i2 < 135) || (i2 > 215 && i2 < 305));
            RectF rectF = BitmapUtils.c;
            rectF.set(this.b.getCropWindowRect());
            float fHeight = (z ? rectF.height() : rectF.width()) / 2.0f;
            float fWidth = z ? rectF.width() : rectF.height();
            this.c.invert(this.d);
            float[] fArr = BitmapUtils.d;
            fArr[0] = rectF.centerX();
            fArr[1] = rectF.centerY();
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = 1.0f;
            fArr[5] = 0.0f;
            this.d.mapPoints(fArr);
            this.i = (this.i + i2) % 360;
            applyImageMatrix(getWidth(), getHeight(), true, false);
            Matrix matrix = this.c;
            float[] fArr2 = BitmapUtils.e;
            matrix.mapPoints(fArr2, fArr);
            float fSqrt = (float) (((double) this.x) / Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d)));
            this.x = fSqrt;
            this.x = Math.max(fSqrt, 1.0f);
            applyImageMatrix(getWidth(), getHeight(), true, false);
            this.c.mapPoints(fArr2, fArr);
            double dSqrt = Math.sqrt(Math.pow(fArr2[4] - fArr2[2], 2.0d) + Math.pow(fArr2[5] - fArr2[3], 2.0d));
            float f = (float) (((double) fHeight) * dSqrt);
            float f2 = (float) (((double) (fWidth / 2.0f)) * dSqrt);
            float f3 = fArr2[0];
            float f4 = fArr2[1];
            rectF.set(f3 - f, f4 - f2, f3 + f, f4 + f2);
            this.b.resetCropOverlayView();
            this.b.setCropWindowRect(rectF);
            applyImageMatrix(getWidth(), getHeight(), true, false);
            handleCropWindowChanged(false, false);
            this.b.fixCurrentCropWindowRect();
        }
    }

    public void saveCroppedImageAsync(Uri uri) {
        saveCroppedImageAsync(uri, Bitmap.CompressFormat.JPEG, 90, 0, 0, RequestSizeOptions.NONE);
    }

    public void setAspectRatio(int i, int i2) {
        this.b.setAspectRatioX(i);
        this.b.setAspectRatioY(i2);
        setFixedAspectRatio(true);
    }

    public void setAutoZoomEnabled(boolean z) {
        if (this.p != z) {
            this.p = z;
            handleCropWindowChanged(false, false);
            this.b.invalidate();
        }
    }

    public void setCropRect(Rect rect) {
        this.b.setInitialCropWindowRect(rect);
    }

    public void setCropShape(CropShape cropShape) {
        this.b.setCropShape(cropShape);
    }

    public void setFixedAspectRatio(boolean z) {
        this.b.setFixedAspectRatio(z);
    }

    public void setGuidelines(Guidelines guidelines) {
        this.b.setGuidelines(guidelines);
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.b.setInitialCropWindowRect(null);
        setBitmap(bitmap);
    }

    public void setImageResource(int i) {
        if (i != 0) {
            this.b.setInitialCropWindowRect(null);
            setBitmap(BitmapFactory.decodeResource(getResources(), i), i);
        }
    }

    public void setImageUriAsync(Uri uri) {
        if (uri != null) {
            WeakReference weakReference = this.C;
            BitmapLoadingWorkerTask bitmapLoadingWorkerTask = weakReference != null ? (BitmapLoadingWorkerTask) weakReference.get() : null;
            if (bitmapLoadingWorkerTask != null) {
                bitmapLoadingWorkerTask.cancel(true);
            }
            clearImageInt();
            this.b.setInitialCropWindowRect(null);
            WeakReference weakReference2 = new WeakReference(new BitmapLoadingWorkerTask(this, uri));
            this.C = weakReference2;
            ((BitmapLoadingWorkerTask) weakReference2.get()).execute(new Void[0]);
            setProgressBarVisibility();
        }
    }

    public void setMaxCropResultSize(int i, int i2) {
        this.b.setMaxCropResultSize(i, i2);
    }

    public void setMaxZoom(int i) {
        if (this.q == i || i <= 0) {
            return;
        }
        this.q = i;
        handleCropWindowChanged(false, false);
        this.b.invalidate();
    }

    public void setMinCropResultSize(int i, int i2) {
        this.b.setMinCropResultSize(i, i2);
    }

    public void setMultiTouchEnabled(boolean z) {
        if (this.b.setMultiTouchEnabled(z)) {
            handleCropWindowChanged(false, false);
            this.b.invalidate();
        }
    }

    public void setOnCropImageCompleteListener(OnCropImageCompleteListener onCropImageCompleteListener) {
        this.s = onCropImageCompleteListener;
    }

    @Deprecated
    public void setOnGetCroppedImageCompleteListener(OnGetCroppedImageCompleteListener onGetCroppedImageCompleteListener) {
        this.t = onGetCroppedImageCompleteListener;
    }

    @Deprecated
    public void setOnSaveCroppedImageCompleteListener(OnSaveCroppedImageCompleteListener onSaveCroppedImageCompleteListener) {
        this.u = onSaveCroppedImageCompleteListener;
    }

    public void setOnSetImageUriCompleteListener(OnSetImageUriCompleteListener onSetImageUriCompleteListener) {
        this.r = onSetImageUriCompleteListener;
    }

    public void setRotatedDegrees(int i) {
        int i2 = this.i;
        if (i2 != i) {
            rotateImage(i - i2);
        }
    }

    public void setScaleType(ScaleType scaleType) {
        if (scaleType != this.m) {
            this.m = scaleType;
            this.x = 1.0f;
            this.z = 0.0f;
            this.y = 0.0f;
            this.b.resetCropOverlayView();
            requestLayout();
        }
    }

    public void setShowCropOverlay(boolean z) {
        if (this.n != z) {
            this.n = z;
            setCropOverlayVisibility();
        }
    }

    public void setShowProgressBar(boolean z) {
        if (this.o != z) {
            this.o = z;
            setProgressBarVisibility();
        }
    }

    public void setSnapRadius(float f) {
        if (f >= 0.0f) {
            this.b.setSnapRadius(f);
        }
    }

    public void startCropWorkerTask(int i, int i2, RequestSizeOptions requestSizeOptions, Uri uri, Bitmap.CompressFormat compressFormat, int i3) {
        CropImageView cropImageView;
        if (this.h != null) {
            this.a.clearAnimation();
            WeakReference weakReference = this.D;
            BitmapCroppingWorkerTask bitmapCroppingWorkerTask = weakReference != null ? (BitmapCroppingWorkerTask) weakReference.get() : null;
            if (bitmapCroppingWorkerTask != null) {
                bitmapCroppingWorkerTask.cancel(true);
            }
            RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
            int i4 = requestSizeOptions != requestSizeOptions2 ? i : 0;
            int i5 = requestSizeOptions != requestSizeOptions2 ? i2 : 0;
            int width = this.h.getWidth() * this.w;
            int height = this.h.getHeight();
            int i6 = this.w;
            int i7 = height * i6;
            if (this.v == null || (i6 <= 1 && requestSizeOptions != RequestSizeOptions.SAMPLING)) {
                cropImageView = this;
                cropImageView.D = new WeakReference(new BitmapCroppingWorkerTask(this, this.h, getCropPoints(), this.i, this.b.isFixAspectRatio(), this.b.getAspectRatioX(), this.b.getAspectRatioY(), i4, i5, requestSizeOptions, uri, compressFormat, i3));
            } else {
                this.D = new WeakReference(new BitmapCroppingWorkerTask(this, this.v, getCropPoints(), this.i, width, i7, this.b.isFixAspectRatio(), this.b.getAspectRatioX(), this.b.getAspectRatioY(), i4, i5, requestSizeOptions, uri, compressFormat, i3));
                cropImageView = this;
            }
            ((BitmapCroppingWorkerTask) cropImageView.D.get()).execute(new Void[0]);
            setProgressBarVisibility();
        }
    }

    public CropImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Matrix();
        this.d = new Matrix();
        this.f = new float[8];
        this.n = true;
        this.o = true;
        this.p = true;
        this.w = 1;
        this.x = 1.0f;
        Intent intent = context instanceof Activity ? ((Activity) context).getIntent() : null;
        CropImageOptions cropImageOptions = intent != null ? (CropImageOptions) intent.getParcelableExtra("CROP_IMAGE_EXTRA_OPTIONS") : null;
        if (cropImageOptions == null) {
            cropImageOptions = new CropImageOptions();
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CropImageView, 0, 0);
                try {
                    cropImageOptions.l = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropFixAspectRatio, cropImageOptions.l);
                    cropImageOptions.m = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropAspectRatioX, cropImageOptions.m);
                    cropImageOptions.n = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropAspectRatioY, cropImageOptions.n);
                    cropImageOptions.e = ScaleType.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.CropImageView_cropScaleType, cropImageOptions.e.ordinal())];
                    cropImageOptions.h = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropAutoZoomEnabled, cropImageOptions.h);
                    cropImageOptions.i = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropMultiTouchEnabled, cropImageOptions.i);
                    cropImageOptions.j = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropMaxZoom, cropImageOptions.j);
                    cropImageOptions.a = CropShape.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.CropImageView_cropShape, cropImageOptions.a.ordinal())];
                    cropImageOptions.d = Guidelines.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.CropImageView_cropGuidelines, cropImageOptions.d.ordinal())];
                    cropImageOptions.b = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropSnapRadius, cropImageOptions.b);
                    cropImageOptions.c = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropTouchRadius, cropImageOptions.c);
                    cropImageOptions.k = typedArrayObtainStyledAttributes.getFloat(R.styleable.CropImageView_cropInitialCropWindowPaddingRatio, cropImageOptions.k);
                    cropImageOptions.o = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderLineThickness, cropImageOptions.o);
                    cropImageOptions.p = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropBorderLineColor, cropImageOptions.p);
                    cropImageOptions.q = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderCornerThickness, cropImageOptions.q);
                    cropImageOptions.r = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderCornerOffset, cropImageOptions.r);
                    cropImageOptions.s = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderCornerLength, cropImageOptions.s);
                    cropImageOptions.t = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropBorderCornerColor, cropImageOptions.t);
                    cropImageOptions.u = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropGuidelinesThickness, cropImageOptions.u);
                    cropImageOptions.v = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropGuidelinesColor, cropImageOptions.v);
                    cropImageOptions.w = typedArrayObtainStyledAttributes.getInteger(R.styleable.CropImageView_cropBackgroundColor, cropImageOptions.w);
                    cropImageOptions.f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropShowCropOverlay, this.n);
                    cropImageOptions.g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.CropImageView_cropShowProgressBar, this.o);
                    cropImageOptions.q = typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropBorderCornerThickness, cropImageOptions.q);
                    cropImageOptions.x = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropMinCropWindowWidth, cropImageOptions.x);
                    cropImageOptions.y = (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.CropImageView_cropMinCropWindowHeight, cropImageOptions.y);
                    cropImageOptions.z = (int) typedArrayObtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMinCropResultWidthPX, cropImageOptions.z);
                    cropImageOptions.A = (int) typedArrayObtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMinCropResultHeightPX, cropImageOptions.A);
                    cropImageOptions.B = (int) typedArrayObtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMaxCropResultWidthPX, cropImageOptions.B);
                    cropImageOptions.C = (int) typedArrayObtainStyledAttributes.getFloat(R.styleable.CropImageView_cropMaxCropResultHeightPX, cropImageOptions.C);
                    if (typedArrayObtainStyledAttributes.hasValue(R.styleable.CropImageView_cropAspectRatioX) && typedArrayObtainStyledAttributes.hasValue(R.styleable.CropImageView_cropAspectRatioX) && !typedArrayObtainStyledAttributes.hasValue(R.styleable.CropImageView_cropFixAspectRatio)) {
                        cropImageOptions.l = true;
                    }
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        }
        cropImageOptions.validate();
        this.m = cropImageOptions.e;
        this.p = cropImageOptions.h;
        this.q = cropImageOptions.j;
        this.n = cropImageOptions.f;
        this.o = cropImageOptions.g;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.crop_image_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ImageView_image);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.MATRIX);
        CropOverlayView cropOverlayView = (CropOverlayView) viewInflate.findViewById(R.id.CropOverlayView);
        this.b = cropOverlayView;
        cropOverlayView.setCropWindowChangeListener(new CropOverlayView.CropWindowChangeListener() { // from class: com.qcwireless.smart.ui.base.imagepicker.cropper.CropImageView.1
            @Override // com.qcwireless.smart.ui.base.imagepicker.cropper.CropOverlayView.CropWindowChangeListener
            public void onCropWindowChanged(boolean z) {
                CropImageView.this.handleCropWindowChanged(z, true);
            }
        });
        cropOverlayView.setInitialAttributeValues(cropImageOptions);
        this.e = (ProgressBar) viewInflate.findViewById(R.id.CropProgressBar);
        setProgressBarVisibility();
    }

    private void setBitmap(Bitmap bitmap, int i) {
        setBitmap(bitmap, i, null, 1, 0);
    }

    public Bitmap getCroppedImage(int i, int i2) {
        return getCroppedImage(i, i2, RequestSizeOptions.RESIZE_INSIDE);
    }

    public void getCroppedImageAsync(int i, int i2) {
        getCroppedImageAsync(i, i2, RequestSizeOptions.RESIZE_INSIDE);
    }

    public void saveCroppedImageAsync(Uri uri, Bitmap.CompressFormat compressFormat, int i) {
        saveCroppedImageAsync(uri, compressFormat, i, 0, 0, RequestSizeOptions.NONE);
    }

    private void setBitmap(Bitmap bitmap, Uri uri, int i, int i2) {
        setBitmap(bitmap, 0, uri, i, i2);
    }

    public Bitmap getCroppedImage(int i, int i2, RequestSizeOptions requestSizeOptions) {
        Bitmap bitmap;
        if (this.h == null) {
            return null;
        }
        this.a.clearAnimation();
        RequestSizeOptions requestSizeOptions2 = RequestSizeOptions.NONE;
        int i3 = requestSizeOptions != requestSizeOptions2 ? i : 0;
        int i4 = requestSizeOptions != requestSizeOptions2 ? i2 : 0;
        if (this.v != null && (this.w > 1 || requestSizeOptions == RequestSizeOptions.SAMPLING)) {
            bitmap = BitmapUtils.cropBitmap(getContext(), this.v, getCropPoints(), this.i, this.h.getWidth() * this.w, this.h.getHeight() * this.w, this.b.isFixAspectRatio(), this.b.getAspectRatioX(), this.b.getAspectRatioY(), i3, i4).a;
        } else {
            bitmap = BitmapUtils.cropBitmapObjectHandleOOM(this.h, getCropPoints(), this.i, this.b.isFixAspectRatio(), this.b.getAspectRatioX(), this.b.getAspectRatioY()).a;
        }
        return BitmapUtils.resizeBitmap(bitmap, i3, i4, requestSizeOptions);
    }

    public void getCroppedImageAsync(int i, int i2, RequestSizeOptions requestSizeOptions) {
        if (this.s == null && this.t == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        startCropWorkerTask(i, i2, requestSizeOptions, null, null, 0);
    }

    public void saveCroppedImageAsync(Uri uri, Bitmap.CompressFormat compressFormat, int i, int i2, int i3) {
        saveCroppedImageAsync(uri, compressFormat, i, i2, i3, RequestSizeOptions.RESIZE_INSIDE);
    }

    public void setImageBitmap(Bitmap bitmap, ExifInterface exifInterface) {
        if (bitmap != null && exifInterface != null) {
            BitmapUtils.RotateBitmapResult rotateBitmapResultRotateBitmapByExif = BitmapUtils.rotateBitmapByExif(bitmap, exifInterface);
            Bitmap bitmap2 = rotateBitmapResultRotateBitmapByExif.a;
            this.i = rotateBitmapResultRotateBitmapByExif.b;
            bitmap = bitmap2;
        }
        this.b.setInitialCropWindowRect(null);
        setBitmap(bitmap);
    }

    private void setBitmap(Bitmap bitmap, int i, Uri uri, int i2, int i3) {
        Bitmap bitmap2 = this.h;
        if (bitmap2 == null || !bitmap2.equals(bitmap)) {
            this.a.clearAnimation();
            clearImageInt();
            this.h = bitmap;
            this.a.setImageBitmap(bitmap);
            this.v = uri;
            this.l = i;
            this.w = i2;
            this.i = i3;
            applyImageMatrix(getWidth(), getHeight(), true, false);
            CropOverlayView cropOverlayView = this.b;
            if (cropOverlayView != null) {
                cropOverlayView.resetCropOverlayView();
                setCropOverlayVisibility();
            }
        }
    }

    public void saveCroppedImageAsync(Uri uri, Bitmap.CompressFormat compressFormat, int i, int i2, int i3, RequestSizeOptions requestSizeOptions) {
        if (this.s == null && this.u == null) {
            throw new IllegalArgumentException("mOnCropImageCompleteListener is not set");
        }
        startCropWorkerTask(i2, i3, requestSizeOptions, uri, compressFormat, i);
    }
}
