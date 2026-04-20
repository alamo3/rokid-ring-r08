package androidx.health.connect.client.time;

import androidx.annotation.RestrictTo;
import java.time.Instant;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u0000  2\u00020\u0001:\u0001!B9\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\r\u001a\u00020\nH\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0007¢\u0006\f\n\u0004\b\u001e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d¨\u0006\""}, d2 = {"Landroidx/health/connect/client/time/TimeRangeFilter;", "", "Ljava/time/Instant;", "startTime", "endTime", "Ljava/time/LocalDateTime;", "localStartTime", "localEndTime", "<init>", "(Ljava/time/Instant;Ljava/time/Instant;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "", "isBasedOnLocalTime$connect_client_release", "()Z", "isBasedOnLocalTime", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "b", "getEndTime", "c", "Ljava/time/LocalDateTime;", "getLocalStartTime", "()Ljava/time/LocalDateTime;", "d", "getLocalEndTime", "e", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimeRangeFilter {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Instant startTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Instant endTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LocalDateTime localStartTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LocalDateTime localEndTime;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0007H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0007J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0007¨\u0006\u000b"}, d2 = {"Landroidx/health/connect/client/time/TimeRangeFilter$Companion;", "", "()V", "after", "Landroidx/health/connect/client/time/TimeRangeFilter;", "startTime", "Ljava/time/Instant;", "Ljava/time/LocalDateTime;", "before", "endTime", "between", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimeRangeFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimeRangeFilter.kt\nandroidx/health/connect/client/time/TimeRangeFilter$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final TimeRangeFilter after(@NotNull Instant startTime) {
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            return new TimeRangeFilter(startTime, null, null, null, 14, null);
        }

        @JvmStatic
        @NotNull
        public final TimeRangeFilter before(@NotNull Instant endTime) {
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return new TimeRangeFilter(null, endTime, null, null, 12, null);
        }

        @JvmStatic
        @NotNull
        public final TimeRangeFilter between(@NotNull Instant startTime, @NotNull Instant endTime) {
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            if (!startTime.isBefore(endTime)) {
                throw new IllegalArgumentException("end time needs be after start time");
            }
            return new TimeRangeFilter(startTime, endTime, null, null, 12, null);
        }

        private Companion() {
        }

        @JvmStatic
        @NotNull
        public final TimeRangeFilter after(@NotNull LocalDateTime startTime) {
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            return new TimeRangeFilter(null, null, startTime, null, 8, null);
        }

        @JvmStatic
        @NotNull
        public final TimeRangeFilter before(@NotNull LocalDateTime endTime) {
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            return new TimeRangeFilter(null, null, null, endTime);
        }

        @JvmStatic
        @NotNull
        public final TimeRangeFilter between(@NotNull LocalDateTime startTime, @NotNull LocalDateTime endTime) {
            Intrinsics.checkNotNullParameter(startTime, "startTime");
            Intrinsics.checkNotNullParameter(endTime, "endTime");
            if (startTime.isBefore(endTime)) {
                return new TimeRangeFilter(null, null, startTime, endTime);
            }
            throw new IllegalArgumentException("end time needs be after start time");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public TimeRangeFilter() {
        this(null, null, null, null, 15, null);
    }

    @JvmStatic
    @NotNull
    public static final TimeRangeFilter after(@NotNull Instant instant) {
        return INSTANCE.after(instant);
    }

    @JvmStatic
    @NotNull
    public static final TimeRangeFilter before(@NotNull Instant instant) {
        return INSTANCE.before(instant);
    }

    @JvmStatic
    @NotNull
    public static final TimeRangeFilter between(@NotNull Instant instant, @NotNull Instant instant2) {
        return INSTANCE.between(instant, instant2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimeRangeFilter)) {
            return false;
        }
        TimeRangeFilter timeRangeFilter = (TimeRangeFilter) other;
        return Intrinsics.areEqual(this.startTime, timeRangeFilter.startTime) && Intrinsics.areEqual(this.endTime, timeRangeFilter.endTime) && Intrinsics.areEqual(this.localStartTime, timeRangeFilter.localStartTime) && Intrinsics.areEqual(this.localEndTime, timeRangeFilter.localEndTime);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public final Instant getEndTime() {
        return this.endTime;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public final LocalDateTime getLocalEndTime() {
        return this.localEndTime;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public final LocalDateTime getLocalStartTime() {
        return this.localStartTime;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @Nullable
    public final Instant getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        Instant instant = this.startTime;
        int iHashCode = (instant != null ? instant.hashCode() : 0) * 31;
        Instant instant2 = this.endTime;
        int iHashCode2 = (iHashCode + (instant2 != null ? instant2.hashCode() : 0)) * 31;
        LocalDateTime localDateTime = this.localStartTime;
        int iHashCode3 = (iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31;
        LocalDateTime localDateTime2 = this.localEndTime;
        return iHashCode3 + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    public final boolean isBasedOnLocalTime$connect_client_release() {
        return (this.localStartTime == null && this.localEndTime == null) ? false : true;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public TimeRangeFilter(@Nullable Instant instant, @Nullable Instant instant2, @Nullable LocalDateTime localDateTime, @Nullable LocalDateTime localDateTime2) {
        this.startTime = instant;
        this.endTime = instant2;
        this.localStartTime = localDateTime;
        this.localEndTime = localDateTime2;
    }

    @JvmStatic
    @NotNull
    public static final TimeRangeFilter after(@NotNull LocalDateTime localDateTime) {
        return INSTANCE.after(localDateTime);
    }

    @JvmStatic
    @NotNull
    public static final TimeRangeFilter before(@NotNull LocalDateTime localDateTime) {
        return INSTANCE.before(localDateTime);
    }

    @JvmStatic
    @NotNull
    public static final TimeRangeFilter between(@NotNull LocalDateTime localDateTime, @NotNull LocalDateTime localDateTime2) {
        return INSTANCE.between(localDateTime, localDateTime2);
    }

    public /* synthetic */ TimeRangeFilter(Instant instant, Instant instant2, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : instant, (i & 2) != 0 ? null : instant2, (i & 4) != 0 ? null : localDateTime, (i & 8) != 0 ? null : localDateTime2);
    }
}
