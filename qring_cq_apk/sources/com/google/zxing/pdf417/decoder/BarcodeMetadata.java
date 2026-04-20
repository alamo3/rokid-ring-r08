package com.google.zxing.pdf417.decoder;

/* JADX INFO: loaded from: classes.dex */
final class BarcodeMetadata {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public BarcodeMetadata(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i4;
        this.c = i2;
        this.d = i3;
        this.e = i2 + i3;
    }

    public int getColumnCount() {
        return this.a;
    }

    public int getErrorCorrectionLevel() {
        return this.b;
    }

    public int getRowCount() {
        return this.e;
    }

    public int getRowCountLowerPart() {
        return this.d;
    }

    public int getRowCountUpperPart() {
        return this.c;
    }
}
