package androidx.camera.core;

import android.graphics.Bitmap;
import android.util.Size;
import androidx.annotation.NonNull;
import androidx.camera.core.ImageProxy;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
final class ImageProxyDownsampler {

    public enum DownsamplingMethod {
        NEAREST_NEIGHBOR,
        AVERAGING
    }

    public static final class ForwardingImageProxyImpl extends ForwardingImageProxy {
        public final ImageProxy.PlaneProxy[] d;
        public final int e;
        public final int f;

        public ForwardingImageProxyImpl(ImageProxy imageProxy, ImageProxy.PlaneProxy[] planeProxyArr, int i, int i2) {
            super(imageProxy);
            this.d = planeProxyArr;
            this.e = i;
            this.f = i2;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public int getHeight() {
            return this.f;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        @NonNull
        public ImageProxy.PlaneProxy[] getPlanes() {
            return this.d;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        public int getWidth() {
            return this.e;
        }

        @Override // androidx.camera.core.ForwardingImageProxy, androidx.camera.core.ImageProxy
        @NonNull
        public /* bridge */ /* synthetic */ Bitmap toBitmap() {
            return super.toBitmap();
        }
    }

    private ImageProxyDownsampler() {
    }

    private static ImageProxy.PlaneProxy createPlaneProxy(int i, int i2, byte[] bArr) {
        return new ImageProxy.PlaneProxy(bArr, i, i2) { // from class: androidx.camera.core.ImageProxyDownsampler.1
            public final ByteBuffer a;
            public final /* synthetic */ byte[] b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            {
                this.b = bArr;
                this.c = i;
                this.d = i2;
                this.a = ByteBuffer.wrap(bArr);
            }

            @Override // androidx.camera.core.ImageProxy.PlaneProxy
            @NonNull
            public ByteBuffer getBuffer() {
                return this.a;
            }

            @Override // androidx.camera.core.ImageProxy.PlaneProxy
            public int getPixelStride() {
                return this.d;
            }

            @Override // androidx.camera.core.ImageProxy.PlaneProxy
            public int getRowStride() {
                return this.c;
            }
        };
    }

    public static ForwardingImageProxy downsample(ImageProxy imageProxy, int i, int i2, DownsamplingMethod downsamplingMethod) {
        int i3;
        byte[] bArr;
        if (imageProxy.getFormat() != 35) {
            throw new UnsupportedOperationException("Only YUV_420_888 format is currently supported.");
        }
        if (imageProxy.getWidth() < i || imageProxy.getHeight() < i2) {
            throw new IllegalArgumentException("Downsampled dimension " + new Size(i, i2) + " is not <= original dimension " + new Size(imageProxy.getWidth(), imageProxy.getHeight()) + ".");
        }
        if (imageProxy.getWidth() == i && imageProxy.getHeight() == i2) {
            return new ForwardingImageProxyImpl(imageProxy, imageProxy.getPlanes(), i, i2);
        }
        int[] iArr = {imageProxy.getWidth(), imageProxy.getWidth() / 2, imageProxy.getWidth() / 2};
        int[] iArr2 = {imageProxy.getHeight(), imageProxy.getHeight() / 2, imageProxy.getHeight() / 2};
        int i4 = i / 2;
        int[] iArr3 = {i, i4, i4};
        int i5 = i2 / 2;
        int[] iArr4 = {i2, i5, i5};
        ImageProxy.PlaneProxy[] planeProxyArr = new ImageProxy.PlaneProxy[3];
        int i6 = 0;
        for (int i7 = 3; i6 < i7; i7 = 3) {
            ImageProxy.PlaneProxy planeProxy = imageProxy.getPlanes()[i6];
            ByteBuffer buffer = planeProxy.getBuffer();
            byte[] bArr2 = new byte[iArr3[i6] * iArr4[i6]];
            int iOrdinal = downsamplingMethod.ordinal();
            if (iOrdinal == 0) {
                i3 = 1;
                bArr = bArr2;
                resizeNearestNeighbor(buffer, iArr[i6], planeProxy.getPixelStride(), planeProxy.getRowStride(), iArr2[i6], bArr, iArr3[i6], iArr4[i6]);
            } else if (iOrdinal != 1) {
                i3 = 1;
                bArr = bArr2;
            } else {
                i3 = 1;
                resizeAveraging(buffer, iArr[i6], planeProxy.getPixelStride(), planeProxy.getRowStride(), iArr2[i6], bArr2, iArr3[i6], iArr4[i6]);
                bArr = bArr2;
            }
            planeProxyArr[i6] = createPlaneProxy(iArr3[i6], i3, bArr);
            i6++;
        }
        return new ForwardingImageProxyImpl(imageProxy, planeProxyArr, i, i2);
    }

    private static void resizeAveraging(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        float f = i / i5;
        float f2 = i4 / i6;
        byte[] bArr2 = new byte[i3];
        byte[] bArr3 = new byte[i3];
        int[] iArr = new int[i5];
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            iArr[i8] = ((int) (i8 * f)) * i2;
        }
        synchronized (byteBuffer) {
            try {
                byteBuffer.rewind();
                int i9 = 0;
                while (i9 < i6) {
                    int i10 = (int) (i9 * f2);
                    int i11 = i4 - 1;
                    int iMin = Math.min(i10, i11) * i3;
                    int iMin2 = Math.min(i10 + 1, i11) * i3;
                    int i12 = i9 * i5;
                    byteBuffer.position(iMin);
                    byteBuffer.get(bArr2, i7, Math.min(i3, byteBuffer.remaining()));
                    byteBuffer.position(iMin2);
                    byteBuffer.get(bArr3, i7, Math.min(i3, byteBuffer.remaining()));
                    for (int i13 = i7; i13 < i5; i13++) {
                        int i14 = iArr[i13];
                        bArr[i12 + i13] = (byte) ((((((bArr2[i14] & 255) + (bArr2[i14 + i2] & 255)) + (bArr3[i14] & 255)) + (bArr3[i14 + i2] & 255)) / 4) & 255);
                    }
                    i9++;
                    i7 = 0;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void resizeNearestNeighbor(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, byte[] bArr, int i5, int i6) {
        float f = i / i5;
        float f2 = i4 / i6;
        byte[] bArr2 = new byte[i3];
        int[] iArr = new int[i5];
        for (int i7 = 0; i7 < i5; i7++) {
            iArr[i7] = ((int) (i7 * f)) * i2;
        }
        synchronized (byteBuffer) {
            try {
                byteBuffer.rewind();
                for (int i8 = 0; i8 < i6; i8++) {
                    int i9 = i8 * i5;
                    byteBuffer.position(Math.min((int) (i8 * f2), i4 - 1) * i3);
                    byteBuffer.get(bArr2, 0, Math.min(i3, byteBuffer.remaining()));
                    for (int i10 = 0; i10 < i5; i10++) {
                        bArr[i9 + i10] = bArr2[iArr[i10]];
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
