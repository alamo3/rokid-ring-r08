package androidx.health.connect.client.records;

import androidx.health.connect.client.units.Energy;
import androidx.health.connect.client.units.Length;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b&\u0018\u00002\u00020\u0001:\t\u0003\u0004\u0005\u0006\u0007\b\t\n\u000bB\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\f"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "", "()V", "ActiveCaloriesBurnedGoal", "DistanceAndDurationGoal", "DistanceGoal", "DurationGoal", "ManualCompletion", "RepetitionsGoal", "StepsGoal", "TotalCaloriesBurnedGoal", "UnknownGoal", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ExerciseCompletionGoal {

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$ActiveCaloriesBurnedGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "Landroidx/health/connect/client/units/Energy;", "activeCalories", "<init>", "(Landroidx/health/connect/client/units/Energy;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/units/Energy;", "getActiveCalories", "()Landroidx/health/connect/client/units/Energy;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ActiveCaloriesBurnedGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Energy activeCalories;

        public ActiveCaloriesBurnedGoal(@NotNull Energy activeCalories) {
            Intrinsics.checkNotNullParameter(activeCalories, "activeCalories");
            this.activeCalories = activeCalories;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof ActiveCaloriesBurnedGoal) {
                return Intrinsics.areEqual(this.activeCalories, ((ActiveCaloriesBurnedGoal) other).activeCalories);
            }
            return false;
        }

        @NotNull
        public final Energy getActiveCalories() {
            return this.activeCalories;
        }

        public int hashCode() {
            return this.activeCalories.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActiveCaloriesBurnedGoal(activeCalories=" + this.activeCalories + ')';
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$DistanceAndDurationGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "Landroidx/health/connect/client/units/Length;", "distance", "Ljava/time/Duration;", "duration", "<init>", "(Landroidx/health/connect/client/units/Length;Ljava/time/Duration;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "a", "Landroidx/health/connect/client/units/Length;", "getDistance", "()Landroidx/health/connect/client/units/Length;", "b", "Ljava/time/Duration;", "getDuration", "()Ljava/time/Duration;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DistanceAndDurationGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Length distance;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Duration duration;

        public DistanceAndDurationGoal(@NotNull Length distance, @NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(distance, "distance");
            Intrinsics.checkNotNullParameter(duration, "duration");
            this.distance = distance;
            this.duration = duration;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DistanceAndDurationGoal)) {
                return false;
            }
            DistanceAndDurationGoal distanceAndDurationGoal = (DistanceAndDurationGoal) other;
            return Intrinsics.areEqual(this.distance, distanceAndDurationGoal.distance) && Intrinsics.areEqual(this.duration, distanceAndDurationGoal.duration);
        }

        @NotNull
        public final Length getDistance() {
            return this.distance;
        }

        @NotNull
        public final Duration getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return (this.distance.hashCode() * 31) + this.duration.hashCode();
        }

        @NotNull
        public String toString() {
            return "DistanceAndDurationGoal(distance=" + this.distance + ", duration=" + this.duration + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$DistanceGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "Landroidx/health/connect/client/units/Length;", "distance", "<init>", "(Landroidx/health/connect/client/units/Length;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/units/Length;", "getDistance", "()Landroidx/health/connect/client/units/Length;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DistanceGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Length distance;

        public DistanceGoal(@NotNull Length distance) {
            Intrinsics.checkNotNullParameter(distance, "distance");
            this.distance = distance;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof DistanceGoal) {
                return Intrinsics.areEqual(this.distance, ((DistanceGoal) other).distance);
            }
            return false;
        }

        @NotNull
        public final Length getDistance() {
            return this.distance;
        }

        public int hashCode() {
            return this.distance.hashCode();
        }

        @NotNull
        public String toString() {
            return "DistanceGoal(distance=" + this.distance + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$DurationGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "Ljava/time/Duration;", "duration", "<init>", "(Ljava/time/Duration;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Duration;", "getDuration", "()Ljava/time/Duration;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class DurationGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Duration duration;

        public DurationGoal(@NotNull Duration duration) {
            Intrinsics.checkNotNullParameter(duration, "duration");
            this.duration = duration;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof DurationGoal) {
                return Intrinsics.areEqual(this.duration, ((DurationGoal) other).duration);
            }
            return false;
        }

        @NotNull
        public final Duration getDuration() {
            return this.duration;
        }

        public int hashCode() {
            return this.duration.hashCode();
        }

        @NotNull
        public String toString() {
            return "DurationGoal(duration=" + this.duration + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$ManualCompletion;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "()V", "toString", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ManualCompletion extends ExerciseCompletionGoal {
        public static final ManualCompletion a = new ManualCompletion();

        private ManualCompletion() {
        }

        @NotNull
        public String toString() {
            return "ManualCompletion()";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$RepetitionsGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "", "repetitions", "<init>", "(I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "getRepetitions", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class RepetitionsGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int repetitions;

        public RepetitionsGoal(int i) {
            this.repetitions = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RepetitionsGoal) && this.repetitions == ((RepetitionsGoal) other).repetitions;
        }

        public final int getRepetitions() {
            return this.repetitions;
        }

        public int hashCode() {
            return Integer.hashCode(this.repetitions);
        }

        @NotNull
        public String toString() {
            return "RepetitionsGoal(repetitions=" + this.repetitions + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$StepsGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "", "steps", "<init>", "(I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "getSteps", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class StepsGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int steps;

        public StepsGoal(int i) {
            this.steps = i;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StepsGoal) && this.steps == ((StepsGoal) other).steps;
        }

        public final int getSteps() {
            return this.steps;
        }

        public int hashCode() {
            return this.steps;
        }

        @NotNull
        public String toString() {
            return "StepsGoal(steps=" + this.steps + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$TotalCaloriesBurnedGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "Landroidx/health/connect/client/units/Energy;", "totalCalories", "<init>", "(Landroidx/health/connect/client/units/Energy;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/units/Energy;", "getTotalCalories", "()Landroidx/health/connect/client/units/Energy;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class TotalCaloriesBurnedGoal extends ExerciseCompletionGoal {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Energy totalCalories;

        public TotalCaloriesBurnedGoal(@NotNull Energy totalCalories) {
            Intrinsics.checkNotNullParameter(totalCalories, "totalCalories");
            this.totalCalories = totalCalories;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof TotalCaloriesBurnedGoal) {
                return Intrinsics.areEqual(this.totalCalories, ((TotalCaloriesBurnedGoal) other).totalCalories);
            }
            return false;
        }

        @NotNull
        public final Energy getTotalCalories() {
            return this.totalCalories;
        }

        public int hashCode() {
            return this.totalCalories.hashCode();
        }

        @NotNull
        public String toString() {
            return "TotalCaloriesBurnedGoal(totalCalories=" + this.totalCalories + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Landroidx/health/connect/client/records/ExerciseCompletionGoal$UnknownGoal;", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "()V", "toString", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UnknownGoal extends ExerciseCompletionGoal {
        public static final UnknownGoal a = new UnknownGoal();

        private UnknownGoal() {
        }

        @NotNull
        public String toString() {
            return "UnknownGoal()";
        }
    }
}
