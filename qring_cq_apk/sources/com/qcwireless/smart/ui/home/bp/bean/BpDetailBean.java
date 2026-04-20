package com.qcwireless.smart.ui.home.bp.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\nR\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\n\"\u0004\b#\u0010\u001c¨\u0006$"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/bean/BpDetailBean;", "", "", "min", "sbp", "dbp", "unixTime", "<init>", "(IIII)V", "component1", "()I", "component2", "component3", "component4", "copy", "(IIII)Lcom/qcwireless/smart/ui/home/bp/bean/BpDetailBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getMin", "setMin", "(I)V", "b", "getSbp", "c", "getDbp", "d", "getUnixTime", "setUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BpDetailBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int min;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int sbp;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int dbp;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public int unixTime;

    public BpDetailBean() {
        this(0, 0, 0, 0, 15, null);
    }

    public static /* synthetic */ BpDetailBean copy$default(BpDetailBean bpDetailBean, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = bpDetailBean.min;
        }
        if ((i5 & 2) != 0) {
            i2 = bpDetailBean.sbp;
        }
        if ((i5 & 4) != 0) {
            i3 = bpDetailBean.dbp;
        }
        if ((i5 & 8) != 0) {
            i4 = bpDetailBean.unixTime;
        }
        return bpDetailBean.copy(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSbp() {
        return this.sbp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDbp() {
        return this.dbp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getUnixTime() {
        return this.unixTime;
    }

    @NotNull
    public final BpDetailBean copy(int min, int sbp, int dbp, int unixTime) {
        return new BpDetailBean(min, sbp, dbp, unixTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BpDetailBean)) {
            return false;
        }
        BpDetailBean bpDetailBean = (BpDetailBean) other;
        return this.min == bpDetailBean.min && this.sbp == bpDetailBean.sbp && this.dbp == bpDetailBean.dbp && this.unixTime == bpDetailBean.unixTime;
    }

    public final int getDbp() {
        return this.dbp;
    }

    public final int getMin() {
        return this.min;
    }

    public final int getSbp() {
        return this.sbp;
    }

    public final int getUnixTime() {
        return this.unixTime;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.min) * 31) + Integer.hashCode(this.sbp)) * 31) + Integer.hashCode(this.dbp)) * 31) + Integer.hashCode(this.unixTime);
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setUnixTime(int i) {
        this.unixTime = i;
    }

    @NotNull
    public String toString() {
        return "BpDetailBean(min=" + this.min + ", sbp=" + this.sbp + ", dbp=" + this.dbp + ", unixTime=" + this.unixTime + ")";
    }

    public BpDetailBean(int i, int i2, int i3, int i4) {
        this.min = i;
        this.sbp = i2;
        this.dbp = i3;
        this.unixTime = i4;
    }

    public /* synthetic */ BpDetailBean(int i, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0 : i, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? 0 : i4);
    }
}
