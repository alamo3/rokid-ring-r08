package androidx.health.connect.client.records;

import androidx.health.connect.client.units.Length;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Landroidx/health/connect/client/records/ExerciseLap;", "", "Ljava/time/Instant;", "startTime", "endTime", "Landroidx/health/connect/client/units/Length;", "length", "<init>", "(Ljava/time/Instant;Ljava/time/Instant;Landroidx/health/connect/client/units/Length;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "b", "getEndTime", "c", "Landroidx/health/connect/client/units/Length;", "getLength", "()Landroidx/health/connect/client/units/Length;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseLap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseLap.kt\nandroidx/health/connect/client/records/ExerciseLap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,68:1\n1#2:69\n*E\n"})
public final class ExerciseLap {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Instant startTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Instant endTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Length length;

    public ExerciseLap(@NotNull Instant startTime, @NotNull Instant endTime, @Nullable Length length) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.startTime = startTime;
        this.endTime = endTime;
        this.length = length;
        if (!startTime.isBefore(endTime)) {
            throw new IllegalArgumentException("startTime must be before endTime.");
        }
        if (length != null) {
            double meters = length.getMeters();
            if (0.0d > meters || meters > 1000000.0d) {
                throw new IllegalArgumentException("length valid range: 0-1000000.");
            }
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExerciseLap)) {
            return false;
        }
        ExerciseLap exerciseLap = (ExerciseLap) other;
        return Intrinsics.areEqual(this.startTime, exerciseLap.startTime) && Intrinsics.areEqual(this.endTime, exerciseLap.endTime) && Intrinsics.areEqual(this.length, exerciseLap.length);
    }

    @NotNull
    public final Instant getEndTime() {
        return this.endTime;
    }

    @Nullable
    public final Length getLength() {
        return this.length;
    }

    @NotNull
    public final Instant getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int iHashCode = ((this.startTime.hashCode() * 31) + this.endTime.hashCode()) * 31;
        Length length = this.length;
        return iHashCode + (length != null ? length.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExerciseLap(startTime=" + this.startTime + ", endTime=" + this.endTime + ", length=" + this.length + ')';
    }

    public /* synthetic */ ExerciseLap(Instant instant, Instant instant2, Length length, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, instant2, (i & 4) != 0 ? null : length);
    }
}
