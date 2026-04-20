package com.qcwireless.smart.ui.friends.model;

import com.google.firebase.messaging.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/UploadDataReq;", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "Lcom/qcwireless/smart/ui/friends/model/UploadDataModel;", "uid", "", "(Ljava/util/List;J)V", "getData", "()Ljava/util/List;", "getUid", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UploadDataReq {

    @NotNull
    private final List<UploadDataModel> data;
    private final long uid;

    public UploadDataReq(@NotNull List<UploadDataModel> data, long j) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.uid = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ UploadDataReq copy$default(UploadDataReq uploadDataReq, List list, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            list = uploadDataReq.data;
        }
        if ((i & 2) != 0) {
            j = uploadDataReq.uid;
        }
        return uploadDataReq.copy(list, j);
    }

    @NotNull
    public final List<UploadDataModel> component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final UploadDataReq copy(@NotNull List<UploadDataModel> data, long uid) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new UploadDataReq(data, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadDataReq)) {
            return false;
        }
        UploadDataReq uploadDataReq = (UploadDataReq) other;
        return Intrinsics.areEqual(this.data, uploadDataReq.data) && this.uid == uploadDataReq.uid;
    }

    @NotNull
    public final List<UploadDataModel> getData() {
        return this.data;
    }

    public final long getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (this.data.hashCode() * 31) + Long.hashCode(this.uid);
    }

    @NotNull
    public String toString() {
        return "UploadDataReq(data=" + this.data + ", uid=" + this.uid + ")";
    }
}
