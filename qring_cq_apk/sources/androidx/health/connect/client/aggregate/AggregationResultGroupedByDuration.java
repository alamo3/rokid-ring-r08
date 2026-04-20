package androidx.health.connect.client.aggregate;

import androidx.annotation.RestrictTo;
import java.time.Instant;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Landroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration;", "", "Landroidx/health/connect/client/aggregate/AggregationResult;", "result", "Ljava/time/Instant;", "startTime", "endTime", "Ljava/time/ZoneOffset;", "zoneOffset", "<init>", "(Landroidx/health/connect/client/aggregate/AggregationResult;Ljava/time/Instant;Ljava/time/Instant;Ljava/time/ZoneOffset;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/aggregate/AggregationResult;", "getResult", "()Landroidx/health/connect/client/aggregate/AggregationResult;", "b", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "c", "getEndTime", "d", "Ljava/time/ZoneOffset;", "getZoneOffset", "()Ljava/time/ZoneOffset;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAggregationResultGroupedByDuration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AggregationResultGroupedByDuration.kt\nandroidx/health/connect/client/aggregate/AggregationResultGroupedByDuration\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n1#2:72\n*E\n"})
public final class AggregationResultGroupedByDuration {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final AggregationResult result;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Instant startTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Instant endTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final ZoneOffset zoneOffset;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public AggregationResultGroupedByDuration(@NotNull AggregationResult result, @NotNull Instant startTime, @NotNull Instant endTime, @NotNull ZoneOffset zoneOffset) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(zoneOffset, "zoneOffset");
        this.result = result;
        this.startTime = startTime;
        this.endTime = endTime;
        this.zoneOffset = zoneOffset;
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("start time must be before end time");
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(AggregationResultGroupedByDuration.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.health.connect.client.aggregate.AggregationResultGroupedByDuration");
        AggregationResultGroupedByDuration aggregationResultGroupedByDuration = (AggregationResultGroupedByDuration) other;
        return Intrinsics.areEqual(this.result, aggregationResultGroupedByDuration.result) && Intrinsics.areEqual(this.startTime, aggregationResultGroupedByDuration.startTime) && Intrinsics.areEqual(this.endTime, aggregationResultGroupedByDuration.endTime) && Intrinsics.areEqual(this.zoneOffset, aggregationResultGroupedByDuration.zoneOffset);
    }

    @NotNull
    public final Instant getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final AggregationResult getResult() {
        return this.result;
    }

    @NotNull
    public final Instant getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final ZoneOffset getZoneOffset() {
        return this.zoneOffset;
    }

    public int hashCode() {
        return (((((this.result.hashCode() * 31) + this.startTime.hashCode()) * 31) + this.endTime.hashCode()) * 31) + this.zoneOffset.hashCode();
    }

    @NotNull
    public String toString() {
        return "AggregationResultGroupedByDuration(result=" + this.result + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", zoneOffset=" + this.zoneOffset + ')';
    }
}
