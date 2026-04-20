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
@Entity(primaryKeys = {"mac", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP}, tableName = "app_sugar")
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J1\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000f\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarEntity;", "", "mac", "", "dateStr", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "sugar", "(Ljava/lang/String;Ljava/lang/String;II)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getMac", "getSugar", "()I", "getTimestamp", "setTimestamp", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class AppBloodSugarEntity {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "mac")
    @NotNull
    private final String mac;

    @ColumnInfo(name = "sugar")
    private final int sugar;

    @ColumnInfo(name = LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)
    private int timestamp;

    public AppBloodSugarEntity(@NotNull String mac, @NotNull String dateStr, int i, int i2) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.mac = mac;
        this.dateStr = dateStr;
        this.timestamp = i;
        this.sugar = i2;
    }

    public static /* synthetic */ AppBloodSugarEntity copy$default(AppBloodSugarEntity appBloodSugarEntity, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = appBloodSugarEntity.mac;
        }
        if ((i3 & 2) != 0) {
            str2 = appBloodSugarEntity.dateStr;
        }
        if ((i3 & 4) != 0) {
            i = appBloodSugarEntity.timestamp;
        }
        if ((i3 & 8) != 0) {
            i2 = appBloodSugarEntity.sugar;
        }
        return appBloodSugarEntity.copy(str, str2, i, i2);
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
    public final int getSugar() {
        return this.sugar;
    }

    @NotNull
    public final AppBloodSugarEntity copy(@NotNull String mac, @NotNull String dateStr, int timestamp, int sugar) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new AppBloodSugarEntity(mac, dateStr, timestamp, sugar);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AppBloodSugarEntity)) {
            return false;
        }
        AppBloodSugarEntity appBloodSugarEntity = (AppBloodSugarEntity) other;
        return Intrinsics.areEqual(this.mac, appBloodSugarEntity.mac) && Intrinsics.areEqual(this.dateStr, appBloodSugarEntity.dateStr) && this.timestamp == appBloodSugarEntity.timestamp && this.sugar == appBloodSugarEntity.sugar;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final int getSugar() {
        return this.sugar;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((((this.mac.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.timestamp)) * 31) + Integer.hashCode(this.sugar);
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    @NotNull
    public String toString() {
        return "AppBloodSugarEntity(mac=" + this.mac + ", dateStr=" + this.dateStr + ", timestamp=" + this.timestamp + ", sugar=" + this.sugar + ")";
    }
}
