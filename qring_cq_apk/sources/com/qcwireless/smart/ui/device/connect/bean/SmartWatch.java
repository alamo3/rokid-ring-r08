package com.qcwireless.smart.ui.device.connect.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u000fJ:\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0011\"\u0004\b\u001b\u0010\u001cR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/bean/SmartWatch;", "", "", "deviceName", "deviceAddress", "", "rssi", "typeDevice", "<init>", "(Ljava/lang/String;Ljava/lang/String;II)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;II)Lcom/qcwireless/smart/ui/device/connect/bean/SmartWatch;", "toString", "a", "Ljava/lang/String;", "getDeviceName", "setDeviceName", "(Ljava/lang/String;)V", "b", "getDeviceAddress", "setDeviceAddress", "c", "I", "getRssi", "d", "getTypeDevice", "setTypeDevice", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SmartWatch {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String deviceName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String deviceAddress;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int rssi;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public int typeDevice;

    public SmartWatch(@NotNull String deviceName, @Nullable String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.deviceName = deviceName;
        this.deviceAddress = str;
        this.rssi = i;
        this.typeDevice = i2;
    }

    public static /* synthetic */ SmartWatch copy$default(SmartWatch smartWatch, String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = smartWatch.deviceName;
        }
        if ((i3 & 2) != 0) {
            str2 = smartWatch.deviceAddress;
        }
        if ((i3 & 4) != 0) {
            i = smartWatch.rssi;
        }
        if ((i3 & 8) != 0) {
            i2 = smartWatch.typeDevice;
        }
        return smartWatch.copy(str, str2, i, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRssi() {
        return this.rssi;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTypeDevice() {
        return this.typeDevice;
    }

    @NotNull
    public final SmartWatch copy(@NotNull String deviceName, @Nullable String deviceAddress, int rssi, int typeDevice) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        return new SmartWatch(deviceName, deviceAddress, rssi, typeDevice);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SmartWatch.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.qcwireless.smart.ui.device.connect.bean.SmartWatch");
        SmartWatch smartWatch = (SmartWatch) other;
        return Intrinsics.areEqual(this.deviceName, smartWatch.deviceName) && Intrinsics.areEqual(this.deviceAddress, smartWatch.deviceAddress);
    }

    @Nullable
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    public final int getRssi() {
        return this.rssi;
    }

    public final int getTypeDevice() {
        return this.typeDevice;
    }

    public int hashCode() {
        int iHashCode = this.deviceName.hashCode() * 31;
        String str = this.deviceAddress;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setDeviceAddress(@Nullable String str) {
        this.deviceAddress = str;
    }

    public final void setDeviceName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceName = str;
    }

    public final void setTypeDevice(int i) {
        this.typeDevice = i;
    }

    @NotNull
    public String toString() {
        return "SmartWatch(deviceName=" + this.deviceName + ", deviceAddress=" + this.deviceAddress + ", rssi=" + this.rssi + ", typeDevice=" + this.typeDevice + ")";
    }

    public /* synthetic */ SmartWatch(String str, String str2, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, str2, i, i2);
    }
}
