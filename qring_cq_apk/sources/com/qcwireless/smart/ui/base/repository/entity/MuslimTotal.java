package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address", "date_str"}, tableName = "muslim_total")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001e\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/MuslimTotal;", "", "deviceAddress", "", "dateStr", "count", "", "unixTime", "(Ljava/lang/String;Ljava/lang/String;II)V", "getCount", "()I", "setCount", "(I)V", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDeviceAddress", "setDeviceAddress", "getUnixTime", "setUnixTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MuslimTotal {

    @ColumnInfo(name = "count")
    private int count;

    @ColumnInfo(name = "date_str")
    @NotNull
    private String dateStr;

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "unix_time")
    private int unixTime;

    public MuslimTotal(@NotNull String deviceAddress, @NotNull String dateStr, int i, int i2) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.deviceAddress = deviceAddress;
        this.dateStr = dateStr;
        this.count = i;
        this.unixTime = i2;
    }

    public static /* synthetic */ MuslimTotal copy$default(MuslimTotal muslimTotal, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = muslimTotal.deviceAddress;
        }
        if ((i3 & 2) != 0) {
            str2 = muslimTotal.dateStr;
        }
        if ((i3 & 4) != 0) {
            i = muslimTotal.count;
        }
        if ((i3 & 8) != 0) {
            i2 = muslimTotal.unixTime;
        }
        return muslimTotal.copy(str, str2, i, i2);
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
    public final int getCount() {
        return this.count;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getUnixTime() {
        return this.unixTime;
    }

    @NotNull
    public final MuslimTotal copy(@NotNull String deviceAddress, @NotNull String dateStr, int count, int unixTime) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new MuslimTotal(deviceAddress, dateStr, count, unixTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MuslimTotal)) {
            return false;
        }
        MuslimTotal muslimTotal = (MuslimTotal) other;
        return Intrinsics.areEqual(this.deviceAddress, muslimTotal.deviceAddress) && Intrinsics.areEqual(this.dateStr, muslimTotal.dateStr) && this.count == muslimTotal.count && this.unixTime == muslimTotal.unixTime;
    }

    public final int getCount() {
        return this.count;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final int getUnixTime() {
        return this.unixTime;
    }

    public int hashCode() {
        return (((((this.deviceAddress.hashCode() * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.unixTime);
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setUnixTime(int i) {
        this.unixTime = i;
    }

    @NotNull
    public String toString() {
        return "MuslimTotal(deviceAddress=" + this.deviceAddress + ", dateStr=" + this.dateStr + ", count=" + this.count + ", unixTime=" + this.unixTime + ")";
    }
}
