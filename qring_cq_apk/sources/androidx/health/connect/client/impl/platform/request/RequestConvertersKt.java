package androidx.health.connect.client.impl.platform.request;

import android.health.connect.AggregateRecordsRequest;
import android.health.connect.LocalTimeRangeFilter;
import android.health.connect.ReadRecordsRequestUsingFilters;
import android.health.connect.TimeInstantRangeFilter;
import android.health.connect.changelog.ChangeLogTokenRequest;
import android.health.connect.datatypes.AggregationType;
import android.health.connect.datatypes.Record;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.impl.platform.aggregate.AggregationExtensionsKt;
import androidx.health.connect.client.impl.platform.aggregate.AggregationMappingsKt;
import androidx.health.connect.client.impl.platform.records.MetadataConvertersKt;
import androidx.health.connect.client.impl.platform.records.RecordConvertersKt;
import androidx.health.connect.client.records.metadata.DataOrigin;
import androidx.health.connect.client.request.AggregateGroupByDurationRequest;
import androidx.health.connect.client.request.AggregateGroupByPeriodRequest;
import androidx.health.connect.client.request.AggregateRequest;
import androidx.health.connect.client.request.ChangesTokenRequest;
import androidx.health.connect.client.request.ReadRecordsRequest;
import androidx.health.connect.client.time.TimeRangeFilter;
import com.realsil.sdk.bbpro.u1.m;
import com.realsil.sdk.bbpro.u1.n;
import com.realsil.sdk.bbpro.u1.o;
import com.realsil.sdk.bbpro.u1.p;
import com.realsil.sdk.bbpro.u1.q;
import com.realsil.sdk.bbpro.u1.r;
import com.realsil.sdk.bbpro.u1.s;
import com.realsil.sdk.bbpro.u1.u;
import com.realsil.sdk.bbpro.u1.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a\u0010\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b*\u00020\t\u001a\u0010\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b*\u00020\n\u001a\u0010\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b*\u00020\u000b\u001a\n\u0010\u0007\u001a\u00020\f*\u00020\r\u001a\u001a\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000e*\n\u0012\u0006\b\u0001\u0012\u00020\u00110\u0010\u001a\n\u0010\u0012\u001a\u00020\u0013*\u00020\u0006¨\u0006\u0014"}, d2 = {"toAggregationType", "Landroid/health/connect/datatypes/AggregationType;", "", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "toPlatformLocalTimeRangeFilter", "Landroid/health/connect/LocalTimeRangeFilter;", "Landroidx/health/connect/client/time/TimeRangeFilter;", "toPlatformRequest", "Landroid/health/connect/AggregateRecordsRequest;", "Landroidx/health/connect/client/request/AggregateGroupByDurationRequest;", "Landroidx/health/connect/client/request/AggregateGroupByPeriodRequest;", "Landroidx/health/connect/client/request/AggregateRequest;", "Landroid/health/connect/changelog/ChangeLogTokenRequest;", "Landroidx/health/connect/client/request/ChangesTokenRequest;", "Landroid/health/connect/ReadRecordsRequestUsingFilters;", "Landroid/health/connect/datatypes/Record;", "Landroidx/health/connect/client/request/ReadRecordsRequest;", "Landroidx/health/connect/client/records/Record;", "toPlatformTimeRangeFilter", "Landroid/health/connect/TimeRangeFilter;", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RequiresApi(api = 34)
@RestrictTo({RestrictTo.Scope.LIBRARY})
@SourceDebugExtension({"SMAP\nRequestConverters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestConverters.kt\nandroidx/health/connect/client/impl/platform/request/RequestConvertersKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,144:1\n1855#2,2:145\n1855#2,2:148\n1855#2,2:150\n1855#2,2:152\n766#2:154\n857#2,2:155\n1855#2,2:157\n1855#2,2:159\n766#2:161\n857#2,2:162\n1855#2,2:164\n1855#2,2:166\n766#2:168\n857#2,2:169\n1855#2,2:171\n1#3:147\n*S KotlinDebug\n*F\n+ 1 RequestConverters.kt\nandroidx/health/connect/client/impl/platform/request/RequestConvertersKt\n*L\n62#1:145,2\n89#1:148,2\n90#1:150,2\n98#1:152,2\n100#1:154\n100#1:155,2\n101#1:157,2\n109#1:159,2\n111#1:161\n111#1:162,2\n112#1:164,2\n120#1:166,2\n122#1:168\n122#1:169,2\n123#1:171,2\n*E\n"})
public final class RequestConvertersKt {
    @NotNull
    public static final AggregationType<Object> toAggregationType(@NotNull AggregateMetric<? extends Object> aggregateMetric) {
        Intrinsics.checkNotNullParameter(aggregateMetric, "<this>");
        AggregationType<Object> aggregationTypeA = u.a(AggregationMappingsKt.getDOUBLE_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric));
        if (aggregationTypeA != null || (aggregationTypeA = u.a(AggregationMappingsKt.getDURATION_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getENERGY_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getGRAMS_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getLENGTH_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getLONG_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getKILOGRAMS_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getPOWER_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getPRESSURE_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getTEMPERATURE_DELTA_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getVELOCITY_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null || (aggregationTypeA = u.a(AggregationMappingsKt.getVOLUME_AGGREGATION_METRIC_TYPE_MAP().get(aggregateMetric))) != null) {
            return aggregationTypeA;
        }
        throw new IllegalArgumentException("Unsupported aggregation type " + aggregateMetric.getMetricKey());
    }

    @NotNull
    public static final LocalTimeRangeFilter toPlatformLocalTimeRangeFilter(@NotNull TimeRangeFilter timeRangeFilter) {
        Intrinsics.checkNotNullParameter(timeRangeFilter, "<this>");
        LocalTimeRangeFilter localTimeRangeFilterBuild = m.a().setStartTime(timeRangeFilter.getLocalStartTime()).setEndTime(timeRangeFilter.getLocalEndTime()).build();
        Intrinsics.checkNotNullExpressionValue(localTimeRangeFilterBuild, "Builder()\n        .setSt…EndTime)\n        .build()");
        return localTimeRangeFilterBuild;
    }

    @NotNull
    public static final ReadRecordsRequestUsingFilters<? extends Record> toPlatformRequest(@NotNull ReadRecordsRequest<? extends androidx.health.connect.client.records.Record> readRecordsRequest) {
        Intrinsics.checkNotNullParameter(readRecordsRequest, "<this>");
        s.a();
        ReadRecordsRequestUsingFilters.Builder pageSize = r.a(RecordConvertersKt.toPlatformRecordClass(readRecordsRequest.getRecordType())).setTimeRangeFilter(toPlatformTimeRangeFilter(readRecordsRequest.getTimeRangeFilter())).setPageSize(readRecordsRequest.getPageSize());
        Iterator<T> it = readRecordsRequest.getDataOriginFilter().iterator();
        while (it.hasNext()) {
            pageSize.addDataOrigins(MetadataConvertersKt.toPlatformDataOrigin((DataOrigin) it.next()));
        }
        String pageToken = readRecordsRequest.getPageToken();
        if (pageToken != null) {
            pageSize.setPageToken(Long.parseLong(pageToken));
        }
        if (readRecordsRequest.getPageToken() == null) {
            pageSize.setAscending(readRecordsRequest.getAscendingOrder());
        }
        ReadRecordsRequestUsingFilters<? extends Record> readRecordsRequestUsingFiltersBuild = pageSize.build();
        Intrinsics.checkNotNullExpressionValue(readRecordsRequestUsingFiltersBuild, "Builder(recordType.toPla…       }\n        .build()");
        return readRecordsRequestUsingFiltersBuild;
    }

    @NotNull
    public static final android.health.connect.TimeRangeFilter toPlatformTimeRangeFilter(@NotNull TimeRangeFilter timeRangeFilter) {
        Intrinsics.checkNotNullParameter(timeRangeFilter, "<this>");
        if (timeRangeFilter.isBasedOnLocalTime$connect_client_release()) {
            return v.a(toPlatformLocalTimeRangeFilter(timeRangeFilter));
        }
        TimeInstantRangeFilter timeInstantRangeFilterBuild = n.a().setStartTime(timeRangeFilter.getStartTime()).setEndTime(timeRangeFilter.getEndTime()).build();
        Intrinsics.checkNotNullExpressionValue(timeInstantRangeFilterBuild, "Builder().setStartTime(s…tEndTime(endTime).build()");
        return v.a(timeInstantRangeFilterBuild);
    }

    @NotNull
    public static final ChangeLogTokenRequest toPlatformRequest(@NotNull ChangesTokenRequest changesTokenRequest) {
        Intrinsics.checkNotNullParameter(changesTokenRequest, "<this>");
        ChangeLogTokenRequest.Builder builderA = q.a();
        Iterator<T> it = changesTokenRequest.getDataOriginFilters().iterator();
        while (it.hasNext()) {
            builderA.addDataOriginFilter(MetadataConvertersKt.toPlatformDataOrigin((DataOrigin) it.next()));
        }
        Iterator<T> it2 = changesTokenRequest.getRecordTypes().iterator();
        while (it2.hasNext()) {
            builderA.addRecordType(RecordConvertersKt.toPlatformRecordClass((KClass) it2.next()));
        }
        ChangeLogTokenRequest changeLogTokenRequestBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(changeLogTokenRequestBuild, "Builder()\n        .apply…       }\n        .build()");
        return changeLogTokenRequestBuild;
    }

    @NotNull
    public static final AggregateRecordsRequest<Object> toPlatformRequest(@NotNull AggregateRequest aggregateRequest) {
        Intrinsics.checkNotNullParameter(aggregateRequest, "<this>");
        p.a();
        AggregateRecordsRequest.Builder builderA = o.a(toPlatformTimeRangeFilter(aggregateRequest.getTimeRangeFilter()));
        Iterator<T> it = aggregateRequest.getDataOriginFilter$connect_client_release().iterator();
        while (it.hasNext()) {
            builderA.addDataOriginsFilter(MetadataConvertersKt.toPlatformDataOrigin((DataOrigin) it.next()));
        }
        Set<AggregateMetric<?>> metrics$connect_client_release = aggregateRequest.getMetrics$connect_client_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : metrics$connect_client_release) {
            if (AggregationExtensionsKt.isPlatformSupportedMetric((AggregateMetric) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderA.addAggregationType(toAggregationType((AggregateMetric) it2.next()));
        }
        AggregateRecordsRequest<Object> aggregateRecordsRequestBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(aggregateRecordsRequestBuild, "Builder<Any>(timeRangeFi…       }\n        .build()");
        return aggregateRecordsRequestBuild;
    }

    @NotNull
    public static final AggregateRecordsRequest<Object> toPlatformRequest(@NotNull AggregateGroupByDurationRequest aggregateGroupByDurationRequest) {
        Intrinsics.checkNotNullParameter(aggregateGroupByDurationRequest, "<this>");
        p.a();
        AggregateRecordsRequest.Builder builderA = o.a(toPlatformTimeRangeFilter(aggregateGroupByDurationRequest.getTimeRangeFilter()));
        Iterator<T> it = aggregateGroupByDurationRequest.getDataOriginFilter$connect_client_release().iterator();
        while (it.hasNext()) {
            builderA.addDataOriginsFilter(MetadataConvertersKt.toPlatformDataOrigin((DataOrigin) it.next()));
        }
        Set<AggregateMetric<?>> metrics$connect_client_release = aggregateGroupByDurationRequest.getMetrics$connect_client_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : metrics$connect_client_release) {
            if (AggregationExtensionsKt.isPlatformSupportedMetric((AggregateMetric) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderA.addAggregationType(toAggregationType((AggregateMetric) it2.next()));
        }
        AggregateRecordsRequest<Object> aggregateRecordsRequestBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(aggregateRecordsRequestBuild, "Builder<Any>(timeRangeFi…       }\n        .build()");
        return aggregateRecordsRequestBuild;
    }

    @NotNull
    public static final AggregateRecordsRequest<Object> toPlatformRequest(@NotNull AggregateGroupByPeriodRequest aggregateGroupByPeriodRequest) {
        Intrinsics.checkNotNullParameter(aggregateGroupByPeriodRequest, "<this>");
        p.a();
        AggregateRecordsRequest.Builder builderA = o.a(v.a(toPlatformLocalTimeRangeFilter(aggregateGroupByPeriodRequest.getTimeRangeFilter())));
        Iterator<T> it = aggregateGroupByPeriodRequest.getDataOriginFilter$connect_client_release().iterator();
        while (it.hasNext()) {
            builderA.addDataOriginsFilter(MetadataConvertersKt.toPlatformDataOrigin((DataOrigin) it.next()));
        }
        Set<AggregateMetric<?>> metrics$connect_client_release = aggregateGroupByPeriodRequest.getMetrics$connect_client_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : metrics$connect_client_release) {
            if (AggregationExtensionsKt.isPlatformSupportedMetric((AggregateMetric) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            builderA.addAggregationType(toAggregationType((AggregateMetric) it2.next()));
        }
        AggregateRecordsRequest<Object> aggregateRecordsRequestBuild = builderA.build();
        Intrinsics.checkNotNullExpressionValue(aggregateRecordsRequestBuild, "Builder<Any>(timeRangeFi…       }\n        .build()");
        return aggregateRecordsRequestBuild;
    }
}
