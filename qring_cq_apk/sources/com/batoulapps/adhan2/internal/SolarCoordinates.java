package com.batoulapps.adhan2.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0007\u001a\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/batoulapps/adhan2/internal/SolarCoordinates;", "", "", "julianDay", "<init>", "(D)V", "a", "D", "getDeclination", "()D", "declination", "b", "getRightAscension", "rightAscension", "c", "getApparentSiderealTime", "apparentSiderealTime", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SolarCoordinates {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double declination;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final double rightAscension;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final double apparentSiderealTime;

    public SolarCoordinates(double d) {
        double dJulianCentury = CalendricalHelper.a.julianCentury(d);
        Astronomical astronomical = Astronomical.a;
        double dMeanSolarLongitude = astronomical.meanSolarLongitude(dJulianCentury);
        double dMeanLunarLongitude = astronomical.meanLunarLongitude(dJulianCentury);
        double dAscendingLunarNodeLongitude = astronomical.ascendingLunarNodeLongitude(dJulianCentury);
        double radians = DoubleExtensionsKt.toRadians(astronomical.apparentSolarLongitude(dJulianCentury, dMeanSolarLongitude));
        double dMeanSiderealTime = astronomical.meanSiderealTime(dJulianCentury);
        double dNutationInLongitude = astronomical.nutationInLongitude(dJulianCentury, dMeanSolarLongitude, dMeanLunarLongitude, dAscendingLunarNodeLongitude);
        double dNutationInObliquity = astronomical.nutationInObliquity(dJulianCentury, dMeanSolarLongitude, dMeanLunarLongitude, dAscendingLunarNodeLongitude);
        double dMeanObliquityOfTheEcliptic = astronomical.meanObliquityOfTheEcliptic(dJulianCentury);
        double radians2 = DoubleExtensionsKt.toRadians(astronomical.apparentObliquityOfTheEcliptic(dJulianCentury, dMeanObliquityOfTheEcliptic));
        this.declination = DoubleExtensionsKt.toDegrees(Math.asin(Math.sin(radians2) * Math.sin(radians)));
        this.rightAscension = DoubleUtil.a.unwindAngle(DoubleExtensionsKt.toDegrees(Math.atan2(Math.cos(radians2) * Math.sin(radians), Math.cos(radians))));
        double d2 = 3600;
        this.apparentSiderealTime = dMeanSiderealTime + (((dNutationInLongitude * d2) * Math.cos(DoubleExtensionsKt.toRadians(dMeanObliquityOfTheEcliptic + dNutationInObliquity))) / d2);
    }

    public final double getApparentSiderealTime() {
        return this.apparentSiderealTime;
    }

    public final double getDeclination() {
        return this.declination;
    }

    public final double getRightAscension() {
        return this.rightAscension;
    }
}
