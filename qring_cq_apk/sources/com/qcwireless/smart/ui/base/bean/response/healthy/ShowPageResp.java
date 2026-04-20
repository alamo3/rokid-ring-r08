package com.qcwireless.smart.ui.base.bean.response.healthy;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;", "", "()V", "adsUrl", "", "getAdsUrl", "()Ljava/lang/String;", "setAdsUrl", "(Ljava/lang/String;)V", "hardwareVersion", "getHardwareVersion", "setHardwareVersion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShowPageResp {

    @NotNull
    private String adsUrl = "";

    @NotNull
    private String hardwareVersion = "";

    @NotNull
    public final String getAdsUrl() {
        return this.adsUrl;
    }

    @NotNull
    public final String getHardwareVersion() {
        return this.hardwareVersion;
    }

    public final void setAdsUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.adsUrl = str;
    }

    public final void setHardwareVersion(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.hardwareVersion = str;
    }
}
