package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.records.InstantaneousRecord;
import androidx.health.connect.client.records.IntervalRecord;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.SeriesRecord;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\"\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015\"\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessorWithZoneOffset;", "Landroidx/health/connect/client/records/Record;", "T", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "delegate", "Ljava/time/Instant;", "bucketStartTime", "<init>", "(Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;Ljava/time/Instant;)V", "Landroidx/health/connect/client/aggregate/AggregationResult;", "getProcessedAggregationResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "record", "", "processRecord", "(Landroidx/health/connect/client/records/Record;)V", "a", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "b", "Ljava/time/Instant;", "getBucketStartTime", "()Ljava/time/Instant;", "Ljava/time/ZoneOffset;", "c", "Ljava/time/ZoneOffset;", "getZoneOffset", "()Ljava/time/ZoneOffset;", "setZoneOffset", "(Ljava/time/ZoneOffset;)V", "zoneOffset", "d", "getMinTime", "setMinTime", "(Ljava/time/Instant;)V", "minTime", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResultGroupByDurationAggregator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResultGroupByDurationAggregator.kt\nandroidx/health/connect/client/impl/platform/aggregate/AggregationProcessorWithZoneOffset\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n766#2:172\n857#2,2:173\n1#3:175\n*S KotlinDebug\n*F\n+ 1 ResultGroupByDurationAggregator.kt\nandroidx/health/connect/client/impl/platform/aggregate/AggregationProcessorWithZoneOffset\n*L\n149#1:172\n149#1:173,2\n*E\n"})
final class AggregationProcessorWithZoneOffset<T extends Record> implements AggregationProcessor<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final AggregationProcessor delegate;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Instant bucketStartTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ZoneOffset zoneOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Instant minTime;

    public AggregationProcessorWithZoneOffset(@NotNull AggregationProcessor<T> delegate, @NotNull Instant bucketStartTime) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(bucketStartTime, "bucketStartTime");
        this.delegate = delegate;
        this.bucketStartTime = bucketStartTime;
    }

    @NotNull
    public final Instant getBucketStartTime() {
        return this.bucketStartTime;
    }

    @Nullable
    public final Instant getMinTime() {
        return this.minTime;
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    @NotNull
    public AggregationResult getProcessedAggregationResult() {
        return this.delegate.getProcessedAggregationResult();
    }

    @Nullable
    public final ZoneOffset getZoneOffset() {
        return this.zoneOffset;
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.AggregationProcessor
    public void processRecord(@NotNull T record) {
        Instant startTime;
        ZoneOffset startZoneOffset;
        Intrinsics.checkNotNullParameter(record, "record");
        boolean z = record instanceof InstantaneousRecord;
        if (z) {
            startTime = ((InstantaneousRecord) record).getTime();
        } else if (record instanceof SeriesRecord) {
            List samples = ((SeriesRecord) record).getSamples();
            ArrayList arrayList = new ArrayList();
            for (Object obj : samples) {
                if (AggregatorUtils.a.getTime$connect_client_release(obj).compareTo(this.bucketStartTime) >= 0) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            Instant time$connect_client_release = AggregatorUtils.a.getTime$connect_client_release(it.next());
            while (it.hasNext()) {
                Instant time$connect_client_release2 = AggregatorUtils.a.getTime$connect_client_release(it.next());
                if (time$connect_client_release.compareTo(time$connect_client_release2) > 0) {
                    time$connect_client_release = time$connect_client_release2;
                }
            }
            startTime = time$connect_client_release;
        } else {
            if (!(record instanceof IntervalRecord)) {
                throw new IllegalStateException(("Unsupported record " + record).toString());
            }
            startTime = ((IntervalRecord) record).getStartTime();
        }
        if (z) {
            startZoneOffset = ((InstantaneousRecord) record).getZoneOffset();
        } else {
            if (!(record instanceof IntervalRecord)) {
                throw new IllegalStateException(("Unsupported record " + record).toString());
            }
            startZoneOffset = ((IntervalRecord) record).getStartZoneOffset();
        }
        Instant instant = this.minTime;
        if (instant == null || startTime.compareTo(instant) < 0) {
            this.minTime = startTime;
            this.zoneOffset = startZoneOffset;
        }
        this.delegate.processRecord(record);
    }

    public final void setMinTime(@Nullable Instant instant) {
        this.minTime = instant;
    }

    public final void setZoneOffset(@Nullable ZoneOffset zoneOffset) {
        this.zoneOffset = zoneOffset;
    }
}
