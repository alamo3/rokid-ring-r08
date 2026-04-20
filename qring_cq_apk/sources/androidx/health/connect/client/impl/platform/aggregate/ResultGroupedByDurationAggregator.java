package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration;
import androidx.health.connect.client.records.InstantaneousRecord;
import androidx.health.connect.client.records.IntervalRecord;
import androidx.health.connect.client.records.Record;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import java.time.zone.ZoneRules;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003B5\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010*\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000'0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/ResultGroupedByDurationAggregator;", "Landroidx/health/connect/client/records/Record;", "T", "Landroidx/health/connect/client/impl/platform/aggregate/Aggregator;", "", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationResultGroupedByDurationWithMinTime;", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "timeRange", "Ljava/time/Duration;", "bucketDuration", "Lkotlin/Function1;", "Landroidx/health/connect/client/impl/platform/aggregate/InstantTimeRange;", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "initProcessor", "<init>", "(Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;Ljava/time/Duration;Lkotlin/jvm/functions/Function1;)V", "Ljava/time/Instant;", "time", "getBucketStartTime", "(Ljava/time/Instant;)Ljava/time/Instant;", "bucketStartTime", "getBucketTimeRange", "(Ljava/time/Instant;)Landroidx/health/connect/client/impl/platform/aggregate/InstantTimeRange;", "record", "", "filterAndAggregate", "(Landroidx/health/connect/client/records/Record;)V", "getResult", "()Ljava/util/List;", "a", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "b", "Ljava/time/Duration;", "c", "Lkotlin/jvm/functions/Function1;", "d", "Landroidx/health/connect/client/impl/platform/aggregate/InstantTimeRange;", "instantTimeRange", "", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessorWithZoneOffset;", "e", "Ljava/util/Map;", "bucketProcessors", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResultGroupByDurationAggregator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultGroupByDurationAggregator.kt\nandroidx/health/connect/client/impl/platform/aggregate/ResultGroupedByDurationAggregator\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,171:1\n361#2,7:172\n1549#3:179\n1620#3,3:180\n*S KotlinDebug\n*F\n+ 1 ResultGroupByDurationAggregator.kt\nandroidx/health/connect/client/impl/platform/aggregate/ResultGroupedByDurationAggregator\n*L\n87#1:172,7\n100#1:179\n100#1:180,3\n*E\n"})
public final class ResultGroupedByDurationAggregator<T extends Record> implements Aggregator<T, List<? extends AggregationResultGroupedByDurationWithMinTime>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TimeRange timeRange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Duration bucketDuration;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1 initProcessor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InstantTimeRange instantTimeRange;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Map bucketProcessors;

    public ResultGroupedByDurationAggregator(@NotNull TimeRange<?> timeRange, @NotNull Duration bucketDuration, @NotNull Function1<? super InstantTimeRange, ? extends AggregationProcessor<T>> initProcessor) {
        InstantTimeRange instantTimeRange;
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(bucketDuration, "bucketDuration");
        Intrinsics.checkNotNullParameter(initProcessor, "initProcessor");
        this.timeRange = timeRange;
        this.bucketDuration = bucketDuration;
        this.initProcessor = initProcessor;
        if (timeRange instanceof InstantTimeRange) {
            instantTimeRange = (InstantTimeRange) timeRange;
        } else {
            if (!(timeRange instanceof LocalTimeRange)) {
                throw new NoWhenBranchMatchedException();
            }
            Instant instant = ((LocalTimeRange) timeRange).getStartTime().toInstant(ZoneOffset.MAX);
            Intrinsics.checkNotNullExpressionValue(instant, "timeRange.startTime.toInstant(ZoneOffset.MAX)");
            Instant instant2 = ((LocalTimeRange) timeRange).getEndTime().toInstant(ZoneOffset.MIN);
            Intrinsics.checkNotNullExpressionValue(instant2, "timeRange.endTime.toInstant(ZoneOffset.MIN)");
            instantTimeRange = new InstantTimeRange(instant, instant2);
        }
        this.instantTimeRange = instantTimeRange;
        this.bucketProcessors = new LinkedHashMap();
    }

    private final Instant getBucketStartTime(Instant time) {
        Instant instantPlus = this.instantTimeRange.getStartTime().plus((TemporalAmount) this.bucketDuration.multipliedBy(Duration.between(this.instantTimeRange.getStartTime(), time).dividedBy(this.bucketDuration)));
        Intrinsics.checkNotNullExpressionValue(instantPlus, "instantTimeRange.startTi…etDuration)\n            )");
        return instantPlus;
    }

    private final InstantTimeRange getBucketTimeRange(Instant bucketStartTime) {
        Instant bucketEndTime = (Instant) ComparisonsKt.minOf(bucketStartTime.plus((TemporalAmount) this.bucketDuration), this.instantTimeRange.getEndTime());
        Intrinsics.checkNotNullExpressionValue(bucketEndTime, "bucketEndTime");
        return new InstantTimeRange(bucketStartTime, bucketEndTime);
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.Aggregator
    public void filterAndAggregate(@NotNull T record) {
        Instant bucketStartTime;
        Instant bucketStartTime2;
        Intrinsics.checkNotNullParameter(record, "record");
        if (!AggregatorUtils.a.contributesToAggregation$connect_client_release(record, this.timeRange)) {
            return;
        }
        Instant startTime = this.instantTimeRange.getStartTime();
        boolean z = record instanceof InstantaneousRecord;
        if (z) {
            bucketStartTime = getBucketStartTime(((InstantaneousRecord) record).getTime());
        } else {
            if (!(record instanceof IntervalRecord)) {
                throw new IllegalStateException(("Unsupported value for aggregation: " + record).toString());
            }
            bucketStartTime = getBucketStartTime(((IntervalRecord) record).getStartTime());
        }
        Object objMaxOf = ComparisonsKt.maxOf(startTime, bucketStartTime);
        if (z) {
            bucketStartTime2 = (Instant) objMaxOf;
        } else {
            if (!(record instanceof IntervalRecord)) {
                throw new IllegalStateException(("Unsupported value for aggregation: " + record).toString());
            }
            bucketStartTime2 = getBucketStartTime(((IntervalRecord) record).getEndTime());
        }
        while (true) {
            Instant instant = (Instant) objMaxOf;
            if (instant.compareTo(bucketStartTime2) > 0 || instant.compareTo(this.instantTimeRange.getEndTime()) >= 0) {
                return;
            }
            InstantTimeRange bucketTimeRange = getBucketTimeRange(instant);
            if (AggregatorUtils.a.contributesToAggregation$connect_client_release(record, bucketTimeRange)) {
                Map map = this.bucketProcessors;
                Object aggregationProcessorWithZoneOffset = map.get(objMaxOf);
                if (aggregationProcessorWithZoneOffset == null) {
                    aggregationProcessorWithZoneOffset = new AggregationProcessorWithZoneOffset((AggregationProcessor) this.initProcessor.invoke(bucketTimeRange), instant);
                    map.put(objMaxOf, aggregationProcessorWithZoneOffset);
                }
                ((AggregationProcessorWithZoneOffset) aggregationProcessorWithZoneOffset).processRecord(record);
            }
            objMaxOf = instant.plus((TemporalAmount) this.bucketDuration);
            Intrinsics.checkNotNullExpressionValue(objMaxOf, "bucketStartTime += bucketDuration");
        }
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.Aggregator
    @NotNull
    public List<? extends AggregationResultGroupedByDurationWithMinTime> getResult() {
        Collection<AggregationProcessorWithZoneOffset> collectionValues = this.bucketProcessors.values();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collectionValues, 10));
        for (AggregationProcessorWithZoneOffset aggregationProcessorWithZoneOffset : collectionValues) {
            InstantTimeRange bucketTimeRange = getBucketTimeRange(aggregationProcessorWithZoneOffset.getBucketStartTime());
            ZoneOffset zoneOffset = aggregationProcessorWithZoneOffset.getZoneOffset();
            if (zoneOffset == null) {
                ZoneRules rules = ZoneId.systemDefault().getRules();
                Instant minTime = aggregationProcessorWithZoneOffset.getMinTime();
                if (minTime == null) {
                    minTime = Instant.now();
                }
                zoneOffset = rules.getOffset(minTime);
            }
            AggregationResult processedAggregationResult = aggregationProcessorWithZoneOffset.getProcessedAggregationResult();
            Instant startTime = bucketTimeRange.getStartTime();
            Instant endTime = bucketTimeRange.getEndTime();
            Intrinsics.checkNotNullExpressionValue(zoneOffset, "zoneOffset");
            AggregationResultGroupedByDuration aggregationResultGroupedByDuration = new AggregationResultGroupedByDuration(processedAggregationResult, startTime, endTime, zoneOffset);
            Instant minTime2 = aggregationProcessorWithZoneOffset.getMinTime();
            if (minTime2 == null) {
                minTime2 = Instant.MAX;
            }
            Intrinsics.checkNotNullExpressionValue(minTime2, "it.minTime ?: Instant.MAX");
            arrayList.add(new AggregationResultGroupedByDurationWithMinTime(aggregationResultGroupedByDuration, minTime2));
        }
        return arrayList;
    }
}
