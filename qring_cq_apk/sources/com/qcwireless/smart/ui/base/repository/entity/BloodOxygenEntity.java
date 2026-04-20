package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.qcwireless.smart.ui.base.repository.dao.QcBloodOxygenDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "blood_oxygen")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\u0010\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0001J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0011\"\u0004\b\u001e\u0010\u0013R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001a\"\u0004\b$\u0010\u001cR\u001e\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenEntity;", "", "deviceAddress", "", "dateStr", "minArray", "maxArray", "unixTime", "", "sync", "", "lastSyncTime", "isUploadServer", "uploadServerUnixTime", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZJZI)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "()Z", "setUploadServer", "(Z)V", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "getMaxArray", "setMaxArray", "getMinArray", "setMinArray", "getSync", "setSync", "getUnixTime", "setUnixTime", "getUploadServerUnixTime", "()I", "setUploadServerUnixTime", "(I)V", "dataEquals", "other", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodOxygenDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodOxygenEntity {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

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

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    public BloodOxygenEntity(@NotNull String deviceAddress, @NotNull String dateStr, @NotNull String minArray, @NotNull String maxArray, long j, boolean z, long j2, boolean z2, int i) {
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
        this.isUploadServer = z2;
        this.uploadServerUnixTime = i;
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(BloodOxygenEntity.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.BloodOxygenEntity");
        BloodOxygenEntity bloodOxygenEntity = (BloodOxygenEntity) other;
        return Intrinsics.areEqual(this.minArray, bloodOxygenEntity.minArray) && Intrinsics.areEqual(this.maxArray, bloodOxygenEntity.maxArray);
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

    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    /* JADX INFO: renamed from: isUploadServer, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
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

    public final void setUploadServer(boolean z) {
        this.isUploadServer = z;
    }

    public final void setUploadServerUnixTime(int i) {
        this.uploadServerUnixTime = i;
    }

    public final void updateFromDatabase(@NotNull QcBloodOxygenDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        BloodOxygenEntity bloodOxygenEntityQueryBloodOxygenByDate = dao.queryBloodOxygenByDate(this.deviceAddress, this.dateStr);
        if (bloodOxygenEntityQueryBloodOxygenByDate != null) {
            this.isUploadServer = bloodOxygenEntityQueryBloodOxygenByDate.isUploadServer && dataEquals(bloodOxygenEntityQueryBloodOxygenByDate);
            this.uploadServerUnixTime = bloodOxygenEntityQueryBloodOxygenByDate.uploadServerUnixTime;
        }
    }

    public /* synthetic */ BloodOxygenEntity(String str, String str2, String str3, String str4, long j, boolean z, long j2, boolean z2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, j, z, j2, (i2 & 128) != 0 ? false : z2, (i2 & 256) != 0 ? 0 : i);
    }
}
