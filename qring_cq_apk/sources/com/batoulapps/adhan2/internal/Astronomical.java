package com.batoulapps.adhan2.internal;

import com.batoulapps.adhan2.Coordinates;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004J\u0016\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004J\u0016\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\u001e\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004J\u000e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J^\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0004J6\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004J&\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004J&\u0010$\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010&\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010'\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010(\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J\u000e\u0010)\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004J&\u0010*\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004J&\u0010-\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010+\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u0004J\u0016\u0010.\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u0004¨\u00060"}, d2 = {"Lcom/batoulapps/adhan2/internal/Astronomical;", "", "()V", "altitudeOfCelestialBody", "", "φ", "δ", "H", "apparentObliquityOfTheEcliptic", "T", "ε0", "apparentSolarLongitude", "L0", "approximateTransit", "L", "Θ0", "α2", "ascendingLunarNodeLongitude", "correctedHourAngle", "m0", "h0", "coordinates", "Lcom/batoulapps/adhan2/Coordinates;", "afterTransit", "", "α1", "α3", "δ2", "δ1", "δ3", "correctedTransit", "interpolate", "y2", "y1", "y3", "n", "interpolateAngles", "meanLunarLongitude", "meanObliquityOfTheEcliptic", "meanSiderealTime", "meanSolarAnomaly", "meanSolarLongitude", "nutationInLongitude", "Lp", "Ω", "nutationInObliquity", "solarEquationOfTheCenter", "M", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Astronomical {
    public static final Astronomical a = new Astronomical();

    private Astronomical() {
    }

    public final double altitudeOfCelestialBody(double d, double d2, double H) {
        return DoubleExtensionsKt.toDegrees(Math.asin((Math.sin(DoubleExtensionsKt.toRadians(d)) * Math.sin(DoubleExtensionsKt.toRadians(d2))) + (Math.cos(DoubleExtensionsKt.toRadians(d)) * Math.cos(DoubleExtensionsKt.toRadians(d2)) * Math.cos(DoubleExtensionsKt.toRadians(H)))));
    }

    public final double apparentObliquityOfTheEcliptic(double T, double d) {
        return d + (Math.cos(DoubleExtensionsKt.toRadians(125.04d - (T * 1934.136d))) * 0.00256d);
    }

    public final double apparentSolarLongitude(double T, double L0) {
        return DoubleUtil.a.unwindAngle(((L0 + solarEquationOfTheCenter(T, meanSolarAnomaly(T))) - 0.00569d) - (Math.sin(DoubleExtensionsKt.toRadians(125.04d - (T * 1934.136d))) * 0.00478d));
    }

    public final double approximateTransit(double L, double d, double d2) {
        return DoubleUtil.a.normalizeWithBound(((d2 + (L * ((double) (-1)))) - d) / ((double) 360), 1.0d);
    }

    public final double ascendingLunarNodeLongitude(double T) {
        double d = 1934.136261d * T;
        double dPow = Math.pow(T, 2.0d) * 0.0020708d;
        return DoubleUtil.a.unwindAngle((125.04452d - d) + dPow + (Math.pow(T, 3.0d) / ((double) 450000)));
    }

    public final double correctedHourAngle(double m0, double h0, @NotNull Coordinates coordinates, boolean afterTransit, double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        double longitude = coordinates.getLongitude() * ((double) (-1));
        double degrees = DoubleExtensionsKt.toDegrees(Math.acos((Math.sin(DoubleExtensionsKt.toRadians(h0)) - (Math.sin(DoubleExtensionsKt.toRadians(coordinates.getLatitude())) * Math.sin(DoubleExtensionsKt.toRadians(d5)))) / (Math.cos(DoubleExtensionsKt.toRadians(coordinates.getLatitude())) * Math.cos(DoubleExtensionsKt.toRadians(d5))))) / ((double) 360);
        double d8 = afterTransit ? m0 + degrees : m0 - degrees;
        DoubleUtil doubleUtil = DoubleUtil.a;
        double dUnwindAngle = doubleUtil.unwindAngle(d + (360.985647d * d8));
        double dUnwindAngle2 = doubleUtil.unwindAngle(interpolateAngles(d2, d3, d4, d8));
        double dInterpolate = interpolate(d5, d6, d7, d8);
        double d9 = (dUnwindAngle - longitude) - dUnwindAngle2;
        return (d8 + ((altitudeOfCelestialBody(coordinates.getLatitude(), dInterpolate, d9) - h0) / (((((double) 360) * Math.cos(DoubleExtensionsKt.toRadians(dInterpolate))) * Math.cos(DoubleExtensionsKt.toRadians(coordinates.getLatitude()))) * Math.sin(DoubleExtensionsKt.toRadians(d9))))) * ((double) 24);
    }

    public final double correctedTransit(double m0, double L, double d, double d2, double d3, double d4) {
        DoubleUtil doubleUtil = DoubleUtil.a;
        double dUnwindAngle = doubleUtil.unwindAngle(d + (360.985647d * m0));
        return ((doubleUtil.closestAngle((dUnwindAngle - (L * ((double) (-1)))) - doubleUtil.unwindAngle(interpolateAngles(d2, d3, d4, m0))) / ((double) (-360))) + m0) * ((double) 24);
    }

    public final double interpolate(double y2, double y1, double y3, double n) {
        double d = y2 - y1;
        double d2 = y3 - y2;
        return y2 + ((n / ((double) 2)) * (d + d2 + (n * (d2 - d))));
    }

    public final double interpolateAngles(double y2, double y1, double y3, double n) {
        DoubleUtil doubleUtil = DoubleUtil.a;
        double dUnwindAngle = doubleUtil.unwindAngle(y2 - y1);
        double dUnwindAngle2 = doubleUtil.unwindAngle(y3 - y2);
        return y2 + ((n / ((double) 2)) * (dUnwindAngle + dUnwindAngle2 + (n * (dUnwindAngle2 - dUnwindAngle))));
    }

    public final double meanLunarLongitude(double T) {
        return DoubleUtil.a.unwindAngle((T * 481267.8813d) + 218.3165d);
    }

    public final double meanObliquityOfTheEcliptic(double T) {
        double dPow = Math.pow(T, 2.0d) * 1.639E-7d;
        return ((23.439291d - (0.013004167d * T)) - dPow) + (Math.pow(T, 3.0d) * 5.036E-7d);
    }

    public final double meanSiderealTime(double T) {
        double dPow = Math.pow(T, 2.0d) * 3.87933E-4d;
        return DoubleUtil.a.unwindAngle(((((((((double) 36525) * T) + 2451545.0d) - ((double) 2451545)) * 360.98564736629d) + 280.46061837d) + dPow) - (Math.pow(T, 3.0d) / ((double) 38710000)));
    }

    public final double meanSolarAnomaly(double T) {
        return DoubleUtil.a.unwindAngle(((35999.05029d * T) + 357.52911d) - (Math.pow(T, 2.0d) * 1.537E-4d));
    }

    public final double meanSolarLongitude(double T) {
        return DoubleUtil.a.unwindAngle((36000.76983d * T) + 280.4664567d + (Math.pow(T, 2.0d) * 3.032E-4d));
    }

    public final double nutationInLongitude(double T, double L0, double Lp, double d) {
        double d2 = 2;
        return (((Math.sin(DoubleExtensionsKt.toRadians(d)) * (-0.0047777777777777775d)) - (Math.sin(DoubleExtensionsKt.toRadians(L0) * d2) * 3.6666666666666667E-4d)) - (Math.sin(DoubleExtensionsKt.toRadians(Lp) * d2) * 6.38888888888889E-5d)) + (Math.sin(d2 * DoubleExtensionsKt.toRadians(d)) * 5.833333333333333E-5d);
    }

    public final double nutationInObliquity(double T, double L0, double Lp, double d) {
        double d2 = 2;
        return (((Math.cos(DoubleExtensionsKt.toRadians(d)) * 0.0025555555555555553d) + (Math.cos(DoubleExtensionsKt.toRadians(L0) * d2) * 1.5833333333333332E-4d)) + (Math.cos(DoubleExtensionsKt.toRadians(Lp) * d2) * 2.777777777777778E-5d)) - (Math.cos(d2 * DoubleExtensionsKt.toRadians(d)) * 2.4999999999999998E-5d);
    }

    public final double solarEquationOfTheCenter(double T, double M) {
        double radians = DoubleExtensionsKt.toRadians(M);
        return (((1.914602d - (0.004817d * T)) - (Math.pow(T, 2.0d) * 1.4E-5d)) * Math.sin(radians)) + ((0.019993d - (T * 1.01E-4d)) * Math.sin(((double) 2) * radians)) + (Math.sin(((double) 3) * radians) * 2.89E-4d);
    }
}
