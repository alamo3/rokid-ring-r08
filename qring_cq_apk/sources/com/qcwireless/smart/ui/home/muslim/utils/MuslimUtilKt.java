package com.qcwireless.smart.ui.home.muslim.utils;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001\u001a\n\u0010\b\u001a\u00020\u0003*\u00020\u0003\u001a\n\u0010\t\u001a\u00020\u0003*\u00020\u0003¨\u0006\n"}, d2 = {"calculateQibla", "", "userLat", "", "userLng", "formatToTwoDecimalPlaces", "", "number", "toDegrees", "toRadians", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class MuslimUtilKt {
    public static final float calculateQibla(double d, double d2) {
        double d3 = 39.8579d - d2;
        double degrees = toDegrees(Math.atan2(Math.sin(toRadians(d3)), (Math.cos(toRadians(d)) * Math.tan(toRadians(21.3891d))) - (Math.sin(toRadians(d)) * Math.cos(toRadians(d3)))));
        if (degrees < 0.0d) {
            degrees += (double) 360;
        }
        return (float) degrees;
    }

    @NotNull
    public static final String formatToTwoDecimalPlaces(float f) {
        String str = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.US)).format(Float.valueOf(f));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final double toDegrees(double d) {
        return Math.toDegrees(d);
    }

    public static final double toRadians(double d) {
        return Math.toRadians(d);
    }
}
