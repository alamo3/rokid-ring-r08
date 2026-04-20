package com.qcwireless.smart.ui.device.more.ecard.bean;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareCard;", "", "", "type", "", "name", "Landroid/graphics/drawable/Drawable;", "icon", "<init>", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Landroid/graphics/drawable/Drawable;", "copy", "(ILjava/lang/String;Landroid/graphics/drawable/Drawable;)Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareCard;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getType", "b", "Ljava/lang/String;", "getName", "c", "Landroid/graphics/drawable/Drawable;", "getIcon", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SoftwareCard {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public Drawable icon;

    public SoftwareCard(int i, @NotNull String name, @NotNull Drawable icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.type = i;
        this.name = name;
        this.icon = icon;
    }

    public static /* synthetic */ SoftwareCard copy$default(SoftwareCard softwareCard, int i, String str, Drawable drawable, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = softwareCard.type;
        }
        if ((i2 & 2) != 0) {
            str = softwareCard.name;
        }
        if ((i2 & 4) != 0) {
            drawable = softwareCard.icon;
        }
        return softwareCard.copy(i, str, drawable);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    public final SoftwareCard copy(int type, @NotNull String name, @NotNull Drawable icon) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        return new SoftwareCard(type, name, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SoftwareCard)) {
            return false;
        }
        SoftwareCard softwareCard = (SoftwareCard) other;
        return this.type == softwareCard.type && Intrinsics.areEqual(this.name, softwareCard.name) && Intrinsics.areEqual(this.icon, softwareCard.icon);
    }

    @NotNull
    public final Drawable getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.type) * 31) + this.name.hashCode()) * 31) + this.icon.hashCode();
    }

    public final void setIcon(@NotNull Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "<set-?>");
        this.icon = drawable;
    }

    @NotNull
    public String toString() {
        return "SoftwareCard(type=" + this.type + ", name=" + this.name + ", icon=" + this.icon + ")";
    }
}
