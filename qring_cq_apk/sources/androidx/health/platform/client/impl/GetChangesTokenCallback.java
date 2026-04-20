package androidx.health.platform.client.impl;

import androidx.health.platform.client.error.ErrorStatus;
import androidx.health.platform.client.impl.error.ErrorStatusConverterKt;
import androidx.health.platform.client.proto.ResponseProto;
import androidx.health.platform.client.response.GetChangesTokenResponse;
import androidx.health.platform.client.service.IGetChangesTokenCallback;
import com.google.common.util.concurrent.SettableFuture;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/health/platform/client/impl/GetChangesTokenCallback;", "Landroidx/health/platform/client/service/IGetChangesTokenCallback$Stub;", "Lcom/google/common/util/concurrent/SettableFuture;", "Landroidx/health/platform/client/proto/ResponseProto$GetChangesTokenResponse;", "resultFuture", "<init>", "(Lcom/google/common/util/concurrent/SettableFuture;)V", "Landroidx/health/platform/client/response/GetChangesTokenResponse;", "response", "", "onSuccess", "(Landroidx/health/platform/client/response/GetChangesTokenResponse;)V", "Landroidx/health/platform/client/error/ErrorStatus;", "error", "onError", "(Landroidx/health/platform/client/error/ErrorStatus;)V", "c", "Lcom/google/common/util/concurrent/SettableFuture;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class GetChangesTokenCallback extends IGetChangesTokenCallback.Stub {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SettableFuture resultFuture;

    public GetChangesTokenCallback(@NotNull SettableFuture<ResponseProto.GetChangesTokenResponse> resultFuture) {
        Intrinsics.checkNotNullParameter(resultFuture, "resultFuture");
        this.resultFuture = resultFuture;
    }

    @Override // androidx.health.platform.client.service.IGetChangesTokenCallback.Stub, androidx.health.platform.client.service.IGetChangesTokenCallback
    public void onError(@NotNull ErrorStatus error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.resultFuture.setException(ErrorStatusConverterKt.toException(error));
    }

    @Override // androidx.health.platform.client.service.IGetChangesTokenCallback.Stub, androidx.health.platform.client.service.IGetChangesTokenCallback
    public void onSuccess(@NotNull GetChangesTokenResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.resultFuture.set(response.getProto());
    }
}
