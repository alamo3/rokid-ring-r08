package androidx.health.platform.client.impl;

import androidx.health.platform.client.error.ErrorStatus;
import androidx.health.platform.client.impl.error.ErrorStatusConverterKt;
import androidx.health.platform.client.response.InsertDataResponse;
import androidx.health.platform.client.service.IInsertDataCallback;
import com.google.common.util.concurrent.SettableFuture;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/health/platform/client/impl/InsertDataCallback;", "Landroidx/health/platform/client/service/IInsertDataCallback$Stub;", "Lcom/google/common/util/concurrent/SettableFuture;", "", "", "resultFuture", "<init>", "(Lcom/google/common/util/concurrent/SettableFuture;)V", "Landroidx/health/platform/client/response/InsertDataResponse;", "response", "", "onSuccess", "(Landroidx/health/platform/client/response/InsertDataResponse;)V", "Landroidx/health/platform/client/error/ErrorStatus;", "error", "onError", "(Landroidx/health/platform/client/error/ErrorStatus;)V", "c", "Lcom/google/common/util/concurrent/SettableFuture;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class InsertDataCallback extends IInsertDataCallback.Stub {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettableFuture resultFuture;

    public InsertDataCallback(@NotNull SettableFuture<List<String>> resultFuture) {
        Intrinsics.checkNotNullParameter(resultFuture, "resultFuture");
        this.resultFuture = resultFuture;
    }

    @Override // androidx.health.platform.client.service.IInsertDataCallback.Stub, androidx.health.platform.client.service.IInsertDataCallback
    public void onError(@NotNull ErrorStatus error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.resultFuture.setException(ErrorStatusConverterKt.toException(error));
    }

    @Override // androidx.health.platform.client.service.IInsertDataCallback.Stub, androidx.health.platform.client.service.IInsertDataCallback
    public void onSuccess(@NotNull InsertDataResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.resultFuture.set(response.getDataPointUids());
    }
}
