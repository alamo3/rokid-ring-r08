package com.qcwireless.smart.ui.home.healthy.bean;

import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.oudmon.qc_utils.date.DateUtil;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\bD\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011¢\u0006\u0002\u0010\u0016J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0011HÆ\u0003J\t\u0010E\u001a\u00020\u0011HÆ\u0003J\t\u0010F\u001a\u00020\u0011HÆ\u0003J\t\u0010G\u001a\u00020\u0011HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0005HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0005HÆ\u0003J\t\u0010L\u001a\u00020\u0005HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0005HÆ\u0003J³\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u0011HÆ\u0001J\u0013\u0010Q\u001a\u00020\u00112\b\u0010R\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010S\u001a\u00020\u0005HÖ\u0001J\t\u0010T\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010\u001aR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010\u001aR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0018\"\u0004\b*\u0010\u001aR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\"\"\u0004\b.\u0010$R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\u001a\u0010\u0014\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00100\"\u0004\b4\u00102R\u001a\u0010\u0013\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u00100\"\u0004\b6\u00102R\u001a\u0010\u0012\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00100\"\u0004\b8\u00102R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u00100\"\u0004\b:\u00102R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\"\"\u0004\b<\u0010$R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0018\"\u0004\b>\u0010\u001a¨\u0006U"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/bean/HealthMergeData;", "", "dateStr", "", "step", "", "calories", "distance", "heartRate", "heartRateType", "heartRateUnitTime", "bloodOxygen", "bloodOxygenType", "bloodOxygenUnitTime", "sleep", "launchSleep", "needStepUpdate", "", "needSleepUpdate", "needLunchSleepUpdate", "needHeartUpdateUpdate", "needBloodOxygenUpdate", "(Ljava/lang/String;IIIIIIIIILjava/lang/String;Ljava/lang/String;ZZZZZ)V", "getBloodOxygen", "()I", "setBloodOxygen", "(I)V", "getBloodOxygenType", "setBloodOxygenType", "getBloodOxygenUnitTime", "setBloodOxygenUnitTime", "getCalories", "setCalories", "getDateStr", "()Ljava/lang/String;", "setDateStr", "(Ljava/lang/String;)V", "getDistance", "setDistance", "getHeartRate", "setHeartRate", "getHeartRateType", "setHeartRateType", "getHeartRateUnitTime", "setHeartRateUnitTime", "getLaunchSleep", "setLaunchSleep", "getNeedBloodOxygenUpdate", "()Z", "setNeedBloodOxygenUpdate", "(Z)V", "getNeedHeartUpdateUpdate", "setNeedHeartUpdateUpdate", "getNeedLunchSleepUpdate", "setNeedLunchSleepUpdate", "getNeedSleepUpdate", "setNeedSleepUpdate", "getNeedStepUpdate", "setNeedStepUpdate", "getSleep", "setSleep", "getStep", "setStep", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HealthMergeData {
    private int bloodOxygen;
    private int bloodOxygenType;
    private int bloodOxygenUnitTime;
    private int calories;

    @NotNull
    private String dateStr;
    private int distance;
    private int heartRate;
    private int heartRateType;
    private int heartRateUnitTime;

    @NotNull
    private String launchSleep;
    private boolean needBloodOxygenUpdate;
    private boolean needHeartUpdateUpdate;
    private boolean needLunchSleepUpdate;
    private boolean needSleepUpdate;
    private boolean needStepUpdate;

    @NotNull
    private String sleep;
    private int step;

    public HealthMergeData() {
        this(null, 0, 0, 0, 0, 0, 0, 0, 0, 0, null, null, false, false, false, false, false, 131071, null);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDateStr() {
        return this.dateStr;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getBloodOxygenUnitTime() {
        return this.bloodOxygenUnitTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSleep() {
        return this.sleep;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getLaunchSleep() {
        return this.launchSleep;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getNeedStepUpdate() {
        return this.needStepUpdate;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getNeedSleepUpdate() {
        return this.needSleepUpdate;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getNeedLunchSleepUpdate() {
        return this.needLunchSleepUpdate;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getNeedHeartUpdateUpdate() {
        return this.needHeartUpdateUpdate;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getNeedBloodOxygenUpdate() {
        return this.needBloodOxygenUpdate;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCalories() {
        return this.calories;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getDistance() {
        return this.distance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getHeartRate() {
        return this.heartRate;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getHeartRateType() {
        return this.heartRateType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getHeartRateUnitTime() {
        return this.heartRateUnitTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getBloodOxygenType() {
        return this.bloodOxygenType;
    }

    @NotNull
    public final HealthMergeData copy(@NotNull String dateStr, int step, int calories, int distance, int heartRate, int heartRateType, int heartRateUnitTime, int bloodOxygen, int bloodOxygenType, int bloodOxygenUnitTime, @NotNull String sleep, @NotNull String launchSleep, boolean needStepUpdate, boolean needSleepUpdate, boolean needLunchSleepUpdate, boolean needHeartUpdateUpdate, boolean needBloodOxygenUpdate) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        Intrinsics.checkNotNullParameter(launchSleep, "launchSleep");
        return new HealthMergeData(dateStr, step, calories, distance, heartRate, heartRateType, heartRateUnitTime, bloodOxygen, bloodOxygenType, bloodOxygenUnitTime, sleep, launchSleep, needStepUpdate, needSleepUpdate, needLunchSleepUpdate, needHeartUpdateUpdate, needBloodOxygenUpdate);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthMergeData)) {
            return false;
        }
        HealthMergeData healthMergeData = (HealthMergeData) other;
        return Intrinsics.areEqual(this.dateStr, healthMergeData.dateStr) && this.step == healthMergeData.step && this.calories == healthMergeData.calories && this.distance == healthMergeData.distance && this.heartRate == healthMergeData.heartRate && this.heartRateType == healthMergeData.heartRateType && this.heartRateUnitTime == healthMergeData.heartRateUnitTime && this.bloodOxygen == healthMergeData.bloodOxygen && this.bloodOxygenType == healthMergeData.bloodOxygenType && this.bloodOxygenUnitTime == healthMergeData.bloodOxygenUnitTime && Intrinsics.areEqual(this.sleep, healthMergeData.sleep) && Intrinsics.areEqual(this.launchSleep, healthMergeData.launchSleep) && this.needStepUpdate == healthMergeData.needStepUpdate && this.needSleepUpdate == healthMergeData.needSleepUpdate && this.needLunchSleepUpdate == healthMergeData.needLunchSleepUpdate && this.needHeartUpdateUpdate == healthMergeData.needHeartUpdateUpdate && this.needBloodOxygenUpdate == healthMergeData.needBloodOxygenUpdate;
    }

    public final int getBloodOxygen() {
        return this.bloodOxygen;
    }

    public final int getBloodOxygenType() {
        return this.bloodOxygenType;
    }

    public final int getBloodOxygenUnitTime() {
        return this.bloodOxygenUnitTime;
    }

    public final int getCalories() {
        return this.calories;
    }

    @NotNull
    public final String getDateStr() {
        return this.dateStr;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final int getHeartRate() {
        return this.heartRate;
    }

    public final int getHeartRateType() {
        return this.heartRateType;
    }

    public final int getHeartRateUnitTime() {
        return this.heartRateUnitTime;
    }

    @NotNull
    public final String getLaunchSleep() {
        return this.launchSleep;
    }

    public final boolean getNeedBloodOxygenUpdate() {
        return this.needBloodOxygenUpdate;
    }

    public final boolean getNeedHeartUpdateUpdate() {
        return this.needHeartUpdateUpdate;
    }

    public final boolean getNeedLunchSleepUpdate() {
        return this.needLunchSleepUpdate;
    }

    public final boolean getNeedSleepUpdate() {
        return this.needSleepUpdate;
    }

    public final boolean getNeedStepUpdate() {
        return this.needStepUpdate;
    }

    @NotNull
    public final String getSleep() {
        return this.sleep;
    }

    public final int getStep() {
        return this.step;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v23, types: [int] */
    /* JADX WARN: Type inference failed for: r1v25, types: [int] */
    /* JADX WARN: Type inference failed for: r1v27, types: [int] */
    /* JADX WARN: Type inference failed for: r1v29, types: [int] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((this.dateStr.hashCode() * 31) + Integer.hashCode(this.step)) * 31) + Integer.hashCode(this.calories)) * 31) + Integer.hashCode(this.distance)) * 31) + Integer.hashCode(this.heartRate)) * 31) + Integer.hashCode(this.heartRateType)) * 31) + Integer.hashCode(this.heartRateUnitTime)) * 31) + Integer.hashCode(this.bloodOxygen)) * 31) + Integer.hashCode(this.bloodOxygenType)) * 31) + Integer.hashCode(this.bloodOxygenUnitTime)) * 31) + this.sleep.hashCode()) * 31) + this.launchSleep.hashCode()) * 31;
        boolean z = this.needStepUpdate;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.needSleepUpdate;
        ?? r12 = z2;
        if (z2) {
            r12 = 1;
        }
        int i2 = (i + r12) * 31;
        boolean z3 = this.needLunchSleepUpdate;
        ?? r13 = z3;
        if (z3) {
            r13 = 1;
        }
        int i3 = (i2 + r13) * 31;
        boolean z4 = this.needHeartUpdateUpdate;
        ?? r14 = z4;
        if (z4) {
            r14 = 1;
        }
        int i4 = (i3 + r14) * 31;
        boolean z5 = this.needBloodOxygenUpdate;
        return i4 + (z5 ? 1 : z5);
    }

    public final void setBloodOxygen(int i) {
        this.bloodOxygen = i;
    }

    public final void setBloodOxygenType(int i) {
        this.bloodOxygenType = i;
    }

    public final void setBloodOxygenUnitTime(int i) {
        this.bloodOxygenUnitTime = i;
    }

    public final void setCalories(int i) {
        this.calories = i;
    }

    public final void setDateStr(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.dateStr = str;
    }

    public final void setDistance(int i) {
        this.distance = i;
    }

    public final void setHeartRate(int i) {
        this.heartRate = i;
    }

    public final void setHeartRateType(int i) {
        this.heartRateType = i;
    }

    public final void setHeartRateUnitTime(int i) {
        this.heartRateUnitTime = i;
    }

    public final void setLaunchSleep(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.launchSleep = str;
    }

    public final void setNeedBloodOxygenUpdate(boolean z) {
        this.needBloodOxygenUpdate = z;
    }

    public final void setNeedHeartUpdateUpdate(boolean z) {
        this.needHeartUpdateUpdate = z;
    }

    public final void setNeedLunchSleepUpdate(boolean z) {
        this.needLunchSleepUpdate = z;
    }

    public final void setNeedSleepUpdate(boolean z) {
        this.needSleepUpdate = z;
    }

    public final void setNeedStepUpdate(boolean z) {
        this.needStepUpdate = z;
    }

    public final void setSleep(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sleep = str;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    @NotNull
    public String toString() {
        return "HealthMergeData(dateStr=" + this.dateStr + ", step=" + this.step + ", calories=" + this.calories + ", distance=" + this.distance + ", heartRate=" + this.heartRate + ", heartRateType=" + this.heartRateType + ", heartRateUnitTime=" + this.heartRateUnitTime + ", bloodOxygen=" + this.bloodOxygen + ", bloodOxygenType=" + this.bloodOxygenType + ", bloodOxygenUnitTime=" + this.bloodOxygenUnitTime + ", sleep=" + this.sleep + ", launchSleep=" + this.launchSleep + ", needStepUpdate=" + this.needStepUpdate + ", needSleepUpdate=" + this.needSleepUpdate + ", needLunchSleepUpdate=" + this.needLunchSleepUpdate + ", needHeartUpdateUpdate=" + this.needHeartUpdateUpdate + ", needBloodOxygenUpdate=" + this.needBloodOxygenUpdate + ")";
    }

    public HealthMergeData(@NotNull String dateStr, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, @NotNull String sleep, @NotNull String launchSleep, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        Intrinsics.checkNotNullParameter(sleep, "sleep");
        Intrinsics.checkNotNullParameter(launchSleep, "launchSleep");
        this.dateStr = dateStr;
        this.step = i;
        this.calories = i2;
        this.distance = i3;
        this.heartRate = i4;
        this.heartRateType = i5;
        this.heartRateUnitTime = i6;
        this.bloodOxygen = i7;
        this.bloodOxygenType = i8;
        this.bloodOxygenUnitTime = i9;
        this.sleep = sleep;
        this.launchSleep = launchSleep;
        this.needStepUpdate = z;
        this.needSleepUpdate = z2;
        this.needLunchSleepUpdate = z3;
        this.needHeartUpdateUpdate = z4;
        this.needBloodOxygenUpdate = z5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HealthMergeData(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String y_m_d;
        if ((i10 & 1) != 0) {
            y_m_d = new DateUtil().getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        } else {
            y_m_d = str;
        }
        this(y_m_d, (i10 & 2) != 0 ? 0 : i, (i10 & 4) != 0 ? 0 : i2, (i10 & 8) != 0 ? 0 : i3, (i10 & 16) != 0 ? 0 : i4, (i10 & 32) != 0 ? 0 : i5, (i10 & 64) != 0 ? 0 : i6, (i10 & 128) != 0 ? 0 : i7, (i10 & 256) != 0 ? 0 : i8, (i10 & 512) != 0 ? 0 : i9, (i10 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? "" : str2, (i10 & EqConstants.CodeIndex.GAMING_MODE_EQ) == 0 ? str3 : "", (i10 & 4096) != 0 ? false : z, (i10 & 8192) != 0 ? false : z2, (i10 & 16384) != 0 ? false : z3, (i10 & 32768) != 0 ? false : z4, (i10 & ArrayPool.STANDARD_BUFFER_SIZE_BYTES) != 0 ? false : z5);
    }
}
