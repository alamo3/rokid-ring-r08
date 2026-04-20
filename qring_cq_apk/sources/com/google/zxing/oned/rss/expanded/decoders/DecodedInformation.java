package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes.dex */
final class DecodedInformation extends DecodedObject {
    public final String b;
    public final int c;
    public final boolean d;

    public DecodedInformation(int i, String str) {
        super(i);
        this.b = str;
        this.d = false;
        this.c = 0;
    }

    public String getNewString() {
        return this.b;
    }

    public int getRemainingValue() {
        return this.c;
    }

    public boolean isRemaining() {
        return this.d;
    }

    public DecodedInformation(int i, String str, int i2) {
        super(i);
        this.d = true;
        this.c = i2;
        this.b = str;
    }
}
