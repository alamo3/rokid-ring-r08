package com.qcwireless.smart.ui.home.sleep.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0010\u0010\rJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\n\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\n\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/bean/SleepTargetBean;", "", "", "startFinish", "endFinish", "", "dateStr", "<init>", "(ZZLjava/lang/String;)V", "component1", "()Z", "component2", "component3", "()Ljava/lang/String;", "copy", "(ZZLjava/lang/String;)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepTargetBean;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getStartFinish", "setStartFinish", "(Z)V", "b", "getEndFinish", "setEndFinish", "c", "Ljava/lang/String;", "getDateStr", "setDateStr", "(Ljava/lang/String;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepTargetBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public boolean startFinish;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public boolean endFinish;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public String dateStr;

    public SleepTargetBean(boolean z, boolean z2, @NotNull String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.startFinish = z;
        this.endFinish = z2;
        this.dateStr = dateStr;
    }

    public static /* synthetic */ SleepTargetBean copy$default(SleepTargetBean sleepTargetBean, boolean z, boolean z2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            z = sleepTargetBean.startFinish;
        }
        if ((i & 2) != 0) {
            z2 = sleepTargetBean.endFinish;
        }
        if ((i & 4) != 0) {
            str = sleepTargetBean.dateStr;
        }
        return sleepTargetBean.copy(z, z2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getStartFinish() {
        return this.startFinish;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getEndFinish() {
        return this.endFinish;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    @NotNull
    public final SleepTargetBean copy(boolean startFinish, boolean endFinish, @NotNull String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new SleepTargetBean(startFinish, endFinish, dateStr);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepTargetBean)) {
            return false;
        }
        SleepTargetBean sleepTargetBean = (SleepTargetBean) other;
        return this.startFinish == sleepTargetBean.startFinish && this.endFinish == sleepTargetBean.endFinish && Intrinsics.areEqual(this.dateStr, sleepTargetBean.dateStr);
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final boolean getEndFinish() {
        return this.endFinish;
    }

    public final boolean getStartFinish() {
        return this.startFinish;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public int hashCode() {
        boolean z = this.startFinish;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.endFinish;
        return ((i + (z2 ? 1 : z2)) * 31) + this.dateStr.hashCode();
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setEndFinish(boolean z) {
        this.endFinish = z;
    }

    public final void setStartFinish(boolean z) {
        this.startFinish = z;
    }

    @NotNull
    public String toString() {
        return "SleepTargetBean(startFinish=" + this.startFinish + ", endFinish=" + this.endFinish + ", dateStr=" + this.dateStr + ")";
    }
}
