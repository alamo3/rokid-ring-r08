package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes.dex */
final class Codeword {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public int e = -1;

    public Codeword(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public int getBucket() {
        return this.c;
    }

    public int getEndX() {
        return this.b;
    }

    public int getRowNumber() {
        return this.e;
    }

    public int getStartX() {
        return this.a;
    }

    public int getValue() {
        return this.d;
    }

    public int getWidth() {
        return this.b - this.a;
    }

    public boolean hasValidRowNumber() {
        return isValidRowNumber(this.e);
    }

    public boolean isValidRowNumber(int i) {
        return i != -1 && this.c == (i % 3) * 3;
    }

    public void setRowNumber(int i) {
        this.e = i;
    }

    public void setRowNumberAsRowIndicatorColumn() {
        this.e = ((this.d / 30) * 3) + (this.c / 3);
    }

    public String toString() {
        return this.e + "|" + this.d;
    }
}
