package com.qcwireless.smart.base.event;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/base/event/OnThemeEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "skinType", "<init>", "(I)V", "a", "I", "getSkinType", "()I", "setSkinType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OnThemeEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int skinType;

    public OnThemeEvent(int i) {
        this.skinType = i;
    }

    public final int getSkinType() {
        return this.skinType;
    }

    public final void setSkinType(int i) {
        this.skinType = i;
    }
}
