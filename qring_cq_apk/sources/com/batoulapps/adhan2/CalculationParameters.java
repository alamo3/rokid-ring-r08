package com.batoulapps.adhan2;

import com.batoulapps.adhan2.model.Rounding;
import com.batoulapps.adhan2.model.Shafaq;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001:\u0001SBm\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0010\u0010)\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b+\u0010,Jv\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u0012HÆ\u0001¢\u0006\u0004\b-\u0010.J\u0010\u00100\u001a\u00020/HÖ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b2\u0010\u001fJ\u001a\u00105\u001a\u0002042\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b5\u00106R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b:\u00108\u001a\u0004\b;\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010\u001fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010#R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010%R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010'R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\bK\u0010I\u001a\u0004\bL\u0010'R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010*R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010,¨\u0006T"}, d2 = {"Lcom/batoulapps/adhan2/CalculationParameters;", "", "", "fajrAngle", "ishaAngle", "", "ishaInterval", "Lcom/batoulapps/adhan2/CalculationMethod;", "method", "Lcom/batoulapps/adhan2/Madhab;", "madhab", "Lcom/batoulapps/adhan2/HighLatitudeRule;", "highLatitudeRule", "Lcom/batoulapps/adhan2/PrayerAdjustments;", "prayerAdjustments", "methodAdjustments", "Lcom/batoulapps/adhan2/model/Rounding;", "rounding", "Lcom/batoulapps/adhan2/model/Shafaq;", "shafaq", "<init>", "(DDILcom/batoulapps/adhan2/CalculationMethod;Lcom/batoulapps/adhan2/Madhab;Lcom/batoulapps/adhan2/HighLatitudeRule;Lcom/batoulapps/adhan2/PrayerAdjustments;Lcom/batoulapps/adhan2/PrayerAdjustments;Lcom/batoulapps/adhan2/model/Rounding;Lcom/batoulapps/adhan2/model/Shafaq;)V", "Lcom/batoulapps/adhan2/Coordinates;", "coordinates", "Lcom/batoulapps/adhan2/CalculationParameters$NightPortions;", "nightPortions", "(Lcom/batoulapps/adhan2/Coordinates;)Lcom/batoulapps/adhan2/CalculationParameters$NightPortions;", "component1", "()D", "component2", "component3", "()I", "component4", "()Lcom/batoulapps/adhan2/CalculationMethod;", "component5", "()Lcom/batoulapps/adhan2/Madhab;", "component6", "()Lcom/batoulapps/adhan2/HighLatitudeRule;", "component7", "()Lcom/batoulapps/adhan2/PrayerAdjustments;", "component8", "component9", "()Lcom/batoulapps/adhan2/model/Rounding;", "component10", "()Lcom/batoulapps/adhan2/model/Shafaq;", "copy", "(DDILcom/batoulapps/adhan2/CalculationMethod;Lcom/batoulapps/adhan2/Madhab;Lcom/batoulapps/adhan2/HighLatitudeRule;Lcom/batoulapps/adhan2/PrayerAdjustments;Lcom/batoulapps/adhan2/PrayerAdjustments;Lcom/batoulapps/adhan2/model/Rounding;Lcom/batoulapps/adhan2/model/Shafaq;)Lcom/batoulapps/adhan2/CalculationParameters;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "getFajrAngle", "b", "getIshaAngle", "c", "I", "getIshaInterval", "d", "Lcom/batoulapps/adhan2/CalculationMethod;", "getMethod", "e", "Lcom/batoulapps/adhan2/Madhab;", "getMadhab", "f", "Lcom/batoulapps/adhan2/HighLatitudeRule;", "getHighLatitudeRule", "g", "Lcom/batoulapps/adhan2/PrayerAdjustments;", "getPrayerAdjustments", "h", "getMethodAdjustments", "i", "Lcom/batoulapps/adhan2/model/Rounding;", "getRounding", "j", "Lcom/batoulapps/adhan2/model/Shafaq;", "getShafaq", "NightPortions", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CalculationParameters {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final double fajrAngle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final double ishaAngle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int ishaInterval;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final CalculationMethod method;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Madhab madhab;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final HighLatitudeRule highLatitudeRule;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final PrayerAdjustments prayerAdjustments;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final PrayerAdjustments methodAdjustments;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Rounding rounding;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Shafaq shafaq;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/batoulapps/adhan2/CalculationParameters$NightPortions;", "", "", "fajr", "isha", "<init>", "(DD)V", "component1", "()D", "component2", "copy", "(DD)Lcom/batoulapps/adhan2/CalculationParameters$NightPortions;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "D", "getFajr", "b", "getIsha", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class NightPortions {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final double fajr;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final double isha;

        public NightPortions(double d, double d2) {
            this.fajr = d;
            this.isha = d2;
        }

        public static /* synthetic */ NightPortions copy$default(NightPortions nightPortions, double d, double d2, int i, Object obj) {
            if ((i & 1) != 0) {
                d = nightPortions.fajr;
            }
            if ((i & 2) != 0) {
                d2 = nightPortions.isha;
            }
            return nightPortions.copy(d, d2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final double getFajr() {
            return this.fajr;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final double getIsha() {
            return this.isha;
        }

        @NotNull
        public final NightPortions copy(double fajr, double isha) {
            return new NightPortions(fajr, isha);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NightPortions)) {
                return false;
            }
            NightPortions nightPortions = (NightPortions) other;
            return Double.compare(this.fajr, nightPortions.fajr) == 0 && Double.compare(this.isha, nightPortions.isha) == 0;
        }

        public final double getFajr() {
            return this.fajr;
        }

        public final double getIsha() {
            return this.isha;
        }

        public int hashCode() {
            return (Double.hashCode(this.fajr) * 31) + Double.hashCode(this.isha);
        }

        @NotNull
        public String toString() {
            return "NightPortions(fajr=" + this.fajr + ", isha=" + this.isha + ")";
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HighLatitudeRule.values().length];
            try {
                iArr[HighLatitudeRule.MIDDLE_OF_THE_NIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HighLatitudeRule.SEVENTH_OF_THE_NIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[HighLatitudeRule.TWILIGHT_ANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public CalculationParameters() {
        this(0.0d, 0.0d, 0, null, null, null, null, null, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getFajrAngle() {
        return this.fajrAngle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Shafaq getShafaq() {
        return this.shafaq;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getIshaAngle() {
        return this.ishaAngle;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIshaInterval() {
        return this.ishaInterval;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final CalculationMethod getMethod() {
        return this.method;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Madhab getMadhab() {
        return this.madhab;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final HighLatitudeRule getHighLatitudeRule() {
        return this.highLatitudeRule;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final PrayerAdjustments getPrayerAdjustments() {
        return this.prayerAdjustments;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final PrayerAdjustments getMethodAdjustments() {
        return this.methodAdjustments;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Rounding getRounding() {
        return this.rounding;
    }

    @NotNull
    public final CalculationParameters copy(double fajrAngle, double ishaAngle, int ishaInterval, @NotNull CalculationMethod method, @NotNull Madhab madhab, @Nullable HighLatitudeRule highLatitudeRule, @NotNull PrayerAdjustments prayerAdjustments, @NotNull PrayerAdjustments methodAdjustments, @NotNull Rounding rounding, @NotNull Shafaq shafaq) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(madhab, "madhab");
        Intrinsics.checkNotNullParameter(prayerAdjustments, "prayerAdjustments");
        Intrinsics.checkNotNullParameter(methodAdjustments, "methodAdjustments");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        Intrinsics.checkNotNullParameter(shafaq, "shafaq");
        return new CalculationParameters(fajrAngle, ishaAngle, ishaInterval, method, madhab, highLatitudeRule, prayerAdjustments, methodAdjustments, rounding, shafaq);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalculationParameters)) {
            return false;
        }
        CalculationParameters calculationParameters = (CalculationParameters) other;
        return Double.compare(this.fajrAngle, calculationParameters.fajrAngle) == 0 && Double.compare(this.ishaAngle, calculationParameters.ishaAngle) == 0 && this.ishaInterval == calculationParameters.ishaInterval && this.method == calculationParameters.method && this.madhab == calculationParameters.madhab && this.highLatitudeRule == calculationParameters.highLatitudeRule && Intrinsics.areEqual(this.prayerAdjustments, calculationParameters.prayerAdjustments) && Intrinsics.areEqual(this.methodAdjustments, calculationParameters.methodAdjustments) && this.rounding == calculationParameters.rounding && this.shafaq == calculationParameters.shafaq;
    }

    public final double getFajrAngle() {
        return this.fajrAngle;
    }

    @Nullable
    public final HighLatitudeRule getHighLatitudeRule() {
        return this.highLatitudeRule;
    }

    public final double getIshaAngle() {
        return this.ishaAngle;
    }

    public final int getIshaInterval() {
        return this.ishaInterval;
    }

    @NotNull
    public final Madhab getMadhab() {
        return this.madhab;
    }

    @NotNull
    public final CalculationMethod getMethod() {
        return this.method;
    }

    @NotNull
    public final PrayerAdjustments getMethodAdjustments() {
        return this.methodAdjustments;
    }

    @NotNull
    public final PrayerAdjustments getPrayerAdjustments() {
        return this.prayerAdjustments;
    }

    @NotNull
    public final Rounding getRounding() {
        return this.rounding;
    }

    @NotNull
    public final Shafaq getShafaq() {
        return this.shafaq;
    }

    public int hashCode() {
        int iHashCode = ((((((((Double.hashCode(this.fajrAngle) * 31) + Double.hashCode(this.ishaAngle)) * 31) + Integer.hashCode(this.ishaInterval)) * 31) + this.method.hashCode()) * 31) + this.madhab.hashCode()) * 31;
        HighLatitudeRule highLatitudeRule = this.highLatitudeRule;
        return ((((((((iHashCode + (highLatitudeRule == null ? 0 : highLatitudeRule.hashCode())) * 31) + this.prayerAdjustments.hashCode()) * 31) + this.methodAdjustments.hashCode()) * 31) + this.rounding.hashCode()) * 31) + this.shafaq.hashCode();
    }

    @NotNull
    public final NightPortions nightPortions(@NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        HighLatitudeRule highLatitudeRuleRecommendedFor = this.highLatitudeRule;
        if (highLatitudeRuleRecommendedFor == null) {
            highLatitudeRuleRecommendedFor = HighLatitudeRule.INSTANCE.recommendedFor(coordinates);
        }
        int i = WhenMappings.a[highLatitudeRuleRecommendedFor.ordinal()];
        if (i == 1) {
            return new NightPortions(0.5d, 0.5d);
        }
        if (i == 2) {
            return new NightPortions(0.14285714285714285d, 0.14285714285714285d);
        }
        if (i == 3) {
            return new NightPortions(this.fajrAngle / 60.0d, this.ishaAngle / 60.0d);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public String toString() {
        return "CalculationParameters(fajrAngle=" + this.fajrAngle + ", ishaAngle=" + this.ishaAngle + ", ishaInterval=" + this.ishaInterval + ", method=" + this.method + ", madhab=" + this.madhab + ", highLatitudeRule=" + this.highLatitudeRule + ", prayerAdjustments=" + this.prayerAdjustments + ", methodAdjustments=" + this.methodAdjustments + ", rounding=" + this.rounding + ", shafaq=" + this.shafaq + ")";
    }

    public CalculationParameters(double d, double d2, int i, @NotNull CalculationMethod method, @NotNull Madhab madhab, @Nullable HighLatitudeRule highLatitudeRule, @NotNull PrayerAdjustments prayerAdjustments, @NotNull PrayerAdjustments methodAdjustments, @NotNull Rounding rounding, @NotNull Shafaq shafaq) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(madhab, "madhab");
        Intrinsics.checkNotNullParameter(prayerAdjustments, "prayerAdjustments");
        Intrinsics.checkNotNullParameter(methodAdjustments, "methodAdjustments");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        Intrinsics.checkNotNullParameter(shafaq, "shafaq");
        this.fajrAngle = d;
        this.ishaAngle = d2;
        this.ishaInterval = i;
        this.method = method;
        this.madhab = madhab;
        this.highLatitudeRule = highLatitudeRule;
        this.prayerAdjustments = prayerAdjustments;
        this.methodAdjustments = methodAdjustments;
        this.rounding = rounding;
        this.shafaq = shafaq;
    }

    public /* synthetic */ CalculationParameters(double d, double d2, int i, CalculationMethod calculationMethod, Madhab madhab, HighLatitudeRule highLatitudeRule, PrayerAdjustments prayerAdjustments, PrayerAdjustments prayerAdjustments2, Rounding rounding, Shafaq shafaq, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0d : d, (i2 & 2) == 0 ? d2 : 0.0d, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? CalculationMethod.OTHER : calculationMethod, (i2 & 16) != 0 ? Madhab.SHAFI : madhab, (i2 & 32) != 0 ? null : highLatitudeRule, (i2 & 64) != 0 ? new PrayerAdjustments(0, 0, 0, 0, 0, 0, 63, null) : prayerAdjustments, (i2 & 128) != 0 ? new PrayerAdjustments(0, 0, 0, 0, 0, 0, 63, null) : prayerAdjustments2, (i2 & 256) != 0 ? Rounding.NEAREST : rounding, (i2 & 512) != 0 ? Shafaq.GENERAL : shafaq);
    }
}
