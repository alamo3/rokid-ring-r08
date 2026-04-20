package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes.dex */
final class DecodedChar extends DecodedObject {
    public final char b;

    public DecodedChar(int i, char c) {
        super(i);
        this.b = c;
    }

    public char getValue() {
        return this.b;
    }

    public boolean isFNC1() {
        return this.b == '$';
    }
}
