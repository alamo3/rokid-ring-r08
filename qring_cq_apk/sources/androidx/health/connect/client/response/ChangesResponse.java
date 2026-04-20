package androidx.health.connect.client.response;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.changes.Change;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B/\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00078\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\b\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/health/connect/client/response/ChangesResponse;", "", "", "Landroidx/health/connect/client/changes/Change;", "changes", "", "nextChangesToken", "", "hasMore", "changesTokenExpired", "<init>", "(Ljava/util/List;Ljava/lang/String;ZZ)V", "a", "Ljava/util/List;", "getChanges", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getNextChangesToken", "()Ljava/lang/String;", "c", "Z", "()Z", "d", "getChangesTokenExpired", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChangesResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List changes;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String nextChangesToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean hasMore;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final boolean changesTokenExpired;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ChangesResponse(@NotNull List<? extends Change> changes, @NotNull String nextChangesToken, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(changes, "changes");
        Intrinsics.checkNotNullParameter(nextChangesToken, "nextChangesToken");
        this.changes = changes;
        this.nextChangesToken = nextChangesToken;
        this.hasMore = z;
        this.changesTokenExpired = z2;
    }

    @NotNull
    public final List<Change> getChanges() {
        return this.changes;
    }

    public final boolean getChangesTokenExpired() {
        return this.changesTokenExpired;
    }

    @NotNull
    public final String getNextChangesToken() {
        return this.nextChangesToken;
    }

    @JvmName(name = "hasMore")
    /* JADX INFO: renamed from: hasMore, reason: from getter */
    public final boolean getHasMore() {
        return this.hasMore;
    }
}
