package androidx.health.connect.client.response;

import androidx.annotation.RestrictTo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/health/connect/client/response/InsertRecordsResponse;", "", "", "", "recordIdsList", "<init>", "(Ljava/util/List;)V", "a", "Ljava/util/List;", "getRecordIdsList", "()Ljava/util/List;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InsertRecordsResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List recordIdsList;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public InsertRecordsResponse(@NotNull List<String> recordIdsList) {
        Intrinsics.checkNotNullParameter(recordIdsList, "recordIdsList");
        this.recordIdsList = recordIdsList;
    }

    @NotNull
    public final List<String> getRecordIdsList() {
        return this.recordIdsList;
    }
}
