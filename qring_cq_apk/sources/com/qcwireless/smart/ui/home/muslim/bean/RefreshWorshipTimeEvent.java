package com.qcwireless.smart.ui.home.muslim.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0003\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0006\u0010\u000b¨\u0006\u0011"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshWorshipTimeEvent;", "", "", "isRefreshAll", "", "refreshIndex", "isModifyOffsetTime", "<init>", "(ZIZ)V", "a", "Z", "()Z", "b", "I", "getRefreshIndex", "()I", "c", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RefreshWorshipTimeEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean isRefreshAll;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int refreshIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean isModifyOffsetTime;

    public RefreshWorshipTimeEvent(boolean z, int i, boolean z2) {
        this.isRefreshAll = z;
        this.refreshIndex = i;
        this.isModifyOffsetTime = z2;
    }

    public final int getRefreshIndex() {
        return this.refreshIndex;
    }

    /* JADX INFO: renamed from: isModifyOffsetTime, reason: from getter */
    public final boolean getIsModifyOffsetTime() {
        return this.isModifyOffsetTime;
    }

    /* JADX INFO: renamed from: isRefreshAll, reason: from getter */
    public final boolean getIsRefreshAll() {
        return this.isRefreshAll;
    }

    public /* synthetic */ RefreshWorshipTimeEvent(boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z2);
    }
}
