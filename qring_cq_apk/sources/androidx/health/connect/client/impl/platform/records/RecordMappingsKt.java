package androidx.health.connect.client.impl.platform.records;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.health.connect.client.records.ActiveCaloriesBurnedRecord;
import androidx.health.connect.client.records.BasalBodyTemperatureRecord;
import androidx.health.connect.client.records.BasalMetabolicRateRecord;
import androidx.health.connect.client.records.BloodGlucoseRecord;
import androidx.health.connect.client.records.BloodPressureRecord;
import androidx.health.connect.client.records.BodyFatRecord;
import androidx.health.connect.client.records.BodyTemperatureRecord;
import androidx.health.connect.client.records.BodyWaterMassRecord;
import androidx.health.connect.client.records.BoneMassRecord;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.health.connect.client.records.CyclingPedalingCadenceRecord;
import androidx.health.connect.client.records.DistanceRecord;
import androidx.health.connect.client.records.ElevationGainedRecord;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import androidx.health.connect.client.records.FloorsClimbedRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.HeartRateVariabilityRmssdRecord;
import androidx.health.connect.client.records.HeightRecord;
import androidx.health.connect.client.records.HydrationRecord;
import androidx.health.connect.client.records.IntermenstrualBleedingRecord;
import androidx.health.connect.client.records.LeanBodyMassRecord;
import androidx.health.connect.client.records.MenstruationFlowRecord;
import androidx.health.connect.client.records.MenstruationPeriodRecord;
import androidx.health.connect.client.records.NutritionRecord;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.health.connect.client.records.OxygenSaturationRecord;
import androidx.health.connect.client.records.PlannedExerciseSessionRecord;
import androidx.health.connect.client.records.PowerRecord;
import androidx.health.connect.client.records.Record;
import androidx.health.connect.client.records.RespiratoryRateRecord;
import androidx.health.connect.client.records.RestingHeartRateRecord;
import androidx.health.connect.client.records.SexualActivityRecord;
import androidx.health.connect.client.records.SkinTemperatureRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.SpeedRecord;
import androidx.health.connect.client.records.StepsCadenceRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.TotalCaloriesBurnedRecord;
import androidx.health.connect.client.records.UtilsKt;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.health.connect.client.records.WeightRecord;
import androidx.health.connect.client.records.WheelchairPushesRecord;
import com.realsil.sdk.bbpro.t1.at;
import com.realsil.sdk.bbpro.t1.au;
import com.realsil.sdk.bbpro.t1.bt;
import com.realsil.sdk.bbpro.t1.bu;
import com.realsil.sdk.bbpro.t1.ct;
import com.realsil.sdk.bbpro.t1.cu;
import com.realsil.sdk.bbpro.t1.dt;
import com.realsil.sdk.bbpro.t1.du;
import com.realsil.sdk.bbpro.t1.et;
import com.realsil.sdk.bbpro.t1.eu;
import com.realsil.sdk.bbpro.t1.ft;
import com.realsil.sdk.bbpro.t1.fu;
import com.realsil.sdk.bbpro.t1.gt;
import com.realsil.sdk.bbpro.t1.gu;
import com.realsil.sdk.bbpro.t1.ht;
import com.realsil.sdk.bbpro.t1.hu;
import com.realsil.sdk.bbpro.t1.iu;
import com.realsil.sdk.bbpro.t1.jt;
import com.realsil.sdk.bbpro.t1.ju;
import com.realsil.sdk.bbpro.t1.kt;
import com.realsil.sdk.bbpro.t1.ku;
import com.realsil.sdk.bbpro.t1.lt;
import com.realsil.sdk.bbpro.t1.mt;
import com.realsil.sdk.bbpro.t1.nt;
import com.realsil.sdk.bbpro.t1.ot;
import com.realsil.sdk.bbpro.t1.pt;
import com.realsil.sdk.bbpro.t1.qt;
import com.realsil.sdk.bbpro.t1.rt;
import com.realsil.sdk.bbpro.t1.st;
import com.realsil.sdk.bbpro.t1.tt;
import com.realsil.sdk.bbpro.t1.ut;
import com.realsil.sdk.bbpro.t1.vt;
import com.realsil.sdk.bbpro.t1.ws;
import com.realsil.sdk.bbpro.t1.wt;
import com.realsil.sdk.bbpro.t1.xs;
import com.realsil.sdk.bbpro.t1.xt;
import com.realsil.sdk.bbpro.t1.ys;
import com.realsil.sdk.bbpro.t1.yt;
import com.realsil.sdk.bbpro.t1.zs;
import com.realsil.sdk.bbpro.t1.zt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi(api = 34)
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\":\u0010\n\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0004j\u0002`\u00050\u00030\u00008\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\":\u0010\r\u001a\"\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u0001\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u00060\u0004j\u0002`\u00050\u00030\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\t¨\u0006\u000e"}, d2 = {"", "Lkotlin/reflect/KClass;", "Landroidx/health/connect/client/records/Record;", "Ljava/lang/Class;", "Landroid/health/connect/datatypes/Record;", "Landroidx/health/connect/client/impl/platform/records/PlatformRecord;", "a", "Ljava/util/Map;", "getSDK_TO_PLATFORM_RECORD_CLASS_EXT_13", "()Ljava/util/Map;", "SDK_TO_PLATFORM_RECORD_CLASS_EXT_13", "b", "getSDK_TO_PLATFORM_RECORD_CLASS", "SDK_TO_PLATFORM_RECORD_CLASS", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class RecordMappingsKt {
    public static final Map a;
    public static final Map b;

    static {
        a = UtilsKt.isAtLeastSdkExtension13() ? MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(PlannedExerciseSessionRecord.class), ws.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SkinTemperatureRecord.class), ys.a())) : MapsKt.emptyMap();
        b = MapsKt.mapOf(TuplesKt.to(Reflection.getOrCreateKotlinClass(ActiveCaloriesBurnedRecord.class), lt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BasalBodyTemperatureRecord.class), xt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BasalMetabolicRateRecord.class), yt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BloodGlucoseRecord.class), zt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BloodPressureRecord.class), au.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BodyFatRecord.class), bu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BodyTemperatureRecord.class), cu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BodyWaterMassRecord.class), du.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(BoneMassRecord.class), ht.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(CervicalMucusRecord.class), tt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(CyclingPedalingCadenceRecord.class), eu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(DistanceRecord.class), fu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(ElevationGainedRecord.class), gu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(ExerciseSessionRecord.class), hu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(FloorsClimbedRecord.class), iu.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HeartRateRecord.class), ju.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HeartRateVariabilityRmssdRecord.class), ku.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HeightRecord.class), xs.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(HydrationRecord.class), zs.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(IntermenstrualBleedingRecord.class), at.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(LeanBodyMassRecord.class), bt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(MenstruationFlowRecord.class), ct.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(MenstruationPeriodRecord.class), dt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(NutritionRecord.class), et.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(OvulationTestRecord.class), ft.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(OxygenSaturationRecord.class), gt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(PowerRecord.class), jt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(RespiratoryRateRecord.class), kt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(RestingHeartRateRecord.class), mt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SexualActivityRecord.class), nt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SleepSessionRecord.class), ot.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(SpeedRecord.class), pt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(StepsCadenceRecord.class), qt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(StepsRecord.class), rt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(TotalCaloriesBurnedRecord.class), st.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(Vo2MaxRecord.class), ut.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(WeightRecord.class), vt.a()), TuplesKt.to(Reflection.getOrCreateKotlinClass(WheelchairPushesRecord.class), wt.a()));
    }

    @NotNull
    public static final Map<KClass<? extends Record>, Class<? extends android.health.connect.datatypes.Record>> getSDK_TO_PLATFORM_RECORD_CLASS() {
        return b;
    }

    @NotNull
    public static final Map<KClass<? extends Record>, Class<? extends android.health.connect.datatypes.Record>> getSDK_TO_PLATFORM_RECORD_CLASS_EXT_13() {
        return a;
    }
}
