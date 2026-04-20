package com.realsil.sdk.bbpro.e;

import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public boolean a;
    public int b;
    public int c;
    public int d;

    public a(boolean z, int i, int i2, int i3) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public static a a(byte[] bArr) {
        int i;
        int i2;
        int length = bArr != null ? bArr.length : 0;
        if (length < 1) {
            return null;
        }
        boolean z = bArr[0] == 1;
        int i3 = length >= 3 ? ((bArr[2] << 8) | (bArr[1] & 255)) & 65535 : 0;
        if (length >= 5) {
            i = bArr[3] & 255;
            i2 = bArr[4] & 255;
        } else {
            i = -1;
            i2 = -1;
        }
        return new a(z, i3, i, i2);
    }

    public String toString() {
        return "LowLatencyInfo{" + String.format(Locale.US, "\n\tenabled=%b, latencyValue=%d, maxLatencyLevel=%d, currentLatencyLevel=%d }", Boolean.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d)) + "\n}";
    }
}
