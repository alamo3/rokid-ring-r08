package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.baidu.location.LocationConst;
import com.qcwireless.smart.ui.base.repository.dao.ManualBloodOxygenDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"mac", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP}, tableName = "blood_oxygen_manual")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001J\u000e\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0011\"\u0004\b\u0018\u0010\u0013R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001e\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000f¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenManualEntity;", "", "mac", "", "dateStr", "bloodOxygen", "", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "isUploadServer", "", "uploadServerUnixTime", "(Ljava/lang/String;Ljava/lang/String;IIZI)V", "getBloodOxygen", "()I", "setBloodOxygen", "(I)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "()Z", "setUploadServer", "(Z)V", "getMac", "setMac", "getTimestamp", "setTimestamp", "getUploadServerUnixTime", "setUploadServerUnixTime", "dataEquals", "other", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodOxygenDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodOxygenManualEntity {

    @ColumnInfo(name = "blood_oxygen")
    private int bloodOxygen;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

    @ColumnInfo(name = "mac")
    @NotNull
    private String mac;

    @ColumnInfo(name = LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP)
    private int timestamp;

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    public BloodOxygenManualEntity(@NotNull String mac, @NotNull String dateStr, int i, int i2, boolean z, int i3) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.mac = mac;
        this.dateStr = dateStr;
        this.bloodOxygen = i;
        this.timestamp = i2;
        this.isUploadServer = z;
        this.uploadServerUnixTime = i3;
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(BloodOxygenManualEntity.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity");
        return this.bloodOxygen == ((BloodOxygenManualEntity) other).bloodOxygen;
    }

    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getMac() {
        return this.mac;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    /* JADX INFO: renamed from: isUploadServer, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
    }

    public final void setBloodOxygen(int i) {
        this.bloodOxygen = i;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setMac(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mac = str;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    public final void setUploadServer(boolean z) {
        this.isUploadServer = z;
    }

    public final void setUploadServerUnixTime(int i) {
        this.uploadServerUnixTime = i;
    }

    public final void updateFromDatabase(@NotNull ManualBloodOxygenDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        BloodOxygenManualEntity bloodOxygenManualEntityQueryByTimestamp = dao.queryByTimestamp(this.mac, this.timestamp);
        if (bloodOxygenManualEntityQueryByTimestamp != null) {
            this.isUploadServer = bloodOxygenManualEntityQueryByTimestamp.isUploadServer && dataEquals(bloodOxygenManualEntityQueryByTimestamp);
            this.uploadServerUnixTime = bloodOxygenManualEntityQueryByTimestamp.uploadServerUnixTime;
        }
    }

    public /* synthetic */ BloodOxygenManualEntity(String str, String str2, int i, int i2, boolean z, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, (i4 & 16) != 0 ? false : z, (i4 & 32) != 0 ? 0 : i3);
    }
}
