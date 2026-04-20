package com.google.zxing.oned.rss;

/* JADX INFO: loaded from: classes.dex */
final class Pair extends DataCharacter {
    public final FinderPattern c;
    public int d;

    public Pair(int i, int i2, FinderPattern finderPattern) {
        super(i, i2);
        this.c = finderPattern;
    }

    public int getCount() {
        return this.d;
    }

    public FinderPattern getFinderPattern() {
        return this.c;
    }

    public void incrementCount() {
        this.d++;
    }
}
