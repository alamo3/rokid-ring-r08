package com.qcwireless.smart.ui.plate.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.Log;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ImageUtils {
    public static int calculateInSampleSize(int i, int i2, int i3, int i4) {
        if (i <= i4 && i2 <= i3) {
            return 1;
        }
        int iRound = Math.round(i / i4);
        int iRound2 = Math.round(i2 / i3);
        return iRound < iRound2 ? iRound : iRound2;
    }

    private static int clamp(int i) {
        if (i > 255) {
            return 255;
        }
        if (i < 0) {
            return 0;
        }
        return i;
    }

    public static byte[] getRgb565ByteArray(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Log.i("Jxr35", "图片大小 -> width: " + width + ", height: " + height);
        if (width != i || height != i2) {
            bitmap = scaleBitmap(bitmap, i, i2);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int i3 = 4;
        byte[] bArr = new byte[(bArrArray.length / 2) + 4];
        System.arraycopy(DataTransferUtils.shortToBytes((short) i), 0, bArr, 0, 2);
        System.arraycopy(DataTransferUtils.shortToBytes((short) i2), 0, bArr, 2, 2);
        int length = bArrArray.length;
        for (int i4 = 0; i4 < length; i4 += 4) {
            int i5 = (((bArrArray[i4] & 255) >>> 3) << 11) | (((bArrArray[i4 + 1] & 255) >>> 2) << 5) | ((bArrArray[i4 + 2] & 255) >>> 3);
            int i6 = i3 + 1;
            bArr[i3] = (byte) (i5 & 255);
            i3 += 2;
            bArr[i6] = (byte) ((i5 >> 8) & 255);
        }
        return bArr;
    }

    public static byte[] getRgb565ByteArrayAlbum(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Log.i("Jxr35", "图片大小 -> width: " + width + ", height: " + height);
        if (width != i || height != i2) {
            float f = (i * 1.0f) / width;
            float f2 = (i2 * 1.0f) / height;
            bitmap = f < f2 ? scaleBitmap(bitmap, f) : scaleBitmap(bitmap, f2);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmap.getByteCount());
        bitmap.copyPixelsToBuffer(byteBufferAllocate);
        byte[] bArrArray = byteBufferAllocate.array();
        int i3 = 4;
        byte[] bArr = new byte[(bArrArray.length / 2) + 4];
        System.arraycopy(DataTransferUtils.shortToBytes((short) i), 0, bArr, 0, 2);
        System.arraycopy(DataTransferUtils.shortToBytes((short) i2), 0, bArr, 2, 2);
        int length = bArrArray.length;
        for (int i4 = 0; i4 < length; i4 += 4) {
            int i5 = (((bArrArray[i4] & 255) >>> 3) << 11) | (((bArrArray[i4 + 1] & 255) >>> 2) << 5) | ((bArrArray[i4 + 2] & 255) >>> 3);
            int i6 = i3 + 1;
            bArr[i3] = (byte) ((i5 >> 8) & 255);
            i3 += 2;
            bArr[i6] = (byte) (i5 & 255);
        }
        return bArr;
    }

    public static Bitmap getTransparentBitmap(Bitmap bitmap, int i) {
        int width = bitmap.getWidth() * bitmap.getHeight();
        int[] iArr = new int[width];
        if (i > 90) {
            i = 90;
        }
        bitmap.getPixels(iArr, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
        for (int i2 = 0; i2 < width; i2++) {
            int i3 = iArr[i2];
            iArr[i2] = (i3 & (-16777216)) | (((i3 & 255) * i) / 100) | (((((i3 >> 8) & 255) * i) / 100) << 8) | (((((i3 >> 16) & 255) * i) / 100) << 16);
        }
        return Bitmap.createBitmap(iArr, bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
    }

    public static void saveImage(String str, Bitmap bitmap) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream2 = new FileOutputStream(str);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream2);
                        fileOutputStream2.close();
                    } catch (Exception e) {
                        e = e;
                        fileOutputStream = fileOutputStream2;
                        e.printStackTrace();
                        if (fileOutputStream == null) {
                        } else {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public static Bitmap scaleAndCropImage(String str, int i, int i2) {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str);
        float width = bitmapDecodeFile.getWidth();
        float height = bitmapDecodeFile.getHeight();
        float fMax = Math.max(i / width, i2 / height);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeFile, (int) (width * fMax), (int) (height * fMax), true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int width2 = (bitmapCreateScaledBitmap.getWidth() - i) / 2;
        int height2 = (bitmapCreateScaledBitmap.getHeight() - i2) / 2;
        canvas.drawBitmap(bitmapCreateScaledBitmap, new Rect(width2, height2, width2 + i, height2 + i2), new Rect(0, 0, i, i2), (Paint) null);
        return bitmapCreateBitmap;
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        Log.i("Jxr35", "放大后图片大小-> width: " + bitmapCreateBitmap.getWidth() + ", height: " + bitmapCreateBitmap.getHeight());
        return bitmapCreateBitmap;
    }

    public static Bitmap scaleBitmap(Bitmap bitmap, float f) {
        if (bitmap == null) {
            return null;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.preScale(f, f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
        Log.i("Jxr35", "处理后图片大小-> width: " + bitmapCreateBitmap.getWidth() + ", height: " + bitmapCreateBitmap.getHeight());
        if (bitmapCreateBitmap.equals(bitmap)) {
            return bitmapCreateBitmap;
        }
        bitmap.recycle();
        return bitmapCreateBitmap;
    }
}
