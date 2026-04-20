package com.qcwireless.smart.ui.device.game.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\n\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\n\"\u0004\b#\u0010 ¨\u0006$"}, d2 = {"Lcom/qcwireless/smart/ui/device/game/bean/GameBean;", "", "", "name", "info", "gameDownloadUrl", "gameShowImageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/device/game/bean/GameBean;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getInfo", "c", "getGameDownloadUrl", "setGameDownloadUrl", "(Ljava/lang/String;)V", "d", "getGameShowImageUrl", "setGameShowImageUrl", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class GameBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String info;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String gameDownloadUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public String gameShowImageUrl;

    public GameBean(@NotNull String name, @NotNull String info, @NotNull String gameDownloadUrl, @NotNull String gameShowImageUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(gameDownloadUrl, "gameDownloadUrl");
        Intrinsics.checkNotNullParameter(gameShowImageUrl, "gameShowImageUrl");
        this.name = name;
        this.info = info;
        this.gameDownloadUrl = gameDownloadUrl;
        this.gameShowImageUrl = gameShowImageUrl;
    }

    public static /* synthetic */ GameBean copy$default(GameBean gameBean, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = gameBean.name;
        }
        if ((i & 2) != 0) {
            str2 = gameBean.info;
        }
        if ((i & 4) != 0) {
            str3 = gameBean.gameDownloadUrl;
        }
        if ((i & 8) != 0) {
            str4 = gameBean.gameShowImageUrl;
        }
        return gameBean.copy(str, str2, str3, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGameDownloadUrl() {
        return this.gameDownloadUrl;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getGameShowImageUrl() {
        return this.gameShowImageUrl;
    }

    @NotNull
    public final GameBean copy(@NotNull String name, @NotNull String info, @NotNull String gameDownloadUrl, @NotNull String gameShowImageUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(gameDownloadUrl, "gameDownloadUrl");
        Intrinsics.checkNotNullParameter(gameShowImageUrl, "gameShowImageUrl");
        return new GameBean(name, info, gameDownloadUrl, gameShowImageUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GameBean)) {
            return false;
        }
        GameBean gameBean = (GameBean) other;
        return Intrinsics.areEqual(this.name, gameBean.name) && Intrinsics.areEqual(this.info, gameBean.info) && Intrinsics.areEqual(this.gameDownloadUrl, gameBean.gameDownloadUrl) && Intrinsics.areEqual(this.gameShowImageUrl, gameBean.gameShowImageUrl);
    }

    @NotNull
    public final String getGameDownloadUrl() {
        return this.gameDownloadUrl;
    }

    @NotNull
    public final String getGameShowImageUrl() {
        return this.gameShowImageUrl;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.info.hashCode()) * 31) + this.gameDownloadUrl.hashCode()) * 31) + this.gameShowImageUrl.hashCode();
    }

    public final void setGameDownloadUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gameDownloadUrl = str;
    }

    public final void setGameShowImageUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.gameShowImageUrl = str;
    }

    @NotNull
    public String toString() {
        return "GameBean(name=" + this.name + ", info=" + this.info + ", gameDownloadUrl=" + this.gameDownloadUrl + ", gameShowImageUrl=" + this.gameShowImageUrl + ")";
    }
}
