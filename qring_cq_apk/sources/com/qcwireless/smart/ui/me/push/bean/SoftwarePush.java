package com.qcwireless.smart.ui.me.push.bean;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J8\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;", "", "", "name", "packageName", "", "switch", "Landroid/graphics/drawable/Drawable;", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLandroid/graphics/drawable/Drawable;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Z", "component4", "()Landroid/graphics/drawable/Drawable;", "copy", "(Ljava/lang/String;Ljava/lang/String;ZLandroid/graphics/drawable/Drawable;)Lcom/qcwireless/smart/ui/me/push/bean/SoftwarePush;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getName", "b", "getPackageName", "c", "Z", "getSwitch", "setSwitch", "(Z)V", "d", "Landroid/graphics/drawable/Drawable;", "getIcon", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SoftwarePush {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean switch;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public Drawable icon;

    public SoftwarePush(@NotNull String name, @NotNull String packageName, boolean z, @NotNull Drawable icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.name = name;
        this.packageName = packageName;
        this.switch = z;
        this.icon = icon;
    }

    public static /* synthetic */ SoftwarePush copy$default(SoftwarePush softwarePush, String str, String str2, boolean z, Drawable drawable, int i, Object obj) {
        if ((i & 1) != 0) {
            str = softwarePush.name;
        }
        if ((i & 2) != 0) {
            str2 = softwarePush.packageName;
        }
        if ((i & 4) != 0) {
            z = softwarePush.switch;
        }
        if ((i & 8) != 0) {
            drawable = softwarePush.icon;
        }
        return softwarePush.copy(str, str2, z, drawable);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSwitch() {
        return this.switch;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    public final SoftwarePush copy(@NotNull String name, @NotNull String packageName, boolean z, @NotNull Drawable icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new SoftwarePush(name, packageName, z, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftwarePush)) {
            return false;
        }
        SoftwarePush softwarePush = (SoftwarePush) other;
        return Intrinsics.areEqual(this.name, softwarePush.name) && Intrinsics.areEqual(this.packageName, softwarePush.packageName) && this.switch == softwarePush.switch && Intrinsics.areEqual(this.icon, softwarePush.icon);
    }

    @NotNull
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final boolean getSwitch() {
        return this.switch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int iHashCode = ((this.name.hashCode() * 31) + this.packageName.hashCode()) * 31;
        boolean z = this.switch;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iHashCode + r1) * 31) + this.icon.hashCode();
    }

    public final void setIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<set-?>");
        this.icon = drawable;
    }

    public final void setSwitch(boolean z) {
        this.switch = z;
    }

    @NotNull
    public String toString() {
        return "SoftwarePush(name=" + this.name + ", packageName=" + this.packageName + ", switch=" + this.switch + ", icon=" + this.icon + ")";
    }

    public /* synthetic */ SoftwarePush(String str, String str2, boolean z, Drawable drawable, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? false : z, drawable);
    }
}
