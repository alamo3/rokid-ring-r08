package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "start_time", "sport_type"}, tableName = "sport_plus_detail")
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\bHÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0006HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\bHÆ\u0003J\t\u0010:\u001a\u00020\u000bHÆ\u0003J\t\u0010;\u001a\u00020\u000bHÆ\u0003J\t\u0010<\u001a\u00020\bHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003Jw\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0011HÆ\u0001J\u0013\u0010?\u001a\u00020\u00112\b\u0010@\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010A\u001a\u00020\bHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001eR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001e\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001eR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001e\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102¨\u0006C"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "", "deviceAddress", "", "dateStr", "startTime", "", "sportType", "", "duration", "distance", "", "calories", "steps", "rateValue", "avgRate", "sync", "", "(Ljava/lang/String;Ljava/lang/String;JIIFFILjava/lang/String;IZ)V", "getAvgRate", "()I", "setAvgRate", "(I)V", "getCalories", "()F", "setCalories", "(F)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "getDistance", "setDistance", "getDuration", "setDuration", "getRateValue", "setRateValue", "getSportType", "setSportType", "getStartTime", "()J", "setStartTime", "(J)V", "getSteps", "setSteps", "getSync", "()Z", "setSync", "(Z)V", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SportPlusDetail {

    @ColumnInfo(name = "avg_rate")
    private int avgRate;

    @ColumnInfo(name = "calories")
    private float calories;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "distance")
    private float distance;

    @ColumnInfo(name = "duration")
    private int duration;

    @ColumnInfo(name = "rate_value")
    @NotNull
    private String rateValue;

    @ColumnInfo(name = "sport_type")
    private int sportType;

    @ColumnInfo(name = "start_time")
    private long startTime;

    @ColumnInfo(name = "steps")
    private int steps;

    @ColumnInfo(name = "sync")
    private boolean sync;

    public SportPlusDetail(@NotNull String deviceAddress, @NotNull String dateStr, long j, int i, int i2, float f, float f2, int i3, @NotNull String rateValue, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(rateValue, "rateValue");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.startTime = j;
        this.sportType = i;
        this.duration = i2;
        this.distance = f;
        this.calories = f2;
        this.steps = i3;
        this.rateValue = rateValue;
        this.avgRate = i4;
        this.sync = z;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getAvgRate() {
        return this.avgRate;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getSync() {
        return this.sync;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSportType() {
        return this.sportType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getCalories() {
        return this.calories;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRateValue() {
        return this.rateValue;
    }

    @NotNull
    public final SportPlusDetail copy(@NotNull String deviceAddress, @NotNull String dateStr, long startTime, int sportType, int duration, float distance, float calories, int steps, @NotNull String rateValue, int avgRate, boolean sync) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(rateValue, "rateValue");
        return new SportPlusDetail(deviceAddress, dateStr, startTime, sportType, duration, distance, calories, steps, rateValue, avgRate, sync);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportPlusDetail)) {
            return false;
        }
        SportPlusDetail sportPlusDetail = (SportPlusDetail) other;
        return Intrinsics.areEqual(this.deviceAddress, sportPlusDetail.deviceAddress) && Intrinsics.areEqual(this.dateStr, sportPlusDetail.dateStr) && this.startTime == sportPlusDetail.startTime && this.sportType == sportPlusDetail.sportType && this.duration == sportPlusDetail.duration && Float.compare(this.distance, sportPlusDetail.distance) == 0 && Float.compare(this.calories, sportPlusDetail.calories) == 0 && this.steps == sportPlusDetail.steps && Intrinsics.areEqual(this.rateValue, sportPlusDetail.rateValue) && this.avgRate == sportPlusDetail.avgRate && this.sync == sportPlusDetail.sync;
    }

    public final int getAvgRate() {
        return this.avgRate;
    }

    public final float getCalories() {
        return this.calories;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final float getDistance() {
        return this.distance;
    }

    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getRateValue() {
        return this.rateValue;
    }

    public final int getSportType() {
        return this.sportType;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getSteps() {
        return this.steps;
    }

    public final boolean getSync() {
        return this.sync;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Long.hashCode(this.startTime)) * 31) + Integer.hashCode(this.sportType)) * 31) + Integer.hashCode(this.duration)) * 31) + Float.hashCode(this.distance)) * 31) + Float.hashCode(this.calories)) * 31) + Integer.hashCode(this.steps)) * 31) + this.rateValue.hashCode()) * 31) + Integer.hashCode(this.avgRate)) * 31;
        boolean z = this.sync;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final void setAvgRate(int i) {
        this.avgRate = i;
    }

    public final void setCalories(float f) {
        this.calories = f;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setDistance(float f) {
        this.distance = f;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setRateValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rateValue = str;
    }

    public final void setSportType(int i) {
        this.sportType = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setSteps(int i) {
        this.steps = i;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    @NotNull
    public String toString() {
        return "SportPlusDetail(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", startTime=" + this.startTime + ", sportType=" + this.sportType + ", duration=" + this.duration + ", distance=" + this.distance + ", calories=" + this.calories + ", steps=" + this.steps + ", rateValue=" + this.rateValue + ", avgRate=" + this.avgRate + ", sync=" + this.sync + ")";
    }
}
