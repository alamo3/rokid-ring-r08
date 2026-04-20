package com.batoulapps.adhan2;

import com.batoulapps.adhan2.data.CalendarUtil;
import com.batoulapps.adhan2.data.DateComponents;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\f\u0010\b\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/batoulapps/adhan2/SunnahTimes;", "", "Lcom/batoulapps/adhan2/PrayerTimes;", "prayerTimes", "<init>", "(Lcom/batoulapps/adhan2/PrayerTimes;)V", "Lkotlinx/datetime/Instant;", "a", "Lkotlinx/datetime/Instant;", "getMiddleOfTheNight", "()Lkotlinx/datetime/Instant;", "middleOfTheNight", "b", "getLastThirdOfTheNight", "lastThirdOfTheNight", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SunnahTimes {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Instant middleOfTheNight;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Instant lastThirdOfTheNight;

    public SunnahTimes(@NotNull PrayerTimes prayerTimes) {
        Intrinsics.checkNotNullParameter(prayerTimes, "prayerTimes");
        CalendarUtil calendarUtil = CalendarUtil.a;
        LocalDateTime localDateTimeResolveTime = calendarUtil.resolveTime(prayerTimes.getDateComponents());
        DateTimeUnit.Companion companion = DateTimeUnit.INSTANCE;
        double epochMilliseconds = (PrayerTimes.copy$default(prayerTimes, null, DateComponents.INSTANCE.fromLocalDateTime(calendarUtil.add(localDateTimeResolveTime, 1, companion.getDAY())), null, 5, null).getFajr().toEpochMilliseconds() - prayerTimes.getMaghrib().toEpochMilliseconds()) / ((long) 1000);
        this.middleOfTheNight = calendarUtil.toUtcInstant(CalendarUtil.roundedMinute$default(calendarUtil, calendarUtil.add(prayerTimes.getMaghrib(), (int) (epochMilliseconds / 2.0d), companion.getSECOND()), null, 2, null));
        this.lastThirdOfTheNight = calendarUtil.toUtcInstant(CalendarUtil.roundedMinute$default(calendarUtil, calendarUtil.add(prayerTimes.getMaghrib(), (int) (epochMilliseconds * 0.6666666666666666d), companion.getSECOND()), null, 2, null));
    }

    @NotNull
    public final Instant getLastThirdOfTheNight() {
        return this.lastThirdOfTheNight;
    }

    @NotNull
    public final Instant getMiddleOfTheNight() {
        return this.middleOfTheNight;
    }
}
