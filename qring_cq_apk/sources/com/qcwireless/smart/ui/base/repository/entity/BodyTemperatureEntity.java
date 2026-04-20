package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str", "min"}, tableName = "temperature_entity")
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b+\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\u0006¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\bHÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\fHÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003JY\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001J\u0013\u00103\u001a\u00020\f2\b\u00104\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00105\u001a\u00020\nHÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001e\u0010\u000e\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\r\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019¨\u00067"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/BodyTemperatureEntity;", "", "deviceAddress", "", "dateStr", "unixTime", "", "temperature", "", "min", "", "sync", "", "manualFlag", "lastSyncTime", "(Ljava/lang/String;Ljava/lang/String;JFIZIJ)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "getLastSyncTime", "()J", "setLastSyncTime", "(J)V", "getManualFlag", "()I", "setManualFlag", "(I)V", "getMin", "setMin", "getSync", "()Z", "setSync", "(Z)V", "getTemperature", "()F", "setTemperature", "(F)V", "getUnixTime", "setUnixTime", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BodyTemperatureEntity {

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "last_sync_time")
    private long lastSyncTime;

    @ColumnInfo(name = "manual_flag")
    private int manualFlag;

    @ColumnInfo(name = "min")
    private int min;

    @ColumnInfo(name = "sync")
    private boolean sync;

    @ColumnInfo(name = "temperature")
    private float temperature;

    @ColumnInfo(name = "unix_time")
    private long unixTime;

    public BodyTemperatureEntity(@NotNull String deviceAddress, @NotNull String dateStr, long j, float f, int i, boolean z, int i2, long j2) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.unixTime = j;
        this.temperature = f;
        this.min = i;
        this.sync = z;
        this.manualFlag = i2;
        this.lastSyncTime = j2;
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
    public final long getUnixTime() {
        return this.unixTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTemperature() {
        return this.temperature;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getSync() {
        return this.sync;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getManualFlag() {
        return this.manualFlag;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getLastSyncTime() {
        return this.lastSyncTime;
    }

    @NotNull
    public final BodyTemperatureEntity copy(@NotNull String deviceAddress, @NotNull String dateStr, long unixTime, float temperature, int min, boolean sync, int manualFlag, long lastSyncTime) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new BodyTemperatureEntity(deviceAddress, dateStr, unixTime, temperature, min, sync, manualFlag, lastSyncTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BodyTemperatureEntity)) {
            return false;
        }
        BodyTemperatureEntity bodyTemperatureEntity = (BodyTemperatureEntity) other;
        return Intrinsics.areEqual(this.deviceAddress, bodyTemperatureEntity.deviceAddress) && Intrinsics.areEqual(this.dateStr, bodyTemperatureEntity.dateStr) && this.unixTime == bodyTemperatureEntity.unixTime && Float.compare(this.temperature, bodyTemperatureEntity.temperature) == 0 && this.min == bodyTemperatureEntity.min && this.sync == bodyTemperatureEntity.sync && this.manualFlag == bodyTemperatureEntity.manualFlag && this.lastSyncTime == bodyTemperatureEntity.lastSyncTime;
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

    public final int getManualFlag() {
        return this.manualFlag;
    }

    public final int getMin() {
        return this.min;
    }

    public final boolean getSync() {
        return this.sync;
    }

    public final float getTemperature() {
        return this.temperature;
    }

    public final long getUnixTime() {
        return this.unixTime;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Long.hashCode(this.unixTime)) * 31) + Float.hashCode(this.temperature)) * 31) + Integer.hashCode(this.min)) * 31;
        boolean z = this.sync;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((iHashCode + r1) * 31) + Integer.hashCode(this.manualFlag)) * 31) + Long.hashCode(this.lastSyncTime);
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

    public final void setManualFlag(int i) {
        this.manualFlag = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setTemperature(float f) {
        this.temperature = f;
    }

    public final void setUnixTime(long j) {
        this.unixTime = j;
    }

    @NotNull
    public String toString() {
        return "BodyTemperatureEntity(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", unixTime=" + this.unixTime + ", temperature=" + this.temperature + ", min=" + this.min + ", sync=" + this.sync + ", manualFlag=" + this.manualFlag + ", lastSyncTime=" + this.lastSyncTime + ")";
    }
}
