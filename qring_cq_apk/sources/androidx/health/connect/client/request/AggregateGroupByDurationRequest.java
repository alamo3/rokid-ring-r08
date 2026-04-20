package androidx.health.connect.client.request;

import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.records.metadata.DataOrigin;
import androidx.health.connect.client.time.TimeRangeFilter;
import java.time.Duration;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B9\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b!\u0010\u0017¨\u0006\""}, d2 = {"Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "", "", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "metrics", "Landroidx/health/connect/client/time/TimeRangeFilter;", "timeRangeFilter", "Ljava/time/Duration;", "timeRangeSlicer", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "dataOriginFilter", "<init>", "(Ljava/util/Set;Landroidx/health/connect/client/time/TimeRangeFilter;Ljava/time/Duration;Ljava/util/Set;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Ljava/util/Set;", "getMetrics$connect_client_release", "()Ljava/util/Set;", "b", "Landroidx/health/connect/client/time/TimeRangeFilter;", "getTimeRangeFilter$connect_client_release", "()Landroidx/health/connect/client/time/TimeRangeFilter;", "c", "Ljava/time/Duration;", "getTimeRangeSlicer$connect_client_release", "()Ljava/time/Duration;", "d", "getDataOriginFilter$connect_client_release", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AggregateGroupByDurationRequest {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Set metrics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TimeRangeFilter timeRangeFilter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Duration timeRangeSlicer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Set dataOriginFilter;

    public AggregateGroupByDurationRequest(@NotNull Set<? extends AggregateMetric<?>> metrics, @NotNull TimeRangeFilter timeRangeFilter, @NotNull Duration timeRangeSlicer, @NotNull Set<DataOrigin> dataOriginFilter) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(timeRangeFilter, "timeRangeFilter");
        Intrinsics.checkNotNullParameter(timeRangeSlicer, "timeRangeSlicer");
        Intrinsics.checkNotNullParameter(dataOriginFilter, "dataOriginFilter");
        this.metrics = metrics;
        this.timeRangeFilter = timeRangeFilter;
        this.timeRangeSlicer = timeRangeSlicer;
        this.dataOriginFilter = dataOriginFilter;
        if ((timeRangeFilter.getLocalStartTime() != null || timeRangeFilter.getLocalEndTime() != null) && !Intrinsics.areEqual(timeRangeSlicer, Duration.ofMinutes(timeRangeSlicer.toMinutes()))) {
            throw new IllegalArgumentException("Either set Duration with at least MINUTE units or use AggregateGroupByPeriodRequest");
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AggregateGroupByDurationRequest.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.health.connect.client.request.AggregateGroupByDurationRequest");
        AggregateGroupByDurationRequest aggregateGroupByDurationRequest = (AggregateGroupByDurationRequest) other;
        return Intrinsics.areEqual(this.metrics, aggregateGroupByDurationRequest.metrics) && Intrinsics.areEqual(this.timeRangeFilter, aggregateGroupByDurationRequest.timeRangeFilter) && Intrinsics.areEqual(this.timeRangeSlicer, aggregateGroupByDurationRequest.timeRangeSlicer) && Intrinsics.areEqual(this.dataOriginFilter, aggregateGroupByDurationRequest.dataOriginFilter);
    }

    @NotNull
    public final Set<DataOrigin> getDataOriginFilter$connect_client_release() {
        return this.dataOriginFilter;
    }

    @NotNull
    public final Set<AggregateMetric<?>> getMetrics$connect_client_release() {
        return this.metrics;
    }

    @NotNull
    /* JADX INFO: renamed from: getTimeRangeFilter$connect_client_release, reason: from getter */
    public final TimeRangeFilter getTimeRangeFilter() {
        return this.timeRangeFilter;
    }

    @NotNull
    /* JADX INFO: renamed from: getTimeRangeSlicer$connect_client_release, reason: from getter */
    public final Duration getTimeRangeSlicer() {
        return this.timeRangeSlicer;
    }

    public int hashCode() {
        return (((((this.metrics.hashCode() * 31) + this.timeRangeFilter.hashCode()) * 31) + this.timeRangeSlicer.hashCode()) * 31) + this.dataOriginFilter.hashCode();
    }

    public /* synthetic */ AggregateGroupByDurationRequest(Set set, TimeRangeFilter timeRangeFilter, Duration duration, Set set2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, timeRangeFilter, duration, (i & 8) != 0 ? SetsKt.emptySet() : set2);
    }
}
