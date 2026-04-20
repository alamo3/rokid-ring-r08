package com.qcwireless.smart.ui.home.muslim.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ.\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0003\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/bean/TimerCmdBean;", "", "", "isOpen", "", "offsetTime", "advanceTime", "<init>", "(ZII)V", "", "toString", "()Ljava/lang/String;", "component1", "()Z", "component2", "()I", "component3", "copy", "(ZII)Lcom/qcwireless/smart/ui/home/muslim/bean/TimerCmdBean;", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "b", "I", "getOffsetTime", "c", "getAdvanceTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TimerCmdBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isOpen;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int offsetTime;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int advanceTime;

    public TimerCmdBean(boolean z, int i, int i2) {
        this.isOpen = z;
        this.offsetTime = i;
        this.advanceTime = i2;
    }

    public static /* synthetic */ TimerCmdBean copy$default(TimerCmdBean timerCmdBean, boolean z, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = timerCmdBean.isOpen;
        }
        if ((i3 & 2) != 0) {
            i = timerCmdBean.offsetTime;
        }
        if ((i3 & 4) != 0) {
            i2 = timerCmdBean.advanceTime;
        }
        return timerCmdBean.copy(z, i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsOpen() {
        return this.isOpen;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getOffsetTime() {
        return this.offsetTime;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAdvanceTime() {
        return this.advanceTime;
    }

    @NotNull
    public final TimerCmdBean copy(boolean isOpen, int offsetTime, int advanceTime) {
        return new TimerCmdBean(isOpen, offsetTime, advanceTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TimerCmdBean)) {
            return false;
        }
        TimerCmdBean timerCmdBean = (TimerCmdBean) other;
        return this.isOpen == timerCmdBean.isOpen && this.offsetTime == timerCmdBean.offsetTime && this.advanceTime == timerCmdBean.advanceTime;
    }

    public final int getAdvanceTime() {
        return this.advanceTime;
    }

    public final int getOffsetTime() {
        return this.offsetTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.isOpen;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + Integer.hashCode(this.offsetTime)) * 31) + Integer.hashCode(this.advanceTime);
    }

    public final boolean isOpen() {
        return this.isOpen;
    }

    @NotNull
    public String toString() {
        return "TimerCmdBean(isOpen=" + this.isOpen + ", offsetTime=" + this.offsetTime + ", advanceTime=" + this.advanceTime + ")";
    }
}
