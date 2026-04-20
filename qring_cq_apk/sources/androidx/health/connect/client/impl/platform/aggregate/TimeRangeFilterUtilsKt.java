package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.time.TimeRangeFilter;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/health/connect/client/time/TimeRangeFilter;", "timeRangeFilter", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "createTimeRange", "(Landroidx/health/connect/client/time/TimeRangeFilter;)Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "Landroidx/health/connect/client/impl/platform/aggregate/InstantTimeRange;", "createInstantTimeRange", "(Landroidx/health/connect/client/time/TimeRangeFilter;)Landroidx/health/connect/client/impl/platform/aggregate/InstantTimeRange;", "Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "createLocalTimeRange", "(Landroidx/health/connect/client/time/TimeRangeFilter;)Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "withBufferedStart", "(Landroidx/health/connect/client/time/TimeRangeFilter;)Landroidx/health/connect/client/time/TimeRangeFilter;", "Ljava/time/Duration;", "a", "Ljava/time/Duration;", "RECORD_START_TIME_BUFFER", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimeRangeFilterUtilsKt {
    public static final Duration a;

    static {
        Duration durationOfDays = Duration.ofDays(1L);
        Intrinsics.checkNotNullExpressionValue(durationOfDays, "ofDays(1)");
        a = durationOfDays;
    }

    @NotNull
    public static final InstantTimeRange createInstantTimeRange(@NotNull TimeRangeFilter timeRangeFilter) {
        Intrinsics.checkNotNullParameter(timeRangeFilter, "timeRangeFilter");
        if (timeRangeFilter.isBasedOnLocalTime$connect_client_release()) {
            throw new IllegalArgumentException("TimeRangeFilter should be based on instant time");
        }
        Instant startTime = timeRangeFilter.getStartTime();
        if (startTime == null) {
            startTime = Instant.EPOCH;
        }
        Instant endTime = timeRangeFilter.getEndTime();
        if (endTime == null) {
            endTime = Instant.now();
        }
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new InstantTimeRange(startTime, endTime);
    }

    @NotNull
    public static final LocalTimeRange createLocalTimeRange(@NotNull TimeRangeFilter timeRangeFilter) {
        Intrinsics.checkNotNullParameter(timeRangeFilter, "timeRangeFilter");
        if (!timeRangeFilter.isBasedOnLocalTime$connect_client_release()) {
            throw new IllegalArgumentException("TimeRangeFilter should be based on local time");
        }
        LocalDateTime startTime = timeRangeFilter.getLocalStartTime();
        if (startTime == null) {
            startTime = LocalDateTime.ofInstant(Instant.EPOCH, ZoneOffset.MIN);
        }
        LocalDateTime endTime = timeRangeFilter.getLocalEndTime();
        if (endTime == null) {
            endTime = LocalDateTime.ofInstant(Instant.now().plus((TemporalAmount) Duration.ofDays(1L)), ZoneOffset.MAX);
        }
        Intrinsics.checkNotNullExpressionValue(startTime, "startTime");
        Intrinsics.checkNotNullExpressionValue(endTime, "endTime");
        return new LocalTimeRange(startTime, endTime);
    }

    @NotNull
    public static final TimeRange<?> createTimeRange(@NotNull TimeRangeFilter timeRangeFilter) {
        Intrinsics.checkNotNullParameter(timeRangeFilter, "timeRangeFilter");
        return timeRangeFilter.isBasedOnLocalTime$connect_client_release() ? createLocalTimeRange(timeRangeFilter) : createInstantTimeRange(timeRangeFilter);
    }

    @NotNull
    public static final TimeRangeFilter withBufferedStart(@NotNull TimeRangeFilter timeRangeFilter) {
        Intrinsics.checkNotNullParameter(timeRangeFilter, "<this>");
        Instant startTime = timeRangeFilter.getStartTime();
        Instant instantMinus = startTime != null ? startTime.minus((TemporalAmount) a) : null;
        Instant endTime = timeRangeFilter.getEndTime();
        LocalDateTime localStartTime = timeRangeFilter.getLocalStartTime();
        return new TimeRangeFilter(instantMinus, endTime, localStartTime != null ? localStartTime.minus((TemporalAmount) a) : null, timeRangeFilter.getLocalEndTime());
    }
}
