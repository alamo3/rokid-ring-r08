package com.google.zxing.common.reedsolomon;

import com.realsil.sdk.bbpro.equalizer.EqConstants;

/* JADX INFO: loaded from: classes.dex */
public final class GenericGF {
    public static final GenericGF h = new GenericGF(4201, 4096, 1);
    public static final GenericGF i = new GenericGF(1033, EqConstants.CodeIndex.REALTIME_EQ_2, 1);
    public static final GenericGF j;
    public static final GenericGF k;
    public static final GenericGF l;
    public static final GenericGF m;
    public static final GenericGF n;
    public static final GenericGF o;
    public final int[] a;
    public final int[] b;
    public final GenericGFPoly c;
    public final GenericGFPoly d;
    public final int e;
    public final int f;
    public final int g;

    static {
        GenericGF genericGF = new GenericGF(67, 64, 1);
        j = genericGF;
        k = new GenericGF(19, 16, 1);
        l = new GenericGF(285, 256, 0);
        GenericGF genericGF2 = new GenericGF(301, 256, 1);
        m = genericGF2;
        n = genericGF2;
        o = genericGF;
    }

    public GenericGF(int i2, int i3, int i4) {
        this.f = i2;
        this.e = i3;
        this.g = i4;
        this.a = new int[i3];
        this.b = new int[i3];
        int i5 = 1;
        for (int i6 = 0; i6 < i3; i6++) {
            this.a[i6] = i5;
            i5 *= 2;
            if (i5 >= i3) {
                i5 = (i5 ^ i2) & (i3 - 1);
            }
        }
        for (int i7 = 0; i7 < i3 - 1; i7++) {
            this.b[this.a[i7]] = i7;
        }
        this.c = new GenericGFPoly(this, new int[]{0});
        this.d = new GenericGFPoly(this, new int[]{1});
    }

    public static int addOrSubtract(int i2, int i3) {
        return i2 ^ i3;
    }

    public GenericGFPoly buildMonomial(int i2, int i3) {
        if (i2 < 0) {
            throw new IllegalArgumentException();
        }
        if (i3 == 0) {
            return this.c;
        }
        int[] iArr = new int[i2 + 1];
        iArr[0] = i3;
        return new GenericGFPoly(this, iArr);
    }

    public int exp(int i2) {
        return this.a[i2];
    }

    public int getGeneratorBase() {
        return this.g;
    }

    public GenericGFPoly getOne() {
        return this.d;
    }

    public int getSize() {
        return this.e;
    }

    public GenericGFPoly getZero() {
        return this.c;
    }

    public int inverse(int i2) {
        if (i2 != 0) {
            return this.a[(this.e - this.b[i2]) - 1];
        }
        throw new ArithmeticException();
    }

    public int log(int i2) {
        if (i2 != 0) {
            return this.b[i2];
        }
        throw new IllegalArgumentException();
    }

    public int multiply(int i2, int i3) {
        if (i2 == 0 || i3 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i2] + iArr2[i3]) % (this.e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + this.e + ')';
    }
}
