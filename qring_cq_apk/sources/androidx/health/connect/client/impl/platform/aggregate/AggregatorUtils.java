package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.impl.platform.TimeExtensionsKt;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.IntervalRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J!\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0000¢\u0006\u0002\b\u0011J!\u0010\u0012\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00132\n\u0010\u000f\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0000¢\u0006\u0002\b\u0014R\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0007\u001a\u00020\b*\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/AggregatorUtils;", "", "()V", "time", "Ljava/time/Instant;", "getTime$connect_client_release", "(Ljava/lang/Object;)Ljava/time/Instant;", "value", "", "getValue$connect_client_release", "(Ljava/lang/Object;)D", "contributesToAggregation", "", "record", "Landroidx/health/connect/client/records/Record;", "timeRange", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "contributesToAggregation$connect_client_release", "sliceFactor", "Landroidx/health/connect/client/records/IntervalRecord;", "sliceFactor$connect_client_release", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAggregatorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AggregatorUtils.kt\nandroidx/health/connect/client/impl/platform/aggregate/AggregatorUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1747#2,3:94\n*S KotlinDebug\n*F\n+ 1 AggregatorUtils.kt\nandroidx/health/connect/client/impl/platform/aggregate/AggregatorUtils\n*L\n43#1:94,3\n*E\n"})
public final class AggregatorUtils {
    public static final AggregatorUtils a = new AggregatorUtils();

    private AggregatorUtils() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        if (sliceFactor$connect_client_release((androidx.health.connect.client.records.IntervalRecord) r6, r7) > 0.0d) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean contributesToAggregation$connect_client_release(@org.jetbrains.annotations.NotNull androidx.health.connect.client.records.Record r6, @org.jetbrains.annotations.NotNull androidx.health.connect.client.impl.platform.aggregate.TimeRange<?> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "record"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "timeRange"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6 instanceof androidx.health.connect.client.records.BloodPressureRecord
            if (r0 == 0) goto L1d
            androidx.health.connect.client.records.BloodPressureRecord r6 = (androidx.health.connect.client.records.BloodPressureRecord) r6
            java.time.Instant r0 = r6.getTime()
            java.time.ZoneOffset r6 = r6.getZoneOffset()
            boolean r6 = androidx.health.connect.client.impl.platform.TimeExtensionsKt.isWithin(r0, r7, r6)
            goto L6e
        L1d:
            boolean r0 = r6 instanceof androidx.health.connect.client.records.NutritionRecord
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L3c
            r0 = r6
            androidx.health.connect.client.records.NutritionRecord r0 = (androidx.health.connect.client.records.NutritionRecord) r0
            androidx.health.connect.client.units.Mass r0 = r0.getTransFat()
            if (r0 == 0) goto L3a
            androidx.health.connect.client.records.IntervalRecord r6 = (androidx.health.connect.client.records.IntervalRecord) r6
            double r6 = r5.sliceFactor$connect_client_release(r6, r7)
            r3 = 0
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L3a
        L38:
            r6 = r1
            goto L6e
        L3a:
            r6 = r2
            goto L6e
        L3c:
            boolean r0 = r6 instanceof androidx.health.connect.client.records.SeriesRecord
            if (r0 == 0) goto L6f
            androidx.health.connect.client.records.SeriesRecord r6 = (androidx.health.connect.client.records.SeriesRecord) r6
            java.util.List r0 = r6.getSamples()
            if (r0 == 0) goto L4f
            boolean r3 = r0.isEmpty()
            if (r3 == 0) goto L4f
            goto L3a
        L4f:
            java.util.Iterator r0 = r0.iterator()
        L53:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L3a
            java.lang.Object r3 = r0.next()
            androidx.health.connect.client.impl.platform.aggregate.AggregatorUtils r4 = androidx.health.connect.client.impl.platform.aggregate.AggregatorUtils.a
            java.time.Instant r3 = r4.getTime$connect_client_release(r3)
            java.time.ZoneOffset r4 = r6.getStartZoneOffset()
            boolean r3 = androidx.health.connect.client.impl.platform.TimeExtensionsKt.isWithin(r3, r7, r4)
            if (r3 == 0) goto L53
            goto L38
        L6e:
            return r6
        L6f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Unsupported record type for aggregation fallback: "
            r0.append(r1)
            java.util.Map r1 = androidx.health.connect.client.impl.converters.datatype.RecordsTypeNameMapKt.getRECORDS_CLASS_NAME_MAP()
            java.lang.Class r6 = r6.getClass()
            kotlin.reflect.KClass r6 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r6)
            java.lang.Object r6 = r1.get(r6)
            java.lang.String r6 = (java.lang.String) r6
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r6 = r6.toString()
            r7.<init>(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.health.connect.client.impl.platform.aggregate.AggregatorUtils.contributesToAggregation$connect_client_release(androidx.health.connect.client.records.Record, androidx.health.connect.client.impl.platform.aggregate.TimeRange):boolean");
    }

