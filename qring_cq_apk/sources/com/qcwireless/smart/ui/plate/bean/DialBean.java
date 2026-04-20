package com.qcwireless.smart.ui.plate.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u000fJ\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0017J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u000f\"\u0004\b'\u0010$R\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010!\u001a\u0004\b)\u0010\u000f\"\u0004\b*\u0010$R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010$R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0014\"\u0004\b1\u00102R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010!\u001a\u0004\b4\u0010\u000f\"\u0004\b5\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u0017\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lcom/qcwireless/smart/ui/plate/bean/DialBean;", "", "", "name", "preImageUrl", "localImageUrl", "binUrl", "", "price", "strPrice", "", "status", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()F", "component6", "component7", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;I)Lcom/qcwireless/smart/ui/plate/bean/DialBean;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "b", "getPreImageUrl", "setPreImageUrl", "c", "getLocalImageUrl", "setLocalImageUrl", "d", "getBinUrl", "setBinUrl", "e", "F", "getPrice", "setPrice", "(F)V", "f", "getStrPrice", "setStrPrice", "g", "I", "getStatus", "setStatus", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DialBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public String preImageUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String localImageUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String binUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public float price;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public String strPrice;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public int status;

    public DialBean(@NotNull String name, @NotNull String preImageUrl, @NotNull String localImageUrl, @NotNull String binUrl, float f, @NotNull String strPrice, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(preImageUrl, "preImageUrl");
        Intrinsics.checkNotNullParameter(localImageUrl, "localImageUrl");
        Intrinsics.checkNotNullParameter(binUrl, "binUrl");
        Intrinsics.checkNotNullParameter(strPrice, "strPrice");
        this.name = name;
        this.preImageUrl = preImageUrl;
        this.localImageUrl = localImageUrl;
        this.binUrl = binUrl;
        this.price = f;
        this.strPrice = strPrice;
        this.status = i;
    }

    public static /* synthetic */ DialBean copy$default(DialBean dialBean, String str, String str2, String str3, String str4, float f, String str5, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = dialBean.name;
        }
        if ((i2 & 2) != 0) {
            str2 = dialBean.preImageUrl;
        }
        String str6 = str2;
        if ((i2 & 4) != 0) {
            str3 = dialBean.localImageUrl;
        }
        String str7 = str3;
        if ((i2 & 8) != 0) {
            str4 = dialBean.binUrl;
        }
        String str8 = str4;
        if ((i2 & 16) != 0) {
            f = dialBean.price;
        }
        float f2 = f;
        if ((i2 & 32) != 0) {
            str5 = dialBean.strPrice;
        }
        String str9 = str5;
        if ((i2 & 64) != 0) {
            i = dialBean.status;
        }
        return dialBean.copy(str, str6, str7, str8, f2, str9, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPreImageUrl() {
        return this.preImageUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLocalImageUrl() {
        return this.localImageUrl;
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

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getStrPrice() {
        return this.strPrice;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final DialBean copy(@NotNull String name, @NotNull String preImageUrl, @NotNull String localImageUrl, @NotNull String binUrl, float price, @NotNull String strPrice, int status) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(preImageUrl, "preImageUrl");
        Intrinsics.checkNotNullParameter(localImageUrl, "localImageUrl");
        Intrinsics.checkNotNullParameter(binUrl, "binUrl");
        Intrinsics.checkNotNullParameter(strPrice, "strPrice");
        return new DialBean(name, preImageUrl, localImageUrl, binUrl, price, strPrice, status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DialBean)) {
            return false;
        }
        DialBean dialBean = (DialBean) other;
        return Intrinsics.areEqual(this.name, dialBean.name) && Intrinsics.areEqual(this.preImageUrl, dialBean.preImageUrl) && Intrinsics.areEqual(this.localImageUrl, dialBean.localImageUrl) && Intrinsics.areEqual(this.binUrl, dialBean.binUrl) && Float.compare(this.price, dialBean.price) == 0 && Intrinsics.areEqual(this.strPrice, dialBean.strPrice) && this.status == dialBean.status;
    }

    @NotNull
    public final String getBinUrl() {
        return this.binUrl;
    }

    @NotNull
    public final String getLocalImageUrl() {
        return this.localImageUrl;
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

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getStrPrice() {
        return this.strPrice;
    }

    public int hashCode() {
        return (((((((((((this.name.hashCode() * 31) + this.preImageUrl.hashCode()) * 31) + this.localImageUrl.hashCode()) * 31) + this.binUrl.hashCode()) * 31) + Float.hashCode(this.price)) * 31) + this.strPrice.hashCode()) * 31) + Integer.hashCode(this.status);
    }

    public final void setBinUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.binUrl = str;
    }

    public final void setLocalImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localImageUrl = str;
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

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setStrPrice(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.strPrice = str;
    }

    @NotNull
    public String toString() {
        return "DialBean(name=" + this.name + ", preImageUrl=" + this.preImageUrl + ", localImageUrl=" + this.localImageUrl + ", binUrl=" + this.binUrl + ", price=" + this.price + ", strPrice=" + this.strPrice + ", status=" + this.status + ")";
    }
}
