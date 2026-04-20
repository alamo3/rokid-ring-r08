package androidx.health.connect.client.aggregate;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.records.metadata.DataOrigin;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001c\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0086\u0002¢\u0006\u0004\b\u0010\u0010\u0011J*\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0086\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0000H\u0080\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0007¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00028\u0007¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/health/connect/client/aggregate/AggregationResult;", "", "", "", "", "longValues", "", "doubleValues", "", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "dataOrigins", "<init>", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Set;)V", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "metric", "", "contains", "(Landroidx/health/connect/client/aggregate/AggregateMetric;)Z", "T", "get", "(Landroidx/health/connect/client/aggregate/AggregateMetric;)Ljava/lang/Object;", "other", "plus$connect_client_release", "(Landroidx/health/connect/client/aggregate/AggregationResult;)Landroidx/health/connect/client/aggregate/AggregationResult;", "plus", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/util/Map;", "getLongValues", "()Ljava/util/Map;", "b", "getDoubleValues", "c", "Ljava/util/Set;", "getDataOrigins", "()Ljava/util/Set;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AggregationResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Map longValues;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Map doubleValues;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Set dataOrigins;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public AggregationResult(@NotNull Map<String, Long> longValues, @NotNull Map<String, Double> doubleValues, @NotNull Set<DataOrigin> dataOrigins) {
        Intrinsics.checkNotNullParameter(longValues, "longValues");
        Intrinsics.checkNotNullParameter(doubleValues, "doubleValues");
        Intrinsics.checkNotNullParameter(dataOrigins, "dataOrigins");
        this.longValues = longValues;
        this.doubleValues = doubleValues;
        this.dataOrigins = dataOrigins;
    }

    public final boolean contains(@NotNull AggregateMetric<?> metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        AggregateMetric.Converter<?, ?> converter$connect_client_release = metric.getConverter$connect_client_release();
        if (converter$connect_client_release instanceof AggregateMetric.Converter.FromLong) {
            return this.longValues.containsKey(metric.getMetricKey());
        }
        if (converter$connect_client_release instanceof AggregateMetric.Converter.FromDouble) {
            return this.doubleValues.containsKey(metric.getMetricKey());
        }
        throw new NoWhenBranchMatchedException();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AggregationResult.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.health.connect.client.aggregate.AggregationResult");
        AggregationResult aggregationResult = (AggregationResult) other;
        return Intrinsics.areEqual(this.longValues, aggregationResult.longValues) && Intrinsics.areEqual(this.doubleValues, aggregationResult.doubleValues) && Intrinsics.areEqual(this.dataOrigins, aggregationResult.dataOrigins);
    }

    @Nullable
    public final <T> T get(@NotNull AggregateMetric<? extends T> metric) {
        Intrinsics.checkNotNullParameter(metric, "metric");
        AggregateMetric.Converter<?, ? extends T> converter$connect_client_release = metric.getConverter$connect_client_release();
        if (converter$connect_client_release instanceof AggregateMetric.Converter.FromLong) {
            Long l = (Long) this.longValues.get(metric.getMetricKey());
            if (l != null) {
                return metric.getConverter$connect_client_release().invoke(l);
            }
            return null;
        }
        if (!(converter$connect_client_release instanceof AggregateMetric.Converter.FromDouble)) {
            throw new NoWhenBranchMatchedException();
        }
        Double d = (Double) this.doubleValues.get(metric.getMetricKey());
        if (d != null) {
            return metric.getConverter$connect_client_release().invoke(d);
        }
        return null;
    }

    @NotNull
    public final Set<DataOrigin> getDataOrigins() {
        return this.dataOrigins;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final Map<String, Double> getDoubleValues() {
        return this.doubleValues;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @NotNull
    public final Map<String, Long> getLongValues() {
        return this.longValues;
    }

    public int hashCode() {
        return (((this.longValues.hashCode() * 31) + this.doubleValues.hashCode()) * 31) + this.dataOrigins.hashCode();
    }

    @NotNull
    public final AggregationResult plus$connect_client_release(@NotNull AggregationResult other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return new AggregationResult(MapsKt.plus(this.longValues, other.longValues), MapsKt.plus(this.doubleValues, other.doubleValues), SetsKt.plus(this.dataOrigins, (Iterable) other.dataOrigins));
    }

    @NotNull
    public String toString() {
        return "AggregationResult(longValues=" + this.longValues + ", doubleValues=" + this.doubleValues + ", dataOrigins=" + this.dataOrigins + ')';
    }
}
