package androidx.health.connect.client.impl.platform.aggregate;

import android.health.connect.datatypes.AggregationType;
import android.os.ext.SdkExtensions;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord;
import androidx.health.connect.client.records.BasalMetabolicRateRecord;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.DistanceRecord;
import androidx.health.connect.client.records.ElevationGainedRecord;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import androidx.health.connect.client.records.FloorsClimbedRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.HeightRecord;
import androidx.health.connect.client.records.HydrationRecord;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.records.PowerRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import androidx.health.connect.client.records.SkinTemperatureRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.WeightRecord;
import androidx.health.connect.client.records.WheelchairPushesRecord;
import androidx.health.connect.client.units.Energy;
import androidx.health.connect.client.units.Length;
import androidx.health.connect.client.units.Mass;
import androidx.health.connect.client.units.Power;
import androidx.health.connect.client.units.Pressure;
import androidx.health.connect.client.units.TemperatureDelta;
import androidx.health.connect.client.units.Velocity;
import androidx.health.connect.client.units.Volume;
import java.time.Duration;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\":\u0010\b\u001a(\u0012$\u0012\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00030\u00030\u00040\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007\"2\u0010\u000e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"2\u0010\u0013\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"2\u0010\u0018\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u000b\u001a\u0004\b\u0017\u0010\r\"2\u0010\u001d\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000b\u001a\u0004\b\u001c\u0010\r\"2\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001f\u0010\r\"2\u0010%\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b$\u0010\r\"/\u0010(\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u00040\t8\u0006¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b'\u0010\r\"2\u0010-\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020)0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010\u000b\u001a\u0004\b,\u0010\r\"6\u00103\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020.0\u0002\u0012\u000e\u0012\f\u0012\b\u0012\u00060/j\u0002`00\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010\u000b\u001a\u0004\b2\u0010\r\"0\u00107\u001a\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u0002040\u0002\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\t8\u0000X\u0081\u0004¢\u0006\f\n\u0004\b5\u0010\u000b\u001a\u0004\b6\u0010\r\"6\u0010=\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u0002080\u0002\u0012\u000e\u0012\f\u0012\b\u0012\u000609j\u0002`:0\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u0010\u000b\u001a\u0004\b<\u0010\r\"2\u0010B\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020>0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0\u00040\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010\u000b\u001a\u0004\bA\u0010\r¨\u0006C"}, d2 = {"", "Lkotlin/Pair;", "Landroidx/health/connect/client/aggregate/AggregateMetric;", "", "Landroid/health/connect/datatypes/AggregationType;", "kotlin.jvm.PlatformType", "a", "[Lkotlin/Pair;", "DOUBLE_AGGREGATION_METRIC_TYPE_SDK_EXT_10_PAIRS", "", "b", "Ljava/util/Map;", "getDOUBLE_AGGREGATION_METRIC_TYPE_MAP", "()Ljava/util/Map;", "DOUBLE_AGGREGATION_METRIC_TYPE_MAP", "Ljava/time/Duration;", "", "c", "getDURATION_AGGREGATION_METRIC_TYPE_MAP", "DURATION_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Energy;", "Landroid/health/connect/datatypes/units/Energy;", "d", "getENERGY_AGGREGATION_METRIC_TYPE_MAP", "ENERGY_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Length;", "Landroid/health/connect/datatypes/units/Length;", "e", "getLENGTH_AGGREGATION_METRIC_TYPE_MAP", "LENGTH_AGGREGATION_METRIC_TYPE_MAP", "f", "getLONG_AGGREGATION_METRIC_TYPE_MAP", "LONG_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Mass;", "Landroid/health/connect/datatypes/units/Mass;", "g", "getGRAMS_AGGREGATION_METRIC_TYPE_MAP", "GRAMS_AGGREGATION_METRIC_TYPE_MAP", "h", "getKILOGRAMS_AGGREGATION_METRIC_TYPE_MAP", "KILOGRAMS_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Power;", "Landroid/health/connect/datatypes/units/Power;", "i", "getPOWER_AGGREGATION_METRIC_TYPE_MAP", "POWER_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Pressure;", "Landroid/health/connect/datatypes/units/Pressure;", "Landroidx/health/connect/client/impl/platform/records/PlatformPressure;", "j", "getPRESSURE_AGGREGATION_METRIC_TYPE_MAP", "PRESSURE_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/TemperatureDelta;", "k", "getTEMPERATURE_DELTA_METRIC_TYPE_MAP", "TEMPERATURE_DELTA_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Velocity;", "Landroid/health/connect/datatypes/units/Velocity;", "Landroidx/health/connect/client/impl/platform/records/PlatformVelocity;", "l", "getVELOCITY_AGGREGATION_METRIC_TYPE_MAP", "VELOCITY_AGGREGATION_METRIC_TYPE_MAP", "Landroidx/health/connect/client/units/Volume;", "Landroid/health/connect/datatypes/units/Volume;", "m", "getVOLUME_AGGREGATION_METRIC_TYPE_MAP", "VOLUME_AGGREGATION_METRIC_TYPE_MAP", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class AggregationMappingsKt {
    public static final Pair[] a;
    public static final Map b;
    public static final Map c;
    public static final Map d;
    public static final Map e;
    public static final Map f;
    public static final Map g;
    public static final Map h;
    public static final Map i;
    public static final Map j;
    public static final Map k;
    public static final Map l;
    public static final Map m;

    static {
        Pair[] pairArr = SdkExtensions.getExtensionVersion(34) >= 10 ? new Pair[]{TuplesKt.to(CyclingPedalingCadenceRecord.i, android.health.connect.datatypes.CyclingPedalingCadenceRecord.RPM_AVG), TuplesKt.to(CyclingPedalingCadenceRecord.k, android.health.connect.datatypes.CyclingPedalingCadenceRecord.RPM_MAX), TuplesKt.to(CyclingPedalingCadenceRecord.j, android.health.connect.datatypes.CyclingPedalingCadenceRecord.RPM_MIN), TuplesKt.to(StepsCadenceRecord.h, android.health.connect.datatypes.StepsCadenceRecord.STEPS_CADENCE_RATE_AVG), TuplesKt.to(StepsCadenceRecord.j, android.health.connect.datatypes.StepsCadenceRecord.STEPS_CADENCE_RATE_MAX), TuplesKt.to(StepsCadenceRecord.i, android.health.connect.datatypes.StepsCadenceRecord.STEPS_CADENCE_RATE_MIN)} : new Pair[0];
        a = pairArr;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(TuplesKt.to(FloorsClimbedRecord.h, android.health.connect.datatypes.FloorsClimbedRecord.FLOORS_CLIMBED_TOTAL));
        spreadBuilder.addSpread(pairArr);
        b = MapsKt.mapOf((Pair[]) spreadBuilder.toArray(new Pair[spreadBuilder.size()]));
        c = MapsKt.mapOf(TuplesKt.to(ExerciseSessionRecord.n, android.health.connect.datatypes.ExerciseSessionRecord.EXERCISE_DURATION_TOTAL), TuplesKt.to(SleepSessionRecord.j, android.health.connect.datatypes.SleepSessionRecord.SLEEP_DURATION_TOTAL));
        d = MapsKt.mapOf(TuplesKt.to(ActiveCaloriesBurnedRecord.i, android.health.connect.datatypes.ActiveCaloriesBurnedRecord.ACTIVE_CALORIES_TOTAL), TuplesKt.to(BasalMetabolicRateRecord.g, android.health.connect.datatypes.BasalMetabolicRateRecord.BASAL_CALORIES_TOTAL), TuplesKt.to(NutritionRecord.g0, android.health.connect.datatypes.NutritionRecord.ENERGY_TOTAL), TuplesKt.to(NutritionRecord.h0, android.health.connect.datatypes.NutritionRecord.ENERGY_FROM_FAT_TOTAL), TuplesKt.to(TotalCaloriesBurnedRecord.i, android.health.connect.datatypes.TotalCaloriesBurnedRecord.ENERGY_TOTAL));
        e = MapsKt.mapOf(TuplesKt.to(DistanceRecord.i, android.health.connect.datatypes.DistanceRecord.DISTANCE_TOTAL), TuplesKt.to(ElevationGainedRecord.j, android.health.connect.datatypes.ElevationGainedRecord.ELEVATION_GAINED_TOTAL), TuplesKt.to(HeightRecord.g, android.health.connect.datatypes.HeightRecord.HEIGHT_AVG), TuplesKt.to(HeightRecord.h, android.health.connect.datatypes.HeightRecord.HEIGHT_MIN), TuplesKt.to(HeightRecord.i, android.health.connect.datatypes.HeightRecord.HEIGHT_MAX));
        f = MapsKt.mapOf(TuplesKt.to(HeartRateRecord.h, android.health.connect.datatypes.HeartRateRecord.BPM_AVG), TuplesKt.to(HeartRateRecord.i, android.health.connect.datatypes.HeartRateRecord.BPM_MIN), TuplesKt.to(HeartRateRecord.j, android.health.connect.datatypes.HeartRateRecord.BPM_MAX), TuplesKt.to(HeartRateRecord.k, android.health.connect.datatypes.HeartRateRecord.HEART_MEASUREMENTS_COUNT), TuplesKt.to(RestingHeartRateRecord.f, android.health.connect.datatypes.RestingHeartRateRecord.BPM_AVG), TuplesKt.to(RestingHeartRateRecord.g, android.health.connect.datatypes.RestingHeartRateRecord.BPM_MIN), TuplesKt.to(RestingHeartRateRecord.h, android.health.connect.datatypes.RestingHeartRateRecord.BPM_MAX), TuplesKt.to(StepsRecord.h, android.health.connect.datatypes.StepsRecord.STEPS_COUNT_TOTAL), TuplesKt.to(WheelchairPushesRecord.h, android.health.connect.datatypes.WheelchairPushesRecord.WHEEL_CHAIR_PUSHES_COUNT_TOTAL));
        SpreadBuilder spreadBuilder2 = new SpreadBuilder(40);
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.d0, android.health.connect.datatypes.NutritionRecord.BIOTIN_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.e0, android.health.connect.datatypes.NutritionRecord.CAFFEINE_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.f0, android.health.connect.datatypes.NutritionRecord.CALCIUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.i0, android.health.connect.datatypes.NutritionRecord.CHLORIDE_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.j0, android.health.connect.datatypes.NutritionRecord.CHOLESTEROL_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.k0, android.health.connect.datatypes.NutritionRecord.CHROMIUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.l0, android.health.connect.datatypes.NutritionRecord.COPPER_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.m0, android.health.connect.datatypes.NutritionRecord.DIETARY_FIBER_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.n0, android.health.connect.datatypes.NutritionRecord.FOLATE_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.o0, android.health.connect.datatypes.NutritionRecord.FOLIC_ACID_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.p0, android.health.connect.datatypes.NutritionRecord.IODINE_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.q0, android.health.connect.datatypes.NutritionRecord.IRON_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.r0, android.health.connect.datatypes.NutritionRecord.MAGNESIUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.s0, android.health.connect.datatypes.NutritionRecord.MANGANESE_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.t0, android.health.connect.datatypes.NutritionRecord.MOLYBDENUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.u0, android.health.connect.datatypes.NutritionRecord.MONOUNSATURATED_FAT_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.v0, android.health.connect.datatypes.NutritionRecord.NIACIN_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.w0, android.health.connect.datatypes.NutritionRecord.PANTOTHENIC_ACID_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.x0, android.health.connect.datatypes.NutritionRecord.PHOSPHORUS_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.y0, android.health.connect.datatypes.NutritionRecord.POLYUNSATURATED_FAT_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.z0, android.health.connect.datatypes.NutritionRecord.POTASSIUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.A0, android.health.connect.datatypes.NutritionRecord.PROTEIN_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.B0, android.health.connect.datatypes.NutritionRecord.RIBOFLAVIN_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.C0, android.health.connect.datatypes.NutritionRecord.SATURATED_FAT_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.D0, android.health.connect.datatypes.NutritionRecord.SELENIUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.E0, android.health.connect.datatypes.NutritionRecord.SODIUM_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.F0, android.health.connect.datatypes.NutritionRecord.SUGAR_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.G0, android.health.connect.datatypes.NutritionRecord.THIAMIN_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.H0, android.health.connect.datatypes.NutritionRecord.TOTAL_CARBOHYDRATE_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.I0, android.health.connect.datatypes.NutritionRecord.TOTAL_FAT_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.K0, android.health.connect.datatypes.NutritionRecord.UNSATURATED_FAT_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.L0, android.health.connect.datatypes.NutritionRecord.VITAMIN_A_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.M0, android.health.connect.datatypes.NutritionRecord.VITAMIN_B12_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.N0, android.health.connect.datatypes.NutritionRecord.VITAMIN_B6_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.O0, android.health.connect.datatypes.NutritionRecord.VITAMIN_C_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.P0, android.health.connect.datatypes.NutritionRecord.VITAMIN_D_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.Q0, android.health.connect.datatypes.NutritionRecord.VITAMIN_E_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.R0, android.health.connect.datatypes.NutritionRecord.VITAMIN_K_TOTAL));
        spreadBuilder2.add(TuplesKt.to(NutritionRecord.S0, android.health.connect.datatypes.NutritionRecord.ZINC_TOTAL));
        spreadBuilder2.addSpread(SdkExtensions.getExtensionVersion(34) >= 10 ? new Pair[]{TuplesKt.to(NutritionRecord.J0, android.health.connect.datatypes.NutritionRecord.TRANS_FAT_TOTAL)} : new Pair[0]);
        g = MapsKt.mapOf((Pair[]) spreadBuilder2.toArray(new Pair[spreadBuilder2.size()]));
        h = MapsKt.mapOf(TuplesKt.to(WeightRecord.g, android.health.connect.datatypes.WeightRecord.WEIGHT_AVG), TuplesKt.to(WeightRecord.h, android.health.connect.datatypes.WeightRecord.WEIGHT_MIN), TuplesKt.to(WeightRecord.i, android.health.connect.datatypes.WeightRecord.WEIGHT_MAX));
        i = MapsKt.mapOf(TuplesKt.to(PowerRecord.i, android.health.connect.datatypes.PowerRecord.POWER_AVG), TuplesKt.to(PowerRecord.k, android.health.connect.datatypes.PowerRecord.POWER_MAX), TuplesKt.to(PowerRecord.j, android.health.connect.datatypes.PowerRecord.POWER_MIN));
        j = MapsKt.toMap(SdkExtensions.getExtensionVersion(34) >= 10 ? new Pair[]{TuplesKt.to(BloodPressureRecord.t, android.health.connect.datatypes.BloodPressureRecord.DIASTOLIC_AVG), TuplesKt.to(BloodPressureRecord.v, android.health.connect.datatypes.BloodPressureRecord.DIASTOLIC_MAX), TuplesKt.to(BloodPressureRecord.u, android.health.connect.datatypes.BloodPressureRecord.DIASTOLIC_MIN), TuplesKt.to(BloodPressureRecord.q, android.health.connect.datatypes.BloodPressureRecord.SYSTOLIC_AVG), TuplesKt.to(BloodPressureRecord.s, android.health.connect.datatypes.BloodPressureRecord.SYSTOLIC_MAX), TuplesKt.to(BloodPressureRecord.r, android.health.connect.datatypes.BloodPressureRecord.SYSTOLIC_MIN)} : new Pair[0]);
        k = MapsKt.toMap(SdkExtensions.getExtensionVersion(34) >= 13 ? new Pair[]{TuplesKt.to(SkinTemperatureRecord.l, android.health.connect.datatypes.SkinTemperatureRecord.SKIN_TEMPERATURE_DELTA_AVG), TuplesKt.to(SkinTemperatureRecord.n, android.health.connect.datatypes.SkinTemperatureRecord.SKIN_TEMPERATURE_DELTA_MAX), TuplesKt.to(SkinTemperatureRecord.m, android.health.connect.datatypes.SkinTemperatureRecord.SKIN_TEMPERATURE_DELTA_MIN)} : new Pair[0]);
        l = MapsKt.toMap(SdkExtensions.getExtensionVersion(34) >= 10 ? new Pair[]{TuplesKt.to(SpeedRecord.i, android.health.connect.datatypes.SpeedRecord.SPEED_AVG), TuplesKt.to(SpeedRecord.k, android.health.connect.datatypes.SpeedRecord.SPEED_MAX), TuplesKt.to(SpeedRecord.j, android.health.connect.datatypes.SpeedRecord.SPEED_MIN)} : new Pair[0]);
        m = MapsKt.mapOf(TuplesKt.to(HydrationRecord.i, android.health.connect.datatypes.HydrationRecord.VOLUME_TOTAL));
    }

    @NotNull
    public static final Map<AggregateMetric<Double>, AggregationType<Double>> getDOUBLE_AGGREGATION_METRIC_TYPE_MAP() {
        return b;
    }

    @NotNull
    public static final Map<AggregateMetric<Duration>, AggregationType<Long>> getDURATION_AGGREGATION_METRIC_TYPE_MAP() {
        return c;
    }

    @NotNull
    public static final Map<AggregateMetric<Energy>, AggregationType<android.health.connect.datatypes.units.Energy>> getENERGY_AGGREGATION_METRIC_TYPE_MAP() {
        return d;
    }

    @NotNull
    public static final Map<AggregateMetric<Mass>, AggregationType<android.health.connect.datatypes.units.Mass>> getGRAMS_AGGREGATION_METRIC_TYPE_MAP() {
        return g;
    }

    @NotNull
    public static final Map<AggregateMetric<Mass>, AggregationType<android.health.connect.datatypes.units.Mass>> getKILOGRAMS_AGGREGATION_METRIC_TYPE_MAP() {
        return h;
    }

    @NotNull
    public static final Map<AggregateMetric<Length>, AggregationType<android.health.connect.datatypes.units.Length>> getLENGTH_AGGREGATION_METRIC_TYPE_MAP() {
        return e;
    }

    @NotNull
    public static final Map<AggregateMetric<Long>, AggregationType<Long>> getLONG_AGGREGATION_METRIC_TYPE_MAP() {
        return f;
    }

    @NotNull
    public static final Map<AggregateMetric<Power>, AggregationType<android.health.connect.datatypes.units.Power>> getPOWER_AGGREGATION_METRIC_TYPE_MAP() {
        return i;
    }

    @NotNull
    public static final Map<AggregateMetric<Pressure>, AggregationType<android.health.connect.datatypes.units.Pressure>> getPRESSURE_AGGREGATION_METRIC_TYPE_MAP() {
        return j;
    }

    @NotNull
    public static final Map<AggregateMetric<TemperatureDelta>, AggregationType<?>> getTEMPERATURE_DELTA_METRIC_TYPE_MAP() {
        return k;
    }

    @NotNull
    public static final Map<AggregateMetric<Velocity>, AggregationType<android.health.connect.datatypes.units.Velocity>> getVELOCITY_AGGREGATION_METRIC_TYPE_MAP() {
        return l;
    }

    @NotNull
    public static final Map<AggregateMetric<Volume>, AggregationType<android.health.connect.datatypes.units.Volume>> getVOLUME_AGGREGATION_METRIC_TYPE_MAP() {
        return m;
    }
}
