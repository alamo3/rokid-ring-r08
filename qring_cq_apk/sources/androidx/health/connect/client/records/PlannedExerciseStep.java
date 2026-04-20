package androidx.health.connect.client.records;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\u0018\u0000 )2\u00020\u0001:\u0001*B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0018\u0010\u0013R\u001d\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u0015¨\u0006+"}, d2 = {"Landroidx/health/connect/client/records/PlannedExerciseStep;", "", "", "exerciseType", "exercisePhase", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "completionGoal", "", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "performanceTargets", "", "description", "<init>", "(IILandroidx/health/connect/client/records/ExerciseCompletionGoal;Ljava/util/List;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "I", "getExerciseType", "getExerciseType$annotations", "()V", "b", "getExercisePhase", "getExercisePhase$annotations", "c", "Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "getCompletionGoal", "()Landroidx/health/connect/client/records/ExerciseCompletionGoal;", "d", "Ljava/util/List;", "getPerformanceTargets", "()Ljava/util/List;", "e", "Ljava/lang/String;", "getDescription", "f", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlannedExerciseStep {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int exerciseType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int exerciseCategory;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final ExerciseCompletionGoal completionGoal;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final List performanceTargets;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String description;

    public PlannedExerciseStep(int i, int i2, @NotNull ExerciseCompletionGoal completionGoal, @NotNull List<? extends ExercisePerformanceTarget> performanceTargets, @Nullable String str) {
        Intrinsics.checkNotNullParameter(completionGoal, "completionGoal");
        Intrinsics.checkNotNullParameter(performanceTargets, "performanceTargets");
        this.exerciseType = i;
        this.exerciseCategory = i2;
        this.completionGoal = completionGoal;
        this.performanceTargets = performanceTargets;
        this.description = str;
    }

    public static /* synthetic */ void getExercisePhase$annotations() {
    }

    public static /* synthetic */ void getExerciseType$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlannedExerciseStep)) {
            return false;
        }
        PlannedExerciseStep plannedExerciseStep = (PlannedExerciseStep) other;
        return this.exerciseType == plannedExerciseStep.exerciseType && this.exerciseCategory == plannedExerciseStep.exerciseCategory && Intrinsics.areEqual(this.description, plannedExerciseStep.description) && Intrinsics.areEqual(this.completionGoal, plannedExerciseStep.completionGoal) && Intrinsics.areEqual(this.performanceTargets, plannedExerciseStep.performanceTargets);
    }

    @NotNull
    public final ExerciseCompletionGoal getCompletionGoal() {
        return this.completionGoal;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: getExercisePhase, reason: from getter */
    public final int getExerciseCategory() {
        return this.exerciseCategory;
    }

    public final int getExerciseType() {
        return this.exerciseType;
    }

    @NotNull
    public final List<ExercisePerformanceTarget> getPerformanceTargets() {
        return this.performanceTargets;
    }

    public int hashCode() {
        int i = ((this.exerciseType * 31) + this.exerciseCategory) * 31;
        String str = this.description;
        return ((((i + (str != null ? str.hashCode() : 0)) * 31) + this.completionGoal.hashCode()) * 31) + this.performanceTargets.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlannedExerciseStep(exerciseType=" + this.exerciseType + ", exerciseCategory=" + this.exerciseCategory + ", description=" + this.description + ", completionGoal=" + this.completionGoal + ", performanceTargets=" + this.performanceTargets + ')';
    }

    public /* synthetic */ PlannedExerciseStep(int i, int i2, ExerciseCompletionGoal exerciseCompletionGoal, List list, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, i2, exerciseCompletionGoal, list, (i3 & 16) != 0 ? null : str);
    }
}
