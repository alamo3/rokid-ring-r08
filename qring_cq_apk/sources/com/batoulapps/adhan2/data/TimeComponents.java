package com.batoulapps.adhan2.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.LocalDateTime;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010¨\u0006\u0017"}, d2 = {"Lcom/batoulapps/adhan2/data/TimeComponents;", "", "", "hours", "minutes", "seconds", "<init>", "(III)V", "Lcom/batoulapps/adhan2/data/DateComponents;", "date", "Lkotlinx/datetime/LocalDateTime;", "dateComponents", "(Lcom/batoulapps/adhan2/data/DateComponents;)Lkotlinx/datetime/LocalDateTime;", "a", "I", "getHours", "()I", "b", "getMinutes", "c", "getSeconds", "d", "Companion", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TimeComponents {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int hours;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int minutes;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int seconds;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/batoulapps/adhan2/data/TimeComponents$Companion;", "", "()V", "fromDouble", "Lcom/batoulapps/adhan2/data/TimeComponents;", "value", "", "adhan"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Nullable
        public final TimeComponents fromDouble(double value) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (Double.isInfinite(value) || Double.isNaN(value)) {
                return null;
            }
            double dFloor = Math.floor(value);
            double dFloor2 = Math.floor((value - dFloor) * 60.0d);
            double d = 60;
            return new TimeComponents((int) dFloor, (int) dFloor2, (int) Math.floor((value - ((dFloor2 / 60.0d) + dFloor)) * d * d), defaultConstructorMarker);
        }

        private Companion() {
        }
    }

    public /* synthetic */ TimeComponents(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, i3);
    }

    @NotNull
    public final LocalDateTime dateComponents(@NotNull DateComponents date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return CalendarUtil.a.add(new LocalDateTime(date.getYear(), date.getMonth(), date.getDay(), 0, this.minutes, this.seconds, 0, 64, (DefaultConstructorMarker) null), this.hours, DateTimeUnit.INSTANCE.getHOUR());
    }

    public final int getHours() {
        return this.hours;
    }

    public final int getMinutes() {
        return this.minutes;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    private TimeComponents(int i, int i2, int i3) {
        this.hours = i;
        this.minutes = i2;
        this.seconds = i3;
    }
}
