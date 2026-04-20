package com.google.zxing.oned.rss.expanded.decoders;

import com.google.zxing.FormatException;

/* JADX INFO: loaded from: classes.dex */
final class DecodedNumeric extends DecodedObject {
    public final int b;
    public final int c;

    public DecodedNumeric(int i, int i2, int i3) throws FormatException {
        super(i);
        if (i2 < 0 || i2 > 10 || i3 < 0 || i3 > 10) {
            throw FormatException.getFormatInstance();
        }
        this.b = i2;
        this.c = i3;
    }

    public int getFirstDigit() {
        return this.b;
    }

    public int getSecondDigit() {
        return this.c;
    }

    public int getValue() {
        return (this.b * 10) + this.c;
    }

    public boolean isFirstDigitFNC1() {
        return this.b == 10;
    }

    public boolean isSecondDigitFNC1() {
        return this.c == 10;
    }
}
