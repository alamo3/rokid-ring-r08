package androidx.health.connect.client.changes;

import androidx.annotation.RestrictTo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/health/connect/client/changes/ChangesEvent;", "", "", "nextChangesToken", "", "Landroidx/health/connect/client/changes/Change;", "changes", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", "getNextChangesToken", "()Ljava/lang/String;", "b", "Ljava/util/List;", "getChanges", "()Ljava/util/List;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class ChangesEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String nextChangesToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List changes;

    public ChangesEvent(@NotNull String nextChangesToken, @NotNull List<? extends Change> changes) {
        Intrinsics.checkNotNullParameter(nextChangesToken, "nextChangesToken");
        Intrinsics.checkNotNullParameter(changes, "changes");
        this.nextChangesToken = nextChangesToken;
        this.changes = changes;
    }

    @NotNull
    public final List<Change> getChanges() {
        return this.changes;
    }

    @NotNull
    public final String getNextChangesToken() {
        return this.nextChangesToken;
    }
}
