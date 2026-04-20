package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "blood_sugar")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0002\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/BloodSugarEntity;", "", "deviceAddress", "", "dateStr", "minArray", "maxArray", "unixTime", "", "sync", "", "lastSyncTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZJ)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "getMaxArray", "setMaxArray", "getMinArray", "setMinArray", "getSync", "()Z", "setSync", "(Z)V", "getUnixTime", "setUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodSugarEntity {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "last_sync_time")
    private long lastSyncTime;

    @ColumnInfo(name = "max_array")
    @NotNull
    private String maxArray;

    @ColumnInfo(name = "min_array")
    @NotNull
    private String minArray;

    @ColumnInfo(name = "sync")
    private boolean sync;

    @ColumnInfo(name = "unix_time")
    private long unixTime;

    public BloodSugarEntity(@NotNull String deviceAddress, @NotNull String dateStr, @NotNull String minArray, @NotNull String maxArray, long j, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(minArray, "minArray");
        Intrinsics.checkNotNullParameter(maxArray, "maxArray");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.minArray = minArray;
        this.maxArray = maxArray;
        this.unixTime = j;
        this.sync = z;
        this.lastSyncTime = j2;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    @NotNull
    public final String getMaxArray() {
        return this.maxArray;
    }

    @NotNull
    public final String getMinArray() {
        return this.minArray;
    }

    public final boolean getSync() {
        return this.sync;
    }

    public final long getUnixTime() {
        return this.unixTime;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setLastSyncTime(long j) {
        this.lastSyncTime = j;
    }

    public final void setMaxArray(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.maxArray = str;
    }

    public final void setMinArray(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.minArray = str;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setUnixTime(long j) {
        this.unixTime = j;
    }
}
