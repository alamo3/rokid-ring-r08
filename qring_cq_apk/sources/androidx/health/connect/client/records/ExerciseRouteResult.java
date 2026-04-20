package androidx.health.connect.client.records;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001:\u0003\u0003\u0004\u0005B\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\u0006"}, d2 = {"Landroidx/health/connect/client/records/ExerciseRouteResult;", "", "()V", "ConsentRequired", "Data", "NoData", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ExerciseRouteResult {

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Landroidx/health/connect/client/records/ExerciseRouteResult$ConsentRequired;", "Landroidx/health/connect/client/records/ExerciseRouteResult;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ConsentRequired extends ExerciseRouteResult {
        public boolean equals(@Nullable Object other) {
            return other instanceof ConsentRequired;
        }

        public int hashCode() {
            return 0;
        }

        @NotNull
        public String toString() {
            return "ConsentRequired";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/records/ExerciseRouteResult$Data;", "Landroidx/health/connect/client/records/ExerciseRouteResult;", "Landroidx/health/connect/client/records/ExerciseRoute;", "exerciseRoute", "<init>", "(Landroidx/health/connect/client/records/ExerciseRoute;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/records/ExerciseRoute;", "getExerciseRoute", "()Landroidx/health/connect/client/records/ExerciseRoute;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Data extends ExerciseRouteResult {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ExerciseRoute exerciseRoute;

        public Data(@NotNull ExerciseRoute exerciseRoute) {
            Intrinsics.checkNotNullParameter(exerciseRoute, "exerciseRoute");
            this.exerciseRoute = exerciseRoute;
        }

        public boolean equals(@Nullable Object other) {
            if (other instanceof Data) {
                return Intrinsics.areEqual(this.exerciseRoute, ((Data) other).exerciseRoute);
            }
            return false;
        }

        @NotNull
        public final ExerciseRoute getExerciseRoute() {
            return this.exerciseRoute;
        }

        public int hashCode() {
            return 0;
        }

        @NotNull
        public String toString() {
            return "Data(exerciseRoute=" + this.exerciseRoute + ')';
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Landroidx/health/connect/client/records/ExerciseRouteResult$NoData;", "Landroidx/health/connect/client/records/ExerciseRouteResult;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class NoData extends ExerciseRouteResult {
        public boolean equals(@Nullable Object other) {
            return other instanceof NoData;
        }

        public int hashCode() {
            return 0;
        }

        @NotNull
        public String toString() {
            return "NoData";
        }
    }
}
