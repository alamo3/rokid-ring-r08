package androidx.health.connect.client.impl.platform.aggregate;

import androidx.annotation.RequiresApi;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.SeriesRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.request.AggregateGroupByDurationRequest;
import androidx.health.connect.client.request.AggregateGroupByPeriodRequest;
import androidx.health.connect.client.request.AggregateRequest;
import androidx.health.connect.client.request.ReadRecordsRequest;
import java.time.Duration;
import java.time.Period;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\u001a,\u0010\u0006\u001a\u00020\u0005\"\u000e\b\u0000\u0010\u0001\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0080H¢\u0006\u0004\b\u0006\u0010\u0007\u001a2\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\n0\t\"\u000e\b\u0000\u0010\u0001\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\bH\u0080H¢\u0006\u0004\b\u0006\u0010\u000b\u001a2\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\t\"\u000e\b\u0000\u0010\u0001\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\fH\u0080H¢\u0006\u0004\b\u0006\u0010\u000e\":\u0010\u0016\u001a(\u0012\u0012\u0012\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00020\u00110\u00000\u0010\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00130\u00120\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/health/connect/client/records/SeriesRecord;", "T", "Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/health/connect/client/request/AggregateRequest;", "aggregateRequest", "Landroidx/health/connect/client/aggregate/AggregationResult;", "aggregateSeries", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationResultGroupedByDurationWithMinTime;", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lkotlin/reflect/KClass;", "", "Landroidx/health/connect/client/impl/platform/aggregate/AggregateMetricsInfo;", "", "a", "Ljava/util/Map;", "RECORDS_TO_AGGREGATE_METRICS_INFO_MAP", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SeriesRecordAggregationExtensionsKt {
    public static final Map a = MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(CyclingPedalingCadenceRecord.class), new AggregateMetricsInfo(CyclingPedalingCadenceRecord.i, CyclingPedalingCadenceRecord.j, CyclingPedalingCadenceRecord.k)), TuplesKt.to(Reflection.getOrCreateKotlinClass(SpeedRecord.class), new AggregateMetricsInfo(SpeedRecord.i, SpeedRecord.j, SpeedRecord.k)), TuplesKt.to(Reflection.getOrCreateKotlinClass(StepsCadenceRecord.class), new AggregateMetricsInfo(StepsCadenceRecord.h, StepsCadenceRecord.i, StepsCadenceRecord.j)));

    public static final /* synthetic */ <T extends SeriesRecord<?>> Object aggregateSeries(HealthConnectClient healthConnectClient, AggregateRequest aggregateRequest, Continuation<? super AggregationResult> continuation) throws Throwable {
        TimeRange<?> timeRangeCreateTimeRange = TimeRangeFilterUtilsKt.createTimeRange(aggregateRequest.getTimeRangeFilter());
        Intrinsics.reifiedOperationMarker(4, "T");
        ReadRecordsRequest readRecordsRequest = new ReadRecordsRequest(Reflection.getOrCreateKotlinClass(SeriesRecord.class), TimeRangeFilterUtilsKt.withBufferedStart(aggregateRequest.getTimeRangeFilter()), aggregateRequest.getDataOriginFilter$connect_client_release(), false, 0, null, 56, null);
        Intrinsics.reifiedOperationMarker(4, "T");
        ResultAggregator resultAggregator = new ResultAggregator(timeRangeCreateTimeRange, new SeriesAggregationProcessor(Reflection.getOrCreateKotlinClass(SeriesRecord.class), aggregateRequest.getMetrics$connect_client_release(), timeRangeCreateTimeRange));
        InlineMarker.mark(0);
        Object objAggregate = HealthConnectClientAggregationExtensionsKt.aggregate(healthConnectClient, readRecordsRequest, resultAggregator, continuation);
        InlineMarker.mark(1);
        return objAggregate;
    }

    public static final /* synthetic */ <T extends SeriesRecord<?>> Object aggregateSeries(HealthConnectClient healthConnectClient, final AggregateGroupByPeriodRequest aggregateGroupByPeriodRequest, Continuation<? super List<AggregationResultGroupedByPeriod>> continuation) throws Throwable {
        Intrinsics.reifiedOperationMarker(4, "T");
        ReadRecordsRequest readRecordsRequest = new ReadRecordsRequest(Reflection.getOrCreateKotlinClass(SeriesRecord.class), TimeRangeFilterUtilsKt.withBufferedStart(aggregateGroupByPeriodRequest.getTimeRangeFilter()), aggregateGroupByPeriodRequest.getDataOriginFilter$connect_client_release(), false, 0, null, 56, null);
        LocalTimeRange localTimeRangeCreateLocalTimeRange = TimeRangeFilterUtilsKt.createLocalTimeRange(aggregateGroupByPeriodRequest.getTimeRangeFilter());
        Period timeRangeSlicer = aggregateGroupByPeriodRequest.getTimeRangeSlicer();
        Intrinsics.needClassReification();
        ResultGroupedByPeriodAggregator resultGroupedByPeriodAggregator = new ResultGroupedByPeriodAggregator(localTimeRangeCreateLocalTimeRange, timeRangeSlicer, new Function1<LocalTimeRange, AggregationProcessor<T>>() { // from class: androidx.health.connect.client.impl.platform.aggregate.SeriesRecordAggregationExtensionsKt.aggregateSeries.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final AggregationProcessor<T> invoke(LocalTimeRange it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.reifiedOperationMarker(4, "T");
                return new SeriesAggregationProcessor(Reflection.getOrCreateKotlinClass(SeriesRecord.class), aggregateGroupByPeriodRequest.getMetrics$connect_client_release(), it);
            }
        });
        InlineMarker.mark(0);
        Object objAggregate = HealthConnectClientAggregationExtensionsKt.aggregate(healthConnectClient, readRecordsRequest, resultGroupedByPeriodAggregator, continuation);
        InlineMarker.mark(1);
        return objAggregate;
    }

    public static final /* synthetic */ <T extends SeriesRecord<?>> Object aggregateSeries(HealthConnectClient healthConnectClient, final AggregateGroupByDurationRequest aggregateGroupByDurationRequest, Continuation<? super List<AggregationResultGroupedByDurationWithMinTime>> continuation) throws Throwable {
        Intrinsics.reifiedOperationMarker(4, "T");
        ReadRecordsRequest readRecordsRequest = new ReadRecordsRequest(Reflection.getOrCreateKotlinClass(SeriesRecord.class), TimeRangeFilterUtilsKt.withBufferedStart(aggregateGroupByDurationRequest.getTimeRangeFilter()), aggregateGroupByDurationRequest.getDataOriginFilter$connect_client_release(), false, 0, null, 56, null);
        TimeRange<?> timeRangeCreateTimeRange = TimeRangeFilterUtilsKt.createTimeRange(aggregateGroupByDurationRequest.getTimeRangeFilter());
        Duration timeRangeSlicer = aggregateGroupByDurationRequest.getTimeRangeSlicer();
        Intrinsics.needClassReification();
        ResultGroupedByDurationAggregator resultGroupedByDurationAggregator = new ResultGroupedByDurationAggregator(timeRangeCreateTimeRange, timeRangeSlicer, new Function1<InstantTimeRange, AggregationProcessor<T>>() { // from class: androidx.health.connect.client.impl.platform.aggregate.SeriesRecordAggregationExtensionsKt.aggregateSeries.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final AggregationProcessor<T> invoke(InstantTimeRange it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Intrinsics.reifiedOperationMarker(4, "T");
                return new SeriesAggregationProcessor(Reflection.getOrCreateKotlinClass(SeriesRecord.class), aggregateGroupByDurationRequest.getMetrics$connect_client_release(), it);
            }
        });
        InlineMarker.mark(0);
        Object objAggregate = HealthConnectClientAggregationExtensionsKt.aggregate(healthConnectClient, readRecordsRequest, resultGroupedByDurationAggregator, continuation);
        InlineMarker.mark(1);
        return objAggregate;
    }
}
