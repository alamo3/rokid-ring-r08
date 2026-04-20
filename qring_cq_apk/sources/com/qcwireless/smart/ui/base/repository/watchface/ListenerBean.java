package com.qcwireless.smart.ui.base.repository.watchface;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0013\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/watchface/ListenerBean;", "", "", "success", "", "name", "", "progress", "<init>", "(ZLjava/lang/String;I)V", "component1", "()Z", "component2", "()Ljava/lang/String;", "component3", "()I", "copy", "(ZLjava/lang/String;I)Lcom/qcwireless/smart/ui/base/repository/watchface/ListenerBean;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getSuccess", "b", "Ljava/lang/String;", "getName", "c", "I", "getProgress", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ListenerBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean success;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final int progress;

    public ListenerBean(boolean z, @NotNull String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.success = z;
        this.name = name;
        this.progress = i;
    }

    public static /* synthetic */ ListenerBean copy$default(ListenerBean listenerBean, boolean z, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = listenerBean.success;
        }
        if ((i2 & 2) != 0) {
            str = listenerBean.name;
        }
        if ((i2 & 4) != 0) {
            i = listenerBean.progress;
        }
        return listenerBean.copy(z, str, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getProgress() {
        return this.progress;
    }

    @NotNull
    public final ListenerBean copy(boolean success, @NotNull String name, int progress) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ListenerBean(success, name, progress);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListenerBean)) {
            return false;
        }
        ListenerBean listenerBean = (ListenerBean) other;
        return this.success == listenerBean.success && Intrinsics.areEqual(this.name, listenerBean.name) && this.progress == listenerBean.progress;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public int hashCode() {
        boolean z = this.success;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        return (((r0 * 31) + this.name.hashCode()) * 31) + Integer.hashCode(this.progress);
    }

    @NotNull
    public String toString() {
        return "ListenerBean(success=" + this.success + ", name=" + this.name + ", progress=" + this.progress + ")";
    }
}
