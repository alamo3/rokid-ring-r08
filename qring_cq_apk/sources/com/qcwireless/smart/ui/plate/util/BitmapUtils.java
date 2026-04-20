package com.qcwireless.smart.ui.plate.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class BitmapUtils {

    public static class CompressFileBean {
        public String a;
        public String b;
        public int c;
        public int d;
        public int e;
        public int f;

        public static class Builder {
            public String a;
            public String b;
            public int c = 1000;
            public int d = 80;
            public int e = 1000;
            public int f = 1000;

            public CompressFileBean build() {
                return new CompressFileBean(this);
            }

            public String getFileCompressed() {
                return this.b;
            }

            public String getFileSource() {
                return this.a;
            }

            public int getKb_max() {
                return this.c;
            }

            public int getQuality_max() {
                return this.d;
            }

            public int getReqHeight() {
                return this.f;
            }

            public int getReqWidth() {
                return this.e;
            }

            public Builder setFileCompressed(String str) {
                this.b = str;
                return this;
            }

            public Builder setFileSource(String str) {
                this.a = str;
                return this;
            }

            public Builder setKb_max(int i) {
                this.c = i;
                return this;
            }

            public Builder setQuality_max(int i) {
                this.d = i;
                return this;
            }

            public Builder setReqHeight(int i) {
                this.f = i;
                return this;
            }

            public Builder setReqWidth(int i) {
                this.e = i;
                return this;
            }
        }

        public int getKb_max() {
            return this.c;
        }

        public String getPathCompressed() {
            return this.b;
        }

        public String getPathSource() {
            return this.a;
        }

        public int getQuality_max() {
            return this.d;
        }

        public int getReqHeight() {
            return this.f;
        }

        public int getReqWidth() {
            return this.e;
        }

        private CompressFileBean(Builder builder) {
            this.c = 1000;
            this.d = 80;
            this.e = 1000;
            this.f = 1000;
            this.a = builder.getFileSource();
            this.b = builder.getFileCompressed();
            this.c = builder.getKb_max();
            this.d = builder.getQuality_max();
            this.e = builder.getReqWidth();
            this.f = builder.getReqHeight();
        }
    }

    public interface CompressFileCallback {
        void onCompressFileFailed(String str);

        void onCompressFileFinished(File file, Bitmap bitmap);
    }

    public static class CompressFileThread extends Thread {
        public Handler a = new Handler(Looper.getMainLooper());
        public CompressFileBean b;
        public CompressFileCallback c;

        public CompressFileThread(CompressFileBean compressFileBean, CompressFileCallback compressFileCallback) {
            this.b = compressFileBean;
            this.c = compressFileCallback;
        }

        private void runOnUiThread(Runnable runnable) {
            this.a.post(runnable);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            final Bitmap bitmapDecodeBitmapFromFilePath = BitmapUtils.decodeBitmapFromFilePath(this.b.getPathSource(), this.b.getReqWidth(), this.b.getReqHeight());
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = 80;
            bitmapDecodeBitmapFromFilePath.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
            while (byteArrayOutputStream.toByteArray().length / EqConstants.CodeIndex.REALTIME_EQ_2 > this.b.getKb_max() && i > this.b.getQuality_max()) {
                byteArrayOutputStream.reset();
                i -= 10;
                bitmapDecodeBitmapFromFilePath.compress(Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
            }
            try {
                final File fileCreateFile = BitmapUtils.createFile(this.b.getPathCompressed());
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateFile);
                fileOutputStream.write(byteArrayOutputStream.toByteArray());
                fileOutputStream.flush();
                fileOutputStream.close();
                byteArrayOutputStream.close();
                if (fileCreateFile == null || fileCreateFile.length() <= 0) {
                    return;
                }
                runOnUiThread(new Runnable() { // from class: com.qcwireless.smart.ui.plate.util.BitmapUtils.CompressFileThread.1
                    @Override // java.lang.Runnable
                    public void run() {
                        CompressFileThread.this.c.onCompressFileFinished(fileCreateFile, bitmapDecodeBitmapFromFilePath);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
                runOnUiThread(new Runnable() { // from class: com.qcwireless.smart.ui.plate.util.BitmapUtils.CompressFileThread.2
                    @Override // java.lang.Runnable
                    public void run() {
                        CompressFileThread.this.c.onCompressFileFailed("压缩图片文件失败" + e.getMessage());
                    }
                });
            }
        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 > i2 && i7 / i5 > i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static Object[] captureViewToBitmap(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        view.layout(0, 0, measuredWidth, measuredHeight);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_4444);
        view.draw(new Canvas(bitmapCreateBitmap));
        return new Object[]{bitmapCreateBitmap, Integer.valueOf(measuredWidth), Integer.valueOf(measuredHeight)};
    }

    public static Bitmap compressBitmap(Bitmap bitmap, int i, int i2) {
        return Bitmap.createScaledBitmap(bitmap, i, i2, true);
    }

    public static void compressFile(CompressFileBean compressFileBean, CompressFileCallback compressFileCallback) {
        new CompressFileThread(compressFileBean, compressFileCallback).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static File createFile(String str) throws IOException {
        File file = new File(str.substring(0, str.lastIndexOf(File.separator)));
        File file2 = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (!file2.exists()) {
            file2.createNewFile();
        }
        return file2;
    }

    public static Bitmap cropBitmap(Bitmap bitmap, float f) {
        int width = bitmap.getWidth();
        bitmap.getHeight();
        return Bitmap.createBitmap(bitmap, 0, 0, width, (int) (width * f), (Matrix) null, false);
    }

    public static Bitmap decodeBitmapFromFilePath(String str, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = calculateInSampleSize(options, i, i2);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static int getBitmapDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Bitmap rotateBitmapByDegree(Bitmap bitmap, int i) {
        Bitmap bitmapCreateBitmap;
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        } catch (OutOfMemoryError unused) {
            bitmapCreateBitmap = null;
        }
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = bitmap;
        }
        if (bitmap != bitmapCreateBitmap) {
            bitmap.recycle();
        }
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
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, false);
    }

    public static Bitmap captureViewToBitmap(View view, int i, int i2) {
        view.layout(0, 0, i, i2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_4444);
        view.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }
}
