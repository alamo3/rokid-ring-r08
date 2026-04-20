package com.qcwireless.smart.ui.home.healthy.bean;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/SleepData;", "", "st", "", "et", "min", "(III)V", "getEt", "()I", "setEt", "(I)V", "getMin", "setMin", "getSt", "setSt", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SleepData {
    private int et;
    private int min;
    private int st;

    public SleepData() {
        this(0, 0, 0, 7, null);
    }

    public static /* synthetic */ SleepData copy$default(SleepData sleepData, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = sleepData.st;
        }
        if ((i4 & 2) != 0) {
            i2 = sleepData.et;
        }
        if ((i4 & 4) != 0) {
            i3 = sleepData.min;
        }
        return sleepData.copy(i, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSt() {
        return this.st;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getEt() {
        return this.et;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMin() {
        return this.min;
    }

    @NotNull
    public final SleepData copy(int st, int et, int min) {
        return new SleepData(st, et, min);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SleepData)) {
            return false;
        }
        SleepData sleepData = (SleepData) other;
        return this.st == sleepData.st && this.et == sleepData.et && this.min == sleepData.min;
    }

    public final int getEt() {
        return this.et;
    }

    public final int getMin() {
        return this.min;
    }

    public final int getSt() {
        return this.st;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.st) * 31) + Integer.hashCode(this.et)) * 31) + Integer.hashCode(this.min);
    }

    public final void setEt(int i) {
        this.et = i;
    }

    public final void setMin(int i) {
        this.min = i;
    }

    public final void setSt(int i) {
        this.st = i;
    }

    @NotNull
    public String toString() {
        return "SleepData(st=" + this.st + ", et=" + this.et + ", min=" + this.min + ")";
    }

    public SleepData(int i, int i2, int i3) {
        this.st = i;
        this.et = i2;
        this.min = i3;
    }

    public /* synthetic */ SleepData(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }
}
