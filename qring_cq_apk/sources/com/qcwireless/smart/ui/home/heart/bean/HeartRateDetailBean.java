package com.qcwireless.smart.ui.home.heart.bean;

import com.baidu.location.LocationConst;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/bean/HeartRateDetailBean;", "", "", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "", "value", "<init>", "(JI)V", "component1", "()J", "component2", "()I", "copy", "(JI)Lcom/qcwireless/smart/ui/home/heart/bean/HeartRateDetailBean;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getTimestamp", "setTimestamp", "(J)V", "b", "I", "getValue", "setValue", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HeartRateDetailBean {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public long timestamp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int value;

    public HeartRateDetailBean(long j, int i) {
        this.timestamp = j;
        this.value = i;
    }

    public static /* synthetic */ HeartRateDetailBean copy$default(HeartRateDetailBean heartRateDetailBean, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = heartRateDetailBean.timestamp;
        }
        if ((i2 & 2) != 0) {
            i = heartRateDetailBean.value;
        }
        return heartRateDetailBean.copy(j, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @NotNull
    public final HeartRateDetailBean copy(long timestamp, int value) {
        return new HeartRateDetailBean(timestamp, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeartRateDetailBean)) {
            return false;
        }
        HeartRateDetailBean heartRateDetailBean = (HeartRateDetailBean) other;
        return this.timestamp == heartRateDetailBean.timestamp && this.value == heartRateDetailBean.value;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final int getValue() {
        return this.value;
    }

    public int hashCode() {
        return (Long.hashCode(this.timestamp) * 31) + Integer.hashCode(this.value);
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    public final void setValue(int i) {
        this.value = i;
    }

    @NotNull
    public String toString() {
        return "HeartRateDetailBean(timestamp=" + this.timestamp + ", value=" + this.value + ")";
    }
}
