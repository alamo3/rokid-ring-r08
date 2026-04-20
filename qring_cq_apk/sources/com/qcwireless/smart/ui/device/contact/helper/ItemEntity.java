package com.qcwireless.smart.ui.device.contact.helper;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\"\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJ:\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0005\u0010\u000e\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010\u001f¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/contact/helper/ItemEntity;", "", "", "text", "", "isChecked", "", "modelType", "showOrNot", "<init>", "(Ljava/lang/String;ZIZ)V", "component1", "()Ljava/lang/String;", "component2", "()Z", "component3", "()I", "component4", "copy", "(Ljava/lang/String;ZIZ)Lcom/qcwireless/smart/ui/device/contact/helper/ItemEntity;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getText", "b", "Z", "setChecked", "(Z)V", "c", "I", "getModelType", "setModelType", "(I)V", "d", "getShowOrNot", "setShowOrNot", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ItemEntity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public boolean isChecked;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int modelType;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public boolean showOrNot;

    public ItemEntity(@Nullable String str, boolean z, int i, boolean z2) {
        this.text = str;
        this.isChecked = z;
        this.modelType = i;
        this.showOrNot = z2;
    }

    public static /* synthetic */ ItemEntity copy$default(ItemEntity itemEntity, String str, boolean z, int i, boolean z2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = itemEntity.text;
        }
        if ((i2 & 2) != 0) {
            z = itemEntity.isChecked;
        }
        if ((i2 & 4) != 0) {
            i = itemEntity.modelType;
        }
        if ((i2 & 8) != 0) {
            z2 = itemEntity.showOrNot;
        }
        return itemEntity.copy(str, z, i, z2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getModelType() {
        return this.modelType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getShowOrNot() {
        return this.showOrNot;
    }

    @NotNull
    public final ItemEntity copy(@Nullable String text, boolean isChecked, int modelType, boolean showOrNot) {
        return new ItemEntity(text, isChecked, modelType, showOrNot);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemEntity)) {
            return false;
        }
        ItemEntity itemEntity = (ItemEntity) other;
        return Intrinsics.areEqual(this.text, itemEntity.text) && this.isChecked == itemEntity.isChecked && this.modelType == itemEntity.modelType && this.showOrNot == itemEntity.showOrNot;
    }

    public final int getModelType() {
        return this.modelType;
    }

    public final boolean getShowOrNot() {
        return this.showOrNot;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        boolean z = this.isChecked;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int iHashCode2 = (((iHashCode + r1) * 31) + Integer.hashCode(this.modelType)) * 31;
        boolean z2 = this.showOrNot;
        return iHashCode2 + (z2 ? 1 : z2);
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    public final void setChecked(boolean z) {
        this.isChecked = z;
    }

    public final void setModelType(int i) {
        this.modelType = i;
    }

    public final void setShowOrNot(boolean z) {
        this.showOrNot = z;
    }

    @NotNull
    public String toString() {
        return "ItemEntity(text=" + this.text + ", isChecked=" + this.isChecked + ", modelType=" + this.modelType + ", showOrNot=" + this.showOrNot + ")";
    }

    public /* synthetic */ ItemEntity(String str, boolean z, int i, boolean z2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, i, (i2 & 8) != 0 ? true : z2);
    }
}
