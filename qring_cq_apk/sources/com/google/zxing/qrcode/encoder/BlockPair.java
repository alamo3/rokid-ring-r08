package com.google.zxing.qrcode.encoder;

/* JADX INFO: loaded from: classes.dex */
final class BlockPair {
    public final byte[] a;
    public final byte[] b;

    public BlockPair(byte[] bArr, byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }

    public byte[] getDataBytes() {
        return this.a;
    }

    public byte[] getErrorCorrectionBytes() {
        return this.b;
    }
}
