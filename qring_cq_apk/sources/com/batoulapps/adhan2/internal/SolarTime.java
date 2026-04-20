package com.batoulapps.adhan2.internal;

import com.batoulapps.adhan2.Coordinates;
import com.batoulapps.adhan2.data.DateComponents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0019\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\"R\u0014\u0010'\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\"R\u0014\u0010)\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u0013¨\u0006*"}, d2 = {"Lcom/batoulapps/adhan2/internal/SolarTime;", "", "Lcom/batoulapps/adhan2/data/DateComponents;", "date", "Lcom/batoulapps/adhan2/Coordinates;", "coordinates", "<init>", "(Lcom/batoulapps/adhan2/data/DateComponents;Lcom/batoulapps/adhan2/Coordinates;)V", "", "angle", "", "afterTransit", "timeForSolarAngle", "(DZ)D", "Lcom/batoulapps/adhan2/internal/ShadowLength;", "shadowLength", "afternoon", "(Lcom/batoulapps/adhan2/internal/ShadowLength;)D", "a", "D", "getTransit", "()D", "transit", "b", "getSunrise", "sunrise", "c", "getSunset", "sunset", "d", "Lcom/batoulapps/adhan2/Coordinates;", "observer", "Lcom/batoulapps/adhan2/internal/SolarCoordinates;", "e", "Lcom/batoulapps/adhan2/internal/SolarCoordinates;", "solar", "f", "prevSolar", "g", "nextSolar", "h", "approximateTransit", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SolarTime {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double transit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final double sunrise;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final double sunset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Coordinates observer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SolarCoordinates solar;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SolarCoordinates prevSolar;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SolarCoordinates nextSolar;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final double approximateTransit;

    public SolarTime(@NotNull DateComponents date, @NotNull Coordinates coordinates) {
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        double dJulianDay$default = CalendricalHelper.julianDay$default(CalendricalHelper.a, date.getYear(), date.getMonth(), date.getDay(), 0.0d, 8, null);
        double d = 1;
        SolarCoordinates solarCoordinates = new SolarCoordinates(dJulianDay$default - d);
        this.prevSolar = solarCoordinates;
        SolarCoordinates solarCoordinates2 = new SolarCoordinates(dJulianDay$default);
        this.solar = solarCoordinates2;
        SolarCoordinates solarCoordinates3 = new SolarCoordinates(dJulianDay$default + d);
        this.nextSolar = solarCoordinates3;
        Astronomical astronomical = Astronomical.a;
        double dApproximateTransit = astronomical.approximateTransit(coordinates.getLongitude(), solarCoordinates2.getApparentSiderealTime(), solarCoordinates2.getRightAscension());
        this.approximateTransit = dApproximateTransit;
        this.observer = coordinates;
        this.transit = astronomical.correctedTransit(dApproximateTransit, coordinates.getLongitude(), solarCoordinates2.getApparentSiderealTime(), solarCoordinates2.getRightAscension(), solarCoordinates.getRightAscension(), solarCoordinates3.getRightAscension());
        this.sunrise = astronomical.correctedHourAngle(dApproximateTransit, -0.8333333333333334d, coordinates, false, solarCoordinates2.getApparentSiderealTime(), solarCoordinates2.getRightAscension(), solarCoordinates.getRightAscension(), solarCoordinates3.getRightAscension(), solarCoordinates2.getDeclination(), solarCoordinates.getDeclination(), solarCoordinates3.getDeclination());
        this.sunset = astronomical.correctedHourAngle(dApproximateTransit, -0.8333333333333334d, coordinates, true, solarCoordinates2.getApparentSiderealTime(), solarCoordinates2.getRightAscension(), solarCoordinates.getRightAscension(), solarCoordinates3.getRightAscension(), solarCoordinates2.getDeclination(), solarCoordinates.getDeclination(), solarCoordinates3.getDeclination());
    }

    public final double afternoon(@NotNull ShadowLength shadowLength) {
        Intrinsics.checkNotNullParameter(shadowLength, "shadowLength");
        return timeForSolarAngle(DoubleExtensionsKt.toDegrees(Math.atan(1.0d / (shadowLength.getShadowLength() + Math.tan(DoubleExtensionsKt.toRadians(Math.abs(this.observer.getLatitude() - this.solar.getDeclination())))))), true);
    }

    public final double getSunrise() {
        return this.sunrise;
    }

    public final double getSunset() {
        return this.sunset;
    }

    public final double getTransit() {
        return this.transit;
    }

    public final double timeForSolarAngle(double angle, boolean afterTransit) {
        return Astronomical.a.correctedHourAngle(this.approximateTransit, angle, this.observer, afterTransit, this.solar.getApparentSiderealTime(), this.solar.getRightAscension(), this.prevSolar.getRightAscension(), this.nextSolar.getRightAscension(), this.solar.getDeclination(), this.prevSolar.getDeclination(), this.nextSolar.getDeclination());
    }
}
