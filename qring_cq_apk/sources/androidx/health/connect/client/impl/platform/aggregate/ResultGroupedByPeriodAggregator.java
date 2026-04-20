package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod;
import androidx.health.connect.client.impl.platform.TimeExtensionsKt;
import androidx.health.connect.client.records.InstantaneousRecord;
import androidx.health.connect.client.records.IntervalRecord;
import androidx.health.connect.client.records.Record;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.chrono.ChronoLocalDateTime;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010%\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003B1\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R&\u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/ResultGroupedByPeriodAggregator;", "Landroidx/health/connect/client/records/Record;", "T", "Landroidx/health/connect/client/impl/platform/aggregate/Aggregator;", "", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "timeRange", "Ljava/time/Period;", "bucketPeriod", "Lkotlin/Function1;", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "initProcessor", "<init>", "(Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;Ljava/time/Period;Lkotlin/jvm/functions/Function1;)V", "Ljava/time/LocalDateTime;", "time", "getBucketStartTime", "(Ljava/time/LocalDateTime;)Ljava/time/LocalDateTime;", "bucketStartTime", "getBucketTimeRange", "(Ljava/time/LocalDateTime;)Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "record", "", "filterAndAggregate", "(Landroidx/health/connect/client/records/Record;)V", "getResult", "()Ljava/util/List;", "a", "Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "b", "Ljava/time/Period;", "c", "Lkotlin/jvm/functions/Function1;", "", "d", "Ljava/util/Map;", "bucketProcessors", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResultGroupedByPeriodAggregator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultGroupedByPeriodAggregator.kt\nandroidx/health/connect/client/impl/platform/aggregate/ResultGroupedByPeriodAggregator\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,109:1\n361#2,7:110\n125#3:117\n152#3,3:118\n*S KotlinDebug\n*F\n+ 1 ResultGroupedByPeriodAggregator.kt\nandroidx/health/connect/client/impl/platform/aggregate/ResultGroupedByPeriodAggregator\n*L\n79#1:110,7\n87#1:117\n87#1:118,3\n*E\n"})
public final class ResultGroupedByPeriodAggregator<T extends Record> implements Aggregator<T, List<? extends AggregationResultGroupedByPeriod>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final LocalTimeRange timeRange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Period bucketPeriod;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1 initProcessor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map bucketProcessors;

    public ResultGroupedByPeriodAggregator(@NotNull LocalTimeRange timeRange, @NotNull Period bucketPeriod, @NotNull Function1<? super LocalTimeRange, ? extends AggregationProcessor<T>> initProcessor) {
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(bucketPeriod, "bucketPeriod");
        Intrinsics.checkNotNullParameter(initProcessor, "initProcessor");
        this.timeRange = timeRange;
        this.bucketPeriod = bucketPeriod;
        this.initProcessor = initProcessor;
        this.bucketProcessors = new LinkedHashMap();
    }

    private final LocalDateTime getBucketStartTime(LocalDateTime time) {
        LocalDateTime startTime = this.timeRange.getStartTime();
        while (time.compareTo((ChronoLocalDateTime<?>) startTime) >= 0) {
            startTime = startTime.plus((TemporalAmount) this.bucketPeriod);
            Intrinsics.checkNotNullExpressionValue(startTime, "bucketEndTime += bucketPeriod");
        }
        LocalDateTime localDateTimeMinus = startTime.minus((TemporalAmount) this.bucketPeriod);
        Intrinsics.checkNotNullExpressionValue(localDateTimeMinus, "bucketEndTime - bucketPeriod");
        return localDateTimeMinus;
    }

    private final LocalTimeRange getBucketTimeRange(LocalDateTime bucketStartTime) {
        LocalDateTime bucketEndTime = (LocalDateTime) ComparisonsKt.minOf(bucketStartTime.plus((TemporalAmount) this.bucketPeriod), this.timeRange.getEndTime());
        Intrinsics.checkNotNullExpressionValue(bucketEndTime, "bucketEndTime");
        return new LocalTimeRange(bucketStartTime, bucketEndTime);
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.Aggregator
    public void filterAndAggregate(@NotNull T record) {
        LocalDateTime bucketStartTime;
        LocalDateTime bucketStartTime2;
        Intrinsics.checkNotNullParameter(record, "record");
        if (AggregatorUtils.a.contributesToAggregation$connect_client_release(record, this.timeRange)) {
            LocalDateTime startTime = this.timeRange.getStartTime();
            boolean z = record instanceof InstantaneousRecord;
            if (z) {
                InstantaneousRecord instantaneousRecord = (InstantaneousRecord) record;
                bucketStartTime = getBucketStartTime(TimeExtensionsKt.toLocalTimeWithDefaultZoneFallback(instantaneousRecord.getTime(), instantaneousRecord.getZoneOffset()));
            } else {
                if (!(record instanceof IntervalRecord)) {
                    throw new IllegalStateException(("Unsupported value for aggregation: " + record).toString());
                }
                IntervalRecord intervalRecord = (IntervalRecord) record;
                bucketStartTime = getBucketStartTime(TimeExtensionsKt.toLocalTimeWithDefaultZoneFallback(intervalRecord.getStartTime(), intervalRecord.getStartZoneOffset()));
            }
            LocalDateTime localDateTimePlus = (LocalDateTime) ComparisonsKt.maxOf(startTime, bucketStartTime);
            if (z) {
                bucketStartTime2 = localDateTimePlus;
            } else {
                if (!(record instanceof IntervalRecord)) {
                    throw new IllegalStateException(("Unsupported value for aggregation: " + record).toString());
                }
                IntervalRecord intervalRecord2 = (IntervalRecord) record;
                bucketStartTime2 = getBucketStartTime(TimeExtensionsKt.toLocalTimeWithDefaultZoneFallback(intervalRecord2.getEndTime(), intervalRecord2.getEndZoneOffset()));
            }
            while (localDateTimePlus.compareTo(bucketStartTime2) <= 0 && localDateTimePlus.compareTo((ChronoLocalDateTime<?>) this.timeRange.getEndTime()) < 0) {
                LocalTimeRange bucketTimeRange = getBucketTimeRange(localDateTimePlus);
                if (AggregatorUtils.a.contributesToAggregation$connect_client_release(record, bucketTimeRange)) {
                    Map map = this.bucketProcessors;
                    Object obj = map.get(localDateTimePlus);
                    if (obj == null) {
                        obj = (AggregationProcessor) this.initProcessor.invoke(bucketTimeRange);
                        map.put(localDateTimePlus, obj);
                    }
                    ((AggregationProcessor) obj).processRecord(record);
                }
                localDateTimePlus = localDateTimePlus.plus((TemporalAmount) this.bucketPeriod);
                Intrinsics.checkNotNullExpressionValue(localDateTimePlus, "bucketStartTime += bucketPeriod");
            }
        }
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.Aggregator
    @NotNull
    public List<? extends AggregationResultGroupedByPeriod> getResult() {
        Map map = this.bucketProcessors;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            LocalDateTime localDateTime = (LocalDateTime) entry.getKey();
            arrayList.add(new AggregationResultGroupedByPeriod(((AggregationProcessor) entry.getValue()).getProcessedAggregationResult(), localDateTime, getBucketTimeRange(localDateTime).getEndTime()));
        }
        return arrayList;
    }
}
