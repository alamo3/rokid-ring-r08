package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "qc_ecg_entity")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n¢\u0006\u0002\u0010\u000eR\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001c\"\u0004\b&\u0010\u001e¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/QcEcgEntity;", "", "deviceAddress", "", "dateStr", "type", "", "dataList", "avgHeart", "unixTime", "", "sync", "", "lastSyncTime", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IJZJ)V", "getAvgHeart", "()I", "setAvgHeart", "(I)V", "getDataList", "()Ljava/lang/String;", "setDataList", "(Ljava/lang/String;)V", "getDateStr", "setDateStr", "getDeviceAddress", "setDeviceAddress", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "getSync", "()Z", "setSync", "(Z)V", "getType", "setType", "getUnixTime", "setUnixTime", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class QcEcgEntity {

    @ColumnInfo(name = "avg_heart")
    private int avgHeart;

    @ColumnInfo(name = "data_list")
    @NotNull
    private String dataList;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "last_sync_time")
    private long lastSyncTime;

    @ColumnInfo(name = "sync")
    private boolean sync;

    @ColumnInfo(name = "type")
    private int type;

    @ColumnInfo(name = "unix_time")
    private long unixTime;

    public QcEcgEntity(@NotNull String deviceAddress, @NotNull String dateStr, int i, @NotNull String dataList, int i2, long j, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.type = i;
        this.dataList = dataList;
        this.avgHeart = i2;
        this.unixTime = j;
        this.sync = z;
        this.lastSyncTime = j2;
    }

    public final int getAvgHeart() {
        return this.avgHeart;
    }

    @NotNull
    public final String getDataList() {
        return this.dataList;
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

    public final boolean getSync() {
        return this.sync;
    }

    public final int getType() {
        return this.type;
    }

    public final long getUnixTime() {
        return this.unixTime;
    }

    public final void setAvgHeart(int i) {
        this.avgHeart = i;
    }

    public final void setDataList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dataList = str;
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

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUnixTime(long j) {
        this.unixTime = j;
    }
}
