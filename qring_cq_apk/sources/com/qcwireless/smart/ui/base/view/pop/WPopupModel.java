package com.qcwireless.smart.ui.base.view.pop;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\t\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/base/view/pop/WPopupModel;", "", "", "text", "", "imgRes", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lcom/qcwireless/smart/ui/base/view/pop/WPopupModel;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getText", "setText", "(Ljava/lang/String;)V", "b", "I", "getImgRes", "setImgRes", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class WPopupModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public String text;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int imgRes;

    public WPopupModel(@NotNull String text, int i) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.imgRes = i;
    }

    public static /* synthetic */ WPopupModel copy$default(WPopupModel wPopupModel, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = wPopupModel.text;
        }
        if ((i2 & 2) != 0) {
            i = wPopupModel.imgRes;
        }
        return wPopupModel.copy(str, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getImgRes() {
        return this.imgRes;
    }

    @NotNull
    public final WPopupModel copy(@NotNull String text, int imgRes) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new WPopupModel(text, imgRes);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WPopupModel)) {
            return false;
        }
        WPopupModel wPopupModel = (WPopupModel) other;
        return Intrinsics.areEqual(this.text, wPopupModel.text) && this.imgRes == wPopupModel.imgRes;
    }

    public final int getImgRes() {
        return this.imgRes;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (this.text.hashCode() * 31) + Integer.hashCode(this.imgRes);
    }

    public final void setImgRes(int i) {
        this.imgRes = i;
    }

    public final void setText(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.text = str;
    }

    @NotNull
    public String toString() {
        return "WPopupModel(text=" + this.text + ", imgRes=" + this.imgRes + ")";
    }

    public /* synthetic */ WPopupModel(String str, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? -1 : i);
    }
}
