package com.qcwireless.smart.ui.friends.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/friends/event/RefreshLikeEvent;", "", "isLike", "", "uid", "", "(ZLjava/lang/String;)V", "()Z", "getUid", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class RefreshLikeEvent {
    private final boolean isLike;

    @NotNull
    private final String uid;

    public RefreshLikeEvent(boolean z, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.isLike = z;
        this.uid = uid;
    }

    public static /* synthetic */ RefreshLikeEvent copy$default(RefreshLikeEvent refreshLikeEvent, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = refreshLikeEvent.isLike;
        }
        if ((i & 2) != 0) {
            str = refreshLikeEvent.uid;
        }
        return refreshLikeEvent.copy(z, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLike() {
        return this.isLike;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    @NotNull
    public final RefreshLikeEvent copy(boolean isLike, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return new RefreshLikeEvent(isLike, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshLikeEvent)) {
            return false;
        }
        RefreshLikeEvent refreshLikeEvent = (RefreshLikeEvent) other;
        return this.isLike == refreshLikeEvent.isLike && Intrinsics.areEqual(this.uid, refreshLikeEvent.uid);
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z = this.isLike;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (r0 * 31) + this.uid.hashCode();
    }

    public final boolean isLike() {
        return this.isLike;
    }

    @NotNull
    public String toString() {
        return "RefreshLikeEvent(isLike=" + this.isLike + ", uid=" + this.uid + ")";
    }
}
