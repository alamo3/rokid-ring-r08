package com.qcwireless.smart.ui.base.api;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;", "", "", "retCode", "", "message", "<init>", "(ILjava/lang/String;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "copy", "(ILjava/lang/String;)Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getRetCode", "b", "Ljava/lang/String;", "getMessage", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class QcNoDataResponse {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int retCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String message;

    public QcNoDataResponse(int i, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.retCode = i;
        this.message = message;
    }

    public static /* synthetic */ QcNoDataResponse copy$default(QcNoDataResponse qcNoDataResponse, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = qcNoDataResponse.retCode;
        }
        if ((i2 & 2) != 0) {
            str = qcNoDataResponse.message;
        }
        return qcNoDataResponse.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getRetCode() {
        return this.retCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final QcNoDataResponse copy(int retCode, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new QcNoDataResponse(retCode, message);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QcNoDataResponse)) {
            return false;
        }
        QcNoDataResponse qcNoDataResponse = (QcNoDataResponse) other;
        return this.retCode == qcNoDataResponse.retCode && Intrinsics.areEqual(this.message, qcNoDataResponse.message);
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final int getRetCode() {
        return this.retCode;
    }

    public int hashCode() {
        return (Integer.hashCode(this.retCode) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "QcNoDataResponse(retCode=" + this.retCode + ", message=" + this.message + ")";
    }
}
