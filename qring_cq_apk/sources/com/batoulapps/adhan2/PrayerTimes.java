package com.batoulapps.adhan2;

import com.batoulapps.adhan2.CalculationParameters;
import com.batoulapps.adhan2.data.CalendarUtil;
import com.batoulapps.adhan2.data.DateComponents;
import com.batoulapps.adhan2.data.TimeComponents;
import com.batoulapps.adhan2.internal.SolarTime;
import com.batoulapps.adhan2.model.Shafaq;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b$\b\u0086\b\u0018\u0000 F2\u00020\u0001:\u0001GB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\f*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ.\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010'\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u001eR\u0017\u00106\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u00109\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b8\u00105R\u0017\u0010<\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b:\u00103\u001a\u0004\b;\u00105R\u0017\u0010?\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b=\u00103\u001a\u0004\b>\u00105R\u0017\u0010B\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b@\u00103\u001a\u0004\bA\u00105R\u0017\u0010E\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bC\u00103\u001a\u0004\bD\u00105¨\u0006H"}, d2 = {"Lcom/batoulapps/adhan2/PrayerTimes;", "", "Lcom/batoulapps/adhan2/Coordinates;", "coordinates", "Lcom/batoulapps/adhan2/data/DateComponents;", "dateComponents", "Lcom/batoulapps/adhan2/CalculationParameters;", "calculationParameters", "<init>", "(Lcom/batoulapps/adhan2/Coordinates;Lcom/batoulapps/adhan2/data/DateComponents;Lcom/batoulapps/adhan2/CalculationParameters;)V", "Lkotlinx/datetime/LocalDateTime;", "other", "", "before", "(Lkotlinx/datetime/LocalDateTime;Lkotlinx/datetime/LocalDateTime;)Z", "after", "Lkotlinx/datetime/Instant;", "instant", "Lcom/batoulapps/adhan2/Prayer;", "currentPrayer", "(Lkotlinx/datetime/Instant;)Lcom/batoulapps/adhan2/Prayer;", "nextPrayer", "prayer", "timeForPrayer", "(Lcom/batoulapps/adhan2/Prayer;)Lkotlinx/datetime/Instant;", "component1", "()Lcom/batoulapps/adhan2/Coordinates;", "component2", "()Lcom/batoulapps/adhan2/data/DateComponents;", "component3", "()Lcom/batoulapps/adhan2/CalculationParameters;", "copy", "(Lcom/batoulapps/adhan2/Coordinates;Lcom/batoulapps/adhan2/data/DateComponents;Lcom/batoulapps/adhan2/CalculationParameters;)Lcom/batoulapps/adhan2/PrayerTimes;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/batoulapps/adhan2/Coordinates;", "getCoordinates", "b", "Lcom/batoulapps/adhan2/data/DateComponents;", "getDateComponents", "c", "Lcom/batoulapps/adhan2/CalculationParameters;", "getCalculationParameters", "d", "Lkotlinx/datetime/Instant;", "getFajr", "()Lkotlinx/datetime/Instant;", "fajr", "e", "getSunrise", "sunrise", "f", "getDhuhr", "dhuhr", "g", "getAsr", "asr", "h", "getMaghrib", "maghrib", "i", "getIsha", "isha", "j", "Companion", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PrayerTimes {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Coordinates coordinates;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final DateComponents dateComponents;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final CalculationParameters calculationParameters;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Instant fajr;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Instant sunrise;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Instant dhuhr;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Instant asr;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Instant maghrib;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Instant isha;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ0\u0010\t\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J(\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\nH\u0002¨\u0006\u0011"}, d2 = {"Lcom/batoulapps/adhan2/PrayerTimes$Companion;", "", "()V", "daysSinceSolstice", "", "dayOfYear", "year", "latitude", "", "seasonAdjustedEveningTwilight", "Lkotlinx/datetime/LocalDateTime;", "day", "sunset", "shafaq", "Lcom/batoulapps/adhan2/model/Shafaq;", "seasonAdjustedMorningTwilight", "sunrise", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[Shafaq.values().length];
                try {
                    iArr[Shafaq.GENERAL.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Shafaq.AHMER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Shafaq.ABYAD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LocalDateTime seasonAdjustedEveningTwilight(double latitude, int day, int year, LocalDateTime sunset, Shafaq shafaq) {
            double d;
            double dAbs;
            double dAbs2;
            double dAbs3;
            double d2;
            double dAbs4;
            int i = WhenMappings.a[shafaq.ordinal()];
            if (i == 1) {
                d = 75;
                dAbs = d + (Math.abs(latitude) * 0.46545454545454545d);
                dAbs2 = d + (Math.abs(latitude) * 0.03727272727272727d);
                dAbs3 = d - (Math.abs(latitude) * 0.16745454545454547d);
                d2 = 0.11163636363636363d;
                dAbs4 = Math.abs(latitude);
            } else if (i == 2) {
                d = 62;
                dAbs = (Math.abs(latitude) * 0.31636363636363635d) + d;
                dAbs2 = d - (Math.abs(latitude) * 0.13018181818181818d);
                dAbs3 = (Math.abs(latitude) * 0.0930909090909091d) + d;
                d2 = 0.35345454545454547d;
                dAbs4 = Math.abs(latitude);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                d = 75;
                dAbs = (Math.abs(latitude) * 0.46545454545454545d) + d;
                dAbs2 = (Math.abs(latitude) * 0.13018181818181818d) + d;
                dAbs3 = (Math.abs(latitude) * 0.6698181818181819d) + d;
                d2 = 1.488d;
                dAbs4 = Math.abs(latitude);
            }
            double d3 = d + (dAbs4 * d2);
            int iDaysSinceSolstice = daysSinceSolstice(day, year, latitude);
            return CalendarUtil.a.add(sunset, MathKt.roundToInt((iDaysSinceSolstice < 91 ? dAbs + (((dAbs2 - dAbs) / 91.0d) * ((double) iDaysSinceSolstice)) : iDaysSinceSolstice < 137 ? dAbs2 + (((dAbs3 - dAbs2) / 46.0d) * ((double) (iDaysSinceSolstice - 91))) : iDaysSinceSolstice < 183 ? dAbs3 + (((d3 - dAbs3) / 46.0d) * ((double) (iDaysSinceSolstice - GattError.GATT_AUTH_FAIL))) : iDaysSinceSolstice < 229 ? d3 + (((dAbs3 - d3) / 46.0d) * ((double) (iDaysSinceSolstice - 183))) : iDaysSinceSolstice < 275 ? dAbs3 + (((dAbs2 - dAbs3) / 46.0d) * ((double) (iDaysSinceSolstice - 229))) : (((dAbs - dAbs2) / 91.0d) * ((double) (iDaysSinceSolstice - 275))) + dAbs2) * 60.0d), DateTimeUnit.INSTANCE.getSECOND());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final LocalDateTime seasonAdjustedMorningTwilight(double latitude, int day, int year, LocalDateTime sunrise) {
            double d = 75;
            double dAbs = (Math.abs(latitude) * 0.5209090909090909d) + d;
            double dAbs2 = (Math.abs(latitude) * 0.35345454545454547d) + d;
            double dAbs3 = (Math.abs(latitude) * 0.5952727272727273d) + d;
            double dAbs4 = d + (Math.abs(latitude) * 0.8745454545454546d);
            int iDaysSinceSolstice = daysSinceSolstice(day, year, latitude);
            return CalendarUtil.a.add(sunrise, -MathKt.roundToInt((iDaysSinceSolstice < 91 ? dAbs + (((dAbs2 - dAbs) / 91.0d) * ((double) iDaysSinceSolstice)) : iDaysSinceSolstice < 137 ? dAbs2 + (((dAbs3 - dAbs2) / 46.0d) * ((double) (iDaysSinceSolstice - 91))) : iDaysSinceSolstice < 183 ? dAbs3 + (((dAbs4 - dAbs3) / 46.0d) * ((double) (iDaysSinceSolstice - GattError.GATT_AUTH_FAIL))) : iDaysSinceSolstice < 229 ? dAbs4 + (((dAbs3 - dAbs4) / 46.0d) * ((double) (iDaysSinceSolstice - 183))) : iDaysSinceSolstice < 275 ? dAbs3 + (((dAbs2 - dAbs3) / 46.0d) * ((double) (iDaysSinceSolstice - 229))) : (((dAbs - dAbs2) / 91.0d) * ((double) (iDaysSinceSolstice - 275))) + dAbs2) * 60.0d), DateTimeUnit.INSTANCE.getSECOND());
        }

        public final int daysSinceSolstice(int dayOfYear, int year, double latitude) {
            boolean zIsLeapYear = CalendarUtil.a.isLeapYear(year);
            int i = zIsLeapYear ? 173 : 172;
            int i2 = zIsLeapYear ? 366 : 365;
            if (latitude >= 0.0d) {
                int i3 = dayOfYear + 10;
                return i3 >= i2 ? i3 - i2 : i3;
            }
            int i4 = dayOfYear - i;
            return i4 < 0 ? i4 + i2 : i4;
        }

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Prayer.values().length];
            try {
                iArr[Prayer.FAJR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Prayer.SUNRISE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Prayer.DHUHR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Prayer.ASR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Prayer.MAGHRIB.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Prayer.ISHA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Prayer.NONE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public PrayerTimes(@NotNull Coordinates coordinates, @NotNull DateComponents dateComponents, @NotNull CalculationParameters calculationParameters) {
        LocalDateTime localDateTime;
        LocalDateTime localDateTime2;
        LocalDateTime localDateTime3;
        LocalDateTime localDateTime4;
        LocalDateTime localDateTimeAdd;
        LocalDateTime localDateTime5;
        TimeComponents.Companion companion;
        int i;
        LocalDateTime localDateTimeAdd2;
        int i2;
        TimeComponents.Companion companion2;
        long j;
        LocalDateTime localDateTimeAdd3;
        LocalDateTime localDateTime6;
        LocalDateTime localDateTimeAdd4;
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(dateComponents, "dateComponents");
        Intrinsics.checkNotNullParameter(calculationParameters, "calculationParameters");
        this.coordinates = coordinates;
        this.dateComponents = dateComponents;
        this.calculationParameters = calculationParameters;
        CalendarUtil calendarUtil = CalendarUtil.a;
        LocalDateTime localDateTimeResolveTime = calendarUtil.resolveTime(dateComponents);
        int dayOfYear = localDateTimeResolveTime.getDayOfYear();
        DateTimeUnit.Companion companion3 = DateTimeUnit.INSTANCE;
        DateComponents dateComponentsFromLocalDateTime = DateComponents.INSTANCE.fromLocalDateTime(calendarUtil.add(localDateTimeResolveTime, 1, companion3.getDAY()));
        SolarTime solarTime = new SolarTime(dateComponents, coordinates);
        TimeComponents.Companion companion4 = TimeComponents.INSTANCE;
        TimeComponents timeComponentsFromDouble = companion4.fromDouble(solarTime.getTransit());
        LocalDateTime localDateTimeDateComponents = timeComponentsFromDouble != null ? timeComponentsFromDouble.dateComponents(dateComponents) : null;
        TimeComponents timeComponentsFromDouble2 = companion4.fromDouble(solarTime.getSunrise());
        LocalDateTime localDateTimeDateComponents2 = timeComponentsFromDouble2 != null ? timeComponentsFromDouble2.dateComponents(dateComponents) : null;
        TimeComponents timeComponentsFromDouble3 = companion4.fromDouble(solarTime.getSunset());
        LocalDateTime localDateTimeDateComponents3 = timeComponentsFromDouble3 != null ? timeComponentsFromDouble3.dateComponents(dateComponents) : null;
        TimeComponents timeComponentsFromDouble4 = companion4.fromDouble(new SolarTime(dateComponentsFromLocalDateTime, coordinates).getSunrise());
        if (localDateTimeDateComponents == null || localDateTimeDateComponents2 == null || localDateTimeDateComponents3 == null || timeComponentsFromDouble4 == null) {
            localDateTime = null;
            localDateTime2 = null;
            localDateTime3 = null;
            localDateTime4 = null;
            localDateTimeAdd = null;
            localDateTime5 = null;
        } else {
            TimeComponents timeComponentsFromDouble5 = companion4.fromDouble(solarTime.afternoon(calculationParameters.getMadhab().getShadowLength()));
            LocalDateTime localDateTimeDateComponents4 = timeComponentsFromDouble5 != null ? timeComponentsFromDouble5.dateComponents(dateComponents) : null;
            LocalDateTime localDateTimeDateComponents5 = timeComponentsFromDouble4.dateComponents(dateComponentsFromLocalDateTime);
            TimeZone.Companion companion5 = TimeZone.INSTANCE;
            long epochMilliseconds = TimeZoneKt.toInstant(localDateTimeDateComponents5, companion5.getUTC()).toEpochMilliseconds() - TimeZoneKt.toInstant(localDateTimeDateComponents3, companion5.getUTC()).toEpochMilliseconds();
            TimeComponents timeComponentsFromDouble6 = companion4.fromDouble(solarTime.timeForSolarAngle(-calculationParameters.getFajrAngle(), false));
            LocalDateTime localDateTimeDateComponents6 = timeComponentsFromDouble6 != null ? timeComponentsFromDouble6.dateComponents(dateComponents) : null;
            CalculationMethod method = calculationParameters.getMethod();
            CalculationMethod calculationMethod = CalculationMethod.MOON_SIGHTING_COMMITTEE;
            LocalDateTime localDateTime7 = localDateTimeDateComponents6;
            if (method != calculationMethod || coordinates.getLatitude() < 55.0d) {
                companion = companion4;
                i = dayOfYear;
                localDateTimeAdd2 = localDateTime7;
            } else {
                companion = companion4;
                i = dayOfYear;
                localDateTimeAdd2 = calendarUtil.add(localDateTimeDateComponents2, ((int) (epochMilliseconds / ((long) 7000))) * (-1), companion3.getSECOND());
            }
            CalculationParameters.NightPortions nightPortions = calculationParameters.nightPortions(coordinates);
            if (calculationParameters.getMethod() == calculationMethod) {
                localDateTime4 = localDateTimeDateComponents3;
                i2 = 1000;
                companion2 = companion;
                localDateTime5 = localDateTimeDateComponents2;
                localDateTimeAdd3 = INSTANCE.seasonAdjustedMorningTwilight(coordinates.getLatitude(), i, dateComponents.getYear(), localDateTime5);
                j = epochMilliseconds;
            } else {
                localDateTime4 = localDateTimeDateComponents3;
                i2 = 1000;
                companion2 = companion;
                j = epochMilliseconds;
                localDateTime5 = localDateTimeDateComponents2;
                localDateTimeAdd3 = calendarUtil.add(localDateTime5, ((int) ((nightPortions.getFajr() * j) / ((double) 1000))) * (-1), companion3.getSECOND());
            }
            LocalDateTime localDateTime8 = (localDateTimeAdd2 == null || before(localDateTimeAdd2, localDateTimeAdd3)) ? localDateTimeAdd3 : localDateTimeAdd2;
            if (calculationParameters.getIshaInterval() > 0) {
                localDateTimeAdd = calendarUtil.add(localDateTime4, calculationParameters.getIshaInterval() * 60, companion3.getSECOND());
            } else {
                TimeComponents timeComponentsFromDouble7 = companion2.fromDouble(solarTime.timeForSolarAngle(-calculationParameters.getIshaAngle(), true));
                LocalDateTime localDateTimeDateComponents7 = (calculationParameters.getMethod() != calculationMethod || coordinates.getLatitude() < 55.0d) ? timeComponentsFromDouble7 != null ? timeComponentsFromDouble7.dateComponents(dateComponents) : null : calendarUtil.add(localDateTime4, (int) (j / ((long) 7000)), companion3.getSECOND());
                if (calculationParameters.getMethod() == calculationMethod) {
                    localDateTime6 = localDateTime5;
                    localDateTimeAdd4 = INSTANCE.seasonAdjustedEveningTwilight(coordinates.getLatitude(), i, dateComponents.getYear(), localDateTime4, calculationParameters.getShafaq());
                } else {
                    localDateTime6 = localDateTime5;
                    localDateTimeAdd4 = calendarUtil.add(localDateTime4, (int) ((nightPortions.getIsha() * j) / ((double) i2)), companion3.getSECOND());
                }
                localDateTimeAdd = (localDateTimeDateComponents7 == null || after(localDateTimeDateComponents7, localDateTimeAdd4)) ? localDateTimeAdd4 : localDateTimeDateComponents7;
                localDateTime5 = localDateTime6;
            }
            localDateTime2 = localDateTimeDateComponents;
            localDateTime3 = localDateTimeDateComponents4;
            localDateTime = localDateTime8;
        }
        if (localDateTime == null || localDateTime5 == null || localDateTime2 == null || localDateTime3 == null || localDateTime4 == null || localDateTimeAdd == null) {
            throw new IllegalStateException();
        }
        this.fajr = calendarUtil.toUtcInstant(calendarUtil.roundedMinute(calendarUtil.add(calendarUtil.add(localDateTime, calculationParameters.getPrayerAdjustments().getFajr(), companion3.getMINUTE()), calculationParameters.getMethodAdjustments().getFajr(), companion3.getMINUTE()), calculationParameters.getRounding()));
        this.sunrise = calendarUtil.toUtcInstant(calendarUtil.roundedMinute(calendarUtil.add(calendarUtil.add(localDateTime5, calculationParameters.getPrayerAdjustments().getSunrise(), companion3.getMINUTE()), calculationParameters.getMethodAdjustments().getSunrise(), companion3.getMINUTE()), calculationParameters.getRounding()));
        this.dhuhr = calendarUtil.toUtcInstant(calendarUtil.roundedMinute(calendarUtil.add(calendarUtil.add(localDateTime2, calculationParameters.getPrayerAdjustments().getDhuhr(), companion3.getMINUTE()), calculationParameters.getMethodAdjustments().getDhuhr(), companion3.getMINUTE()), calculationParameters.getRounding()));
        this.asr = calendarUtil.toUtcInstant(calendarUtil.roundedMinute(calendarUtil.add(calendarUtil.add(localDateTime3, calculationParameters.getPrayerAdjustments().getAsr(), companion3.getMINUTE()), calculationParameters.getMethodAdjustments().getAsr(), companion3.getMINUTE()), calculationParameters.getRounding()));
        this.maghrib = calendarUtil.toUtcInstant(calendarUtil.roundedMinute(calendarUtil.add(calendarUtil.add(localDateTime4, calculationParameters.getPrayerAdjustments().getMaghrib(), companion3.getMINUTE()), calculationParameters.getMethodAdjustments().getMaghrib(), companion3.getMINUTE()), calculationParameters.getRounding()));
        this.isha = calendarUtil.toUtcInstant(calendarUtil.roundedMinute(calendarUtil.add(calendarUtil.add(localDateTimeAdd, calculationParameters.getPrayerAdjustments().getIsha(), companion3.getMINUTE()), calculationParameters.getMethodAdjustments().getIsha(), companion3.getMINUTE()), calculationParameters.getRounding()));
    }

    private final boolean after(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        TimeZone.Companion companion = TimeZone.INSTANCE;
        return TimeZoneKt.toInstant(localDateTime, companion.getUTC()).toEpochMilliseconds() > TimeZoneKt.toInstant(localDateTime2, companion.getUTC()).toEpochMilliseconds();
    }

    private final boolean before(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        TimeZone.Companion companion = TimeZone.INSTANCE;
        return TimeZoneKt.toInstant(localDateTime, companion.getUTC()).toEpochMilliseconds() < TimeZoneKt.toInstant(localDateTime2, companion.getUTC()).toEpochMilliseconds();
    }

    public static /* synthetic */ PrayerTimes copy$default(PrayerTimes prayerTimes, Coordinates coordinates, DateComponents dateComponents, CalculationParameters calculationParameters, int i, Object obj) {
        if ((i & 1) != 0) {
            coordinates = prayerTimes.coordinates;
        }
        if ((i & 2) != 0) {
            dateComponents = prayerTimes.dateComponents;
        }
        if ((i & 4) != 0) {
            calculationParameters = prayerTimes.calculationParameters;
        }
        return prayerTimes.copy(coordinates, dateComponents, calculationParameters);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final DateComponents getDateComponents() {
        return this.dateComponents;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final CalculationParameters getCalculationParameters() {
        return this.calculationParameters;
    }

    @NotNull
    public final PrayerTimes copy(@NotNull Coordinates coordinates, @NotNull DateComponents dateComponents, @NotNull CalculationParameters calculationParameters) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        Intrinsics.checkNotNullParameter(dateComponents, "dateComponents");
        Intrinsics.checkNotNullParameter(calculationParameters, "calculationParameters");
        return new PrayerTimes(coordinates, dateComponents, calculationParameters);
    }

    @NotNull
    public final Prayer currentPrayer(@NotNull Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "instant");
        return instant.compareTo(this.isha) >= 0 ? Prayer.ISHA : instant.compareTo(this.maghrib) >= 0 ? Prayer.MAGHRIB : instant.compareTo(this.asr) >= 0 ? Prayer.ASR : instant.compareTo(this.dhuhr) >= 0 ? Prayer.DHUHR : instant.compareTo(this.sunrise) >= 0 ? Prayer.SUNRISE : instant.compareTo(this.fajr) >= 0 ? Prayer.FAJR : Prayer.NONE;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrayerTimes)) {
            return false;
        }
        PrayerTimes prayerTimes = (PrayerTimes) other;
        return Intrinsics.areEqual(this.coordinates, prayerTimes.coordinates) && Intrinsics.areEqual(this.dateComponents, prayerTimes.dateComponents) && Intrinsics.areEqual(this.calculationParameters, prayerTimes.calculationParameters);
    }

    @NotNull
    public final Instant getAsr() {
        return this.asr;
    }

    @NotNull
    public final CalculationParameters getCalculationParameters() {
        return this.calculationParameters;
    }

    @NotNull
    public final Coordinates getCoordinates() {
        return this.coordinates;
    }

    @NotNull
    public final DateComponents getDateComponents() {
        return this.dateComponents;
    }

    @NotNull
    public final Instant getDhuhr() {
        return this.dhuhr;
    }

    @NotNull
    public final Instant getFajr() {
        return this.fajr;
    }

    @NotNull
    public final Instant getIsha() {
        return this.isha;
    }

    @NotNull
    public final Instant getMaghrib() {
        return this.maghrib;
    }

    @NotNull
    public final Instant getSunrise() {
        return this.sunrise;
    }

    public int hashCode() {
        return (((this.coordinates.hashCode() * 31) + this.dateComponents.hashCode()) * 31) + this.calculationParameters.hashCode();
    }

    @NotNull
    public final Prayer nextPrayer(@NotNull Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "instant");
        return instant.compareTo(this.isha) >= 0 ? Prayer.NONE : instant.compareTo(this.maghrib) >= 0 ? Prayer.ISHA : instant.compareTo(this.asr) >= 0 ? Prayer.MAGHRIB : instant.compareTo(this.dhuhr) >= 0 ? Prayer.ASR : instant.compareTo(this.sunrise) >= 0 ? Prayer.DHUHR : instant.compareTo(this.fajr) >= 0 ? Prayer.SUNRISE : Prayer.FAJR;
    }

    @Nullable
    public final Instant timeForPrayer(@NotNull Prayer prayer) {
        Intrinsics.checkNotNullParameter(prayer, "prayer");
        switch (WhenMappings.a[prayer.ordinal()]) {
            case 1:
                return this.fajr;
            case 2:
                return this.sunrise;
            case 3:
                return this.dhuhr;
            case 4:
                return this.asr;
            case 5:
                return this.maghrib;
            case 6:
                return this.isha;
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @NotNull
    public String toString() {
        return "PrayerTimes(coordinates=" + this.coordinates + ", dateComponents=" + this.dateComponents + ", calculationParameters=" + this.calculationParameters + ")";
    }
}
