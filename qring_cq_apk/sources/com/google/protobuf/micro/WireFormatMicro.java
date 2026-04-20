package com.google.protobuf.micro;

/* JADX INFO: loaded from: classes.dex */
public final class WireFormatMicro {
    public static final int a = makeTag(1, 3);
    public static final int b = makeTag(1, 4);
    public static final int c = makeTag(2, 0);
    public static final int d = makeTag(3, 2);

    private WireFormatMicro() {
    }

    public static int getTagFieldNumber(int i) {
        return i >>> 3;
    }

    public static int getTagWireType(int i) {
        return i & 7;
    }

    public static int makeTag(int i, int i2) {
        return (i << 3) | i2;
    }
}
