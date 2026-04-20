package com.batoulapps.adhan2;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\fJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b \u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b$\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b(\u0010\f¨\u0006)"}, d2 = {"Lcom/batoulapps/adhan2/PrayerAdjustments;", "", "", "fajr", "sunrise", "dhuhr", "asr", "maghrib", "isha", "<init>", "(IIIIII)V", "component1", "()I", "component2", "component3", "component4", "component5", "component6", "copy", "(IIIIII)Lcom/batoulapps/adhan2/PrayerAdjustments;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getFajr", "b", "getSunrise", "c", "getDhuhr", "d", "getAsr", "e", "getMaghrib", "f", "getIsha", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PrayerAdjustments {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int fajr;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int sunrise;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int dhuhr;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int asr;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int maghrib;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int isha;

    public PrayerAdjustments() {
        this(0, 0, 0, 0, 0, 0, 63, null);
    }

    public static /* synthetic */ PrayerAdjustments copy$default(PrayerAdjustments prayerAdjustments, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = prayerAdjustments.fajr;
        }
        if ((i7 & 2) != 0) {
            i2 = prayerAdjustments.sunrise;
        }
        int i8 = i2;
        if ((i7 & 4) != 0) {
            i3 = prayerAdjustments.dhuhr;
        }
        int i9 = i3;
        if ((i7 & 8) != 0) {
            i4 = prayerAdjustments.asr;
        }
        int i10 = i4;
        if ((i7 & 16) != 0) {
            i5 = prayerAdjustments.maghrib;
        }
        int i11 = i5;
        if ((i7 & 32) != 0) {
            i6 = prayerAdjustments.isha;
        }
        return prayerAdjustments.copy(i, i8, i9, i10, i11, i6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getFajr() {
        return this.fajr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSunrise() {
        return this.sunrise;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDhuhr() {
        return this.dhuhr;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getAsr() {
        return this.asr;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaghrib() {
        return this.maghrib;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIsha() {
        return this.isha;
    }

    @NotNull
    public final PrayerAdjustments copy(int fajr, int sunrise, int dhuhr, int asr, int maghrib, int isha) {
        return new PrayerAdjustments(fajr, sunrise, dhuhr, asr, maghrib, isha);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrayerAdjustments)) {
            return false;
        }
        PrayerAdjustments prayerAdjustments = (PrayerAdjustments) other;
        return this.fajr == prayerAdjustments.fajr && this.sunrise == prayerAdjustments.sunrise && this.dhuhr == prayerAdjustments.dhuhr && this.asr == prayerAdjustments.asr && this.maghrib == prayerAdjustments.maghrib && this.isha == prayerAdjustments.isha;
    }

    public final int getAsr() {
        return this.asr;
    }

    public final int getDhuhr() {
        return this.dhuhr;
    }

    public final int getFajr() {
        return this.fajr;
    }

    public final int getIsha() {
        return this.isha;
    }

    public final int getMaghrib() {
        return this.maghrib;
    }

    public final int getSunrise() {
        return this.sunrise;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.fajr) * 31) + Integer.hashCode(this.sunrise)) * 31) + Integer.hashCode(this.dhuhr)) * 31) + Integer.hashCode(this.asr)) * 31) + Integer.hashCode(this.maghrib)) * 31) + Integer.hashCode(this.isha);
    }

    @NotNull
    public String toString() {
        return "PrayerAdjustments(fajr=" + this.fajr + ", sunrise=" + this.sunrise + ", dhuhr=" + this.dhuhr + ", asr=" + this.asr + ", maghrib=" + this.maghrib + ", isha=" + this.isha + ")";
    }

    public PrayerAdjustments(int i, int i2, int i3, int i4, int i5, int i6) {
        this.fajr = i;
        this.sunrise = i2;
        this.dhuhr = i3;
        this.asr = i4;
        this.maghrib = i5;
        this.isha = i6;
    }

    public /* synthetic */ PrayerAdjustments(int i, int i2, int i3, int i4, int i5, int i6, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, (i7 & 16) != 0 ? 0 : i5, (i7 & 32) != 0 ? 0 : i6);
    }
}
