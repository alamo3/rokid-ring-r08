package androidx.health.connect.client.records;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012¨\u0006\u001d"}, d2 = {"Landroidx/health/connect/client/records/PlannedExerciseBlock;", "", "", "repetitions", "", "Landroidx/health/connect/client/records/PlannedExerciseStep;", "steps", "", "description", "<init>", "(ILjava/util/List;Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "I", "getRepetitions", "b", "Ljava/util/List;", "getSteps", "()Ljava/util/List;", "c", "Ljava/lang/String;", "getDescription", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlannedExerciseBlock {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int repetitions;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final List steps;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String description;

    public PlannedExerciseBlock(int i, @NotNull List<PlannedExerciseStep> steps, @Nullable String str) {
        Intrinsics.checkNotNullParameter(steps, "steps");
        this.repetitions = i;
        this.steps = steps;
        this.description = str;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlannedExerciseBlock)) {
            return false;
        }
        PlannedExerciseBlock plannedExerciseBlock = (PlannedExerciseBlock) other;
        return this.repetitions == plannedExerciseBlock.repetitions && Intrinsics.areEqual(this.description, plannedExerciseBlock.description) && Intrinsics.areEqual(this.steps, plannedExerciseBlock.steps);
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final int getRepetitions() {
        return this.repetitions;
    }

    @NotNull
    public final List<PlannedExerciseStep> getSteps() {
        return this.steps;
    }

    public int hashCode() {
        int i = this.repetitions * 31;
        String str = this.description;
        return ((i + (str != null ? str.hashCode() : 0)) * 31) + this.steps.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlannedExerciseBlock(repetitions=" + this.repetitions + ", description=" + this.description + ", steps=" + this.steps + ')';
    }

    public /* synthetic */ PlannedExerciseBlock(int i, List list, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, list, (i2 & 4) != 0 ? null : str);
    }
}
