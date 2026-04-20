package com.qcwireless.smart.ui.base.bean.request.app;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/request/app/ShowHtmlPageRequest;", "", "hardwareVersion", "", "deviceAddress", "deviceName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDeviceAddress", "()Ljava/lang/String;", "getDeviceName", "getHardwareVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ShowHtmlPageRequest {

    @NotNull
    private final String deviceAddress;

    @NotNull
    private final String deviceName;

    @NotNull
    private final String hardwareVersion;

    public ShowHtmlPageRequest(@NotNull String hardwareVersion, @NotNull String deviceAddress, @NotNull String deviceName) {
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        this.hardwareVersion = hardwareVersion;
        this.deviceAddress = deviceAddress;
        this.deviceName = deviceName;
    }

    public static /* synthetic */ ShowHtmlPageRequest copy$default(ShowHtmlPageRequest showHtmlPageRequest, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = showHtmlPageRequest.hardwareVersion;
        }
        if ((i & 2) != 0) {
            str2 = showHtmlPageRequest.deviceAddress;
        }
        if ((i & 4) != 0) {
            str3 = showHtmlPageRequest.deviceName;
        }
        return showHtmlPageRequest.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final ShowHtmlPageRequest copy(@NotNull String hardwareVersion, @NotNull String deviceAddress, @NotNull String deviceName) {
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        return new ShowHtmlPageRequest(hardwareVersion, deviceAddress, deviceName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowHtmlPageRequest)) {
            return false;
        }
        ShowHtmlPageRequest showHtmlPageRequest = (ShowHtmlPageRequest) other;
        return Intrinsics.areEqual(this.hardwareVersion, showHtmlPageRequest.hardwareVersion) && Intrinsics.areEqual(this.deviceAddress, showHtmlPageRequest.deviceAddress) && Intrinsics.areEqual(this.deviceName, showHtmlPageRequest.deviceName);
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public int hashCode() {
        return (((this.hardwareVersion.hashCode() * 31) + this.deviceAddress.hashCode()) * 31) + this.deviceName.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowHtmlPageRequest(hardwareVersion=" + this.hardwareVersion + ", deviceAddress=" + this.deviceAddress + ", deviceName=" + this.deviceName + ")";
    }
}
