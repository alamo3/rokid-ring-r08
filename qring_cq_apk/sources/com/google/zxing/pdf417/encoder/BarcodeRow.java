package com.google.zxing.pdf417.encoder;

/* JADX INFO: loaded from: classes.dex */
final class BarcodeRow {
    public final byte[] a;
    public int b = 0;

    public BarcodeRow(int i) {
        this.a = new byte[i];
    }

    public void addBar(boolean z, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.b;
            this.b = i3 + 1;
            set(i3, z);
        }
    }

    public byte[] getScaledRow(int i) {
        int length = this.a.length * i;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            bArr[i2] = this.a[i2 / i];
        }
        return bArr;
    }

    public void set(int i, byte b) {
        this.a[i] = b;
    }

    private void set(int i, boolean z) {
        this.a[i] = z ? (byte) 1 : (byte) 0;
    }
}