    @NotNull
    public final Instant getTime$connect_client_release(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof CyclingPedalingCadenceRecord.Sample) {
            return ((CyclingPedalingCadenceRecord.Sample) obj).getTime();
        }
        if (obj instanceof SpeedRecord.Sample) {
            return ((SpeedRecord.Sample) obj).getTime();
        }
        if (obj instanceof StepsCadenceRecord.Sample) {
            return ((StepsCadenceRecord.Sample) obj).getTime();
        }
        throw new IllegalStateException(("Unsupported type for time: " + obj).toString());
    }

    public final double getValue$connect_client_release(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof CyclingPedalingCadenceRecord.Sample) {
            return ((CyclingPedalingCadenceRecord.Sample) obj).getRevolutionsPerMinute();
        }
        if (obj instanceof SpeedRecord.Sample) {
            return ((SpeedRecord.Sample) obj).getSpeed().getMetersPerSecond();
        }
        if (obj instanceof StepsCadenceRecord.Sample) {
            return ((StepsCadenceRecord.Sample) obj).getRate();
        }
        throw new IllegalStateException(("Unsupported type for value: " + obj).toString());
    }

    public final double sliceFactor$connect_client_release(@NotNull IntervalRecord record, @NotNull TimeRange<?> timeRange) {
        Instant instantWithDefaultZoneFallback;
        Instant instantWithDefaultZoneFallback2;
        Intrinsics.checkNotNullParameter(record, "record");
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        boolean z = timeRange instanceof InstantTimeRange;
        if (z) {
            instantWithDefaultZoneFallback = ((InstantTimeRange) timeRange).getStartTime();
        } else {
            if (!(timeRange instanceof LocalTimeRange)) {
                throw new NoWhenBranchMatchedException();
            }
            instantWithDefaultZoneFallback = TimeExtensionsKt.toInstantWithDefaultZoneFallback(((LocalTimeRange) timeRange).getStartTime(), record.getStartZoneOffset());
        }
        if (z) {
            instantWithDefaultZoneFallback2 = ((InstantTimeRange) timeRange).getEndTime();
        } else {
            if (!(timeRange instanceof LocalTimeRange)) {
                throw new NoWhenBranchMatchedException();
            }
            instantWithDefaultZoneFallback2 = TimeExtensionsKt.toInstantWithDefaultZoneFallback(((LocalTimeRange) timeRange).getEndTime(), record.getEndZoneOffset());
        }
        return Math.max(0.0d, TimeExtensionsKt.div(TimeExtensionsKt.minus((Instant) ComparisonsKt.minOf(record.getEndTime(), instantWithDefaultZoneFallback2), (Instant) ComparisonsKt.maxOf(record.getStartTime(), instantWithDefaultZoneFallback)), TimeExtensionsKt.getDuration(record)));
    }
}
