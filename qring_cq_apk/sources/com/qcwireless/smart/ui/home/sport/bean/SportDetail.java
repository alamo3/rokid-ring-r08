package com.qcwireless.smart.ui.home.sport.bean;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\\\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0011J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0017R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b3\u0010\u0017R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010\u001a¨\u00067"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/bean/SportDetail;", "", "", "sportType", "step", "", "startTime", "duration", "", "calorie", "distance", "", "Lcom/qcwireless/smart/ui/home/sport/bean/HeartDetail;", "heartData", "<init>", "(IIJIFFLjava/util/List;)V", "component1", "()I", "component2", "component3", "()J", "component4", "component5", "()F", "component6", "component7", "()Ljava/util/List;", "copy", "(IIJIFFLjava/util/List;)Lcom/qcwireless/smart/ui/home/sport/bean/SportDetail;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getSportType", "b", "getStep", "c", "J", "getStartTime", "d", "getDuration", "e", "F", "getCalorie", "f", "getDistance", "g", "Ljava/util/List;", "getHeartData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SportDetail {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int sportType;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int step;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long startTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int duration;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final float calorie;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final float distance;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final List heartData;

    public SportDetail(int i, int i2, long j, int i3, float f, float f2, @NotNull List<HeartDetail> heartData) {
        Intrinsics.checkNotNullParameter(heartData, "heartData");
        this.sportType = i;
        this.step = i2;
        this.startTime = j;
        this.duration = i3;
        this.calorie = f;
        this.distance = f2;
        this.heartData = heartData;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSportType() {
        return this.sportType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getCalorie() {
        return this.calorie;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getDistance() {
        return this.distance;
    }

    @NotNull
    public final List<HeartDetail> component7() {
        return this.heartData;
    }

    @NotNull
    public final SportDetail copy(int sportType, int step, long startTime, int duration, float calorie, float distance, @NotNull List<HeartDetail> heartData) {
        Intrinsics.checkNotNullParameter(heartData, "heartData");
        return new SportDetail(sportType, step, startTime, duration, calorie, distance, heartData);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportDetail)) {
            return false;
        }
        SportDetail sportDetail = (SportDetail) other;
        return this.sportType == sportDetail.sportType && this.step == sportDetail.step && this.startTime == sportDetail.startTime && this.duration == sportDetail.duration && Float.compare(this.calorie, sportDetail.calorie) == 0 && Float.compare(this.distance, sportDetail.distance) == 0 && Intrinsics.areEqual(this.heartData, sportDetail.heartData);
    }

    public final float getCalorie() {
        return this.calorie;
    }

    public final float getDistance() {
        return this.distance;
    }

    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final List<HeartDetail> getHeartData() {
        return this.heartData;
    }

    public final int getSportType() {
        return this.sportType;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final int getStep() {
        return this.step;
    }

    public int hashCode() {
        return (((((((((((Integer.hashCode(this.sportType) * 31) + Integer.hashCode(this.step)) * 31) + Long.hashCode(this.startTime)) * 31) + Integer.hashCode(this.duration)) * 31) + Float.hashCode(this.calorie)) * 31) + Float.hashCode(this.distance)) * 31) + this.heartData.hashCode();
    }

    @NotNull
    public String toString() {
        return "SportDetail(sportType=" + this.sportType + ", step=" + this.step + ", startTime=" + this.startTime + ", duration=" + this.duration + ", calorie=" + this.calorie + ", distance=" + this.distance + ", heartData=" + this.heartData + ")";
    }
}
