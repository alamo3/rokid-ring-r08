package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/AggregationResultGroupedByDurationWithMinTime;", "", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "aggregationResultGroupedByDuration", "Ljava/time/Instant;", "minTime", "<init>", "(Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;Ljava/time/Instant;)V", "component1", "()Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "component2", "()Ljava/time/Instant;", "copy", "(Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;Ljava/time/Instant;)Landroidx/health/connect/client/impl/platform/aggregate/AggregationResultGroupedByDurationWithMinTime;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "getAggregationResultGroupedByDuration", "b", "Ljava/time/Instant;", "getMinTime", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class AggregationResultGroupedByDurationWithMinTime {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final AggregationResultGroupedByDuration aggregationResultGroupedByDuration;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Instant minTime;

    public AggregationResultGroupedByDurationWithMinTime(@NotNull AggregationResultGroupedByDuration aggregationResultGroupedByDuration, @NotNull Instant minTime) {
        Intrinsics.checkNotNullParameter(aggregationResultGroupedByDuration, "aggregationResultGroupedByDuration");
        Intrinsics.checkNotNullParameter(minTime, "minTime");
        this.aggregationResultGroupedByDuration = aggregationResultGroupedByDuration;
        this.minTime = minTime;
    }

    public static /* synthetic */ AggregationResultGroupedByDurationWithMinTime copy$default(AggregationResultGroupedByDurationWithMinTime aggregationResultGroupedByDurationWithMinTime, AggregationResultGroupedByDuration aggregationResultGroupedByDuration, Instant instant, int i, Object obj) {
        if ((i & 1) != 0) {
            aggregationResultGroupedByDuration = aggregationResultGroupedByDurationWithMinTime.aggregationResultGroupedByDuration;
        }
        if ((i & 2) != 0) {
            instant = aggregationResultGroupedByDurationWithMinTime.minTime;
        }
        return aggregationResultGroupedByDurationWithMinTime.copy(aggregationResultGroupedByDuration, instant);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AggregationResultGroupedByDuration getAggregationResultGroupedByDuration() {
        return this.aggregationResultGroupedByDuration;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Instant getMinTime() {
        return this.minTime;
    }

    @NotNull
    public final AggregationResultGroupedByDurationWithMinTime copy(@NotNull AggregationResultGroupedByDuration aggregationResultGroupedByDuration, @NotNull Instant minTime) {
        Intrinsics.checkNotNullParameter(aggregationResultGroupedByDuration, "aggregationResultGroupedByDuration");
        Intrinsics.checkNotNullParameter(minTime, "minTime");
        return new AggregationResultGroupedByDurationWithMinTime(aggregationResultGroupedByDuration, minTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AggregationResultGroupedByDurationWithMinTime)) {
            return false;
        }
        AggregationResultGroupedByDurationWithMinTime aggregationResultGroupedByDurationWithMinTime = (AggregationResultGroupedByDurationWithMinTime) other;
        return Intrinsics.areEqual(this.aggregationResultGroupedByDuration, aggregationResultGroupedByDurationWithMinTime.aggregationResultGroupedByDuration) && Intrinsics.areEqual(this.minTime, aggregationResultGroupedByDurationWithMinTime.minTime);
    }

    @NotNull
    public final AggregationResultGroupedByDuration getAggregationResultGroupedByDuration() {
        return this.aggregationResultGroupedByDuration;
    }

    @NotNull
    public final Instant getMinTime() {
        return this.minTime;
    }

    public int hashCode() {
        return (this.aggregationResultGroupedByDuration.hashCode() * 31) + this.minTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "AggregationResultGroupedByDurationWithMinTime(aggregationResultGroupedByDuration=" + this.aggregationResultGroupedByDuration + ", minTime=" + this.minTime + ')';
    }
}
