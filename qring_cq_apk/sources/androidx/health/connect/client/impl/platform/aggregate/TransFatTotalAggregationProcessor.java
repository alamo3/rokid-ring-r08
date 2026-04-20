package androidx.health.connect.client.impl.platform.aggregate;

import androidx.annotation.VisibleForTesting;
import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.units.Mass;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/TransFatTotalAggregationProcessor;", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "Landroidx/health/connect/client/records/NutritionRecord;", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "timeRange", "<init>", "(Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;)V", "record", "", "processRecord", "(Landroidx/health/connect/client/records/NutritionRecord;)V", "Landroidx/health/connect/client/aggregate/AggregationResult;", "getProcessedAggregationResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "a", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "", "b", "D", "total", "", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "c", "Ljava/util/Set;", "dataOrigins", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@VisibleForTesting
public final class TransFatTotalAggregationProcessor implements AggregationProcessor<NutritionRecord> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TimeRange timeRange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public double total;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Set dataOrigins;

    public TransFatTotalAggregationProcessor(@NotNull TimeRange<?> timeRange) {
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        this.timeRange = timeRange;
        this.dataOrigins = new LinkedHashSet();
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    @NotNull
    public AggregationResult getProcessedAggregationResult() {
        return new AggregationResult(MapsKt.emptyMap(), this.dataOrigins.isEmpty() ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.to(NutritionRecord.J0.getMetricKey(), Double.valueOf(this.total))), this.dataOrigins);
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    public void processRecord(@NotNull NutritionRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        double d = this.total;
        Mass transFat = record.getTransFat();
        Intrinsics.checkNotNull(transFat);
        this.total = d + (transFat.getGrams() * AggregatorUtils.a.sliceFactor$connect_client_release(record, this.timeRange));
        this.dataOrigins.add(record.getMetadata().getDataOrigin());
    }
}
