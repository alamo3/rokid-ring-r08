package androidx.health.connect.client.impl.platform.aggregate;

import androidx.annotation.VisibleForTesting;
import androidx.health.connect.client.aggregate.AggregateMetric;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\f\u0010\nJF\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\n¨\u0006 "}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/AggregateMetricsInfo;", "", "T", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "averageMetric", "minMetric", "maxMetric", "<init>", "(Landroidx/health/connect/client/aggregate/AggregateMetric;Landroidx/health/connect/client/aggregate/AggregateMetric;Landroidx/health/connect/client/aggregate/AggregateMetric;)V", "component1", "()Landroidx/health/connect/client/aggregate/AggregateMetric;", "component2", "component3", "copy", "(Landroidx/health/connect/client/aggregate/AggregateMetric;Landroidx/health/connect/client/aggregate/AggregateMetric;Landroidx/health/connect/client/aggregate/AggregateMetric;)Landroidx/health/connect/client/impl/platform/aggregate/AggregateMetricsInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "getAverageMetric", "b", "getMinMetric", "c", "getMaxMetric", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@VisibleForTesting
public final /* data */ class AggregateMetricsInfo<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final AggregateMetric averageMetric;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final AggregateMetric minMetric;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final AggregateMetric maxMetric;

    public AggregateMetricsInfo(@NotNull AggregateMetric<? extends T> averageMetric, @NotNull AggregateMetric<? extends T> minMetric, @NotNull AggregateMetric<? extends T> maxMetric) {
        Intrinsics.checkNotNullParameter(averageMetric, "averageMetric");
        Intrinsics.checkNotNullParameter(minMetric, "minMetric");
        Intrinsics.checkNotNullParameter(maxMetric, "maxMetric");
        this.averageMetric = averageMetric;
        this.minMetric = minMetric;
        this.maxMetric = maxMetric;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AggregateMetricsInfo copy$default(AggregateMetricsInfo aggregateMetricsInfo, AggregateMetric aggregateMetric, AggregateMetric aggregateMetric2, AggregateMetric aggregateMetric3, int i, Object obj) {
        if ((i & 1) != 0) {
            aggregateMetric = aggregateMetricsInfo.averageMetric;
        }
        if ((i & 2) != 0) {
            aggregateMetric2 = aggregateMetricsInfo.minMetric;
        }
        if ((i & 4) != 0) {
            aggregateMetric3 = aggregateMetricsInfo.maxMetric;
        }
        return aggregateMetricsInfo.copy(aggregateMetric, aggregateMetric2, aggregateMetric3);
    }

    @NotNull
    public final AggregateMetric<T> component1() {
        return this.averageMetric;
    }

    @NotNull
    public final AggregateMetric<T> component2() {
        return this.minMetric;
    }

    @NotNull
    public final AggregateMetric<T> component3() {
        return this.maxMetric;
    }

    @NotNull
    public final AggregateMetricsInfo<T> copy(@NotNull AggregateMetric<? extends T> averageMetric, @NotNull AggregateMetric<? extends T> minMetric, @NotNull AggregateMetric<? extends T> maxMetric) {
        Intrinsics.checkNotNullParameter(averageMetric, "averageMetric");
        Intrinsics.checkNotNullParameter(minMetric, "minMetric");
        Intrinsics.checkNotNullParameter(maxMetric, "maxMetric");
        return new AggregateMetricsInfo<>(averageMetric, minMetric, maxMetric);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AggregateMetricsInfo)) {
            return false;
        }
        AggregateMetricsInfo aggregateMetricsInfo = (AggregateMetricsInfo) other;
        return Intrinsics.areEqual(this.averageMetric, aggregateMetricsInfo.averageMetric) && Intrinsics.areEqual(this.minMetric, aggregateMetricsInfo.minMetric) && Intrinsics.areEqual(this.maxMetric, aggregateMetricsInfo.maxMetric);
    }

    @NotNull
    public final AggregateMetric<T> getAverageMetric() {
        return this.averageMetric;
    }

    @NotNull
    public final AggregateMetric<T> getMaxMetric() {
        return this.maxMetric;
    }

    @NotNull
    public final AggregateMetric<T> getMinMetric() {
        return this.minMetric;
    }

    public int hashCode() {
        return (((this.averageMetric.hashCode() * 31) + this.minMetric.hashCode()) * 31) + this.maxMetric.hashCode();
    }

    @NotNull
    public String toString() {
        return "AggregateMetricsInfo(averageMetric=" + this.averageMetric + ", minMetric=" + this.minMetric + ", maxMetric=" + this.maxMetric + ')';
    }
}
