package com.qcwireless.smart.ui.home.healthy.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LunchSleepBean;", "", "st", "", "et", "(II)V", "getEt", "()I", "setEt", "(I)V", "getSt", "setSt", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LunchSleepBean {
    private int et;
    private int st;

    /* JADX WARN: Illegal instructions before constructor call */
    public LunchSleepBean() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ LunchSleepBean copy$default(LunchSleepBean lunchSleepBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = lunchSleepBean.st;
        }
        if ((i3 & 2) != 0) {
            i2 = lunchSleepBean.et;
        }
        return lunchSleepBean.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSt() {
        return this.st;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEt() {
        return this.et;
    }

    @NotNull
    public final LunchSleepBean copy(int st, int et) {
        return new LunchSleepBean(st, et);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LunchSleepBean)) {
            return false;
        }
        LunchSleepBean lunchSleepBean = (LunchSleepBean) other;
        return this.st == lunchSleepBean.st && this.et == lunchSleepBean.et;
    }

    public final int getEt() {
        return this.et;
    }

    public final int getSt() {
        return this.st;
    }

    public int hashCode() {
        return (Integer.hashCode(this.st) * 31) + Integer.hashCode(this.et);
    }

    public final void setEt(int i) {
        this.et = i;
    }

    public final void setSt(int i) {
        this.st = i;
    }

    @NotNull
    public String toString() {
        return "LunchSleepBean(st=" + this.st + ", et=" + this.et + ")";
    }

    public LunchSleepBean(int i, int i2) {
        this.st = i;
        this.et = i2;
    }

    public /* synthetic */ LunchSleepBean(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
