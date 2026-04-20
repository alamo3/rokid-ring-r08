package com.batoulapps.adhan2.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J(\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0004J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000f¨\u0006\u0010"}, d2 = {"Lcom/batoulapps/adhan2/internal/CalendricalHelper;", "", "()V", "julianCentury", "", "JD", "julianDay", "year", "", "month", "day", "hours", "instant", "Lkotlinx/datetime/Instant;", "date", "Lkotlinx/datetime/LocalDateTime;", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CalendricalHelper {
    public static final CalendricalHelper a = new CalendricalHelper();

    private CalendricalHelper() {
    }

    public static /* synthetic */ double julianDay$default(CalendricalHelper calendricalHelper, int i, int i2, int i3, double d, int i4, Object obj) {
        if ((i4 & 8) != 0) {
            d = 0.0d;
        }
        return calendricalHelper.julianDay(i, i2, i3, d);
    }

    public final double julianCentury(double JD) {
        return (JD - 2451545.0d) / ((double) 36525);
    }

    public final double julianDay(@NotNull Instant instant) {
        Intrinsics.checkNotNullParameter(instant, "instant");
        return julianDay(TimeZoneKt.toLocalDateTime(instant, TimeZone.INSTANCE.getUTC()));
    }

    public final double julianDay(@NotNull LocalDateTime date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return julianDay(date.getYear(), date.getMonthNumber(), date.getDayOfMonth(), (((double) date.getMinute()) / 60.0d) + ((double) date.getHour()));
    }

    public final double julianDay(int year, int month, int day, double hours) {
        if (month <= 2) {
            year--;
        }
        if (month <= 2) {
            month += 12;
        }
        double d = ((double) day) + (hours / ((double) 24));
        int i = year / 100;
        return ((((double) (((int) (((double) (year + 4716)) * 365.25d)) + ((int) (((double) (month + 1)) * 30.6001d)))) + d) + ((double) ((2 - i) + (i / 4)))) - 1524.5d;
    }
}
