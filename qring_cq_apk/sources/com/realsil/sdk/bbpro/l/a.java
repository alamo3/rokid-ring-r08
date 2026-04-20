package com.realsil.sdk.bbpro.l;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    public static byte a(int i, byte b) {
        if (i != 256 && i != 257) {
            if (b == 2) {
                return (byte) 1;
            }
            if (b != 3) {
                return b != 4 ? (byte) 0 : (byte) 3;
            }
            return (byte) 2;
        }
        if (b == 1) {
            return (byte) 1;
        }
        if (b == 2) {
            return (byte) 2;
        }
        if (b != 3) {
            return b != 4 ? (byte) 0 : (byte) 4;
        }
        return (byte) 3;
    }

    public static byte b(int i, byte b) {
        if (i != 256 && i != 257) {
            if (b == 1) {
                return (byte) 2;
            }
            if (b != 2) {
                return b != 3 ? (byte) 1 : (byte) 4;
            }
            return (byte) 3;
        }
        if (b == 1) {
            return (byte) 1;
        }
        if (b == 2) {
            return (byte) 2;
        }
        if (b != 3) {
            return b != 4 ? (byte) 0 : (byte) 4;
        }
        return (byte) 3;
    }
}
