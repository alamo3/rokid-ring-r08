package com.qcwireless.smart.ui.home.sleep.bean;

import com.oudmon.ble.base.communication.rsp.SleepNewProtoResp;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ6\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000bJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u001dR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u000e\"\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/bean/SleepLunchBean;", "", "", "lunchSt", "lunchEt", "", "Lcom/oudmon/ble/base/communication/rsp/SleepNewProtoResp$LunchSleepBean;", "list", "<init>", "(IILjava/util/List;)V", "component1", "()I", "component2", "component3", "()Ljava/util/List;", "copy", "(IILjava/util/List;)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepLunchBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getLunchSt", "setLunchSt", "(I)V", "b", "getLunchEt", "setLunchEt", "c", "Ljava/util/List;", "getList", "setList", "(Ljava/util/List;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepLunchBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int lunchSt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int lunchEt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public List list;

    public SleepLunchBean() {
        this(0, 0, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SleepLunchBean copy$default(SleepLunchBean sleepLunchBean, int i, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = sleepLunchBean.lunchSt;
        }
        if ((i3 & 2) != 0) {
            i2 = sleepLunchBean.lunchEt;
        }
        if ((i3 & 4) != 0) {
            list = sleepLunchBean.list;
        }
        return sleepLunchBean.copy(i, i2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLunchSt() {
        return this.lunchSt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLunchEt() {
        return this.lunchEt;
    }

    @Nullable
    public final List<SleepNewProtoResp.LunchSleepBean> component3() {
        return this.list;
    }

    @NotNull
    public final SleepLunchBean copy(int lunchSt, int lunchEt, @Nullable List<? extends SleepNewProtoResp.LunchSleepBean> list) {
        return new SleepLunchBean(lunchSt, lunchEt, list);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepLunchBean)) {
            return false;
        }
        SleepLunchBean sleepLunchBean = (SleepLunchBean) other;
        return this.lunchSt == sleepLunchBean.lunchSt && this.lunchEt == sleepLunchBean.lunchEt && Intrinsics.areEqual(this.list, sleepLunchBean.list);
    }

    @Nullable
    public final List<SleepNewProtoResp.LunchSleepBean> getList() {
        return this.list;
    }

    public final int getLunchEt() {
        return this.lunchEt;
    }

    public final int getLunchSt() {
        return this.lunchSt;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.lunchSt) * 31) + Integer.hashCode(this.lunchEt)) * 31;
        List list = this.list;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final void setList(@Nullable List<? extends SleepNewProtoResp.LunchSleepBean> list) {
        this.list = list;
    }

    public final void setLunchEt(int i) {
        this.lunchEt = i;
    }

    public final void setLunchSt(int i) {
        this.lunchSt = i;
    }

    @NotNull
    public String toString() {
        return "SleepLunchBean(lunchSt=" + this.lunchSt + ", lunchEt=" + this.lunchEt + ", list=" + this.list + ")";
    }

    public SleepLunchBean(int i, int i2, @Nullable List<? extends SleepNewProtoResp.LunchSleepBean> list) {
        this.lunchSt = i;
        this.lunchEt = i2;
        this.list = list;
    }

    public /* synthetic */ SleepLunchBean(int i, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? null : list);
    }
}
