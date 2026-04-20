package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"name", "hardware_version"}, tableName = "watch_face")
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b/\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0002\u0010\u0010J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\nHÆ\u0003J\t\u0010/\u001a\u00020\nHÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\bHÆ\u0003J\t\u00104\u001a\u00020\nHÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003Jw\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\n2\b\b\u0002\u0010\u000f\u001a\u00020\nHÆ\u0001J\u0013\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\nHÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u000b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0014R\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0012\"\u0004\b\u001c\u0010\u0014R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0012\"\u0004\b\u001e\u0010\u0014R\u001e\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R\u001e\u0010\u000e\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0012\"\u0004\b$\u0010\u0014R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0012\"\u0004\b&\u0010\u0014R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u000f\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001a¨\u0006>"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/WatchFace;", "", "name", "", "hardwareVersion", "preImageUrl", "binUrl", "price", "", "faceType", "", "faceDesc", "localImageUrl", "localBinUrl", "marketVersion", "typeId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getBinUrl", "()Ljava/lang/String;", "setBinUrl", "(Ljava/lang/String;)V", "getFaceDesc", "setFaceDesc", "getFaceType", "()I", "setFaceType", "(I)V", "getHardwareVersion", "setHardwareVersion", "getLocalBinUrl", "setLocalBinUrl", "getLocalImageUrl", "setLocalImageUrl", "getMarketVersion", "setMarketVersion", "getName", "setName", "getPreImageUrl", "setPreImageUrl", "getPrice", "()F", "setPrice", "(F)V", "getTypeId", "setTypeId", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class WatchFace {

    @ColumnInfo(name = "bin_url")
    @NotNull
    private String binUrl;

    @ColumnInfo(name = "face_desc")
    @NotNull
    private String faceDesc;

    @ColumnInfo(name = "face_type")
    private int faceType;

    @ColumnInfo(name = "hardware_version")
    @NotNull
    private String hardwareVersion;

    @ColumnInfo(name = "local_bin_url")
    @NotNull
    private String localBinUrl;

    @ColumnInfo(name = "local_image_url")
    @NotNull
    private String localImageUrl;

    @ColumnInfo(name = "market_version")
    private int marketVersion;

    @ColumnInfo(name = "name")
    @NotNull
    private String name;

    @ColumnInfo(name = "pre_image_url")
    @NotNull
    private String preImageUrl;

    @ColumnInfo(name = "price")
    private float price;

    @ColumnInfo(name = "type_id")
    private int typeId;

    public WatchFace(@NotNull String name, @NotNull String hardwareVersion, @NotNull String preImageUrl, @NotNull String binUrl, float f, int i, @NotNull String faceDesc, @NotNull String localImageUrl, @NotNull String localBinUrl, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        Intrinsics.checkNotNullParameter(preImageUrl, "preImageUrl");
        Intrinsics.checkNotNullParameter(binUrl, "binUrl");
        Intrinsics.checkNotNullParameter(faceDesc, "faceDesc");
        Intrinsics.checkNotNullParameter(localImageUrl, "localImageUrl");
        Intrinsics.checkNotNullParameter(localBinUrl, "localBinUrl");
        this.name = name;
        this.hardwareVersion = hardwareVersion;
        this.preImageUrl = preImageUrl;
        this.binUrl = binUrl;
        this.price = f;
        this.faceType = i;
        this.faceDesc = faceDesc;
        this.localImageUrl = localImageUrl;
        this.localBinUrl = localBinUrl;
        this.marketVersion = i2;
        this.typeId = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getMarketVersion() {
        return this.marketVersion;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getTypeId() {
        return this.typeId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPreImageUrl() {
        return this.preImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBinUrl() {
        return this.binUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPrice() {
        return this.price;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getFaceType() {
        return this.faceType;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getFaceDesc() {
        return this.faceDesc;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLocalImageUrl() {
        return this.localImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLocalBinUrl() {
        return this.localBinUrl;
    }

    @NotNull
    public final WatchFace copy(@NotNull String name, @NotNull String hardwareVersion, @NotNull String preImageUrl, @NotNull String binUrl, float price, int faceType, @NotNull String faceDesc, @NotNull String localImageUrl, @NotNull String localBinUrl, int marketVersion, int typeId) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(hardwareVersion, "hardwareVersion");
        Intrinsics.checkNotNullParameter(preImageUrl, "preImageUrl");
        Intrinsics.checkNotNullParameter(binUrl, "binUrl");
        Intrinsics.checkNotNullParameter(faceDesc, "faceDesc");
        Intrinsics.checkNotNullParameter(localImageUrl, "localImageUrl");
        Intrinsics.checkNotNullParameter(localBinUrl, "localBinUrl");
        return new WatchFace(name, hardwareVersion, preImageUrl, binUrl, price, faceType, faceDesc, localImageUrl, localBinUrl, marketVersion, typeId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchFace)) {
            return false;
        }
        WatchFace watchFace = (WatchFace) other;
        return Intrinsics.areEqual(this.name, watchFace.name) && Intrinsics.areEqual(this.hardwareVersion, watchFace.hardwareVersion) && Intrinsics.areEqual(this.preImageUrl, watchFace.preImageUrl) && Intrinsics.areEqual(this.binUrl, watchFace.binUrl) && Float.compare(this.price, watchFace.price) == 0 && this.faceType == watchFace.faceType && Intrinsics.areEqual(this.faceDesc, watchFace.faceDesc) && Intrinsics.areEqual(this.localImageUrl, watchFace.localImageUrl) && Intrinsics.areEqual(this.localBinUrl, watchFace.localBinUrl) && this.marketVersion == watchFace.marketVersion && this.typeId == watchFace.typeId;
    }

    @NotNull
    public final String getBinUrl() {
        return this.binUrl;
    }

    @NotNull
    public final String getFaceDesc() {
        return this.faceDesc;
    }

    public final int getFaceType() {
        return this.faceType;
    }

    @NotNull
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    @NotNull
    public final String getLocalBinUrl() {
        return this.localBinUrl;
    }

    @NotNull
    public final String getLocalImageUrl() {
        return this.localImageUrl;
    }

    public final int getMarketVersion() {
        return this.marketVersion;
    }

    @NotNull
    public final String getName() {
        return this.name;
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

    public int hashCode() {
        return (((((((((((((((((((this.name.hashCode() * 31) + this.hardwareVersion.hashCode()) * 31) + this.preImageUrl.hashCode()) * 31) + this.binUrl.hashCode()) * 31) + Float.hashCode(this.price)) * 31) + Integer.hashCode(this.faceType)) * 31) + this.faceDesc.hashCode()) * 31) + this.localImageUrl.hashCode()) * 31) + this.localBinUrl.hashCode()) * 31) + Integer.hashCode(this.marketVersion)) * 31) + Integer.hashCode(this.typeId);
    }

    public final void setBinUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.binUrl = str;
    }

    public final void setFaceDesc(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.faceDesc = str;
    }

    public final void setFaceType(int i) {
        this.faceType = i;
    }

    public final void setHardwareVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hardwareVersion = str;
    }

    public final void setLocalBinUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localBinUrl = str;
    }

    public final void setLocalImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localImageUrl = str;
    }

    public final void setMarketVersion(int i) {
        this.marketVersion = i;
    }

    public final void setName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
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

    @NotNull
    public String toString() {
        return "WatchFace(name=" + this.name + ", hardwareVersion=" + this.hardwareVersion + ", preImageUrl=" + this.preImageUrl + ", binUrl=" + this.binUrl + ", price=" + this.price + ", faceType=" + this.faceType + ", faceDesc=" + this.faceDesc + ", localImageUrl=" + this.localImageUrl + ", localBinUrl=" + this.localBinUrl + ", marketVersion=" + this.marketVersion + ", typeId=" + this.typeId + ")";
    }
}
