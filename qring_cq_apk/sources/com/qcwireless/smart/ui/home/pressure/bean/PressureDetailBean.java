package com.qcwireless.smart.ui.home.pressure.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/bean/PressureDetailBean;", "", "", "seconds", "value", "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lcom/qcwireless/smart/ui/home/pressure/bean/PressureDetailBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getSeconds", "setSeconds", "(I)V", "b", "getValue", "setValue", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PressureDetailBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public int seconds;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int value;

    /* JADX WARN: Illegal instructions before constructor call */
    public PressureDetailBean() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ PressureDetailBean copy$default(PressureDetailBean pressureDetailBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = pressureDetailBean.seconds;
        }
        if ((i3 & 2) != 0) {
            i2 = pressureDetailBean.value;
        }
        return pressureDetailBean.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSeconds() {
        return this.seconds;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final PressureDetailBean copy(int seconds, int value) {
        return new PressureDetailBean(seconds, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PressureDetailBean)) {
            return false;
        }
        PressureDetailBean pressureDetailBean = (PressureDetailBean) other;
        return this.seconds == pressureDetailBean.seconds && this.value == pressureDetailBean.value;
    }

    public final int getSeconds() {
        return this.seconds;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return (Integer.hashCode(this.seconds) * 31) + Integer.hashCode(this.value);
    }

    public final void setSeconds(int i) {
        this.seconds = i;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    @NotNull
    public String toString() {
        return "PressureDetailBean(seconds=" + this.seconds + ", value=" + this.value + ")";
    }

    public PressureDetailBean(int i, int i2) {
        this.seconds = i;
        this.value = i2;
    }

    public /* synthetic */ PressureDetailBean(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
