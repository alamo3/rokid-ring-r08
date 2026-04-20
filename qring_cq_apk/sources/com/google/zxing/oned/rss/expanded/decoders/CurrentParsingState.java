package com.google.zxing.oned.rss.expanded.decoders;

/* JADX INFO: loaded from: classes.dex */
final class CurrentParsingState {
    public int a = 0;
    public State b = State.NUMERIC;

    public enum State {
        NUMERIC,
        ALPHA,
        ISO_IEC_646
    }

    public int getPosition() {
        return this.a;
    }

    public void incrementPosition(int i) {
        this.a += i;
    }

    public boolean isAlpha() {
        return this.b == State.ALPHA;
    }

    public boolean isIsoIec646() {
        return this.b == State.ISO_IEC_646;
    }

    public boolean isNumeric() {
        return this.b == State.NUMERIC;
    }

    public void setAlpha() {
        this.b = State.ALPHA;
    }

    public void setIsoIec646() {
        this.b = State.ISO_IEC_646;
    }

    public void setNumeric() {
        this.b = State.NUMERIC;
    }

    public void setPosition(int i) {
        this.a = i;
    }
}
