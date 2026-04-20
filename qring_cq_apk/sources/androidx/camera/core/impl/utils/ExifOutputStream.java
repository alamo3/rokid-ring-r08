package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.ExifData;
import androidx.core.util.Preconditions;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ExifOutputStream extends FilterOutputStream {
    public static final byte[] g = "Exif\u0000\u0000".getBytes(ExifAttribute.e);
    public final ExifData a;
    public final byte[] b;
    public final ByteBuffer c;
    public int d;
    public int e;
    public int f;

    public static final class JpegHeader {
        private JpegHeader() {
        }

        public static boolean isSofMarker(short s) {
            return (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) ? false : true;
        }
    }

    public ExifOutputStream(@NonNull OutputStream outputStream, @NonNull ExifData exifData) {
        super(new BufferedOutputStream(outputStream, ArrayPool.STANDARD_BUFFER_SIZE_BYTES));
        this.b = new byte[1];
        this.c = ByteBuffer.allocate(4);
        this.d = 0;
        this.a = exifData;
    }

    private int requestByteToBuffer(int i, byte[] bArr, int i2, int i3) {
        int iMin = Math.min(i3, i - this.c.position());
        this.c.put(bArr, i2, iMin);
        return iMin;
    }

    private void writeExifSegment(@NonNull ByteOrderedDataOutputStream byteOrderedDataOutputStream) throws IOException {
        ExifTag[][] exifTagArr = ExifData.i;
        int[] iArr = new int[exifTagArr.length];
        int[] iArr2 = new int[exifTagArr.length];
        for (ExifTag exifTag : ExifData.g) {
            for (int i = 0; i < ExifData.i.length; i++) {
                this.a.getAttributes(i).remove(exifTag.b);
            }
        }
        if (!this.a.getAttributes(1).isEmpty()) {
            this.a.getAttributes(0).put(ExifData.g[1].b, ExifAttribute.createULong(0L, this.a.getByteOrder()));
        }
        if (!this.a.getAttributes(2).isEmpty()) {
            this.a.getAttributes(0).put(ExifData.g[2].b, ExifAttribute.createULong(0L, this.a.getByteOrder()));
        }
        if (!this.a.getAttributes(3).isEmpty()) {
            this.a.getAttributes(1).put(ExifData.g[3].b, ExifAttribute.createULong(0L, this.a.getByteOrder()));
        }
        for (int i2 = 0; i2 < ExifData.i.length; i2++) {
            Iterator<Map.Entry<String, ExifAttribute>> it = this.a.getAttributes(i2).entrySet().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int size = it.next().getValue().size();
                if (size > 4) {
                    i3 += size;
                }
            }
            iArr2[i2] = iArr2[i2] + i3;
        }
        int size2 = 8;
        for (int i4 = 0; i4 < ExifData.i.length; i4++) {
            if (!this.a.getAttributes(i4).isEmpty()) {
                iArr[i4] = size2;
                size2 += (this.a.getAttributes(i4).size() * 12) + 6 + iArr2[i4];
            }
        }
        int i5 = size2 + 8;
        if (!this.a.getAttributes(1).isEmpty()) {
            this.a.getAttributes(0).put(ExifData.g[1].b, ExifAttribute.createULong(iArr[1], this.a.getByteOrder()));
        }
        if (!this.a.getAttributes(2).isEmpty()) {
            this.a.getAttributes(0).put(ExifData.g[2].b, ExifAttribute.createULong(iArr[2], this.a.getByteOrder()));
        }
        if (!this.a.getAttributes(3).isEmpty()) {
            this.a.getAttributes(1).put(ExifData.g[3].b, ExifAttribute.createULong(iArr[3], this.a.getByteOrder()));
        }
        byteOrderedDataOutputStream.writeUnsignedShort(i5);
        byteOrderedDataOutputStream.write(g);
        byteOrderedDataOutputStream.writeShort(this.a.getByteOrder() == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        byteOrderedDataOutputStream.setByteOrder(this.a.getByteOrder());
        byteOrderedDataOutputStream.writeUnsignedShort(42);
        byteOrderedDataOutputStream.writeUnsignedInt(8L);
        for (int i6 = 0; i6 < ExifData.i.length; i6++) {
            if (!this.a.getAttributes(i6).isEmpty()) {
                byteOrderedDataOutputStream.writeUnsignedShort(this.a.getAttributes(i6).size());
                int size3 = iArr[i6] + 2 + (this.a.getAttributes(i6).size() * 12) + 4;
                for (Map.Entry<String, ExifAttribute> entry : this.a.getAttributes(i6).entrySet()) {
                    int i7 = ((ExifTag) Preconditions.checkNotNull((ExifTag) ((HashMap) ExifData.Builder.f.get(i6)).get(entry.getKey()), "Tag not supported: " + entry.getKey() + ". Tag needs to be ported from ExifInterface to ExifData.")).a;
                    ExifAttribute value = entry.getValue();
                    int size4 = value.size();
                    byteOrderedDataOutputStream.writeUnsignedShort(i7);
                    byteOrderedDataOutputStream.writeUnsignedShort(value.a);
                    byteOrderedDataOutputStream.writeInt(value.b);
                    if (size4 > 4) {
                        byteOrderedDataOutputStream.writeUnsignedInt(size3);
                        size3 += size4;
                    } else {
                        byteOrderedDataOutputStream.write(value.d);
                        if (size4 < 4) {
                            while (size4 < 4) {
                                byteOrderedDataOutputStream.writeByte(0);
                                size4++;
                            }
                        }
                    }
                }
                byteOrderedDataOutputStream.writeUnsignedInt(0L);
                Iterator<Map.Entry<String, ExifAttribute>> it2 = this.a.getAttributes(i6).entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().d;
                    if (bArr.length > 4) {
                        byteOrderedDataOutputStream.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        byteOrderedDataOutputStream.setByteOrder(ByteOrder.BIG_ENDIAN);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0106, code lost:
    
        if (r9 <= 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0108, code lost:
    
        ((java.io.FilterOutputStream) r6).out.write(r7, r8, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:?, code lost:
    
        return;
     */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void write(@androidx.annotation.NonNull byte[] r7, int r8, int r9) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.utils.ExifOutputStream.write(byte[], int, int):void");
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.b;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(@NonNull byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
