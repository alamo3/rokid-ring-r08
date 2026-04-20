package androidx.health.connect.client.impl.platform.aggregate;

import android.os.ext.SdkExtensions;
import androidx.annotation.RequiresApi;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.request.AggregateGroupByDurationRequest;
import androidx.health.connect.client.request.AggregateGroupByPeriodRequest;
import androidx.health.connect.client.request.AggregateRequest;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\u001a+\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u0005\u001a\u00020\u0007*\u00020\u00072\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\b\u001a+\u0010\u0005\u001a\u00020\t*\u00020\t2\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u0002H\u0000¢\u0006\u0004\b\u000b\u0010\f\"$\u0010\u0012\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Landroidx/health/connect/client/request/AggregateRequest;", "Lkotlin/Function1;", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "", "predicate", "withFilteredMetrics", "(Landroidx/health/connect/client/request/AggregateRequest;Lkotlin/jvm/functions/Function1;)Landroidx/health/connect/client/request/AggregateRequest;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "(Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;Lkotlin/jvm/functions/Function1;)Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "(Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;Lkotlin/jvm/functions/Function1;)Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "isPlatformSupportedMetric", "(Landroidx/health/connect/client/aggregate/AggregateMetric;)Z", "", "a", "Ljava/util/Set;", "getAGGREGATE_METRICS_ADDED_IN_SDK_EXT_10", "()Ljava/util/Set;", "AGGREGATE_METRICS_ADDED_IN_SDK_EXT_10", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAggregationExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/AggregationExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n766#2:87\n857#2,2:88\n766#2:90\n857#2,2:91\n766#2:93\n857#2,2:94\n*S KotlinDebug\n*F\n+ 1 AggregationExtensions.kt\nandroidx/health/connect/client/impl/platform/aggregate/AggregationExtensionsKt\n*L\n35#1:87\n35#1:88,2\n41#1:90\n41#1:91,2\n51#1:93\n51#1:94,2\n*E\n"})
public final class AggregationExtensionsKt {
    public static final Set a = SetsKt.setOf((Object[]) new AggregateMetric[]{BloodPressureRecord.t, BloodPressureRecord.v, BloodPressureRecord.u, BloodPressureRecord.q, BloodPressureRecord.s, BloodPressureRecord.r, CyclingPedalingCadenceRecord.i, CyclingPedalingCadenceRecord.k, CyclingPedalingCadenceRecord.j, NutritionRecord.J0, SpeedRecord.i, SpeedRecord.k, SpeedRecord.j, StepsCadenceRecord.h, StepsCadenceRecord.j, StepsCadenceRecord.i});

    @NotNull
    public static final Set<AggregateMetric<?>> getAGGREGATE_METRICS_ADDED_IN_SDK_EXT_10() {
        return a;
    }

    public static final boolean isPlatformSupportedMetric(@NotNull AggregateMetric<?> aggregateMetric) {
        Intrinsics.checkNotNullParameter(aggregateMetric, "<this>");
        return SdkExtensions.getExtensionVersion(34) >= 10 || !a.contains(aggregateMetric);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final AggregateRequest withFilteredMetrics(@NotNull AggregateRequest aggregateRequest, @NotNull Function1<? super AggregateMetric<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(aggregateRequest, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Set<AggregateMetric<?>> metrics$connect_client_release = aggregateRequest.getMetrics$connect_client_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : metrics$connect_client_release) {
            if (predicate.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return new AggregateRequest(CollectionsKt.toSet(arrayList), aggregateRequest.getTimeRangeFilter(), aggregateRequest.getDataOriginFilter$connect_client_release());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final AggregateGroupByPeriodRequest withFilteredMetrics(@NotNull AggregateGroupByPeriodRequest aggregateGroupByPeriodRequest, @NotNull Function1<? super AggregateMetric<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(aggregateGroupByPeriodRequest, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Set<AggregateMetric<?>> metrics$connect_client_release = aggregateGroupByPeriodRequest.getMetrics$connect_client_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : metrics$connect_client_release) {
            if (predicate.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return new AggregateGroupByPeriodRequest(CollectionsKt.toSet(arrayList), aggregateGroupByPeriodRequest.getTimeRangeFilter(), aggregateGroupByPeriodRequest.getTimeRangeSlicer(), aggregateGroupByPeriodRequest.getDataOriginFilter$connect_client_release());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final AggregateGroupByDurationRequest withFilteredMetrics(@NotNull AggregateGroupByDurationRequest aggregateGroupByDurationRequest, @NotNull Function1<? super AggregateMetric<?>, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(aggregateGroupByDurationRequest, "<this>");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        Set<AggregateMetric<?>> metrics$connect_client_release = aggregateGroupByDurationRequest.getMetrics$connect_client_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : metrics$connect_client_release) {
            if (predicate.invoke(obj).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return new AggregateGroupByDurationRequest(CollectionsKt.toSet(arrayList), aggregateGroupByDurationRequest.getTimeRangeFilter(), aggregateGroupByDurationRequest.getTimeRangeSlicer(), aggregateGroupByDurationRequest.getDataOriginFilter$connect_client_release());
    }
}
