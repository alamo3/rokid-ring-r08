package androidx.health.connect.client.impl.platform;

import androidx.health.connect.client.impl.platform.aggregate.InstantTimeRange;
import androidx.health.connect.client.impl.platform.aggregate.LocalTimeRange;
import androidx.health.connect.client.impl.platform.aggregate.TimeRange;
import androidx.health.connect.client.records.IntervalRecord;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0015\u0010\u0005\u001a\u00020\u0006*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0001H\u0080\u0002\u001a$\u0010\b\u001a\u00020\t*\u00020\n2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000\u001a\u0015\u0010\u000f\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u0010\u001a\u00020\nH\u0080\u0002\u001a\u0018\u0010\u0011\u001a\u00020\n*\u00020\u00122\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0000\u001a\u0018\u0010\u0013\u001a\u00020\u0012*\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0014H\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0015"}, d2 = {"duration", "Ljava/time/Duration;", "Landroidx/health/connect/client/records/IntervalRecord;", "getDuration", "(Landroidx/health/connect/client/records/IntervalRecord;)Ljava/time/Duration;", "div", "", "divisor", "isWithin", "", "Ljava/time/Instant;", "timeRange", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "zoneOffset", "Ljava/time/ZoneOffset;", "minus", "other", "toInstantWithDefaultZoneFallback", "Ljava/time/LocalDateTime;", "toLocalTimeWithDefaultZoneFallback", "Ljava/time/ZoneId;", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimeExtensionsKt {
    public static final double div(@NotNull Duration duration, @NotNull Duration divisor) {
        Intrinsics.checkNotNullParameter(duration, "<this>");
        Intrinsics.checkNotNullParameter(divisor, "divisor");
        return duration.toMillis() / divisor.toMillis();
    }

    @NotNull
    public static final Duration getDuration(@NotNull IntervalRecord intervalRecord) {
        Intrinsics.checkNotNullParameter(intervalRecord, "<this>");
        return minus(intervalRecord.getEndTime(), intervalRecord.getStartTime());
    }

    public static final boolean isWithin(@NotNull Instant instant, @NotNull TimeRange<?> timeRange, @Nullable ZoneOffset zoneOffset) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        if (timeRange instanceof InstantTimeRange) {
            InstantTimeRange instantTimeRange = (InstantTimeRange) timeRange;
            if (instant.isBefore(instantTimeRange.getStartTime()) || !instant.isBefore(instantTimeRange.getEndTime())) {
                return false;
            }
        } else {
            if (!(timeRange instanceof LocalTimeRange)) {
                throw new NoWhenBranchMatchedException();
            }
            LocalTimeRange localTimeRange = (LocalTimeRange) timeRange;
            if (instant.isBefore(toInstantWithDefaultZoneFallback(localTimeRange.getStartTime(), zoneOffset)) || !instant.isBefore(toInstantWithDefaultZoneFallback(localTimeRange.getEndTime(), zoneOffset))) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean isWithin$default(Instant instant, TimeRange timeRange, ZoneOffset zoneOffset, int i, Object obj) {
        if ((i & 2) != 0) {
            zoneOffset = null;
        }
        return isWithin(instant, timeRange, zoneOffset);
    }

    @NotNull
    public static final Duration minus(@NotNull Instant instant, @NotNull Instant other) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Duration durationBetween = Duration.between(other, instant);
        Intrinsics.checkNotNullExpressionValue(durationBetween, "between(other, this)");
        return durationBetween;
    }

    @NotNull
    public static final Instant toInstantWithDefaultZoneFallback(@NotNull LocalDateTime localDateTime, @Nullable ZoneOffset zoneOffset) {
        Intrinsics.checkNotNullParameter(localDateTime, "<this>");
        ZoneId zoneIdSystemDefault = zoneOffset;
        if (zoneOffset == null) {
            zoneIdSystemDefault = ZoneId.systemDefault();
        }
        Instant instant = localDateTime.atZone(zoneIdSystemDefault).toInstant();
        Intrinsics.checkNotNullExpressionValue(instant, "atZone(zoneOffset ?: Zon…temDefault()).toInstant()");
        return instant;
    }

    public static /* synthetic */ Instant toInstantWithDefaultZoneFallback$default(LocalDateTime localDateTime, ZoneOffset zoneOffset, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneOffset = null;
        }
        return toInstantWithDefaultZoneFallback(localDateTime, zoneOffset);
    }

    @NotNull
    public static final LocalDateTime toLocalTimeWithDefaultZoneFallback(@NotNull Instant instant, @Nullable ZoneId zoneId) {
        Intrinsics.checkNotNullParameter(instant, "<this>");
        if (zoneId == null) {
            zoneId = ZoneId.systemDefault();
        }
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instant, zoneId);
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(this, zoneOffs…: ZoneId.systemDefault())");
        return localDateTimeOfInstant;
    }

    public static /* synthetic */ LocalDateTime toLocalTimeWithDefaultZoneFallback$default(Instant instant, ZoneId zoneId, int i, Object obj) {
        if ((i & 1) != 0) {
            zoneId = null;
        }
        return toLocalTimeWithDefaultZoneFallback(instant, zoneId);
    }
}
