package com.qcwireless.smart.ui.plate.util;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.blankj.utilcode.util.ToastUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u0016\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0007"}, d2 = {"makeRectWithCornerAndLight", "Landroid/graphics/Bitmap;", "sourceImg", ToastUtils.MODE.LIGHT, "", "corner", "makeRoundAndLight", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class DeviceImageUtilsKt {
    @NotNull
    public static final Bitmap makeRectWithCornerAndLight(@NotNull Bitmap sourceImg, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceImg, "sourceImg");
        int width = sourceImg.getWidth() * sourceImg.getHeight();
        int[] iArr = new int[width];
        sourceImg.getPixels(iArr, 0, sourceImg.getWidth(), 0, 0, sourceImg.getWidth(), sourceImg.getHeight());
        for (int i3 = 0; i3 < width; i3++) {
            int i4 = iArr[i3];
            iArr[i3] = (i4 & (-16777216)) | (((i4 & 255) * i) / 100) | (((((i4 >> 8) & 255) * i) / 100) << 8) | (((((i4 >> 16) & 255) * i) / 100) << 16);
        }
        int width2 = sourceImg.getWidth();
        int height = sourceImg.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width2, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int width3 = bitmapCreateBitmap.getWidth();
        int height2 = bitmapCreateBitmap.getHeight();
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width3, height2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, width3, height2);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        float f = i2;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCreateBitmap, rect, rect, paint);
        return bitmapCreateBitmap2;
    }

    @NotNull
    public static final Bitmap makeRoundAndLight(@NotNull Bitmap sourceImg, int i) {
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        Intrinsics.checkNotNullParameter(sourceImg, "sourceImg");
        int width = sourceImg.getWidth() * sourceImg.getHeight();
        int[] iArr = new int[width];
        sourceImg.getPixels(iArr, 0, sourceImg.getWidth(), 0, 0, sourceImg.getWidth(), sourceImg.getHeight());
        for (int i6 = 0; i6 < width; i6++) {
            int i7 = iArr[i6];
            iArr[i6] = (i7 & (-16777216)) | (((i7 & 255) * i) / 100) | (((((i7 >> 8) & 255) * i) / 100) << 8) | (((((i7 >> 16) & 255) * i) / 100) << 16);
        }
        int width2 = sourceImg.getWidth();
        int height = sourceImg.getHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, width2, height, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        int width3 = bitmapCreateBitmap.getWidth();
        int height2 = bitmapCreateBitmap.getHeight();
        float f2 = height2 / 2;
        if (width3 > height2) {
            i2 = (width3 - height2) / 2;
            i4 = height2;
            i3 = i2 + height2;
            f = f2;
            i5 = 0;
        } else if (height2 > width3) {
            i5 = (height2 - width3) / 2;
            f = width3 / 2;
            i3 = width3;
            i4 = i5 + width3;
            i2 = 0;
        } else {
            i2 = 0;
            i3 = width3;
            i4 = height2;
            f = f2;
            i5 = 0;
        }
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width3, height2, config);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap2, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap2);
        Paint paint = new Paint();
        Rect rect = new Rect(i2, i5, i3, i4);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCreateBitmap, rect, rect, paint);
        return bitmapCreateBitmap2;
    }
}
