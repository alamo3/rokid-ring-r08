package com.batoulapps.adhan2.data;

import com.batoulapps.adhan2.model.Rounding;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.FixedOffsetTimeZone;
import kotlinx.datetime.Instant;
import kotlinx.datetime.InstantJvmKt;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\bJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0011J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u0016J\n\u0010\u0017\u001a\u00020\u0006*\u00020\u0004¨\u0006\u0018"}, d2 = {"Lcom/batoulapps/adhan2/data/CalendarUtil;", "", "()V", "add", "Lkotlinx/datetime/LocalDateTime;", "instant", "Lkotlinx/datetime/Instant;", "amount", "", "dateTimeUnit", "Lkotlinx/datetime/DateTimeUnit;", "localDateTime", "isLeapYear", "", "year", "resolveTime", "components", "Lcom/batoulapps/adhan2/data/DateComponents;", "month", "day", "roundedMinute", "rounding", "Lcom/batoulapps/adhan2/model/Rounding;", "toUtcInstant", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class CalendarUtil {
    public static final CalendarUtil a = new CalendarUtil();

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Rounding.values().length];
            try {
                iArr[Rounding.NEAREST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Rounding.UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Rounding.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    private CalendarUtil() {
    }

    public static /* synthetic */ LocalDateTime roundedMinute$default(CalendarUtil calendarUtil, LocalDateTime localDateTime, Rounding rounding, int i, Object obj) {
        if ((i & 2) != 0) {
            rounding = Rounding.NEAREST;
        }
        return calendarUtil.roundedMinute(localDateTime, rounding);
    }

    @NotNull
    public final LocalDateTime add(@NotNull LocalDateTime localDateTime, int amount, @NotNull DateTimeUnit dateTimeUnit) {
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        Intrinsics.checkNotNullParameter(dateTimeUnit, "dateTimeUnit");
        return add(TimeZoneKt.toInstant(localDateTime, TimeZone.INSTANCE.getUTC()), amount, dateTimeUnit);
    }

    public final boolean isLeapYear(int year) {
        return year % 4 == 0 && (year % 100 != 0 || year % 400 == 0);
    }

    @NotNull
    public final LocalDateTime resolveTime(@NotNull DateComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        return resolveTime(components.getYear(), components.getMonth(), components.getDay());
    }

    @NotNull
    public final LocalDateTime roundedMinute(@NotNull LocalDateTime localDateTime, @NotNull Rounding rounding) {
        Pair pair;
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        Intrinsics.checkNotNullParameter(rounding, "rounding");
        int minute = localDateTime.getMinute();
        int i = WhenMappings.a[rounding.ordinal()];
        if (i == 1) {
            pair = TuplesKt.to(Integer.valueOf(MathKt.roundToInt(localDateTime.getSecond() / 60.0f) + minute), 0);
        } else if (i == 2) {
            pair = TuplesKt.to(Integer.valueOf(MathKt.roundToInt((float) Math.ceil(localDateTime.getSecond() / 60.0f)) + minute), 0);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            pair = TuplesKt.to(Integer.valueOf(minute), Integer.valueOf(localDateTime.getSecond()));
        }
        int iIntValue = ((Number) pair.component1()).intValue();
        LocalDateTime localDateTime2 = new LocalDateTime(localDateTime.getYear(), localDateTime.getMonthNumber(), localDateTime.getDayOfMonth(), localDateTime.getHour(), minute, ((Number) pair.component2()).intValue(), 0, 64, (DefaultConstructorMarker) null);
        return minute != iIntValue ? add(localDateTime2, iIntValue - minute, DateTimeUnit.INSTANCE.getMINUTE()) : localDateTime2;
    }

    @NotNull
    public final Instant toUtcInstant(@NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        return TimeZoneKt.toInstant(localDateTime, TimeZone.INSTANCE.getUTC());
    }

    private final LocalDateTime resolveTime(int year, int month, int day) {
        return new LocalDateTime(year, month, day, 0, 0, 0, 0, 64, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final LocalDateTime add(@NotNull Instant instant, int amount, @NotNull DateTimeUnit dateTimeUnit) {
        Intrinsics.checkNotNullParameter(instant, "instant");
        Intrinsics.checkNotNullParameter(dateTimeUnit, "dateTimeUnit");
        FixedOffsetTimeZone utc = TimeZone.INSTANCE.getUTC();
        return TimeZoneKt.toLocalDateTime(InstantJvmKt.plus(instant, amount, dateTimeUnit, (TimeZone) utc), utc);
    }
}
