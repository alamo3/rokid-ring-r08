package androidx.health.connect.client.impl.platform.aggregate;

import androidx.health.connect.client.aggregate.AggregationResult;
import androidx.health.connect.client.records.Record;
import java.time.temporal.Temporal;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005B#\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/ResultAggregator;", "Landroidx/health/connect/client/records/Record;", "T", "Ljava/time/temporal/Temporal;", "U", "Landroidx/health/connect/client/impl/platform/aggregate/Aggregator;", "Landroidx/health/connect/client/aggregate/AggregationResult;", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "timeRange", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "processor", "<init>", "(Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;)V", "record", "", "filterAndAggregate", "(Landroidx/health/connect/client/records/Record;)V", "getResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "a", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "b", "Landroidx/health/connect/client/impl/platform/aggregate/AggregationProcessor;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ResultAggregator<T extends Record, U extends Temporal> implements Aggregator<T, AggregationResult> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TimeRange timeRange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final AggregationProcessor processor;

    public ResultAggregator(@NotNull TimeRange<U> timeRange, @NotNull AggregationProcessor<T> processor) {
        Intrinsics.checkNotNullParameter(timeRange, "timeRange");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.timeRange = timeRange;
        this.processor = processor;
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.Aggregator
    public void filterAndAggregate(@NotNull T record) {
        Intrinsics.checkNotNullParameter(record, "record");
        if (AggregatorUtils.a.contributesToAggregation$connect_client_release(record, this.timeRange)) {
            this.processor.processRecord(record);
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.health.connect.client.impl.platform.aggregate.Aggregator
    @NotNull
    public AggregationResult getResult() {
        return this.processor.getProcessedAggregationResult();
    }
}
