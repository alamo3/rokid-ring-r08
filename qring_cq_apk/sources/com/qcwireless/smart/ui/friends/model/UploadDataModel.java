package com.qcwireless.smart.ui.friends.model;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/friends/model/UploadDataModel;", "", "dateStr", "", "step", "", "calories", "distance", "heartRate", "bloodOxygen", "sleep", "lunchSleep", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "(Ljava/lang/String;IIIIILjava/lang/String;Ljava/lang/String;J)V", "getBloodOxygen", "()I", "getCalories", "getDateStr", "()Ljava/lang/String;", "getDistance", "getHeartRate", "getLunchSleep", "getSleep", "getStep", "getTimestamp", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class UploadDataModel {
    private final int bloodOxygen;
    private final int calories;

    @NotNull
    private final String dateStr;
    private final int distance;
    private final int heartRate;

    @NotNull
    private final String lunchSleep;

    @NotNull
    private final String sleep;
    private final int step;
    private final long timestamp;

    public UploadDataModel(@NotNull String dateStr, int i, int i2, int i3, int i4, int i5, @NotNull String sleep, @NotNull String lunchSleep, long j) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        Intrinsics.checkNotNullParameter(lunchSleep, "lunchSleep");
        this.dateStr = dateStr;
        this.step = i;
        this.calories = i2;
        this.distance = i3;
        this.heartRate = i4;
        this.bloodOxygen = i5;
        this.sleep = sleep;
        this.lunchSleep = lunchSleep;
        this.timestamp = j;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCalories() {
        return this.calories;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeartRate() {
        return this.heartRate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSleep() {
        return this.sleep;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLunchSleep() {
        return this.lunchSleep;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final UploadDataModel copy(@NotNull String dateStr, int step, int calories, int distance, int heartRate, int bloodOxygen, @NotNull String sleep, @NotNull String lunchSleep, long timestamp) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        Intrinsics.checkNotNullParameter(lunchSleep, "lunchSleep");
        return new UploadDataModel(dateStr, step, calories, distance, heartRate, bloodOxygen, sleep, lunchSleep, timestamp);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UploadDataModel)) {
            return false;
        }
        UploadDataModel uploadDataModel = (UploadDataModel) other;
        return Intrinsics.areEqual(this.dateStr, uploadDataModel.dateStr) && this.step == uploadDataModel.step && this.calories == uploadDataModel.calories && this.distance == uploadDataModel.distance && this.heartRate == uploadDataModel.heartRate && this.bloodOxygen == uploadDataModel.bloodOxygen && Intrinsics.areEqual(this.sleep, uploadDataModel.sleep) && Intrinsics.areEqual(this.lunchSleep, uploadDataModel.lunchSleep) && this.timestamp == uploadDataModel.timestamp;
    }

    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    public final int getCalories() {
        return this.calories;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getHeartRate() {
        return this.heartRate;
    }

    @NotNull
    public final String getLunchSleep() {
        return this.lunchSleep;
    }

    @NotNull
    public final String getSleep() {
        return this.sleep;
    }

    public final int getStep() {
        return this.step;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((((((((this.dateStr.hashCode() * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.calories)) * 31) + Integer.hashCode(this.distance)) * 31) + Integer.hashCode(this.heartRate)) * 31) + Integer.hashCode(this.bloodOxygen)) * 31) + this.sleep.hashCode()) * 31) + this.lunchSleep.hashCode()) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "UploadDataModel(dateStr=" + this.dateStr + ", step=" + this.step + ", calories=" + this.calories + ", distance=" + this.distance + ", heartRate=" + this.heartRate + ", bloodOxygen=" + this.bloodOxygen + ", sleep=" + this.sleep + ", lunchSleep=" + this.lunchSleep + ", timestamp=" + this.timestamp + ")";
    }
}
