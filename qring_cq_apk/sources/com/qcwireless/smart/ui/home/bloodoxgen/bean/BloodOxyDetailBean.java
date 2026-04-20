package com.qcwireless.smart.ui.home.bloodoxgen.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\t\"\u0004\b \u0010\u001a¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/bean/BloodOxyDetailBean;", "", "", "seconds", "minValue", "maxValue", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lcom/qcwireless/smart/ui/home/bloodoxgen/bean/BloodOxyDetailBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getSeconds", "setSeconds", "(I)V", "b", "getMinValue", "setMinValue", "c", "getMaxValue", "setMaxValue", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class BloodOxyDetailBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int seconds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int minValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public int maxValue;

    public BloodOxyDetailBean() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ BloodOxyDetailBean copy$default(BloodOxyDetailBean bloodOxyDetailBean, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = bloodOxyDetailBean.seconds;
        }
        if ((i4 & 2) != 0) {
            i2 = bloodOxyDetailBean.minValue;
        }
        if ((i4 & 4) != 0) {
            i3 = bloodOxyDetailBean.maxValue;
        }
        return bloodOxyDetailBean.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMinValue() {
        return this.minValue;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMaxValue() {
        return this.maxValue;
    }

    @NotNull
    public final BloodOxyDetailBean copy(int seconds, int minValue, int maxValue) {
        return new BloodOxyDetailBean(seconds, minValue, maxValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BloodOxyDetailBean)) {
            return false;
        }
        BloodOxyDetailBean bloodOxyDetailBean = (BloodOxyDetailBean) other;
        return this.seconds == bloodOxyDetailBean.seconds && this.minValue == bloodOxyDetailBean.minValue && this.maxValue == bloodOxyDetailBean.maxValue;
    }

    public final int getMaxValue() {
        return this.maxValue;
    }

    public final int getMinValue() {
        return this.minValue;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.seconds) * 31) + Integer.hashCode(this.minValue)) * 31) + Integer.hashCode(this.maxValue);
    }

    public final void setMaxValue(int i) {
        this.maxValue = i;
    }

    public final void setMinValue(int i) {
        this.minValue = i;
    }

    public final void setSeconds(int i) {
        this.seconds = i;
    }

    @NotNull
    public String toString() {
        return "BloodOxyDetailBean(seconds=" + this.seconds + ", minValue=" + this.minValue + ", maxValue=" + this.maxValue + ")";
    }

    public BloodOxyDetailBean(int i, int i2, int i3) {
        this.seconds = i;
        this.minValue = i2;
        this.maxValue = i3;
    }

    public /* synthetic */ BloodOxyDetailBean(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
