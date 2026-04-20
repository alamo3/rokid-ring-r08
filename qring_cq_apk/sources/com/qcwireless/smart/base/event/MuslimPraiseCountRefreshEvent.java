package com.qcwireless.smart.base.event;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/base/event/MuslimPraiseCountRefreshEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "count", "", "needRefreshItem", "<init>", "(IZ)V", "a", "I", "getCount", "()I", "b", "Z", "getNeedRefreshItem", "()Z", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MuslimPraiseCountRefreshEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int count;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean needRefreshItem;

    public MuslimPraiseCountRefreshEvent(int i, boolean z) {
        this.count = i;
        this.needRefreshItem = z;
    }

    public final int getCount() {
        return this.count;
    }

    public final boolean getNeedRefreshItem() {
        return this.needRefreshItem;
    }
}
