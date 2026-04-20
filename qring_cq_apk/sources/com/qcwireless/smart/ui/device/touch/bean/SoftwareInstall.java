package com.qcwireless.smart.ui.device.touch.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000fJ\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010'¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/bean/SoftwareInstall;", "", "", "name", "info", "", "appType", "", "check", "<init>", "(Ljava/lang/String;Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;IZ)Lcom/qcwireless/smart/ui/device/touch/bean/SoftwareInstall;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getInfo", "c", "I", "getAppType", "setAppType", "(I)V", "d", "Z", "getCheck", "setCheck", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SoftwareInstall {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String info;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int appType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public boolean check;

    public SoftwareInstall(@NotNull String name, @NotNull String info, int i, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(info, "info");
        this.name = name;
        this.info = info;
        this.appType = i;
        this.check = z;
    }

    public static /* synthetic */ SoftwareInstall copy$default(SoftwareInstall softwareInstall, String str, String str2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = softwareInstall.name;
        }
        if ((i2 & 2) != 0) {
            str2 = softwareInstall.info;
        }
        if ((i2 & 4) != 0) {
            i = softwareInstall.appType;
        }
        if ((i2 & 8) != 0) {
            z = softwareInstall.check;
        }
        return softwareInstall.copy(str, str2, i, z);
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

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAppType() {
        return this.appType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getCheck() {
        return this.check;
    }

    @NotNull
    public final SoftwareInstall copy(@NotNull String name, @NotNull String info, int appType, boolean check) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(info, "info");
        return new SoftwareInstall(name, info, appType, check);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftwareInstall)) {
            return false;
        }
        SoftwareInstall softwareInstall = (SoftwareInstall) other;
        return Intrinsics.areEqual(this.name, softwareInstall.name) && Intrinsics.areEqual(this.info, softwareInstall.info) && this.appType == softwareInstall.appType && this.check == softwareInstall.check;
    }

    public final int getAppType() {
        return this.appType;
    }

    public final boolean getCheck() {
        return this.check;
    }

    @NotNull
    public final String getInfo() {
        return this.info;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((((this.name.hashCode() * 31) + this.info.hashCode()) * 31) + Integer.hashCode(this.appType)) * 31;
        boolean z = this.check;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final void setAppType(int i) {
        this.appType = i;
    }

    public final void setCheck(boolean z) {
        this.check = z;
    }

    @NotNull
    public String toString() {
        return "SoftwareInstall(name=" + this.name + ", info=" + this.info + ", appType=" + this.appType + ", check=" + this.check + ")";
    }
}
