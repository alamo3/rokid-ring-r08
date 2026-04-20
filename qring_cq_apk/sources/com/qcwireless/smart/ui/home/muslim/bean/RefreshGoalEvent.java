package com.qcwireless.smart.ui.home.muslim.bean;

import com.qcwireless.smart.base.event.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/RefreshGoalEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "openIndex", "nTargetNum", "<init>", "(II)V", "a", "I", "getOpenIndex", "()I", "b", "getNTargetNum", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RefreshGoalEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int openIndex;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int nTargetNum;

    public RefreshGoalEvent(int i, int i2) {
        this.openIndex = i;
        this.nTargetNum = i2;
    }

    public final int getNTargetNum() {
        return this.nTargetNum;
    }

    public final int getOpenIndex() {
        return this.openIndex;
    }

    public /* synthetic */ RefreshGoalEvent(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? 0 : i2);
    }
}
