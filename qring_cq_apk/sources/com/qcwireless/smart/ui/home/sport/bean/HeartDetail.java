package com.qcwireless.smart.ui.home.sport.bean;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000bJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/bean/HeartDetail;", "", "", "time", "", "heartValue", "<init>", "(JI)V", "component1", "()J", "component2", "()I", "copy", "(JI)Lcom/qcwireless/smart/ui/home/sport/bean/HeartDetail;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getTime", "setTime", "(J)V", "b", "I", "getHeartValue", "setHeartValue", "(I)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HeartDetail {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public long time;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public int heartValue;

    public HeartDetail(long j, int i) {
        this.time = j;
        this.heartValue = i;
    }

    public static /* synthetic */ HeartDetail copy$default(HeartDetail heartDetail, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = heartDetail.time;
        }
        if ((i2 & 2) != 0) {
            i = heartDetail.heartValue;
        }
        return heartDetail.copy(j, i);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeartValue() {
        return this.heartValue;
    }

    @NotNull
    public final HeartDetail copy(long time, int heartValue) {
        return new HeartDetail(time, heartValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HeartDetail)) {
            return false;
        }
        HeartDetail heartDetail = (HeartDetail) other;
        return this.time == heartDetail.time && this.heartValue == heartDetail.heartValue;
    }

    public final int getHeartValue() {
        return this.heartValue;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        return (Long.hashCode(this.time) * 31) + Integer.hashCode(this.heartValue);
    }

    public final void setHeartValue(int i) {
        this.heartValue = i;
    }

    public final void setTime(long j) {
        this.time = j;
    }

    @NotNull
    public String toString() {
        return "HeartDetail(time=" + this.time + ", heartValue=" + this.heartValue + ")";
    }
}
