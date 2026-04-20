package androidx.health.connect.client.aggregate;

import androidx.annotation.RestrictTo;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001a¨\u0006\u001d"}, d2 = {"Landroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod;", "", "Landroidx/health/connect/client/aggregate/AggregationResult;", "result", "Ljava/time/LocalDateTime;", "startTime", "endTime", "<init>", "(Landroidx/health/connect/client/aggregate/AggregationResult;Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/aggregate/AggregationResult;", "getResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "b", "Ljava/time/LocalDateTime;", "getStartTime", "()Ljava/time/LocalDateTime;", "c", "getEndTime", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAggregationResultGroupedByPeriod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AggregationResultGroupedByPeriod.kt\nandroidx/health/connect/client/aggregate/AggregationResultGroupedByPeriod\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
public final class AggregationResultGroupedByPeriod {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final AggregationResult result;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final LocalDateTime startTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final LocalDateTime endTime;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public AggregationResultGroupedByPeriod(@NotNull AggregationResult result, @NotNull LocalDateTime startTime, @NotNull LocalDateTime endTime) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.result = result;
        this.startTime = startTime;
        this.endTime = endTime;
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("start time must be before end time");
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AggregationResultGroupedByPeriod.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.health.connect.client.aggregate.AggregationResultGroupedByPeriod");
        AggregationResultGroupedByPeriod aggregationResultGroupedByPeriod = (AggregationResultGroupedByPeriod) other;
        return Intrinsics.areEqual(this.result, aggregationResultGroupedByPeriod.result) && Intrinsics.areEqual(this.startTime, aggregationResultGroupedByPeriod.startTime) && Intrinsics.areEqual(this.endTime, aggregationResultGroupedByPeriod.endTime);
    }

    @NotNull
    public final LocalDateTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final AggregationResult getResult() {
        return this.result;
    }

    @NotNull
    public final LocalDateTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((this.result.hashCode() * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "AggregationResultGroupedByPeriod(result=" + this.result + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
    }
}
