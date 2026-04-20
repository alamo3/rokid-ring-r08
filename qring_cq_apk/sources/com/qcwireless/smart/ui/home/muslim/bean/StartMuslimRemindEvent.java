package com.qcwireless.smart.ui.home.muslim.bean;

import com.qcwireless.smart.base.event.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0005\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/StartMuslimRemindEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "countTime", "", "isEnable", "currentWorshipPosition", "<init>", "(IZI)V", "a", "I", "getCountTime", "()I", "b", "Z", "()Z", "c", "getCurrentWorshipPosition", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StartMuslimRemindEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int countTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isEnable;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int currentWorshipPosition;

    public StartMuslimRemindEvent(int i, boolean z, int i2) {
        this.countTime = i;
        this.isEnable = z;
        this.currentWorshipPosition = i2;
    }

    public final int getCountTime() {
        return this.countTime;
    }

    public final int getCurrentWorshipPosition() {
        return this.currentWorshipPosition;
    }

    /* JADX INFO: renamed from: isEnable, reason: from getter */
    public final boolean getIsEnable() {
        return this.isEnable;
    }

    public /* synthetic */ StartMuslimRemindEvent(int i, boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? false : z, i2);
    }
}
