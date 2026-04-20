package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.qcwireless.smart.ui.base.repository.dao.QcHeartRateDetailDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "heart_rate_detail")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006¢\u0006\u0002\u0010\u0010J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\nHÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\fHÆ\u0003Jm\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0006HÆ\u0001J\u0010\u00107\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u00010\u0001J\u0013\u00109\u001a\u00020\f2\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020\u0006HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001J\u000e\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u000e\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001e\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010\u001cR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0012\"\u0004\b+\u0010\u0014¨\u0006@"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/HeartRateDetail;", "", "deviceAddress", "", "dateStr", "intervar", "", "index_str", "value", "unixTime", "", "sync", "", "lastSyncTime", "isUploadServer", "uploadServerUnixTime", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;JZJZI)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "getIndex_str", "setIndex_str", "getIntervar", "()I", "setIntervar", "(I)V", "()Z", "setUploadServer", "(Z)V", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "getSync", "setSync", "getUnixTime", "setUnixTime", "getUploadServerUnixTime", "setUploadServerUnixTime", "getValue", "setValue", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "dataEquals", "other", "equals", "hashCode", "toString", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHeartRateDetailDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HeartRateDetail {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "index_str")
    @NotNull
    private String index_str;

    @ColumnInfo(name = "interval")
    private int intervar;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

    @ColumnInfo(name = "last_sync_time")
    private long lastSyncTime;

    @ColumnInfo(name = "sync")
    private boolean sync;

    @ColumnInfo(name = "unix_time")
    private long unixTime;

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    @ColumnInfo(name = "value")
    @NotNull
    private String value;

    public HeartRateDetail(@NotNull String deviceAddress, @NotNull String dateStr, int i, @NotNull String index_str, @NotNull String value, long j, boolean z, long j2, boolean z2, int i2) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(index_str, "index_str");
        Intrinsics.checkNotNullParameter(value, "value");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.intervar = i;
        this.index_str = index_str;
        this.value = value;
        this.unixTime = j;
        this.sync = z;
        this.lastSyncTime = j2;
        this.isUploadServer = z2;
        this.uploadServerUnixTime = i2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIntervar() {
        return this.intervar;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIndex_str() {
        return this.index_str;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getUnixTime() {
        return this.unixTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getSync() {
        return this.sync;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
    }

    @NotNull
    public final HeartRateDetail copy(@NotNull String deviceAddress, @NotNull String dateStr, int intervar, @NotNull String index_str, @NotNull String value, long unixTime, boolean sync, long lastSyncTime, boolean isUploadServer, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(index_str, "index_str");
        Intrinsics.checkNotNullParameter(value, "value");
        return new HeartRateDetail(deviceAddress, dateStr, intervar, index_str, value, unixTime, sync, lastSyncTime, isUploadServer, uploadServerUnixTime);
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(HeartRateDetail.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.HeartRateDetail");
        HeartRateDetail heartRateDetail = (HeartRateDetail) other;
        return this.intervar == heartRateDetail.intervar && Intrinsics.areEqual(this.index_str, heartRateDetail.index_str) && Intrinsics.areEqual(this.value, heartRateDetail.value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeartRateDetail)) {
            return false;
        }
        HeartRateDetail heartRateDetail = (HeartRateDetail) other;
        return Intrinsics.areEqual(this.deviceAddress, heartRateDetail.deviceAddress) && Intrinsics.areEqual(this.dateStr, heartRateDetail.dateStr) && this.intervar == heartRateDetail.intervar && Intrinsics.areEqual(this.index_str, heartRateDetail.index_str) && Intrinsics.areEqual(this.value, heartRateDetail.value) && this.unixTime == heartRateDetail.unixTime && this.sync == heartRateDetail.sync && this.lastSyncTime == heartRateDetail.lastSyncTime && this.isUploadServer == heartRateDetail.isUploadServer && this.uploadServerUnixTime == heartRateDetail.uploadServerUnixTime;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    public final String getIndex_str() {
        return this.index_str;
    }

    public final int getIntervar() {
        return this.intervar;
    }

    public final long getLastSyncTime() {
        return this.lastSyncTime;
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

    @NotNull
    public final String getValue() {
        return this.value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.intervar)) * 31) + this.index_str.hashCode()) * 31) + this.value.hashCode()) * 31) + Long.hashCode(this.unixTime)) * 31;
        boolean z = this.sync;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode2 = (((iHashCode + r1) * 31) + Long.hashCode(this.lastSyncTime)) * 31;
        boolean z2 = this.isUploadServer;
        return ((iHashCode2 + (z2 ? 1 : z2)) * 31) + Integer.hashCode(this.uploadServerUnixTime);
    }

    public final boolean isUploadServer() {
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

    public final void setIndex_str(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.index_str = str;
    }

    public final void setIntervar(int i) {
        this.intervar = i;
    }

    public final void setLastSyncTime(long j) {
        this.lastSyncTime = j;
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

    public final void setValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.value = str;
    }

    @NotNull
    public String toString() {
        return "HeartRateDetail(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", intervar=" + this.intervar + ", index_str=" + this.index_str + ", value=" + this.value + ", unixTime=" + this.unixTime + ", sync=" + this.sync + ", lastSyncTime=" + this.lastSyncTime + ", isUploadServer=" + this.isUploadServer + ", uploadServerUnixTime=" + this.uploadServerUnixTime + ")";
    }

    public final void updateFromDatabase(@NotNull QcHeartRateDetailDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        HeartRateDetail heartRateDetailQueryHeartByDate = dao.queryHeartByDate(this.deviceAddress, this.dateStr);
        if (heartRateDetailQueryHeartByDate != null) {
            this.isUploadServer = heartRateDetailQueryHeartByDate.isUploadServer && dataEquals(heartRateDetailQueryHeartByDate);
            this.uploadServerUnixTime = heartRateDetailQueryHeartByDate.uploadServerUnixTime;
        }
    }

    public /* synthetic */ HeartRateDetail(String str, String str2, int i, String str3, String str4, long j, boolean z, long j2, boolean z2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, str4, j, z, j2, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? 0 : i2);
    }
}
