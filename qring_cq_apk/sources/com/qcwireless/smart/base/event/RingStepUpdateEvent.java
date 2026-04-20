package com.qcwireless.smart.base.event;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/qcwireless/smart/base/event/RingStepUpdateEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "step", "distance", "calorie", "<init>", "(III)V", "a", "I", "getStep", "()I", "b", "getDistance", "c", "getCalorie", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class RingStepUpdateEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int step;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int distance;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int calorie;

    public RingStepUpdateEvent(int i, int i2, int i3) {
        this.step = i;
        this.distance = i2;
        this.calorie = i3;
    }

    public final int getCalorie() {
        return this.calorie;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getStep() {
        return this.step;
    }
}
