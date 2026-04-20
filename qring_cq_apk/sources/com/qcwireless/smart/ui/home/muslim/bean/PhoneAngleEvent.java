package com.qcwireless.smart.ui.home.muslim.bean;

import com.qcwireless.smart.base.event.MessageEvent;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/PhoneAngleEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "angle", "", "isPhoneAngle", "<init>", "(FZ)V", "a", "F", "getAngle", "()F", "b", "Z", "()Z", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PhoneAngleEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float angle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean isPhoneAngle;

    public PhoneAngleEvent(float f, boolean z) {
        this.angle = f;
        this.isPhoneAngle = z;
    }

    public final float getAngle() {
        return this.angle;
    }

    /* JADX INFO: renamed from: isPhoneAngle, reason: from getter */
    public final boolean getIsPhoneAngle() {
        return this.isPhoneAngle;
    }
}
