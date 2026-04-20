package androidx.health.connect.client.response;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.records.Record;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B!\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/health/connect/client/response/ReadRecordsResponse;", "Landroidx/health/connect/client/records/Record;", "T", "", "", "records", "", "pageToken", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "a", "Ljava/util/List;", "getRecords", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getPageToken", "()Ljava/lang/String;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ReadRecordsResponse<T extends Record> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List records;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String pageToken;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public ReadRecordsResponse(@NotNull List<? extends T> records, @Nullable String str) {
        Intrinsics.checkNotNullParameter(records, "records");
        this.records = records;
        this.pageToken = str;
    }

    @Nullable
    public final String getPageToken() {
        return this.pageToken;
    }

    @NotNull
    public final List<T> getRecords() {
        return this.records;
    }
}
