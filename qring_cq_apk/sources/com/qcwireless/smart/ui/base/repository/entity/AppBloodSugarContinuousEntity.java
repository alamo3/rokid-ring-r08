package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.baidu.location.LocationConst;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"mac", "date_str", "hour"}, tableName = "app_continuous_sugar")
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003JE\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0006HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0016\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0014¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarContinuousEntity;", "", "mac", "", "dateStr", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "minSugar", "maxSugar", "hour", "(Ljava/lang/String;Ljava/lang/String;IIII)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getHour", "()I", "getMac", "getMaxSugar", "setMaxSugar", "(I)V", "getMinSugar", "setMinSugar", "getTimestamp", "setTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AppBloodSugarContinuousEntity {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "hour")
    private final int hour;

    @ColumnInfo(name = "mac")
    @NotNull
    private final String mac;

    @ColumnInfo(name = "max_sugar")
    private int maxSugar;

    @ColumnInfo(name = "min_sugar")
    private int minSugar;

    @ColumnInfo(name = LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)
    private int timestamp;

    public AppBloodSugarContinuousEntity(@NotNull String mac, @NotNull String dateStr, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.mac = mac;
        this.dateStr = dateStr;
        this.timestamp = i;
        this.minSugar = i2;
        this.maxSugar = i3;
        this.hour = i4;
    }

    public static /* synthetic */ AppBloodSugarContinuousEntity copy$default(AppBloodSugarContinuousEntity appBloodSugarContinuousEntity, String str, String str2, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = appBloodSugarContinuousEntity.mac;
        }
        if ((i5 & 2) != 0) {
            str2 = appBloodSugarContinuousEntity.dateStr;
        }
        String str3 = str2;
        if ((i5 & 4) != 0) {
            i = appBloodSugarContinuousEntity.timestamp;
        }
        int i6 = i;
        if ((i5 & 8) != 0) {
            i2 = appBloodSugarContinuousEntity.minSugar;
        }
        int i7 = i2;
        if ((i5 & 16) != 0) {
            i3 = appBloodSugarContinuousEntity.maxSugar;
        }
        int i8 = i3;
        if ((i5 & 32) != 0) {
            i4 = appBloodSugarContinuousEntity.hour;
        }
        return appBloodSugarContinuousEntity.copy(str, str3, i6, i7, i8, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMinSugar() {
        return this.minSugar;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMaxSugar() {
        return this.maxSugar;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getHour() {
        return this.hour;
    }

    @NotNull
    public final AppBloodSugarContinuousEntity copy(@NotNull String mac, @NotNull String dateStr, int timestamp, int minSugar, int maxSugar, int hour) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new AppBloodSugarContinuousEntity(mac, dateStr, timestamp, minSugar, maxSugar, hour);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppBloodSugarContinuousEntity)) {
            return false;
        }
        AppBloodSugarContinuousEntity appBloodSugarContinuousEntity = (AppBloodSugarContinuousEntity) other;
        return Intrinsics.areEqual(this.mac, appBloodSugarContinuousEntity.mac) && Intrinsics.areEqual(this.dateStr, appBloodSugarContinuousEntity.dateStr) && this.timestamp == appBloodSugarContinuousEntity.timestamp && this.minSugar == appBloodSugarContinuousEntity.minSugar && this.maxSugar == appBloodSugarContinuousEntity.maxSugar && this.hour == appBloodSugarContinuousEntity.hour;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final int getHour() {
        return this.hour;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final int getMaxSugar() {
        return this.maxSugar;
    }

    public final int getMinSugar() {
        return this.minSugar;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((((((this.mac.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.minSugar)) * 31) + Integer.hashCode(this.maxSugar)) * 31) + Integer.hashCode(this.hour);
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setMaxSugar(int i) {
        this.maxSugar = i;
    }

    public final void setMinSugar(int i) {
        this.minSugar = i;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    @NotNull
    public String toString() {
        return "AppBloodSugarContinuousEntity(mac=" + this.mac + ", dateStr=" + this.dateStr + ", timestamp=" + this.timestamp + ", minSugar=" + this.minSugar + ", maxSugar=" + this.maxSugar + ", hour=" + this.hour + ")";
    }
}
