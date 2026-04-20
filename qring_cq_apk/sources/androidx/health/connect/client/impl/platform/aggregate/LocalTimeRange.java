package androidx.health.connect.client.impl.platform.aggregate;

import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\b¨\u0006\u001c"}, d2 = {"Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "Landroidx/health/connect/client/impl/platform/aggregate/TimeRange;", "Ljava/time/LocalDateTime;", "startTime", "endTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", "component1", "()Ljava/time/LocalDateTime;", "component2", "copy", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)Landroidx/health/connect/client/impl/platform/aggregate/LocalTimeRange;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/time/LocalDateTime;", "getStartTime", "b", "getEndTime", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class LocalTimeRange implements TimeRange<LocalDateTime> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final LocalDateTime startTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final LocalDateTime endTime;

    public LocalTimeRange(@NotNull LocalDateTime startTime, @NotNull LocalDateTime endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public static /* synthetic */ LocalTimeRange copy$default(LocalTimeRange localTimeRange, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = localTimeRange.startTime;
        }
        if ((i & 2) != 0) {
            localDateTime2 = localTimeRange.endTime;
        }
        return localTimeRange.copy(localDateTime, localDateTime2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDateTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final LocalTimeRange copy(@NotNull LocalDateTime startTime, @NotNull LocalDateTime endTime) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new LocalTimeRange(startTime, endTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalTimeRange)) {
            return false;
        }
        LocalTimeRange localTimeRange = (LocalTimeRange) other;
        return Intrinsics.areEqual(this.startTime, localTimeRange.startTime) && Intrinsics.areEqual(this.endTime, localTimeRange.endTime);
    }

    public int hashCode() {
        return (this.startTime.hashCode() * 31) + this.endTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocalTimeRange(startTime=" + this.startTime + ", endTime=" + this.endTime + ')';
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.TimeRange
    @NotNull
    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    @Override // androidx.health.connect.client.impl.platform.aggregate.TimeRange
    @NotNull
    public LocalDateTime getStartTime() {
        return this.startTime;
    }
}
