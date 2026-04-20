package com.qcwireless.smart.ui.home.healthy.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/ManualHeartRateDetailBean;", "", "m", "", "v", "(II)V", "getM", "()I", "setM", "(I)V", "getV", "setV", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ManualHeartRateDetailBean {
    private int m;
    private int v;

    /* JADX WARN: Illegal instructions before constructor call */
    public ManualHeartRateDetailBean() {
        int i = 0;
        this(i, i, 3, null);
    }

    public static /* synthetic */ ManualHeartRateDetailBean copy$default(ManualHeartRateDetailBean manualHeartRateDetailBean, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = manualHeartRateDetailBean.m;
        }
        if ((i3 & 2) != 0) {
            i2 = manualHeartRateDetailBean.v;
        }
        return manualHeartRateDetailBean.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getM() {
        return this.m;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getV() {
        return this.v;
    }

    @NotNull
    public final ManualHeartRateDetailBean copy(int m, int v) {
        return new ManualHeartRateDetailBean(m, v);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManualHeartRateDetailBean)) {
            return false;
        }
        ManualHeartRateDetailBean manualHeartRateDetailBean = (ManualHeartRateDetailBean) other;
        return this.m == manualHeartRateDetailBean.m && this.v == manualHeartRateDetailBean.v;
    }

    public final int getM() {
        return this.m;
    }

    public final int getV() {
        return this.v;
    }

    public int hashCode() {
        return (Integer.hashCode(this.m) * 31) + Integer.hashCode(this.v);
    }

    public final void setM(int i) {
        this.m = i;
    }

    public final void setV(int i) {
        this.v = i;
    }

    @NotNull
    public String toString() {
        return "ManualHeartRateDetailBean(m=" + this.m + ", v=" + this.v + ")";
    }

    public ManualHeartRateDetailBean(int i, int i2) {
        this.m = i;
        this.v = i2;
    }

    public /* synthetic */ ManualHeartRateDetailBean(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
