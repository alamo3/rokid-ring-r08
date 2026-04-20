package com.qcwireless.smart.ui.home.sleep.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000f\"\u0004\b\"\u0010#R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010(R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010#R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0011\"\u0004\b.\u0010(R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0015\"\u0004\b2\u00103R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010%\u001a\u0004\b5\u0010\u0011\"\u0004\b6\u0010(R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010%\u001a\u0004\b8\u0010\u0011\"\u0004\b9\u0010(¨\u0006:"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/bean/SleepTargetWithTimeBean;", "", "", "startFinish", "", "startMin", "endFinish", "endMin", "", "dateStr", "min", "max", "<init>", "(ZIZILjava/lang/String;II)V", "component1", "()Z", "component2", "()I", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "copy", "(ZIZILjava/lang/String;II)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepTargetWithTimeBean;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getStartFinish", "setStartFinish", "(Z)V", "b", "I", "getStartMin", "setStartMin", "(I)V", "c", "getEndFinish", "setEndFinish", "d", "getEndMin", "setEndMin", "e", "Ljava/lang/String;", "getDateStr", "setDateStr", "(Ljava/lang/String;)V", "f", "getMin", "setMin", "g", "getMax", "setMax", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepTargetWithTimeBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public boolean startFinish;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int startMin;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public boolean endFinish;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public int endMin;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String dateStr;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public int min;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public int max;

    public SleepTargetWithTimeBean(boolean z, int i, boolean z2, int i2, @NotNull String dateStr, int i3, int i4) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        this.startFinish = z;
        this.startMin = i;
        this.endFinish = z2;
        this.endMin = i2;
        this.dateStr = dateStr;
        this.min = i3;
        this.max = i4;
    }

    public static /* synthetic */ SleepTargetWithTimeBean copy$default(SleepTargetWithTimeBean sleepTargetWithTimeBean, boolean z, int i, boolean z2, int i2, String str, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = sleepTargetWithTimeBean.startFinish;
        }
        if ((i5 & 2) != 0) {
            i = sleepTargetWithTimeBean.startMin;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            z2 = sleepTargetWithTimeBean.endFinish;
        }
        boolean z3 = z2;
        if ((i5 & 8) != 0) {
            i2 = sleepTargetWithTimeBean.endMin;
        }
        int i7 = i2;
        if ((i5 & 16) != 0) {
            str = sleepTargetWithTimeBean.dateStr;
        }
        String str2 = str;
        if ((i5 & 32) != 0) {
            i3 = sleepTargetWithTimeBean.min;
        }
        int i8 = i3;
        if ((i5 & 64) != 0) {
            i4 = sleepTargetWithTimeBean.max;
        }
        return sleepTargetWithTimeBean.copy(z, i6, z3, i7, str2, i8, i4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getStartFinish() {
        return this.startFinish;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartMin() {
        return this.startMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEndFinish() {
        return this.endFinish;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEndMin() {
        return this.endMin;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMax() {
        return this.max;
    }

    @NotNull
    public final SleepTargetWithTimeBean copy(boolean startFinish, int startMin, boolean endFinish, int endMin, @NotNull String dateStr, int min, int max) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return new SleepTargetWithTimeBean(startFinish, startMin, endFinish, endMin, dateStr, min, max);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepTargetWithTimeBean)) {
            return false;
        }
        SleepTargetWithTimeBean sleepTargetWithTimeBean = (SleepTargetWithTimeBean) other;
        return this.startFinish == sleepTargetWithTimeBean.startFinish && this.startMin == sleepTargetWithTimeBean.startMin && this.endFinish == sleepTargetWithTimeBean.endFinish && this.endMin == sleepTargetWithTimeBean.endMin && Intrinsics.areEqual(this.dateStr, sleepTargetWithTimeBean.dateStr) && this.min == sleepTargetWithTimeBean.min && this.max == sleepTargetWithTimeBean.max;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final boolean getEndFinish() {
        return this.endFinish;
    }

    public final int getEndMin() {
        return this.endMin;
    }

    public final int getMax() {
        return this.max;
    }

    public final int getMin() {
        return this.min;
    }

    public final boolean getStartFinish() {
        return this.startFinish;
    }

    public final int getStartMin() {
        return this.startMin;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    public int hashCode() {
        boolean z = this.startFinish;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int iHashCode = ((r0 * 31) + Integer.hashCode(this.startMin)) * 31;
        boolean z2 = this.endFinish;
        return ((((((((iHashCode + (z2 ? 1 : z2)) * 31) + Integer.hashCode(this.endMin)) * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.min)) * 31) + Integer.hashCode(this.max);
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setEndFinish(boolean z) {
        this.endFinish = z;
    }

    public final void setEndMin(int i) {
        this.endMin = i;
    }

    public final void setMax(int i) {
        this.max = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setStartFinish(boolean z) {
        this.startFinish = z;
    }

    public final void setStartMin(int i) {
        this.startMin = i;
    }

    @NotNull
    public String toString() {
        return "SleepTargetWithTimeBean(startFinish=" + this.startFinish + ", startMin=" + this.startMin + ", endFinish=" + this.endFinish + ", endMin=" + this.endMin + ", dateStr=" + this.dateStr + ", min=" + this.min + ", max=" + this.max + ")";
    }
}
