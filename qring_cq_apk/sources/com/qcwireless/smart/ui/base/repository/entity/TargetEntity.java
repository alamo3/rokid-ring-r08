package com.qcwireless.smart.ui.base.repository.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Entity(primaryKeys = {"device_address"}, tableName = "target_entity")
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u0000 62\u00020\u0001:\u00016BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0007HÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\t\u0010,\u001a\u00020\u0007HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003Jc\u00100\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u0005HÆ\u0001J\u0013\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u00020\u0005HÖ\u0001J\t\u00105\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u001e\"\u0004\b\"\u0010 R\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 ¨\u00067"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "", "deviceAddress", "", "goalSteps", "", "goalCalorie", "", "goalDistance", "goalSportTime", "goalSleepTime", "sleepStart", "sleepEnd", "sleepDuration", "(Ljava/lang/String;IFFFFIII)V", "getDeviceAddress", "()Ljava/lang/String;", "setDeviceAddress", "(Ljava/lang/String;)V", "getGoalCalorie", "()F", "setGoalCalorie", "(F)V", "getGoalDistance", "setGoalDistance", "getGoalSleepTime", "setGoalSleepTime", "getGoalSportTime", "setGoalSportTime", "getGoalSteps", "()I", "setGoalSteps", "(I)V", "getSleepDuration", "setSleepDuration", "getSleepEnd", "setSleepEnd", "getSleepStart", "setSleepStart", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class TargetEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @ColumnInfo(name = "device_address")
    @NotNull
    private String deviceAddress;

    @ColumnInfo(name = "goal_calorie")
    private float goalCalorie;

    @ColumnInfo(name = "goal_distance")
    private float goalDistance;

    @ColumnInfo(name = "goal_sleep_time")
    private float goalSleepTime;

    @ColumnInfo(name = "goal_sport_time")
    private float goalSportTime;

    @ColumnInfo(name = "goal_steps")
    private int goalSteps;

    @ColumnInfo(name = "sleepDuration")
    private int sleepDuration;

    @ColumnInfo(name = "sleep_end")
    private int sleepEnd;

    @ColumnInfo(name = "sleep_start")
    private int sleepStart;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity$Companion;", "", "()V", "getDeFault", "Lcom/qcwireless/smart/ui/base/repository/entity/TargetEntity;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TargetEntity getDeFault() {
            return new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), 10000, 200.0f, 5.0f, 1.5f, 8.0f, 1320, 540, 660);
        }

        private Companion() {
        }
    }

    public TargetEntity(@NotNull String deviceAddress, int i, float f, float f2, float f3, float f4, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        this.deviceAddress = deviceAddress;
        this.goalSteps = i;
        this.goalCalorie = f;
        this.goalDistance = f2;
        this.goalSportTime = f3;
        this.goalSleepTime = f4;
        this.sleepStart = i2;
        this.sleepEnd = i3;
        this.sleepDuration = i4;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getGoalSteps() {
        return this.goalSteps;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getGoalCalorie() {
        return this.goalCalorie;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getGoalDistance() {
        return this.goalDistance;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getGoalSportTime() {
        return this.goalSportTime;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getGoalSleepTime() {
        return this.goalSleepTime;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getSleepStart() {
        return this.sleepStart;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSleepEnd() {
        return this.sleepEnd;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSleepDuration() {
        return this.sleepDuration;
    }

    @NotNull
    public final TargetEntity copy(@NotNull String deviceAddress, int goalSteps, float goalCalorie, float goalDistance, float goalSportTime, float goalSleepTime, int sleepStart, int sleepEnd, int sleepDuration) {
        Intrinsics.checkNotNullParameter(deviceAddress, "deviceAddress");
        return new TargetEntity(deviceAddress, goalSteps, goalCalorie, goalDistance, goalSportTime, goalSleepTime, sleepStart, sleepEnd, sleepDuration);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TargetEntity)) {
            return false;
        }
        TargetEntity targetEntity = (TargetEntity) other;
        return Intrinsics.areEqual(this.deviceAddress, targetEntity.deviceAddress) && this.goalSteps == targetEntity.goalSteps && Float.compare(this.goalCalorie, targetEntity.goalCalorie) == 0 && Float.compare(this.goalDistance, targetEntity.goalDistance) == 0 && Float.compare(this.goalSportTime, targetEntity.goalSportTime) == 0 && Float.compare(this.goalSleepTime, targetEntity.goalSleepTime) == 0 && this.sleepStart == targetEntity.sleepStart && this.sleepEnd == targetEntity.sleepEnd && this.sleepDuration == targetEntity.sleepDuration;
    }

    @NotNull
    public final String getDeviceAddress() {
        return this.deviceAddress;
    }

    public final float getGoalCalorie() {
        return this.goalCalorie;
    }

    public final float getGoalDistance() {
        return this.goalDistance;
    }

    public final float getGoalSleepTime() {
        return this.goalSleepTime;
    }

    public final float getGoalSportTime() {
        return this.goalSportTime;
    }

    public final int getGoalSteps() {
        return this.goalSteps;
    }

    public final int getSleepDuration() {
        return this.sleepDuration;
    }

    public final int getSleepEnd() {
        return this.sleepEnd;
    }

    public final int getSleepStart() {
        return this.sleepStart;
    }

    public int hashCode() {
        return (((((((((((((((this.deviceAddress.hashCode() * 31) + Integer.hashCode(this.goalSteps)) * 31) + Float.hashCode(this.goalCalorie)) * 31) + Float.hashCode(this.goalDistance)) * 31) + Float.hashCode(this.goalSportTime)) * 31) + Float.hashCode(this.goalSleepTime)) * 31) + Integer.hashCode(this.sleepStart)) * 31) + Integer.hashCode(this.sleepEnd)) * 31) + Integer.hashCode(this.sleepDuration);
    }

    public final void setDeviceAddress(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.deviceAddress = str;
    }

    public final void setGoalCalorie(float f) {
        this.goalCalorie = f;
    }

    public final void setGoalDistance(float f) {
        this.goalDistance = f;
    }

    public final void setGoalSleepTime(float f) {
        this.goalSleepTime = f;
    }

    public final void setGoalSportTime(float f) {
        this.goalSportTime = f;
    }

    public final void setGoalSteps(int i) {
        this.goalSteps = i;
    }

    public final void setSleepDuration(int i) {
        this.sleepDuration = i;
    }

    public final void setSleepEnd(int i) {
        this.sleepEnd = i;
    }

    public final void setSleepStart(int i) {
        this.sleepStart = i;
    }

    @NotNull
    public String toString() {
        return "TargetEntity(deviceAddress=" + this.deviceAddress + ", goalSteps=" + this.goalSteps + ", goalCalorie=" + this.goalCalorie + ", goalDistance=" + this.goalDistance + ", goalSportTime=" + this.goalSportTime + ", goalSleepTime=" + this.goalSleepTime + ", sleepStart=" + this.sleepStart + ", sleepEnd=" + this.sleepEnd + ", sleepDuration=" + this.sleepDuration + ")";
    }
}
