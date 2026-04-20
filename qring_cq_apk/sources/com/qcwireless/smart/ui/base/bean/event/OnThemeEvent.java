package com.qcwireless.smart.ui.base.bean.event;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/qcwireless/smart/ui/base/bean/event/OnThemeEvent;", "", "themeName", "", "(Ljava/lang/String;)V", "getThemeName", "()Ljava/lang/String;", "setThemeName", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OnThemeEvent {

    @NotNull
    private String themeName;

    public OnThemeEvent(@NotNull String themeName) {
        Intrinsics.checkNotNullParameter(themeName, "themeName");
        this.themeName = themeName;
    }

    @NotNull
    public final String getThemeName() {
        return this.themeName;
    }

    public final void setThemeName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.themeName = str;
    }
}
