package androidx.health.connect.client.impl.platform.aggregate;

import androidx.annotation.RequiresApi;
import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.request.AggregateGroupByDurationRequest;
import androidx.health.connect.client.request.AggregateGroupByPeriodRequest;
import androidx.health.connect.client.request.AggregateRequest;
import androidx.health.connect.client.request.ReadRecordsRequest;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0005\u0010\u0006\u001a\"\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\b0\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0007H\u0080@¢\u0006\u0004\b\u0005\u0010\t\u001a\u001c\u0010\u0005\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0005\u0010\f\" \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/health/connect/client/HealthConnectClient;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "aggregateRequest", "", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationResultGroupedByDurationWithMinTime;", "aggregateBloodPressure", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/health/connect/client/request/AggregateRequest;", "Landroidx/health/connect/client/aggregate/AggregationResult;", "(Landroidx/health/connect/client/HealthConnectClient;Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "Landroidx/health/connect/client/units/Pressure;", "a", "Ljava/util/Set;", "BLOOD_PRESSURE_METRICS", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BloodPressureAggregationExtensionsKt {
    public static final Set a = SetsKt.setOf((Object[]) new AggregateMetric[]{BloodPressureRecord.t, BloodPressureRecord.v, BloodPressureRecord.u, BloodPressureRecord.q, BloodPressureRecord.s, BloodPressureRecord.r});

    @Nullable
    public static final Object aggregateBloodPressure(@NotNull HealthConnectClient healthConnectClient, @NotNull final AggregateGroupByDurationRequest aggregateGroupByDurationRequest, @NotNull Continuation<? super List<AggregationResultGroupedByDurationWithMinTime>> continuation) {
        return HealthConnectClientAggregationExtensionsKt.aggregate(healthConnectClient, new ReadRecordsRequest(Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), aggregateGroupByDurationRequest.getTimeRangeFilter(), aggregateGroupByDurationRequest.getDataOriginFilter$connect_client_release(), false, 0, null, 56, null), new ResultGroupedByDurationAggregator(TimeRangeFilterUtilsKt.createTimeRange(aggregateGroupByDurationRequest.getTimeRangeFilter()), aggregateGroupByDurationRequest.getTimeRangeSlicer(), new Function1<InstantTimeRange, AggregationProcessor<BloodPressureRecord>>() { // from class: androidx.health.connect.client.impl.platform.aggregate.BloodPressureAggregationExtensionsKt.aggregateBloodPressure.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final AggregationProcessor<BloodPressureRecord> invoke(InstantTimeRange it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new BloodPressureAggregationProcessor(aggregateGroupByDurationRequest.getMetrics$connect_client_release());
            }
        }), continuation);
    }

    @Nullable
    public static final Object aggregateBloodPressure(@NotNull HealthConnectClient healthConnectClient, @NotNull final AggregateGroupByPeriodRequest aggregateGroupByPeriodRequest, @NotNull Continuation<? super List<AggregationResultGroupedByPeriod>> continuation) {
        return HealthConnectClientAggregationExtensionsKt.aggregate(healthConnectClient, new ReadRecordsRequest(Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), aggregateGroupByPeriodRequest.getTimeRangeFilter(), aggregateGroupByPeriodRequest.getDataOriginFilter$connect_client_release(), false, 0, null, 56, null), new ResultGroupedByPeriodAggregator(TimeRangeFilterUtilsKt.createLocalTimeRange(aggregateGroupByPeriodRequest.getTimeRangeFilter()), aggregateGroupByPeriodRequest.getTimeRangeSlicer(), new Function1<LocalTimeRange, AggregationProcessor<BloodPressureRecord>>() { // from class: androidx.health.connect.client.impl.platform.aggregate.BloodPressureAggregationExtensionsKt.aggregateBloodPressure.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final AggregationProcessor<BloodPressureRecord> invoke(LocalTimeRange it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return new BloodPressureAggregationProcessor(aggregateGroupByPeriodRequest.getMetrics$connect_client_release());
            }
        }), continuation);
    }

    @Nullable
    public static final Object aggregateBloodPressure(@NotNull HealthConnectClient healthConnectClient, @NotNull AggregateRequest aggregateRequest, @NotNull Continuation<? super AggregationResult> continuation) {
        return HealthConnectClientAggregationExtensionsKt.aggregate(healthConnectClient, new ReadRecordsRequest(Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), aggregateRequest.getTimeRangeFilter(), aggregateRequest.getDataOriginFilter$connect_client_release(), false, 0, null, 56, null), new ResultAggregator(TimeRangeFilterUtilsKt.createTimeRange(aggregateRequest.getTimeRangeFilter()), new BloodPressureAggregationProcessor(aggregateRequest.getMetrics$connect_client_release())), continuation);
    }
}
