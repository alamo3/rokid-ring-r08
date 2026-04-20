package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "sleep_total")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bD\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0006\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0002\u0010\u0014J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0006HÆ\u0003J\t\u0010;\u001a\u00020\u0006HÆ\u0003J\t\u0010<\u001a\u00020\u0006HÆ\u0003J\t\u0010=\u001a\u00020\u0006HÆ\u0003J\t\u0010>\u001a\u00020\u0006HÆ\u0003J\t\u0010?\u001a\u00020\u0006HÆ\u0003J\t\u0010@\u001a\u00020\u0006HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0006HÆ\u0003J\t\u0010C\u001a\u00020\u0006HÆ\u0003J\t\u0010D\u001a\u00020\u0006HÆ\u0003J\t\u0010E\u001a\u00020\u0006HÆ\u0003J\t\u0010F\u001a\u00020\u0006HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J©\u0001\u0010I\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0006HÆ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010M\u001a\u00020\u0006HÖ\u0001J\t\u0010N\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0010\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001e\u0010\u0012\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001e\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u0018R\u001e\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0016\"\u0004\b \u0010\u0018R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\"\"\u0004\b(\u0010$R\u001e\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001e\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001e\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001e\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0016\"\u0004\b6\u0010\u0018R\u001e\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u0010\u0018¨\u0006O"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/SleepTotalHistory;", "", "deviceAddress", "", "dateStr", "totalSleep", "", "deepSleep", "lightSleep", "rapidSleep", "awake", "startTime", "endTime", "lunchStart", "lunchEnd", "unixTime", "avgHeart", "avgBloodOxygen", "avgHrv", "bedtime", "(Ljava/lang/String;Ljava/lang/String;IIIIIIIIIIIIII)V", "getAvgBloodOxygen", "()I", "setAvgBloodOxygen", "(I)V", "getAvgHeart", "setAvgHeart", "getAvgHrv", "setAvgHrv", "getAwake", "setAwake", "getBedtime", "setBedtime", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeepSleep", "setDeepSleep", "getDeviceAddress", "setDeviceAddress", "getEndTime", "setEndTime", "getLightSleep", "setLightSleep", "getLunchEnd", "setLunchEnd", "getLunchStart", "setLunchStart", "getRapidSleep", "setRapidSleep", "getStartTime", "setStartTime", "getTotalSleep", "setTotalSleep", "getUnixTime", "setUnixTime", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepTotalHistory {

    @ColumnInfo(name = "avg_blood_oxygen")
    private int avgBloodOxygen;

    @ColumnInfo(name = "avg_heart")
    private int avgHeart;

    @ColumnInfo(name = "avg_hrv")
    private int avgHrv;

    @ColumnInfo(name = "awake")
    private int awake;

    @ColumnInfo(name = "bedtime")
    private int bedtime;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "deep_sleep")
    private int deepSleep;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "end_time")
    private int endTime;

    @ColumnInfo(name = "light_sleep")
    private int lightSleep;

    @ColumnInfo(name = "lunch_end")
    private int lunchEnd;

    @ColumnInfo(name = "lunch_start")
    private int lunchStart;

    @ColumnInfo(name = "rapid_sleep")
    private int rapidSleep;

    @ColumnInfo(name = "start_time")
    private int startTime;

    @ColumnInfo(name = "total_sleep")
    private int totalSleep;

    @ColumnInfo(name = "unix_time")
    private int unixTime;

    public SleepTotalHistory(@NotNull String deviceAddress, @NotNull String dateStr, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.totalSleep = i;
        this.deepSleep = i2;
        this.lightSleep = i3;
        this.rapidSleep = i4;
        this.awake = i5;
        this.startTime = i6;
        this.endTime = i7;
        this.lunchStart = i8;
        this.lunchEnd = i9;
        this.unixTime = i10;
        this.avgHeart = i11;
        this.avgBloodOxygen = i12;
        this.avgHrv = i13;
        this.bedtime = i14;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getLunchStart() {
        return this.lunchStart;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getLunchEnd() {
        return this.lunchEnd;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getUnixTime() {
        return this.unixTime;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getAvgHeart() {
        return this.avgHeart;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getAvgBloodOxygen() {
        return this.avgBloodOxygen;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getAvgHrv() {
        return this.avgHrv;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getBedtime() {
        return this.bedtime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTotalSleep() {
        return this.totalSleep;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDeepSleep() {
        return this.deepSleep;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLightSleep() {
        return this.lightSleep;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRapidSleep() {
        return this.rapidSleep;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAwake() {
        return this.awake;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final SleepTotalHistory copy(@NotNull String deviceAddress, @NotNull String dateStr, int totalSleep, int deepSleep, int lightSleep, int rapidSleep, int awake, int startTime, int endTime, int lunchStart, int lunchEnd, int unixTime, int avgHeart, int avgBloodOxygen, int avgHrv, int bedtime) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new SleepTotalHistory(deviceAddress, dateStr, totalSleep, deepSleep, lightSleep, rapidSleep, awake, startTime, endTime, lunchStart, lunchEnd, unixTime, avgHeart, avgBloodOxygen, avgHrv, bedtime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepTotalHistory)) {
            return false;
        }
        SleepTotalHistory sleepTotalHistory = (SleepTotalHistory) other;
        return Intrinsics.areEqual(this.deviceAddress, sleepTotalHistory.deviceAddress) && Intrinsics.areEqual(this.dateStr, sleepTotalHistory.dateStr) && this.totalSleep == sleepTotalHistory.totalSleep && this.deepSleep == sleepTotalHistory.deepSleep && this.lightSleep == sleepTotalHistory.lightSleep && this.rapidSleep == sleepTotalHistory.rapidSleep && this.awake == sleepTotalHistory.awake && this.startTime == sleepTotalHistory.startTime && this.endTime == sleepTotalHistory.endTime && this.lunchStart == sleepTotalHistory.lunchStart && this.lunchEnd == sleepTotalHistory.lunchEnd && this.unixTime == sleepTotalHistory.unixTime && this.avgHeart == sleepTotalHistory.avgHeart && this.avgBloodOxygen == sleepTotalHistory.avgBloodOxygen && this.avgHrv == sleepTotalHistory.avgHrv && this.bedtime == sleepTotalHistory.bedtime;
    }

    public final int getAvgBloodOxygen() {
        return this.avgBloodOxygen;
    }

    public final int getAvgHeart() {
        return this.avgHeart;
    }

    public final int getAvgHrv() {
        return this.avgHrv;
    }

    public final int getAwake() {
        return this.awake;
    }

    public final int getBedtime() {
        return this.bedtime;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final int getDeepSleep() {
        return this.deepSleep;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final int getLightSleep() {
        return this.lightSleep;
    }

    public final int getLunchEnd() {
        return this.lunchEnd;
    }

    public final int getLunchStart() {
        return this.lunchStart;
    }

    public final int getRapidSleep() {
        return this.rapidSleep;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final int getTotalSleep() {
        return this.totalSleep;
    }

    public final int getUnixTime() {
        return this.unixTime;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.totalSleep)) * 31) + Integer.hashCode(this.deepSleep)) * 31) + Integer.hashCode(this.lightSleep)) * 31) + Integer.hashCode(this.rapidSleep)) * 31) + Integer.hashCode(this.awake)) * 31) + Integer.hashCode(this.startTime)) * 31) + Integer.hashCode(this.endTime)) * 31) + Integer.hashCode(this.lunchStart)) * 31) + Integer.hashCode(this.lunchEnd)) * 31) + Integer.hashCode(this.unixTime)) * 31) + Integer.hashCode(this.avgHeart)) * 31) + Integer.hashCode(this.avgBloodOxygen)) * 31) + Integer.hashCode(this.avgHrv)) * 31) + Integer.hashCode(this.bedtime);
    }

    public final void setAvgBloodOxygen(int i) {
        this.avgBloodOxygen = i;
    }

    public final void setAvgHeart(int i) {
        this.avgHeart = i;
    }

    public final void setAvgHrv(int i) {
        this.avgHrv = i;
    }

    public final void setAwake(int i) {
        this.awake = i;
    }

    public final void setBedtime(int i) {
        this.bedtime = i;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDeepSleep(int i) {
        this.deepSleep = i;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setLightSleep(int i) {
        this.lightSleep = i;
    }

    public final void setLunchEnd(int i) {
        this.lunchEnd = i;
    }

    public final void setLunchStart(int i) {
        this.lunchStart = i;
    }

    public final void setRapidSleep(int i) {
        this.rapidSleep = i;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setTotalSleep(int i) {
        this.totalSleep = i;
    }

    public final void setUnixTime(int i) {
        this.unixTime = i;
    }

    @NotNull
    public String toString() {
        return "SleepTotalHistory(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", totalSleep=" + this.totalSleep + ", deepSleep=" + this.deepSleep + ", lightSleep=" + this.lightSleep + ", rapidSleep=" + this.rapidSleep + ", awake=" + this.awake + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", lunchStart=" + this.lunchStart + ", lunchEnd=" + this.lunchEnd + ", unixTime=" + this.unixTime + ", avgHeart=" + this.avgHeart + ", avgBloodOxygen=" + this.avgBloodOxygen + ", avgHrv=" + this.avgHrv + ", bedtime=" + this.bedtime + ")";
    }
}
