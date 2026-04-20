package com.batoulapps.adhan2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0012"}, d2 = {"Lcom/batoulapps/adhan2/data/DateComponents;", "", "", "year", "month", "day", "<init>", "(III)V", "a", "I", "getYear", "()I", "b", "getMonth", "c", "getDay", "d", "Companion", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DateComponents {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int year;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int month;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int day;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/batoulapps/adhan2/data/DateComponents$Companion;", "", "()V", "from", "Lcom/batoulapps/adhan2/data/DateComponents;", "instant", "Lkotlinx/datetime/Instant;", "fromLocalDateTime", "date", "Lkotlinx/datetime/LocalDateTime;", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DateComponents from(@NotNull Instant instant) {
            Intrinsics.checkNotNullParameter(instant, "instant");
            return fromLocalDateTime(TimeZoneKt.toLocalDateTime(instant, TimeZone.INSTANCE.currentSystemDefault()));
        }

        @NotNull
        public final DateComponents fromLocalDateTime(@NotNull LocalDateTime date) {
            Intrinsics.checkNotNullParameter(date, "date");
            return new DateComponents(date.getYear(), date.getMonthNumber(), date.getDayOfMonth());
        }

        private Companion() {
        }
    }

    public DateComponents(int i, int i2, int i3) {
        this.year = i;
        this.month = i2;
        this.day = i3;
    }

    public final int getDay() {
        return this.day;
    }

    public final int getMonth() {
        return this.month;
    }

    public final int getYear() {
        return this.year;
    }
}
