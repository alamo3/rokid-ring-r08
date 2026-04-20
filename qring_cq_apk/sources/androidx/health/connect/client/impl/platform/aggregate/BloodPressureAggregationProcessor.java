package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.records.BloodPressureRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR!\u0010\u0005\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R&\u0010\u0018\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0004\u0012\u0004\u0012\u00020\u00150\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0010¨\u0006 "}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/BloodPressureAggregationProcessor;", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "Landroidx/health/connect/client/records/BloodPressureRecord;", "", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "metrics", "<init>", "(Ljava/util/Set;)V", "record", "", "processRecord", "(Landroidx/health/connect/client/records/BloodPressureRecord;)V", "Landroidx/health/connect/client/aggregate/AggregationResult;", "getProcessedAggregationResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "a", "Ljava/util/Set;", "getMetrics", "()Ljava/util/Set;", "", "Landroidx/health/connect/client/units/Pressure;", "Landroidx/health/connect/client/impl/platform/aggregate/AvgData;", "b", "Ljava/util/Map;", "avgDataMap", "", "c", "minMaxMap", "", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "d", "dataOrigins", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodPressureAggregationExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodPressureAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/BloodPressureAggregationProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,167:1\n1549#2:168\n1620#2,3:169\n1208#2,2:172\n1238#2,4:174\n*S KotlinDebug\n*F\n+ 1 BloodPressureAggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/BloodPressureAggregationProcessor\n*L\n106#1:168\n106#1:169,3\n149#1:172,2\n149#1:174,4\n*E\n"})
public final class BloodPressureAggregationProcessor implements AggregationProcessor<BloodPressureRecord> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Set metrics;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map avgDataMap;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map minMaxMap;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Set dataOrigins;

    public BloodPressureAggregationProcessor(@NotNull Set<? extends AggregateMetric<?>> metrics) {
        Intrinsics.checkNotNullParameter(metrics, "metrics");
        this.metrics = metrics;
        this.avgDataMap = new LinkedHashMap();
        this.minMaxMap = new LinkedHashMap();
        this.dataOrigins = new LinkedHashSet();
        if (!BloodPressureAggregationExtensionsKt.a.containsAll(metrics)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Invalid set of blood pressure fallback aggregation metrics ");
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(metrics, 10));
            Iterator<T> it = metrics.iterator();
            while (it.hasNext()) {
                arrayList.add(((AggregateMetric) it.next()).getMetricKey());
            }
            sb.append(arrayList);
            throw new IllegalStateException(sb.toString().toString());
        }
        for (AggregateMetric<?> aggregateMetric : metrics) {
            if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.t) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.q)) {
                this.avgDataMap.put(aggregateMetric, new AvgData(0, 0.0d, 3, null));
            } else {
                if (!(Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.v) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.u) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.s) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.r))) {
                    throw new IllegalStateException(("Invalid blood pressure fallback aggregation metric " + aggregateMetric.getMetricKey()).toString());
                }
                this.minMaxMap.put(aggregateMetric, null);
            }
        }
    }

    @NotNull
    public final Set<AggregateMetric<?>> getMetrics() {
        return this.metrics;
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
                if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.t) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.q)) {
                    Object obj = this.avgDataMap.get(aggregateMetric);
                    Intrinsics.checkNotNull(obj);
                    dDoubleValue = ((AvgData) obj).average();
                } else {
                    if (!(Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.v) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.u) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.s) ? true : Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.r))) {
                        throw new IllegalStateException(("Invalid blood pressure fallback aggregation type " + aggregateMetric.getMetricKey()).toString());
                    }
                    Object obj2 = this.minMaxMap.get(aggregateMetric);
                    Intrinsics.checkNotNull(obj2);
                    dDoubleValue = ((Number) obj2).doubleValue();
                }
                linkedHashMap.put(metricKey, Double.valueOf(dDoubleValue));
            }
            mapEmptyMap = linkedHashMap;
        }
        return new AggregationResult(MapsKt.emptyMap(), mapEmptyMap, this.dataOrigins);
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    public void processRecord(@NotNull BloodPressureRecord record) {
        Intrinsics.checkNotNullParameter(record, "record");
        double value = record.getDiastolic().getValue();
        double value2 = record.getSystolic().getValue();
        for (AggregateMetric aggregateMetric : this.metrics) {
            if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.t)) {
                Object obj = this.avgDataMap.get(aggregateMetric);
                Intrinsics.checkNotNull(obj);
                ((AvgData) obj).plusAssign(value);
            } else if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.v)) {
                Map map = this.minMaxMap;
                Double d = (Double) map.get(aggregateMetric);
                map.put(aggregateMetric, Double.valueOf(Math.max(d != null ? d.doubleValue() : value, value)));
            } else if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.u)) {
                Map map2 = this.minMaxMap;
                Double d2 = (Double) map2.get(aggregateMetric);
                map2.put(aggregateMetric, Double.valueOf(Math.min(d2 != null ? d2.doubleValue() : value, value)));
            } else if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.q)) {
                Object obj2 = this.avgDataMap.get(aggregateMetric);
                Intrinsics.checkNotNull(obj2);
                ((AvgData) obj2).plusAssign(value2);
            } else if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.s)) {
                Map map3 = this.minMaxMap;
                Double d3 = (Double) map3.get(aggregateMetric);
                map3.put(aggregateMetric, Double.valueOf(Math.max(d3 != null ? d3.doubleValue() : value2, value2)));
            } else if (Intrinsics.areEqual(aggregateMetric, BloodPressureRecord.r)) {
                Map map4 = this.minMaxMap;
                Double d4 = (Double) map4.get(aggregateMetric);
                map4.put(aggregateMetric, Double.valueOf(Math.min(d4 != null ? d4.doubleValue() : value2, value2)));
            }
            this.dataOrigins.add(record.getMetadata().getDataOrigin());
        }
    }
}
