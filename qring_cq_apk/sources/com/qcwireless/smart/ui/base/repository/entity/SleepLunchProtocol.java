package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.qcwireless.smart.ui.base.repository.dao.QcSleepLunchProtocolDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "sleep_lunch_protocol")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b0\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0010J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003Jm\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0010\u00107\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0001J\u0013\u00109\u001a\u00020\n2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0007HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u000e\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001e\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0012\"\u0004\b%\u0010\u0014R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010\u001bR\u001e\u0010\u000e\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#¨\u0006@"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/SleepLunchProtocol;", "", "deviceAddress", "", "dateStr", "detail", "lunchSt", "", "lunchEt", "sync", "", "lastSyncTime", "", "isUploadServer", "uploadServerUnixTime", "lunchList", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZJZILjava/lang/String;)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDetail", "setDetail", "getDeviceAddress", "setDeviceAddress", "()Z", "setUploadServer", "(Z)V", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "getLunchEt", "()I", "setLunchEt", "(I)V", "getLunchList", "setLunchList", "getLunchSt", "setLunchSt", "getSync", "setSync", "getUploadServerUnixTime", "setUploadServerUnixTime", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "dataEquals", "other", "equals", "hashCode", "toString", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepLunchProtocolDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepLunchProtocol {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "detail")
    @NotNull
    private String detail;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

    @ColumnInfo(name = "last_sync_time")
    private long lastSyncTime;

    @ColumnInfo(name = "lunch_et")
    private int lunchEt;

    @ColumnInfo(name = "lunch_list")
    @NotNull
    private String lunchList;

    @ColumnInfo(name = "lunch_st")
    private int lunchSt;

    @ColumnInfo(name = "sync")
    private boolean sync;

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    public SleepLunchProtocol(@NotNull String deviceAddress, @NotNull String dateStr, @NotNull String detail, int i, int i2, boolean z, long j, boolean z2, int i3, @NotNull String lunchList) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(lunchList, "lunchList");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.detail = detail;
        this.lunchSt = i;
        this.lunchEt = i2;
        this.sync = z;
        this.lastSyncTime = j;
        this.isUploadServer = z2;
        this.uploadServerUnixTime = i3;
        this.lunchList = lunchList;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLunchList() {
        return this.lunchList;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDetail() {
        return this.detail;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLunchSt() {
        return this.lunchSt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLunchEt() {
        return this.lunchEt;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSync() {
        return this.sync;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    @NotNull
    public final SleepLunchProtocol copy(@NotNull String deviceAddress, @NotNull String dateStr, @NotNull String detail, int lunchSt, int lunchEt, boolean sync, long lastSyncTime, boolean isUploadServer, int uploadServerUnixTime, @NotNull String lunchList) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(lunchList, "lunchList");
        return new SleepLunchProtocol(deviceAddress, dateStr, detail, lunchSt, lunchEt, sync, lastSyncTime, isUploadServer, uploadServerUnixTime, lunchList);
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SleepLunchProtocol.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.SleepLunchProtocol");
        SleepLunchProtocol sleepLunchProtocol = (SleepLunchProtocol) other;
        return this.lunchSt == sleepLunchProtocol.lunchSt && this.lunchEt == sleepLunchProtocol.lunchEt && Intrinsics.areEqual(this.detail, sleepLunchProtocol.detail) && Intrinsics.areEqual(this.lunchList, sleepLunchProtocol.lunchList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepLunchProtocol)) {
            return false;
        }
        SleepLunchProtocol sleepLunchProtocol = (SleepLunchProtocol) other;
        return Intrinsics.areEqual(this.deviceAddress, sleepLunchProtocol.deviceAddress) && Intrinsics.areEqual(this.dateStr, sleepLunchProtocol.dateStr) && Intrinsics.areEqual(this.detail, sleepLunchProtocol.detail) && this.lunchSt == sleepLunchProtocol.lunchSt && this.lunchEt == sleepLunchProtocol.lunchEt && this.sync == sleepLunchProtocol.sync && this.lastSyncTime == sleepLunchProtocol.lastSyncTime && this.isUploadServer == sleepLunchProtocol.isUploadServer && this.uploadServerUnixTime == sleepLunchProtocol.uploadServerUnixTime && Intrinsics.areEqual(this.lunchList, sleepLunchProtocol.lunchList);
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDetail() {
        return this.detail;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    public final int getLunchEt() {
        return this.lunchEt;
    }

    @NotNull
    public final String getLunchList() {
        return this.lunchList;
    }

    public final int getLunchSt() {
        return this.lunchSt;
    }

    public final boolean getSync() {
        return this.sync;
    }

    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + this.detail.hashCode()) * 31) + Integer.hashCode(this.lunchSt)) * 31) + Integer.hashCode(this.lunchEt)) * 31;
        boolean z = this.sync;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode2 = (((iHashCode + r1) * 31) + Long.hashCode(this.lastSyncTime)) * 31;
        boolean z2 = this.isUploadServer;
        return ((((iHashCode2 + (z2 ? 1 : z2)) * 31) + Integer.hashCode(this.uploadServerUnixTime)) * 31) + this.lunchList.hashCode();
    }

    public final boolean isUploadServer() {
        return this.isUploadServer;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDetail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.detail = str;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setLastSyncTime(long j) {
        this.lastSyncTime = j;
    }

    public final void setLunchEt(int i) {
        this.lunchEt = i;
    }

    public final void setLunchList(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lunchList = str;
    }

    public final void setLunchSt(int i) {
        this.lunchSt = i;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setUploadServer(boolean z) {
        this.isUploadServer = z;
    }

    public final void setUploadServerUnixTime(int i) {
        this.uploadServerUnixTime = i;
    }

    @NotNull
    public String toString() {
        return "SleepLunchProtocol(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", detail=" + this.detail + ", lunchSt=" + this.lunchSt + ", lunchEt=" + this.lunchEt + ", sync=" + this.sync + ", lastSyncTime=" + this.lastSyncTime + ", isUploadServer=" + this.isUploadServer + ", uploadServerUnixTime=" + this.uploadServerUnixTime + ", lunchList=" + this.lunchList + ")";
    }

    public final void updateFromDatabase(@NotNull QcSleepLunchProtocolDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        SleepLunchProtocol sleepLunchProtocolQueryByDate = dao.queryByDate(this.dateStr, this.deviceAddress);
        if (sleepLunchProtocolQueryByDate != null) {
            this.isUploadServer = sleepLunchProtocolQueryByDate.isUploadServer && dataEquals(sleepLunchProtocolQueryByDate);
            this.uploadServerUnixTime = sleepLunchProtocolQueryByDate.uploadServerUnixTime;
        }
    }

    public /* synthetic */ SleepLunchProtocol(String str, String str2, String str3, int i, int i2, boolean z, long j, boolean z2, int i3, String str4, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i, i2, z, j, (i4 & 128) != 0 ? false : z2, (i4 & 256) != 0 ? 0 : i3, (i4 & 512) != 0 ? "" : str4);
    }
}
