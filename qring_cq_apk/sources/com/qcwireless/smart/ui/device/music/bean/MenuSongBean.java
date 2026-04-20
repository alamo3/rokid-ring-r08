package com.qcwireless.smart.ui.device.music.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0013\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0017\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/device/music/bean/MenuSongBean;", "", "<init>", "()V", "", "a", "Ljava/lang/String;", "getMenuName", "()Ljava/lang/String;", "setMenuName", "(Ljava/lang/String;)V", "menuName", "", "b", "I", "getMenuId", "()I", "setMenuId", "(I)V", "menuId", "c", "getSongCounts", "setSongCounts", "songCounts", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MenuSongBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String menuName = "";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int menuId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int songCounts;

    public final int getMenuId() {
        return this.menuId;
    }

    @NotNull
    public final String getMenuName() {
        return this.menuName;
    }

    public final int getSongCounts() {
        return this.songCounts;
    }

    public final void setMenuId(int i) {
        this.menuId = i;
    }

    public final void setMenuName(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.menuName = str;
    }

    public final void setSongCounts(int i) {
        this.songCounts = i;
    }
}
