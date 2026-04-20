package androidx.health.connect.client.impl.platform.aggregate;

import androidx.annotation.VisibleForTesting;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.impl.platform.TimeExtensionsKt;
import androidx.health.connect.client.records.SeriesRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\b\u0001\u0018\u0000*\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R!\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\n\u001a\u0006\u0012\u0002\b\u00030\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010-\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&\"\u0004\b,\u0010(R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u0015R \u00106\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u000303028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/SeriesAggregationProcessor;", "Landroidx/health/connect/client/records/SeriesRecord;", "T", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "Lkotlin/reflect/KClass;", "recordType", "", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "metrics", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "timeRange", "<init>", "(Lkotlin/reflect/KClass;Ljava/util/Set;Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;)V", "record", "", "processRecord", "(Landroidx/health/connect/client/records/SeriesRecord;)V", "Landroidx/health/connect/client/aggregate/AggregationResult;", "getProcessedAggregationResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "a", "Ljava/util/Set;", "getMetrics", "()Ljava/util/Set;", "b", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "getTimeRange", "()Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "Landroidx/health/connect/client/impl/platform/aggregate/AvgData;", "c", "Landroidx/health/connect/client/impl/platform/aggregate/AvgData;", "getAvgData", "()Landroidx/health/connect/client/impl/platform/aggregate/AvgData;", "avgData", "", "d", "Ljava/lang/Double;", "getMin", "()Ljava/lang/Double;", "setMin", "(Ljava/lang/Double;)V", "min", "e", "getMax", "setMax", "max", "", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "f", "dataOrigins", "Landroidx/health/connect/client/impl/platform/aggregate/AggregateMetricsInfo;", "", "g", "Landroidx/health/connect/client/impl/platform/aggregate/AggregateMetricsInfo;", "aggregateInfo", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@VisibleForTesting
@SourceDebugExtension({"SMAP\nSeriesRecordAggregationExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeriesRecordAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/SeriesAggregationProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,176:1\n1549#2:177\n1620#2,3:178\n766#2:181\n857#2,2:182\n1855#2,2:184\n1208#2,2:186\n1238#2,4:188\n*S KotlinDebug\n*F\n+ 1 SeriesRecordAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/SeriesAggregationProcessor\n*L\n139#1:177\n139#1:178,3\n145#1:181\n145#1:182,2\n146#1:184,2\n158#1:186,2\n158#1:188,4\n*E\n"})
public final class SeriesAggregationProcessor<T extends SeriesRecord<?>> implements AggregationProcessor<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Set metrics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final TimeRange timeRange;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AvgData avgData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Double min;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Double max;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Set dataOrigins;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final AggregateMetricsInfo aggregateInfo;

    public SeriesAggregationProcessor(@NotNull KClass<T> recordType, @NotNull Set<? extends AggregateMetric<?>> metrics, @NotNull TimeRange<?> timeRange) {
        Intrinsics.checkNotNullParameter(recordType, "recordType");
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        this.metrics = metrics;
        this.timeRange = timeRange;
        this.avgData = new AvgData(0, 0.0d, 3, null);
        this.dataOrigins = new LinkedHashSet();
        AggregateMetricsInfo aggregateMetricsInfo = (AggregateMetricsInfo) SeriesRecordAggregationExtensionsKt.a.get(recordType);
        if (aggregateMetricsInfo == null) {
            throw new IllegalArgumentException("Non supported fallback series record " + recordType);
        }
        this.aggregateInfo = aggregateMetricsInfo;
        if (SetsKt.setOf((Object[]) new AggregateMetric[]{aggregateMetricsInfo.getAverageMetric(), aggregateMetricsInfo.getMinMetric(), aggregateMetricsInfo.getMaxMetric()}).containsAll(metrics)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Invalid set of metrics ");
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(metrics, 10));
        Iterator<T> it = metrics.iterator();
        while (it.hasNext()) {
            arrayList.add(((AggregateMetric) it.next()).getMetricKey());
        }
        sb.append(arrayList);
        throw new IllegalStateException(sb.toString().toString());
    }

    @NotNull
    public final AvgData getAvgData() {
        return this.avgData;
    }

    @Nullable
    public final Double getMax() {
        return this.max;
    }

    @NotNull
    public final Set<AggregateMetric<?>> getMetrics() {
        return this.metrics;
    }

    @Nullable
    public final Double getMin() {
        return this.min;
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    @NotNull
    public AggregationResult getProcessedAggregationResult() {
        Map mapEmptyMap;
        double dDoubleValue;
        if (this.dataOrigins.isEmpty()) {
            mapEmptyMap = MapsKt.emptyMap();
        } else {
            Set<AggregateMetric> set = this.metrics;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
            for (AggregateMetric aggregateMetric : set) {
                String metricKey = aggregateMetric.getMetricKey();
                if (Intrinsics.areEqual(aggregateMetric, this.aggregateInfo.getAverageMetric())) {
                    dDoubleValue = this.avgData.average();
                } else if (Intrinsics.areEqual(aggregateMetric, this.aggregateInfo.getMaxMetric())) {
                    Double d = this.max;
                    Intrinsics.checkNotNull(d);
                    dDoubleValue = d.doubleValue();
                } else {
                    if (!Intrinsics.areEqual(aggregateMetric, this.aggregateInfo.getMinMetric())) {
                        throw new IllegalStateException(("Invalid fallback aggregation metric " + aggregateMetric.getMetricKey()).toString());
                    }
                    Double d2 = this.min;
                    Intrinsics.checkNotNull(d2);
                    dDoubleValue = d2.doubleValue();
                }
                linkedHashMap.put(metricKey, Double.valueOf(dDoubleValue));
            }
            mapEmptyMap = linkedHashMap;
        }
        return new AggregationResult(MapsKt.emptyMap(), mapEmptyMap, this.dataOrigins);
    }

    @NotNull
    public final TimeRange<?> getTimeRange() {
        return this.timeRange;
    }

    public final void setMax(@Nullable Double d) {
        this.max = d;
    }

    public final void setMin(@Nullable Double d) {
        this.min = d;
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    public void processRecord(@NotNull T record) {
        Intrinsics.checkNotNullParameter(record, "record");
        List samples = record.getSamples();
        ArrayList arrayList = new ArrayList();
        for (Object obj : samples) {
            if (TimeExtensionsKt.isWithin(AggregatorUtils.a.getTime$connect_client_release(obj), this.timeRange, record.getStartZoneOffset())) {
                arrayList.add(obj);
            }
        }
        for (Object obj2 : arrayList) {
            AvgData avgData = this.avgData;
            AggregatorUtils aggregatorUtils = AggregatorUtils.a;
            avgData.plusAssign(aggregatorUtils.getValue$connect_client_release(obj2));
            Double d = this.min;
            this.min = Double.valueOf(Math.min(d != null ? d.doubleValue() : aggregatorUtils.getValue$connect_client_release(obj2), aggregatorUtils.getValue$connect_client_release(obj2)));
            Double d2 = this.max;
            this.max = Double.valueOf(Math.max(d2 != null ? d2.doubleValue() : aggregatorUtils.getValue$connect_client_release(obj2), aggregatorUtils.getValue$connect_client_release(obj2)));
        }
        this.dataOrigins.add(record.getMetadata().getDataOrigin());
    }
}
