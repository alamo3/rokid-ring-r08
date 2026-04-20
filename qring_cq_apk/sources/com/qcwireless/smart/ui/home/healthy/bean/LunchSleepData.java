package com.qcwireless.smart.ui.home.healthy.bean;

import com.squareup.moshi.JsonClass;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J7\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\r¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/LunchSleepData;", "", "st", "", "et", "lunchMin", "lunchList", "", "Lcom/qcwireless/smart/ui/home/healthy/bean/LunchSleepBean;", "(IIILjava/util/List;)V", "getEt", "()I", "setEt", "(I)V", "getLunchList", "()Ljava/util/List;", "setLunchList", "(Ljava/util/List;)V", "getLunchMin", "setLunchMin", "getSt", "setSt", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class LunchSleepData {
    private int et;

    @NotNull
    private List<LunchSleepBean> lunchList;
    private int lunchMin;
    private int st;

    public LunchSleepData() {
        this(0, 0, 0, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LunchSleepData copy$default(LunchSleepData lunchSleepData, int i, int i2, int i3, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = lunchSleepData.st;
        }
        if ((i4 & 2) != 0) {
            i2 = lunchSleepData.et;
        }
        if ((i4 & 4) != 0) {
            i3 = lunchSleepData.lunchMin;
        }
        if ((i4 & 8) != 0) {
            list = lunchSleepData.lunchList;
        }
        return lunchSleepData.copy(i, i2, i3, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSt() {
        return this.st;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEt() {
        return this.et;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getLunchMin() {
        return this.lunchMin;
    }

    @NotNull
    public final List<LunchSleepBean> component4() {
        return this.lunchList;
    }

    @NotNull
    public final LunchSleepData copy(int st, int et, int lunchMin, @NotNull List<LunchSleepBean> lunchList) {
        Intrinsics.checkNotNullParameter(lunchList, "lunchList");
        return new LunchSleepData(st, et, lunchMin, lunchList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LunchSleepData)) {
            return false;
        }
        LunchSleepData lunchSleepData = (LunchSleepData) other;
        return this.st == lunchSleepData.st && this.et == lunchSleepData.et && this.lunchMin == lunchSleepData.lunchMin && Intrinsics.areEqual(this.lunchList, lunchSleepData.lunchList);
    }

    public final int getEt() {
        return this.et;
    }

    @NotNull
    public final List<LunchSleepBean> getLunchList() {
        return this.lunchList;
    }

    public final int getLunchMin() {
        return this.lunchMin;
    }

    public final int getSt() {
        return this.st;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.st) * 31) + Integer.hashCode(this.et)) * 31) + Integer.hashCode(this.lunchMin)) * 31) + this.lunchList.hashCode();
    }

    public final void setEt(int i) {
        this.et = i;
    }

    public final void setLunchList(@NotNull List<LunchSleepBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.lunchList = list;
    }

    public final void setLunchMin(int i) {
        this.lunchMin = i;
    }

    public final void setSt(int i) {
        this.st = i;
    }

    @NotNull
    public String toString() {
        return "LunchSleepData(st=" + this.st + ", et=" + this.et + ", lunchMin=" + this.lunchMin + ", lunchList=" + this.lunchList + ")";
    }

    public LunchSleepData(int i, int i2, int i3, @NotNull List<LunchSleepBean> lunchList) {
        Intrinsics.checkNotNullParameter(lunchList, "lunchList");
        this.st = i;
        this.et = i2;
        this.lunchMin = i3;
        this.lunchList = lunchList;
    }

    public /* synthetic */ LunchSleepData(int i, int i2, int i3, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3, (i4 & 8) != 0 ? new ArrayList() : list);
    }
}
