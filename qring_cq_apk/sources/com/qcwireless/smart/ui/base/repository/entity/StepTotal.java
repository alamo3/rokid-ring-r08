package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.qcwireless.smart.ui.base.repository.dao.QcStepTotalDao;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "step_total")
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006¢\u0006\u0002\u0010\rJ\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0006HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0006HÆ\u0003J\t\u0010(\u001a\u00020\u0006HÆ\u0003J\t\u0010)\u001a\u00020\u000bHÆ\u0003J\t\u0010*\u001a\u00020\u0006HÆ\u0003JY\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0006HÆ\u0001J\u0010\u0010,\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001J\u0013\u0010.\u001a\u00020\u000b2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0006HÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001J\u000e\u00101\u001a\u0002022\u0006\u00103\u001a\u000204R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000f\"\u0004\b\u001e\u0010\u0011R\u001e\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001e\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010\u0011¨\u00065"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "", "deviceAddress", "", "dateStr", "step", "", "distance", "carolie", "unixTime", "isUploadServer", "", "uploadServerUnixTime", "(Ljava/lang/String;Ljava/lang/String;IIIIZI)V", "getCarolie", "()I", "setCarolie", "(I)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "getDistance", "setDistance", "()Z", "setUploadServer", "(Z)V", "getStep", "setStep", "getUnixTime", "setUnixTime", "getUploadServerUnixTime", "setUploadServerUnixTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "dataEquals", "other", "equals", "hashCode", "toString", "updateFromDatabase", "", "dao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class StepTotal {

    @ColumnInfo(name = "calorie")
    private int carolie;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "distance")
    private int distance;

    @ColumnInfo(name = "isUploadServer")
    private boolean isUploadServer;

    @ColumnInfo(name = "step")
    private int step;

    @ColumnInfo(name = "unix_time")
    private int unixTime;

    @ColumnInfo(name = "upload_server_unit_time")
    private int uploadServerUnixTime;

    public StepTotal(@NotNull String deviceAddress, @NotNull String dateStr, int i, int i2, int i3, int i4, boolean z, int i5) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.step = i;
        this.distance = i2;
        this.carolie = i3;
        this.unixTime = i4;
        this.isUploadServer = z;
        this.uploadServerUnixTime = i5;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCarolie() {
        return this.carolie;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUnixTime() {
        return this.unixTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsUploadServer() {
        return this.isUploadServer;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    @NotNull
    public final StepTotal copy(@NotNull String deviceAddress, @NotNull String dateStr, int step, int distance, int carolie, int unixTime, boolean isUploadServer, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new StepTotal(deviceAddress, dateStr, step, distance, carolie, unixTime, isUploadServer, uploadServerUnixTime);
    }

    public final boolean dataEquals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(StepTotal.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.base.repository.entity.StepTotal");
        StepTotal stepTotal = (StepTotal) other;
        return this.step == stepTotal.step && this.distance == stepTotal.distance && this.carolie == stepTotal.carolie;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StepTotal)) {
            return false;
        }
        StepTotal stepTotal = (StepTotal) other;
        return Intrinsics.areEqual(this.deviceAddress, stepTotal.deviceAddress) && Intrinsics.areEqual(this.dateStr, stepTotal.dateStr) && this.step == stepTotal.step && this.distance == stepTotal.distance && this.carolie == stepTotal.carolie && this.unixTime == stepTotal.unixTime && this.isUploadServer == stepTotal.isUploadServer && this.uploadServerUnixTime == stepTotal.uploadServerUnixTime;
    }

    public final int getCarolie() {
        return this.carolie;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getStep() {
        return this.step;
    }

    public final int getUnixTime() {
        return this.unixTime;
    }

    public final int getUploadServerUnixTime() {
        return this.uploadServerUnixTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    public int hashCode() {
        int iHashCode = ((((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.distance)) * 31) + Integer.hashCode(this.carolie)) * 31) + Integer.hashCode(this.unixTime)) * 31;
        boolean z = this.isUploadServer;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + Integer.hashCode(this.uploadServerUnixTime);
    }

    public final boolean isUploadServer() {
        return this.isUploadServer;
    }

    public final void setCarolie(int i) {
        this.carolie = i;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setDistance(int i) {
        this.distance = i;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final void setUnixTime(int i) {
        this.unixTime = i;
    }

    public final void setUploadServer(boolean z) {
        this.isUploadServer = z;
    }

    public final void setUploadServerUnixTime(int i) {
        this.uploadServerUnixTime = i;
    }

    @NotNull
    public String toString() {
        return "StepTotal(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", step=" + this.step + ", distance=" + this.distance + ", carolie=" + this.carolie + ", unixTime=" + this.unixTime + ", isUploadServer=" + this.isUploadServer + ", uploadServerUnixTime=" + this.uploadServerUnixTime + ")";
    }

    public final void updateFromDatabase(@NotNull QcStepTotalDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        StepTotal stepTotalQueryTotalStepByAddressAndDate = dao.queryTotalStepByAddressAndDate(this.dateStr, this.deviceAddress);
        if (stepTotalQueryTotalStepByAddressAndDate != null) {
            this.isUploadServer = stepTotalQueryTotalStepByAddressAndDate.isUploadServer && dataEquals(stepTotalQueryTotalStepByAddressAndDate);
            this.uploadServerUnixTime = stepTotalQueryTotalStepByAddressAndDate.uploadServerUnixTime;
        }
    }

    public /* synthetic */ StepTotal(String str, String str2, int i, int i2, int i3, int i4, boolean z, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, i2, i3, i4, (i6 & 64) != 0 ? false : z, (i6 & 128) != 0 ? 0 : i5);
    }
}
