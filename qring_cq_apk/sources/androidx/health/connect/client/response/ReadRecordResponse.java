package androidx.health.connect.client.response;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.records.Record;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/health/connect/client/response/ReadRecordResponse;", "Landroidx/health/connect/client/records/Record;", "T", "", "record", "<init>", "(Landroidx/health/connect/client/records/Record;)V", "a", "Landroidx/health/connect/client/records/Record;", "getRecord", "()Landroidx/health/connect/client/records/Record;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ReadRecordResponse<T extends Record> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Record record;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ReadRecordResponse(@NotNull T record) {
        Intrinsics.checkNotNullParameter(record, "record");
        this.record = record;
    }

    @NotNull
    public final T getRecord() {
        return (T) this.record;
    }
}
