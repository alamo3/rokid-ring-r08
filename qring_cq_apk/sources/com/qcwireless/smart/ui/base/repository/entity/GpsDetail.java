package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"start_time"}, tableName = "gps_detail")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0002\u0010\rJ\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\nHÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003JO\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0005HÖ\u0001J\t\u00100\u001a\u00020\nHÖ\u0001R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/GpsDetail;", "", "startTime", "", "duration", "", "distance", "", "calorie", "locations", "", "dateStr", "gpsType", "(JIFFLjava/lang/String;Ljava/lang/String;I)V", "getCalorie", "()F", "setCalorie", "(F)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDistance", "setDistance", "getDuration", "()I", "setDuration", "(I)V", "getGpsType", "setGpsType", "getLocations", "setLocations", "getStartTime", "()J", "setStartTime", "(J)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class GpsDetail {

    @ColumnInfo(name = "calorie")
    private float calorie;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "distance")
    private float distance;

    @ColumnInfo(name = "duration")
    private int duration;

    @ColumnInfo(name = "gps_type")
    private int gpsType;

    @ColumnInfo(name = "locations")
    @NotNull
    private String locations;

    @ColumnInfo(name = "start_time")
    private long startTime;

    public GpsDetail(long j, int i, float f, float f2, @NotNull String locations, @NotNull String dateStr, int i2) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.startTime = j;
        this.duration = i;
        this.distance = f;
        this.calorie = f2;
        this.locations = locations;
        this.dateStr = dateStr;
        this.gpsType = i2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getCalorie() {
        return this.calorie;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLocations() {
        return this.locations;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getGpsType() {
        return this.gpsType;
    }

    @NotNull
    public final GpsDetail copy(long startTime, int duration, float distance, float calorie, @NotNull String locations, @NotNull String dateStr, int gpsType) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new GpsDetail(startTime, duration, distance, calorie, locations, dateStr, gpsType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GpsDetail)) {
            return false;
        }
        GpsDetail gpsDetail = (GpsDetail) other;
        return this.startTime == gpsDetail.startTime && this.duration == gpsDetail.duration && Float.compare(this.distance, gpsDetail.distance) == 0 && Float.compare(this.calorie, gpsDetail.calorie) == 0 && Intrinsics.areEqual(this.locations, gpsDetail.locations) && Intrinsics.areEqual(this.dateStr, gpsDetail.dateStr) && this.gpsType == gpsDetail.gpsType;
    }

    public final float getCalorie() {
        return this.calorie;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final float getDistance() {
        return this.distance;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final int getGpsType() {
        return this.gpsType;
    }

    @NotNull
    public final String getLocations() {
        return this.locations;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((((((((Long.hashCode(this.startTime) * 31) + Integer.hashCode(this.duration)) * 31) + Float.hashCode(this.distance)) * 31) + Float.hashCode(this.calorie)) * 31) + this.locations.hashCode()) * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.gpsType);
    }

    public final void setCalorie(float f) {
        this.calorie = f;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDistance(float f) {
        this.distance = f;
    }

    public final void setDuration(int i) {
        this.duration = i;
    }

    public final void setGpsType(int i) {
        this.gpsType = i;
    }

    public final void setLocations(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.locations = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    @NotNull
    public String toString() {
        return "GpsDetail(startTime=" + this.startTime + ", duration=" + this.duration + ", distance=" + this.distance + ", calorie=" + this.calorie + ", locations=" + this.locations + ", dateStr=" + this.dateStr + ", gpsType=" + this.gpsType + ")";
    }
}
