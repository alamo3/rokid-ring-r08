package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class LongRational {
    public final long a;
    public final long b;

    public LongRational(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public long getDenominator() {
        return this.b;
    }

    public long getNumerator() {
        return this.a;
    }

    public double toDouble() {
        return this.a / this.b;
    }

    @NonNull
    public String toString() {
        return this.a + "/" + this.b;
    }

    public LongRational(double d) {
        this((long) (d * 10000.0d), 10000L);
    }
}
