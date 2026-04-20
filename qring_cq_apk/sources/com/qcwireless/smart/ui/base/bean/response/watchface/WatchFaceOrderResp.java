package com.qcwireless.smart.ui.base.bean.response.watchface;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b&\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u000bHÆ\u0003J\t\u0010.\u001a\u00020\u000bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003Jc\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u000bHÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0010\"\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0010\"\u0004\b\u001a\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010 \"\u0004\b$\u0010\"R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0010\"\u0004\b&\u0010\u0012¨\u00066"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/response/watchface/WatchFaceOrderResp;", "", "binUrl", "", "hardwareVersion", "name", "preImageUrl", "price", "", "watchDesc", "typeId", "", "version", "orderNumber", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;IILjava/lang/String;)V", "getBinUrl", "()Ljava/lang/String;", "setBinUrl", "(Ljava/lang/String;)V", "getHardwareVersion", "setHardwareVersion", "getName", "setName", "getOrderNumber", "setOrderNumber", "getPreImageUrl", "setPreImageUrl", "getPrice", "()F", "setPrice", "(F)V", "getTypeId", "()I", "setTypeId", "(I)V", "getVersion", "setVersion", "getWatchDesc", "setWatchDesc", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class WatchFaceOrderResp {

    @NotNull
    private String binUrl;

    @NotNull
    private String hardwareVersion;

    @NotNull
    private String name;

    @NotNull
    private String orderNumber;

    @NotNull
    private String preImageUrl;
    private float price;
    private int typeId;
    private int version;

    @NotNull
    private String watchDesc;

    public WatchFaceOrderResp(@NotNull String binUrl, @NotNull String hardwareVersion, @NotNull String name, @NotNull String preImageUrl, float f, @NotNull String watchDesc, int i, int i2, @NotNull String orderNumber) {
        Intrinsics.checkNotNullParameter(binUrl, "binUrl");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(preImageUrl, "preImageUrl");
        Intrinsics.checkNotNullParameter(watchDesc, "watchDesc");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.binUrl = binUrl;
        this.hardwareVersion = hardwareVersion;
        this.name = name;
        this.preImageUrl = preImageUrl;
        this.price = f;
        this.watchDesc = watchDesc;
        this.typeId = i;
        this.version = i2;
        this.orderNumber = orderNumber;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBinUrl() {
        return this.binUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPreImageUrl() {
        return this.preImageUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWatchDesc() {
        return this.watchDesc;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getTypeId() {
        return this.typeId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    public final WatchFaceOrderResp copy(@NotNull String binUrl, @NotNull String hardwareVersion, @NotNull String name, @NotNull String preImageUrl, float price, @NotNull String watchDesc, int typeId, int version, @NotNull String orderNumber) {
        Intrinsics.checkNotNullParameter(binUrl, "binUrl");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(preImageUrl, "preImageUrl");
        Intrinsics.checkNotNullParameter(watchDesc, "watchDesc");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        return new WatchFaceOrderResp(binUrl, hardwareVersion, name, preImageUrl, price, watchDesc, typeId, version, orderNumber);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFaceOrderResp)) {
            return false;
        }
        WatchFaceOrderResp watchFaceOrderResp = (WatchFaceOrderResp) other;
        return Intrinsics.areEqual(this.binUrl, watchFaceOrderResp.binUrl) && Intrinsics.areEqual(this.hardwareVersion, watchFaceOrderResp.hardwareVersion) && Intrinsics.areEqual(this.name, watchFaceOrderResp.name) && Intrinsics.areEqual(this.preImageUrl, watchFaceOrderResp.preImageUrl) && Float.compare(this.price, watchFaceOrderResp.price) == 0 && Intrinsics.areEqual(this.watchDesc, watchFaceOrderResp.watchDesc) && this.typeId == watchFaceOrderResp.typeId && this.version == watchFaceOrderResp.version && Intrinsics.areEqual(this.orderNumber, watchFaceOrderResp.orderNumber);
    }

    @NotNull
    public final String getBinUrl() {
        return this.binUrl;
    }

    @NotNull
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    public final String getPreImageUrl() {
        return this.preImageUrl;
    }

    public final float getPrice() {
        return this.price;
    }

    public final int getTypeId() {
        return this.typeId;
    }

    public final int getVersion() {
        return this.version;
    }

    @NotNull
    public final String getWatchDesc() {
        return this.watchDesc;
    }

    public int hashCode() {
        return (((((((((((((((this.binUrl.hashCode() * 31) + this.hardwareVersion.hashCode()) * 31) + this.name.hashCode()) * 31) + this.preImageUrl.hashCode()) * 31) + Float.hashCode(this.price)) * 31) + this.watchDesc.hashCode()) * 31) + Integer.hashCode(this.typeId)) * 31) + Integer.hashCode(this.version)) * 31) + this.orderNumber.hashCode();
    }

    public final void setBinUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.binUrl = str;
    }

    public final void setHardwareVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hardwareVersion = str;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setOrderNumber(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.orderNumber = str;
    }

    public final void setPreImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.preImageUrl = str;
    }

    public final void setPrice(float f) {
        this.price = f;
    }

    public final void setTypeId(int i) {
        this.typeId = i;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public final void setWatchDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.watchDesc = str;
    }

    @NotNull
    public String toString() {
        return "WatchFaceOrderResp(binUrl=" + this.binUrl + ", hardwareVersion=" + this.hardwareVersion + ", name=" + this.name + ", preImageUrl=" + this.preImageUrl + ", price=" + this.price + ", watchDesc=" + this.watchDesc + ", typeId=" + this.typeId + ", version=" + this.version + ", orderNumber=" + this.orderNumber + ")";
    }
}
