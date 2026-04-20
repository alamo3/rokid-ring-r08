package androidx.health.connect.client.changes;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/health/connect/client/changes/UpsertionChange;", "Landroidx/health/connect/client/changes/Change;", "Landroidx/health/connect/client/records/Record;", "record", "<init>", "(Landroidx/health/connect/client/records/Record;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Landroidx/health/connect/client/records/Record;", "getRecord", "()Landroidx/health/connect/client/records/Record;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class UpsertionChange implements Change {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Record record;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public UpsertionChange(@NotNull Record record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.record = record;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(UpsertionChange.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.health.connect.client.changes.UpsertionChange");
        return Intrinsics.areEqual(this.record, ((UpsertionChange) other).record);
    }

    @NotNull
    public final Record getRecord() {
        return this.record;
    }

    public int hashCode() {
        return this.record.hashCode();
    }
}
