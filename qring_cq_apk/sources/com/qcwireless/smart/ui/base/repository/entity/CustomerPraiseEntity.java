package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"uuid"}, tableName = "customer_praise_entity")
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0006HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\nHÆ\u0003JE\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020\nHÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", "", "uuid", "", "deviceAddress", "createTime", "", "startTime", "endTime", "praiseCount", "", "(Ljava/lang/String;Ljava/lang/String;JJJI)V", "getCreateTime", "()J", "setCreateTime", "(J)V", "getDeviceAddress", "()Ljava/lang/String;", "setDeviceAddress", "(Ljava/lang/String;)V", "getEndTime", "setEndTime", "getPraiseCount", "()I", "setPraiseCount", "(I)V", "getStartTime", "setStartTime", "getUuid", "setUuid", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CustomerPraiseEntity {

    @ColumnInfo(name = "create_time")
    private long createTime;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "end_time")
    private long endTime;

    @ColumnInfo(name = "praise_count")
    private int praiseCount;

    @ColumnInfo(name = "start_time")
    private long startTime;

    @ColumnInfo(name = "uuid")
    @NotNull
    private String uuid;

    public CustomerPraiseEntity(@NotNull String uuid, @NotNull String deviceAddress, long j, long j2, long j3, int i) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        this.uuid = uuid;
        this.deviceAddress = deviceAddress;
        this.createTime = j;
        this.startTime = j2;
        this.endTime = j3;
        this.praiseCount = i;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getCreateTime() {
        return this.createTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getEndTime() {
        return this.endTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getPraiseCount() {
        return this.praiseCount;
    }

    @NotNull
    public final CustomerPraiseEntity copy(@NotNull String uuid, @NotNull String deviceAddress, long createTime, long startTime, long endTime, int praiseCount) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        return new CustomerPraiseEntity(uuid, deviceAddress, createTime, startTime, endTime, praiseCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomerPraiseEntity)) {
            return false;
        }
        CustomerPraiseEntity customerPraiseEntity = (CustomerPraiseEntity) other;
        return Intrinsics.areEqual(this.uuid, customerPraiseEntity.uuid) && Intrinsics.areEqual(this.deviceAddress, customerPraiseEntity.deviceAddress) && this.createTime == customerPraiseEntity.createTime && this.startTime == customerPraiseEntity.startTime && this.endTime == customerPraiseEntity.endTime && this.praiseCount == customerPraiseEntity.praiseCount;
    }

    public final long getCreateTime() {
        return this.createTime;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final int getPraiseCount() {
        return this.praiseCount;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        return (((((((((this.uuid.hashCode() * 31) + this.deviceAddress.hashCode()) * 31) + Long.hashCode(this.createTime)) * 31) + Long.hashCode(this.startTime)) * 31) + Long.hashCode(this.endTime)) * 31) + Integer.hashCode(this.praiseCount);
    }

    public final void setCreateTime(long j) {
        this.createTime = j;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setPraiseCount(int i) {
        this.praiseCount = i;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setUuid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    @NotNull
    public String toString() {
        return "CustomerPraiseEntity(uuid=" + this.uuid + ", deviceAddress=" + this.deviceAddress + ", createTime=" + this.createTime + ", startTime=" + this.startTime + ", endTime=" + this.endTime + ", praiseCount=" + this.praiseCount + ")";
    }
}
