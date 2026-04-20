package com.realsil.sdk.bbpro.equalizer;

import com.realsil.sdk.core.logger.ZLogger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class c {
    public int a;
    public int b;
    public boolean c;
    public byte d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;

    public c(int i, boolean z, int i2, int i3) {
        this.q = 1;
        this.r = 1;
        this.s = 0;
        this.u = 0;
        this.g = i;
        this.c = z;
        this.a = i2;
        this.b = i3;
    }

    public static c a(int i, byte[] bArr) {
        return i >= 768 ? c(bArr) : i >= 512 ? b(bArr) : a(bArr);
    }

    public static c b(byte[] bArr) {
        int i;
        short s;
        if (bArr == null || bArr.length < 20) {
            ZLogger.v("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b = byteBufferWrap.get();
        int i2 = byteBufferWrap.get() & 255;
        int i3 = byteBufferWrap.get() & 255;
        short s2 = byteBufferWrap.getShort();
        short s3 = byteBufferWrap.getShort();
        short s4 = byteBufferWrap.getShort();
        short s5 = byteBufferWrap.getShort();
        byte b2 = byteBufferWrap.get();
        short s6 = byteBufferWrap.getShort();
        int i4 = byteBufferWrap.get() & 255;
        int i5 = byteBufferWrap.get() & 255;
        int i6 = byteBufferWrap.get() & 255;
        int i7 = byteBufferWrap.get() & 255;
        int i8 = byteBufferWrap.get() & 255;
        int i9 = byteBufferWrap.get() & 255;
        if (bArr.length >= 23) {
            s = byteBufferWrap.getShort();
            i = byteBufferWrap.get() & 255;
        } else {
            i = 0;
            s = 1;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        while (i12 < 16) {
            int i16 = i8;
            if (((s2 >> i12) & 1) == 1) {
                i10++;
            }
            if (((s3 >> i12) & 1) == 1) {
                i11++;
            }
            if (((s5 >> i12) & 1) == 1) {
                i13++;
            }
            if (((s >> i12) & 1) == 1) {
                i14++;
            }
            if (((s4 >> i12) & 1) == 1) {
                i15++;
            }
            i12++;
            i8 = i16;
        }
        return new c(b == 1, b2, s6, i2, i4, i10, s2, i5, i11, s3, i6, i13, s5, i7, i14, s, i, i3, i8, i15, s4, i9);
    }

    public static c c(byte[] bArr) {
        short s;
        int i;
        if (bArr == null || bArr.length < 20) {
            ZLogger.v("invalid packet");
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        byte b = byteBufferWrap.get();
        int i2 = byteBufferWrap.get() & 255;
        int i3 = byteBufferWrap.get() & 255;
        short s2 = byteBufferWrap.getShort();
        short s3 = byteBufferWrap.getShort();
        short s4 = byteBufferWrap.getShort();
        short s5 = byteBufferWrap.getShort();
        byteBufferWrap.get();
        byteBufferWrap.getShort();
        int i4 = byteBufferWrap.get() & 255;
        int i5 = byteBufferWrap.get() & 255;
        int i6 = byteBufferWrap.get() & 255;
        int i7 = byteBufferWrap.get() & 255;
        int i8 = byteBufferWrap.get() & 255;
        int i9 = byteBufferWrap.get() & 255;
        if (bArr.length >= 23) {
            s = byteBufferWrap.getShort();
            i = byteBufferWrap.get() & 255;
        } else {
            s = 1;
            i = 0;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < 16; i15++) {
            if (((s2 >> i15) & 1) == 1) {
                i10++;
            }
            if (((s3 >> i15) & 1) == 1) {
                i11++;
            }
            if (((s5 >> i15) & 1) == 1) {
                i12++;
            }
            if (((s >> i15) & 1) == 1) {
                i13++;
            }
            if (((s4 >> i15) & 1) == 1) {
                i14++;
            }
        }
        return new c(b == 1, (byte) 3, 3, i2, i4, i10, s2, i5, i11, s3, i6, i12, s5, i7, i13, s, i, i3, i8, i14, s4, i9);
    }

    public String toString() {
        return String.format(Locale.US, "EqBasicInfo{spkActiveMode=%d, state=%b, entryNumber=%d, activeIndex=%d}", Integer.valueOf(this.g), Boolean.valueOf(this.c), Integer.valueOf(this.a), Integer.valueOf(this.b));
    }

    public static c a(byte[] bArr) {
        if (bArr != null && bArr.length >= 4) {
            int i = bArr[0] & 255;
            byte b = bArr[1];
            return new c(i, b == 1, bArr[2] & 255, bArr[3] & 255);
        }
        ZLogger.v("invalid packet");
        return null;
    }

    public c(boolean z, byte b, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        this.c = z;
        this.d = b;
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        this.i = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
        this.n = i10;
        this.o = i11;
        this.p = i12;
        this.q = i13;
        this.r = i14;
        this.s = i15;
        this.t = i16;
        this.u = i17;
        this.v = i18;
        this.w = i19;
        this.x = i20;
    }
}
