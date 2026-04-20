package androidx.health.connect.client.records;

import androidx.health.connect.client.units.Mass;
import androidx.health.connect.client.units.Power;
import androidx.health.connect.client.units.Velocity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b&\u0018\u00002\u00020\u0001:\b\u0003\u0004\u0005\u0006\u0007\b\t\nB\u0007\b\u0000¢\u0006\u0002\u0010\u0002¨\u0006\u000b"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "", "()V", "AmrapTarget", "CadenceTarget", "HeartRateTarget", "PowerTarget", "RateOfPerceivedExertionTarget", "SpeedTarget", "UnknownTarget", "WeightTarget", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class ExercisePerformanceTarget {

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$AmrapTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "()V", "toString", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AmrapTarget extends ExercisePerformanceTarget {
        public static final AmrapTarget a = new AmrapTarget();

        private AmrapTarget() {
        }

        @NotNull
        public String toString() {
            return "AmrapTarget()";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$CadenceTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "", "minCadence", "maxCadence", "<init>", "(DD)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "D", "getMinCadence", "()D", "b", "getMaxCadence", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class CadenceTarget extends ExercisePerformanceTarget {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final double minCadence;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final double maxCadence;

        public CadenceTarget(double d, double d2) {
            this.minCadence = d;
            this.maxCadence = d2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CadenceTarget)) {
                return false;
            }
            CadenceTarget cadenceTarget = (CadenceTarget) other;
            return this.minCadence == cadenceTarget.minCadence && this.maxCadence == cadenceTarget.maxCadence;
        }

        public final double getMaxCadence() {
            return this.maxCadence;
        }

        public final double getMinCadence() {
            return this.minCadence;
        }

        public int hashCode() {
            return (Double.hashCode(this.minCadence) * 31) + Double.hashCode(this.maxCadence);
        }

        @NotNull
        public String toString() {
            return "CadenceTarget(minCadence=" + this.minCadence + ", maxCadence=" + this.maxCadence + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$HeartRateTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "", "minHeartRate", "maxHeartRate", "<init>", "(DD)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "D", "getMinHeartRate", "()D", "b", "getMaxHeartRate", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class HeartRateTarget extends ExercisePerformanceTarget {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final double minHeartRate;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final double maxHeartRate;

        public HeartRateTarget(double d, double d2) {
            this.minHeartRate = d;
            this.maxHeartRate = d2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeartRateTarget)) {
                return false;
            }
            HeartRateTarget heartRateTarget = (HeartRateTarget) other;
            return this.minHeartRate == heartRateTarget.minHeartRate && this.maxHeartRate == heartRateTarget.maxHeartRate;
        }

        public final double getMaxHeartRate() {
            return this.maxHeartRate;
        }

        public final double getMinHeartRate() {
            return this.minHeartRate;
        }

        public int hashCode() {
            return (Double.hashCode(this.minHeartRate) * 31) + Double.hashCode(this.maxHeartRate);
        }

        @NotNull
        public String toString() {
            return "HeartRateTarget(minHeartRate=" + this.minHeartRate + ", maxHeartRate=" + this.maxHeartRate + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$PowerTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "Landroidx/health/connect/client/units/Power;", "minPower", "maxPower", "<init>", "(Landroidx/health/connect/client/units/Power;Landroidx/health/connect/client/units/Power;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/units/Power;", "getMinPower", "()Landroidx/health/connect/client/units/Power;", "b", "getMaxPower", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class PowerTarget extends ExercisePerformanceTarget {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Power minPower;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Power maxPower;

        public PowerTarget(@NotNull Power minPower, @NotNull Power maxPower) {
            Intrinsics.checkNotNullParameter(minPower, "minPower");
            Intrinsics.checkNotNullParameter(maxPower, "maxPower");
            this.minPower = minPower;
            this.maxPower = maxPower;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PowerTarget)) {
                return false;
            }
            PowerTarget powerTarget = (PowerTarget) other;
            return Intrinsics.areEqual(this.minPower, powerTarget.minPower) && Intrinsics.areEqual(this.maxPower, powerTarget.maxPower);
        }

        @NotNull
        public final Power getMaxPower() {
            return this.maxPower;
        }

        @NotNull
        public final Power getMinPower() {
            return this.minPower;
        }

        public int hashCode() {
            return (this.minPower.hashCode() * 31) + this.maxPower.hashCode();
        }

        @NotNull
        public String toString() {
            return "PowerTarget(minPower=" + this.minPower + ", maxPower=" + this.maxPower + ')';
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\f¨\u0006\u0013"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$RateOfPerceivedExertionTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "", "rpe", "<init>", "(I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "I", "getRpe", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nExercisePerformanceTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExercisePerformanceTarget.kt\nandroidx/health/connect/client/records/ExercisePerformanceTarget$RateOfPerceivedExertionTarget\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,213:1\n1#2:214\n*E\n"})
    public static final class RateOfPerceivedExertionTarget extends ExercisePerformanceTarget {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int rpe;

        public RateOfPerceivedExertionTarget(int i) {
            this.rpe = i;
            if (i < 0 || i >= 11) {
                throw new IllegalArgumentException("RPE value must be between 0 and 10, inclusive.");
            }
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof RateOfPerceivedExertionTarget) && this.rpe == ((RateOfPerceivedExertionTarget) other).rpe;
        }

        public final int getRpe() {
            return this.rpe;
        }

        public int hashCode() {
            return Integer.hashCode(this.rpe);
        }

        @NotNull
        public String toString() {
            return "RateOfPerceivedExertionTarget(rpe=" + this.rpe + ')';
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$SpeedTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "Landroidx/health/connect/client/units/Velocity;", "minSpeed", "maxSpeed", "<init>", "(Landroidx/health/connect/client/units/Velocity;Landroidx/health/connect/client/units/Velocity;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/units/Velocity;", "getMinSpeed", "()Landroidx/health/connect/client/units/Velocity;", "b", "getMaxSpeed", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class SpeedTarget extends ExercisePerformanceTarget {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Velocity minSpeed;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Velocity maxSpeed;

        public SpeedTarget(@NotNull Velocity minSpeed, @NotNull Velocity maxSpeed) {
            Intrinsics.checkNotNullParameter(minSpeed, "minSpeed");
            Intrinsics.checkNotNullParameter(maxSpeed, "maxSpeed");
            this.minSpeed = minSpeed;
            this.maxSpeed = maxSpeed;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpeedTarget)) {
                return false;
            }
            SpeedTarget speedTarget = (SpeedTarget) other;
            return Intrinsics.areEqual(this.minSpeed, speedTarget.minSpeed) && Intrinsics.areEqual(this.maxSpeed, speedTarget.maxSpeed);
        }

        @NotNull
        public final Velocity getMaxSpeed() {
            return this.maxSpeed;
        }

        @NotNull
        public final Velocity getMinSpeed() {
            return this.minSpeed;
        }

        public int hashCode() {
            return (this.minSpeed.hashCode() * 31) + this.maxSpeed.hashCode();
        }

        @NotNull
        public String toString() {
            return "SpeedTarget(minSpeed=" + this.minSpeed + ", maxSpeed=" + this.maxSpeed + ')';
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$UnknownTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "()V", "toString", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class UnknownTarget extends ExercisePerformanceTarget {
        public static final UnknownTarget a = new UnknownTarget();

        private UnknownTarget() {
        }

        @NotNull
        public String toString() {
            return "UnknownTarget()";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/health/connect/client/records/ExercisePerformanceTarget$WeightTarget;", "Landroidx/health/connect/client/records/ExercisePerformanceTarget;", "Landroidx/health/connect/client/units/Mass;", "mass", "<init>", "(Landroidx/health/connect/client/units/Mass;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/health/connect/client/units/Mass;", "getMass", "()Landroidx/health/connect/client/units/Mass;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class WeightTarget extends ExercisePerformanceTarget {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Mass mass;

        public WeightTarget(@NotNull Mass mass) {
            Intrinsics.checkNotNullParameter(mass, "mass");
            this.mass = mass;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other instanceof WeightTarget) {
                return Intrinsics.areEqual(this.mass, ((WeightTarget) other).mass);
            }
            return false;
        }

        @NotNull
        public final Mass getMass() {
            return this.mass;
        }

        public int hashCode() {
            return this.mass.hashCode();
        }

        @NotNull
        public String toString() {
            return "WeightTarget(mass=" + this.mass + ')';
        }
    }
}
