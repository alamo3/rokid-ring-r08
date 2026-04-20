package com.qcwireless.smart.ui.home.sleep.bean;

import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0010\u0010\u0019\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0015Jz\u0010\u001f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b$\u0010\u0015J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010\u0013\"\u0004\b,\u0010-R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u00102R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010/\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u00102R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010/\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u00102R\"\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010/\u001a\u0004\b:\u0010\u0015\"\u0004\b;\u00102R\"\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010/\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u00102R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010\u001b\"\u0004\bB\u0010CR\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010@\u001a\u0004\bE\u0010\u001b\"\u0004\bF\u0010CR\"\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010/\u001a\u0004\bH\u0010\u0015\"\u0004\bI\u00102R\"\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010/\u001a\u0004\bK\u0010\u0015\"\u0004\bL\u00102¨\u0006M"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "", "", "Lcom/qcwireless/smart/ui/base/view/QSleepBarChart$SleepDataBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "deepSleep", "rapidSleep", "lightSleep", "awakeSleep", "totalSleep", "", "startTime", "endTime", "lunchSt", "lunchEt", "<init>", "(Ljava/util/List;IIIIIJJII)V", "component1", "()Ljava/util/List;", "component2", "()I", "component3", "component4", "component5", "component6", "component7", "()J", "component8", "component9", "component10", "copy", "(Ljava/util/List;IIIIIJJII)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "setData", "(Ljava/util/List;)V", "b", "I", "getDeepSleep", "setDeepSleep", "(I)V", "c", "getRapidSleep", "setRapidSleep", "d", "getLightSleep", "setLightSleep", "e", "getAwakeSleep", "setAwakeSleep", "f", "getTotalSleep", "setTotalSleep", "g", "J", "getStartTime", "setStartTime", "(J)V", "h", "getEndTime", "setEndTime", "i", "getLunchSt", "setLunchSt", "j", "getLunchEt", "setLunchEt", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepViewBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public List data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int deepSleep;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int rapidSleep;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public int lightSleep;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int awakeSleep;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int totalSleep;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public long startTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public long endTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public int lunchSt;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public int lunchEt;

    public SleepViewBean() {
        this(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
    }

    @NotNull
    public final List<QSleepBarChart.SleepDataBean> component1() {
        return this.data;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getLunchEt() {
        return this.lunchEt;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDeepSleep() {
        return this.deepSleep;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRapidSleep() {
        return this.rapidSleep;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLightSleep() {
        return this.lightSleep;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getAwakeSleep() {
        return this.awakeSleep;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getTotalSleep() {
        return this.totalSleep;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getLunchSt() {
        return this.lunchSt;
    }

    @NotNull
    public final SleepViewBean copy(@NotNull List<? extends QSleepBarChart.SleepDataBean> data, int deepSleep, int rapidSleep, int lightSleep, int awakeSleep, int totalSleep, long startTime, long endTime, int lunchSt, int lunchEt) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new SleepViewBean(data, deepSleep, rapidSleep, lightSleep, awakeSleep, totalSleep, startTime, endTime, lunchSt, lunchEt);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepViewBean)) {
            return false;
        }
        SleepViewBean sleepViewBean = (SleepViewBean) other;
        return Intrinsics.areEqual(this.data, sleepViewBean.data) && this.deepSleep == sleepViewBean.deepSleep && this.rapidSleep == sleepViewBean.rapidSleep && this.lightSleep == sleepViewBean.lightSleep && this.awakeSleep == sleepViewBean.awakeSleep && this.totalSleep == sleepViewBean.totalSleep && this.startTime == sleepViewBean.startTime && this.endTime == sleepViewBean.endTime && this.lunchSt == sleepViewBean.lunchSt && this.lunchEt == sleepViewBean.lunchEt;
    }

    public final int getAwakeSleep() {
        return this.awakeSleep;
    }

    @NotNull
    public final List<QSleepBarChart.SleepDataBean> getData() {
        return this.data;
    }

    public final int getDeepSleep() {
        return this.deepSleep;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getLightSleep() {
        return this.lightSleep;
    }

    public final int getLunchEt() {
        return this.lunchEt;
    }

    public final int getLunchSt() {
        return this.lunchSt;
    }

    public final int getRapidSleep() {
        return this.rapidSleep;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getTotalSleep() {
        return this.totalSleep;
    }

    public int hashCode() {
        return (((((((((((((((((this.data.hashCode() * 31) + Integer.hashCode(this.deepSleep)) * 31) + Integer.hashCode(this.rapidSleep)) * 31) + Integer.hashCode(this.lightSleep)) * 31) + Integer.hashCode(this.awakeSleep)) * 31) + Integer.hashCode(this.totalSleep)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.lunchSt)) * 31) + Integer.hashCode(this.lunchEt);
    }

    public final void setAwakeSleep(int i) {
        this.awakeSleep = i;
    }

    public final void setData(@NotNull List<? extends QSleepBarChart.SleepDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    public final void setDeepSleep(int i) {
        this.deepSleep = i;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setLightSleep(int i) {
        this.lightSleep = i;
    }

    public final void setLunchEt(int i) {
        this.lunchEt = i;
    }

    public final void setLunchSt(int i) {
        this.lunchSt = i;
    }

    public final void setRapidSleep(int i) {
        this.rapidSleep = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setTotalSleep(int i) {
        this.totalSleep = i;
    }

    @NotNull
    public String toString() {
        return "SleepViewBean(data=" + this.data + ", deepSleep=" + this.deepSleep + ", rapidSleep=" + this.rapidSleep + ", lightSleep=" + this.lightSleep + ", awakeSleep=" + this.awakeSleep + ", totalSleep=" + this.totalSleep + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", lunchSt=" + this.lunchSt + ", lunchEt=" + this.lunchEt + ")";
    }

    public SleepViewBean(@NotNull List<? extends QSleepBarChart.SleepDataBean> data, int i, int i2, int i3, int i4, int i5, long j, long j2, int i6, int i7) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.deepSleep = i;
        this.rapidSleep = i2;
        this.lightSleep = i3;
        this.awakeSleep = i4;
        this.totalSleep = i5;
        this.startTime = j;
        this.endTime = j2;
        this.lunchSt = i6;
        this.lunchEt = i7;
    }

    public /* synthetic */ SleepViewBean(List list, int i, int i2, int i3, int i4, int i5, long j, long j2, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? new ArrayList() : list, (i8 & 2) != 0 ? 0 : i, (i8 & 4) != 0 ? 0 : i2, (i8 & 8) != 0 ? 0 : i3, (i8 & 16) != 0 ? 0 : i4, (i8 & 32) != 0 ? 0 : i5, (i8 & 64) != 0 ? 0L : j, (i8 & 128) == 0 ? j2 : 0L, (i8 & 256) != 0 ? 0 : i6, (i8 & 512) == 0 ? i7 : 0);
    }
}
