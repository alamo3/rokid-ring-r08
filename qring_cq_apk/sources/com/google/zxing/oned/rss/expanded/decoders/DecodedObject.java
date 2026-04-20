package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes.dex */
abstract class DecodedObject {
    public final int a;

    public DecodedObject(int i) {
        this.a = i;
    }

    public final int getNewPosition() {
        return this.a;
    }
}
