package com.google.zxing.pdf417.decoder.ec;

/* JADX INFO: loaded from: classes.dex */
public final class ModulusGF {
    public static final ModulusGF f = new ModulusGF(929, 3);
    public final int[] a;
    public final int[] b;
    public final ModulusPoly c;
    public final ModulusPoly d;
    public final int e;

    private ModulusGF(int i, int i2) {
        this.e = i;
        this.a = new int[i];
        this.b = new int[i];
        int i3 = 1;
        for (int i4 = 0; i4 < i; i4++) {
            this.a[i4] = i3;
            i3 = (i3 * i2) % i;
        }
        for (int i5 = 0; i5 < i - 1; i5++) {
            this.b[this.a[i5]] = i5;
        }
        this.c = new ModulusPoly(this, new int[]{0});
        this.d = new ModulusPoly(this, new int[]{1});
    }

    public int add(int i, int i2) {
        return (i + i2) % this.e;
    }

    public ModulusPoly buildMonomial(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        if (i2 == 0) {
            return this.c;
        }
        int[] iArr = new int[i + 1];
        iArr[0] = i2;
        return new ModulusPoly(this, iArr);
    }

    public int exp(int i) {
        return this.a[i];
    }

    public ModulusPoly getOne() {
        return this.d;
    }

    public int getSize() {
        return this.e;
    }

    public ModulusPoly getZero() {
        return this.c;
    }

    public int inverse(int i) {
        if (i != 0) {
            return this.a[(this.e - this.b[i]) - 1];
        }
        throw new ArithmeticException();
    }

    public int log(int i) {
        if (i != 0) {
            return this.b[i];
        }
        throw new IllegalArgumentException();
    }

    public int multiply(int i, int i2) {
        if (i == 0 || i2 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i] + iArr2[i2]) % (this.e - 1)];
    }

    public int subtract(int i, int i2) {
        int i3 = this.e;
        return ((i + i3) - i2) % i3;
    }
}
