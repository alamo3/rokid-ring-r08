package com.qcwireless.smart.ui.device.more.ecard.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\"\u0010\u0013\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u0011\u0010\b\"\u0004\b\u0012\u0010\nR\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\nR\"\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinks;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "getQqUrl", "()Ljava/lang/String;", "setQqUrl", "(Ljava/lang/String;)V", "qqUrl", "b", "getWechatUrl", "setWechatUrl", "wechatUrl", "c", "getFacebookUrl", "setFacebookUrl", "facebookUrl", "d", "getWhatsappUrl", "setWhatsappUrl", "whatsappUrl", "e", "getTwitterUrl", "setTwitterUrl", "twitterUrl", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SoftwareLinks {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String qqUrl = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String wechatUrl = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String facebookUrl = "";

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String whatsappUrl = "";

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public String twitterUrl = "";

    @NotNull
    public final String getFacebookUrl() {
        return this.facebookUrl;
    }

    @NotNull
    public final String getQqUrl() {
        return this.qqUrl;
    }

    @NotNull
    public final String getTwitterUrl() {
        return this.twitterUrl;
    }

    @NotNull
    public final String getWechatUrl() {
        return this.wechatUrl;
    }

    @NotNull
    public final String getWhatsappUrl() {
        return this.whatsappUrl;
    }

    public final void setFacebookUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.facebookUrl = str;
    }

    public final void setQqUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.qqUrl = str;
    }

    public final void setTwitterUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.twitterUrl = str;
    }

    public final void setWechatUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.wechatUrl = str;
    }

    public final void setWhatsappUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.whatsappUrl = str;
    }
}
