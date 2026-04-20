package com.qcwireless.smart.ui.device.touch.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/bean/PopSelectBean;", "", "", "position", "", "text", "", "select", "<init>", "(ILjava/lang/String;Z)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(ILjava/lang/String;Z)Lcom/qcwireless/smart/ui/device/touch/bean/PopSelectBean;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getPosition", "b", "Ljava/lang/String;", "getText", "c", "Z", "getSelect", "setSelect", "(Z)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PopSelectBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int position;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public boolean select;

    public PopSelectBean(int i, @NotNull String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.position = i;
        this.text = text;
        this.select = z;
    }

    public static /* synthetic */ PopSelectBean copy$default(PopSelectBean popSelectBean, int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = popSelectBean.position;
        }
        if ((i2 & 2) != 0) {
            str = popSelectBean.text;
        }
        if ((i2 & 4) != 0) {
            z = popSelectBean.select;
        }
        return popSelectBean.copy(i, str, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getPosition() {
        return this.position;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final PopSelectBean copy(int position, @NotNull String text, boolean select) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new PopSelectBean(position, text, select);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PopSelectBean)) {
            return false;
        }
        PopSelectBean popSelectBean = (PopSelectBean) other;
        return this.position == popSelectBean.position && Intrinsics.areEqual(this.text, popSelectBean.text) && this.select == popSelectBean.select;
    }

    public final int getPosition() {
        return this.position;
    }

    public final boolean getSelect() {
        return this.select;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.position) * 31) + this.text.hashCode()) * 31;
        boolean z = this.select;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public final void setSelect(boolean z) {
        this.select = z;
    }

    @NotNull
    public String toString() {
        return "PopSelectBean(position=" + this.position + ", text=" + this.text + ", select=" + this.select + ")";
    }
}
