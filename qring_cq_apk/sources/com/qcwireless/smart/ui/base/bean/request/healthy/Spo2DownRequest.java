package com.qcwireless.smart.ui.base.bean.request.healthy;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/request/healthy/Spo2DownRequest;", "", "uid", "", "lastSyncId", "size", "", "(JJI)V", "getLastSyncId", "()J", "getSize", "()I", "getUid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class Spo2DownRequest {
    private final long lastSyncId;
    private final int size;
    private final long uid;

    public Spo2DownRequest(long j, long j2, int i) {
        this.uid = j;
        this.lastSyncId = j2;
        this.size = i;
    }

    public static /* synthetic */ Spo2DownRequest copy$default(Spo2DownRequest spo2DownRequest, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = spo2DownRequest.uid;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = spo2DownRequest.lastSyncId;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = spo2DownRequest.size;
        }
        return spo2DownRequest.copy(j3, j4, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final long getLastSyncId() {
        return this.lastSyncId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    @NotNull
    public final Spo2DownRequest copy(long uid, long lastSyncId, int size) {
        return new Spo2DownRequest(uid, lastSyncId, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Spo2DownRequest)) {
            return false;
        }
        Spo2DownRequest spo2DownRequest = (Spo2DownRequest) other;
        return this.uid == spo2DownRequest.uid && this.lastSyncId == spo2DownRequest.lastSyncId && this.size == spo2DownRequest.size;
    }

    public final long getLastSyncId() {
        return this.lastSyncId;
    }

    public final int getSize() {
        return this.size;
    }

    public final long getUid() {
        return this.uid;
    }

    public int hashCode() {
        return (((Long.hashCode(this.uid) * 31) + Long.hashCode(this.lastSyncId)) * 31) + Integer.hashCode(this.size);
    }

    @NotNull
    public String toString() {
        return "Spo2DownRequest(uid=" + this.uid + ", lastSyncId=" + this.lastSyncId + ", size=" + this.size + ")";
    }
}
