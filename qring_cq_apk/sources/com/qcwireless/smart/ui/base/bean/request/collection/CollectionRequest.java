package com.qcwireless.smart.ui.base.bean.request.collection;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u000eHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003Jw\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/request/collection/CollectionRequest;", "", "deviceName", "", "deviceAddress", "country", "phoneModel", "phoneBrand", "osVersion", "appVersion", "hdVersion", "fwVersion", "userEmail", "uid", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAppVersion", "()Ljava/lang/String;", "getCountry", "getDeviceAddress", "getDeviceName", "getFwVersion", "getHdVersion", "getOsVersion", "getPhoneBrand", "getPhoneModel", "getUid", "()J", "getUserEmail", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class CollectionRequest {

    @NotNull
    private final String appVersion;

    @NotNull
    private final String country;

    @NotNull
    private final String deviceAddress;

    @NotNull
    private final String deviceName;

    @NotNull
    private final String fwVersion;

    @NotNull
    private final String hdVersion;

    @NotNull
    private final String osVersion;

    @NotNull
    private final String phoneBrand;

    @NotNull
    private final String phoneModel;
    private final long uid;

    @NotNull
    private final String userEmail;

    public CollectionRequest(@NotNull String deviceName, @NotNull String deviceAddress, @NotNull String country, @NotNull String phoneModel, @NotNull String phoneBrand, @NotNull String osVersion, @NotNull String appVersion, @NotNull String hdVersion, @NotNull String fwVersion, @NotNull String userEmail, long j) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(phoneModel, "phoneModel");
        Intrinsics.checkNotNullParameter(phoneBrand, "phoneBrand");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(hdVersion, "hdVersion");
        Intrinsics.checkNotNullParameter(fwVersion, "fwVersion");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        this.deviceName = deviceName;
        this.deviceAddress = deviceAddress;
        this.country = country;
        this.phoneModel = phoneModel;
        this.phoneBrand = phoneBrand;
        this.osVersion = osVersion;
        this.appVersion = appVersion;
        this.hdVersion = hdVersion;
        this.fwVersion = fwVersion;
        this.userEmail = userEmail;
        this.uid = j;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final long getUid() {
        return this.uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCountry() {
        return this.country;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPhoneModel() {
        return this.phoneModel;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPhoneBrand() {
        return this.phoneBrand;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getHdVersion() {
        return this.hdVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getFwVersion() {
        return this.fwVersion;
    }

    @NotNull
    public final CollectionRequest copy(@NotNull String deviceName, @NotNull String deviceAddress, @NotNull String country, @NotNull String phoneModel, @NotNull String phoneBrand, @NotNull String osVersion, @NotNull String appVersion, @NotNull String hdVersion, @NotNull String fwVersion, @NotNull String userEmail, long uid) {
        Intrinsics.checkNotNullParameter(deviceName, "deviceName");
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        Intrinsics.checkNotNullParameter(country, "country");
        Intrinsics.checkNotNullParameter(phoneModel, "phoneModel");
        Intrinsics.checkNotNullParameter(phoneBrand, "phoneBrand");
        Intrinsics.checkNotNullParameter(osVersion, "osVersion");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(hdVersion, "hdVersion");
        Intrinsics.checkNotNullParameter(fwVersion, "fwVersion");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        return new CollectionRequest(deviceName, deviceAddress, country, phoneModel, phoneBrand, osVersion, appVersion, hdVersion, fwVersion, userEmail, uid);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionRequest)) {
            return false;
        }
        CollectionRequest collectionRequest = (CollectionRequest) other;
        return Intrinsics.areEqual(this.deviceName, collectionRequest.deviceName) && Intrinsics.areEqual(this.deviceAddress, collectionRequest.deviceAddress) && Intrinsics.areEqual(this.country, collectionRequest.country) && Intrinsics.areEqual(this.phoneModel, collectionRequest.phoneModel) && Intrinsics.areEqual(this.phoneBrand, collectionRequest.phoneBrand) && Intrinsics.areEqual(this.osVersion, collectionRequest.osVersion) && Intrinsics.areEqual(this.appVersion, collectionRequest.appVersion) && Intrinsics.areEqual(this.hdVersion, collectionRequest.hdVersion) && Intrinsics.areEqual(this.fwVersion, collectionRequest.fwVersion) && Intrinsics.areEqual(this.userEmail, collectionRequest.userEmail) && this.uid == collectionRequest.uid;
    }

    @NotNull
    public final String getAppVersion() {
        return this.appVersion;
    }

    @NotNull
    public final String getCountry() {
        return this.country;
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
    public final String getFwVersion() {
        return this.fwVersion;
    }

    @NotNull
    public final String getHdVersion() {
        return this.hdVersion;
    }

    @NotNull
    public final String getOsVersion() {
        return this.osVersion;
    }

    @NotNull
    public final String getPhoneBrand() {
        return this.phoneBrand;
    }

    @NotNull
    public final String getPhoneModel() {
        return this.phoneModel;
    }

    public final long getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUserEmail() {
        return this.userEmail;
    }

    public int hashCode() {
        return (((((((((((((((((((this.deviceName.hashCode() * 31) + this.deviceAddress.hashCode()) * 31) + this.country.hashCode()) * 31) + this.phoneModel.hashCode()) * 31) + this.phoneBrand.hashCode()) * 31) + this.osVersion.hashCode()) * 31) + this.appVersion.hashCode()) * 31) + this.hdVersion.hashCode()) * 31) + this.fwVersion.hashCode()) * 31) + this.userEmail.hashCode()) * 31) + Long.hashCode(this.uid);
    }

    @NotNull
    public String toString() {
        return "CollectionRequest(deviceName=" + this.deviceName + ", deviceAddress=" + this.deviceAddress + ", country=" + this.country + ", phoneModel=" + this.phoneModel + ", phoneBrand=" + this.phoneBrand + ", osVersion=" + this.osVersion + ", appVersion=" + this.appVersion + ", hdVersion=" + this.hdVersion + ", fwVersion=" + this.fwVersion + ", userEmail=" + this.userEmail + ", uid=" + this.uid + ")";
    }
}
