package androidx.health.connect.client.impl.platform.records;

import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b%\n\u0002\u0010$\n\u0002\bq\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0002\u001a\u0013\u0010\u0006\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0002\u001a\u0013\u0010\u0007\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0002\u001a\u0013\u0010\b\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\u0002\u001a\u0013\u0010\t\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\u0002\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0002\u001a\u0013\u0010\u000b\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\u0002\u001a\u0013\u0010\f\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u0002\u001a\u0013\u0010\r\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u0002\u001a\u0013\u0010\u000e\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u0002\u001a\u0013\u0010\u000f\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0002\u001a\u0013\u0010\u0010\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0002\u001a\u0013\u0010\u0011\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0002\u001a\u0013\u0010\u0012\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0002\u001a\u0013\u0010\u0013\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0002\u001a\u0013\u0010\u0014\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0002\u001a\u0013\u0010\u0015\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0002\u001a\u0013\u0010\u0016\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0002\u001a\u0013\u0010\u0017\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0002\u001a\u0013\u0010\u0018\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0002\u001a\u0013\u0010\u0019\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u0002\u001a\u0013\u0010\u001a\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u001a\u0010\u0002\u001a\u0013\u0010\u001b\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u001b\u0010\u0002\u001a\u0013\u0010\u001c\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u001c\u0010\u0002\u001a\u0013\u0010\u001d\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u0002\u001a\u0013\u0010\u001e\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u001e\u0010\u0002\u001a\u0013\u0010\u001f\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010\u0002\u001a\u0013\u0010 \u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b \u0010\u0002\u001a\u0013\u0010!\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b!\u0010\u0002\u001a\u0013\u0010\"\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\"\u0010\u0002\u001a\u0013\u0010#\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010\u0002\u001a\u0013\u0010$\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b$\u0010\u0002\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b%\u0010\u0002\u001a+\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&*\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&H\u0002¢\u0006\u0004\b'\u0010(\"&\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"&\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010,\"&\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b1\u0010*\u001a\u0004\b2\u0010,\"&\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b4\u0010*\u001a\u0004\b5\u0010,\"&\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b7\u0010*\u001a\u0004\b8\u0010,\"&\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b:\u0010*\u001a\u0004\b;\u0010,\"&\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010*\u001a\u0004\b>\u0010,\"&\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010*\u001a\u0004\bA\u0010,\"&\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010*\u001a\u0004\bD\u0010,\"&\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010*\u001a\u0004\bG\u0010,\"&\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010*\u001a\u0004\bJ\u0010,\"&\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bL\u0010*\u001a\u0004\bM\u0010,\"&\u0010Q\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010*\u001a\u0004\bP\u0010,\"&\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010*\u001a\u0004\bS\u0010,\"&\u0010W\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bU\u0010*\u001a\u0004\bV\u0010,\"&\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bX\u0010*\u001a\u0004\bY\u0010,\"&\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b[\u0010*\u001a\u0004\b\\\u0010,\"&\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b^\u0010*\u001a\u0004\b_\u0010,\"&\u0010c\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\ba\u0010*\u001a\u0004\bb\u0010,\"&\u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bd\u0010*\u001a\u0004\be\u0010,\"&\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010*\u001a\u0004\bh\u0010,\"&\u0010l\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bj\u0010*\u001a\u0004\bk\u0010,\"&\u0010o\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bm\u0010*\u001a\u0004\bn\u0010,\"&\u0010r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bp\u0010*\u001a\u0004\bq\u0010,\"&\u0010u\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bs\u0010*\u001a\u0004\bt\u0010,\"&\u0010x\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bv\u0010*\u001a\u0004\bw\u0010,\"&\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\by\u0010*\u001a\u0004\bz\u0010,\"&\u0010~\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010*\u001a\u0004\b}\u0010,\"(\u0010\u0081\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b\u007f\u0010*\u001a\u0005\b\u0080\u0001\u0010,\")\u0010\u0084\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010*\u001a\u0005\b\u0083\u0001\u0010,\")\u0010\u0087\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010*\u001a\u0005\b\u0086\u0001\u0010,\")\u0010\u008a\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010*\u001a\u0005\b\u0089\u0001\u0010,\")\u0010\u008d\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010*\u001a\u0005\b\u008c\u0001\u0010,\")\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010*\u001a\u0005\b\u008f\u0001\u0010,\")\u0010\u0093\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010*\u001a\u0005\b\u0092\u0001\u0010,\")\u0010\u0096\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00000&8\u0000X\u0080\u0004¢\u0006\u000e\n\u0005\b\u0094\u0001\u0010*\u001a\u0005\b\u0095\u0001\u0010,¨\u0006\u0097\u0001"}, d2 = {"", "toPlatformExerciseCategory", "(I)I", "toPlatformCervicalMucusAppearance", "toPlatformBloodPressureBodyPosition", "toPlatformExerciseSessionType", "toPlatformExerciseSegmentType", "toPlatformMealType", "toPlatformVo2MaxMeasurementMethod", "toPlatformMenstruationFlow", "toPlatformBodyTemperatureMeasurementLocation", "toPlatformBloodPressureMeasurementLocation", "toPlatformOvulationTestResult", "toPlatformCervicalMucusSensation", "toPlatformSexualActivityProtectionUsed", "toPlatformSkinTemperatureMeasurementLocation", "toPlatformBloodGlucoseSpecimenSource", "toPlatformBloodGlucoseRelationToMeal", "toPlatformSleepStageType", "toPlatformRecordingMethod", "toSdkBloodPressureBodyPosition", "toSdkBloodPressureMeasurementLocation", "toSdkExerciseSessionType", "toSdkExerciseSegmentType", "toSdkExerciseCategory", "toSdkVo2MaxMeasurementMethod", "toSdkMenstruationFlow", "toSdkProtectionUsed", "toSdkCervicalMucusSensation", "toSdkBloodGlucoseSpecimenSource", "toSdkMealType", "toSdkOvulationTestResult", "toSdkRelationToMeal", "toSdkBodyTemperatureMeasurementLocation", "toSdkCervicalMucusAppearance", "toSdkSleepStageType", "toSdkSkinTemperatureMeasurementLocation", "toSdkRecordingMethod", "", "reversed", "(Ljava/util/Map;)Ljava/util/Map;", "a", "Ljava/util/Map;", "getSDK_TO_PLATFORM_CERVICAL_MUCUS_APPEARANCE", "()Ljava/util/Map;", "SDK_TO_PLATFORM_CERVICAL_MUCUS_APPEARANCE", "b", "getPLATFORM_TO_SDK_CERVICAL_MUCUS_APPEARANCE", "PLATFORM_TO_SDK_CERVICAL_MUCUS_APPEARANCE", "c", "getSDK_TO_PLATFORM_BLOOD_PRESSURE_BODY_POSITION", "SDK_TO_PLATFORM_BLOOD_PRESSURE_BODY_POSITION", "d", "getPLATFORM_TO_SDK_BLOOD_PRESSURE_BODY_POSITION", "PLATFORM_TO_SDK_BLOOD_PRESSURE_BODY_POSITION", "e", "getSDK_TO_PLATFORM_EXERCISE_SESSION_TYPE", "SDK_TO_PLATFORM_EXERCISE_SESSION_TYPE", "f", "getPLATFORM_TO_SDK_EXERCISE_SESSION_TYPE", "PLATFORM_TO_SDK_EXERCISE_SESSION_TYPE", "g", "getSDK_TO_PLATFORM_MEAL_TYPE", "SDK_TO_PLATFORM_MEAL_TYPE", "h", "getPLATFORM_TO_SDK_MEAL_TYPE", "PLATFORM_TO_SDK_MEAL_TYPE", "i", "getSDK_TO_PLATFORM_VO2_MAX_MEASUREMENT_METHOD", "SDK_TO_PLATFORM_VO2_MAX_MEASUREMENT_METHOD", "j", "getPLATFORM_TO_SDK_VO2_MAX_MEASUREMENT_METHOD", "PLATFORM_TO_SDK_VO2_MAX_MEASUREMENT_METHOD", "k", "getSDK_TO_PLATFORM_MENSTRUATION_FLOW_TYPE", "SDK_TO_PLATFORM_MENSTRUATION_FLOW_TYPE", "l", "getPLATFORM_TO_SDK_MENSTRUATION_FLOW_TYPE", "PLATFORM_TO_SDK_MENSTRUATION_FLOW_TYPE", "m", "getSDK_TO_PLATFORM_BODY_TEMPERATURE_MEASUREMENT_LOCATION", "SDK_TO_PLATFORM_BODY_TEMPERATURE_MEASUREMENT_LOCATION", "n", "getPLATFORM_TO_SDK_BODY_TEMPERATURE_MEASUREMENT_LOCATION", "PLATFORM_TO_SDK_BODY_TEMPERATURE_MEASUREMENT_LOCATION", "o", "getSDK_TO_PLATFORM_BLOOD_PRESSURE_MEASUREMENT_LOCATION", "SDK_TO_PLATFORM_BLOOD_PRESSURE_MEASUREMENT_LOCATION", "p", "getPLATFORM_TO_SDK_BLOOD_PRESSURE_MEASUREMENT_LOCATION", "PLATFORM_TO_SDK_BLOOD_PRESSURE_MEASUREMENT_LOCATION", "q", "getSDK_TO_PLATFORM_OVULATION_TEST_RESULT", "SDK_TO_PLATFORM_OVULATION_TEST_RESULT", "r", "getPLATFORM_TO_SDK_OVULATION_TEST_RESULT", "PLATFORM_TO_SDK_OVULATION_TEST_RESULT", "s", "getSDK_TO_PLATFORM_CERVICAL_MUCUS_SENSATION", "SDK_TO_PLATFORM_CERVICAL_MUCUS_SENSATION", "t", "getPLATFORM_TO_SDK_CERVICAL_MUCUS_SENSATION", "PLATFORM_TO_SDK_CERVICAL_MUCUS_SENSATION", "u", "getSDK_TO_PLATFORM_SEXUAL_ACTIVITY_PROTECTION_USED", "SDK_TO_PLATFORM_SEXUAL_ACTIVITY_PROTECTION_USED", "v", "getPLATFORM_TO_SDK_SEXUAL_ACTIVITY_PROTECTION_USED", "PLATFORM_TO_SDK_SEXUAL_ACTIVITY_PROTECTION_USED", "w", "getSDK_TO_PLATFORM_SKIN_TEMPERATURE_MEASUREMENT_LOCATION", "SDK_TO_PLATFORM_SKIN_TEMPERATURE_MEASUREMENT_LOCATION", "x", "getPLATFORM_TO_SDK_SKIN_TEMPERATURE_MEASUREMENT_LOCATION", "PLATFORM_TO_SDK_SKIN_TEMPERATURE_MEASUREMENT_LOCATION", "y", "getSDK_TO_PLATFORM_BLOOD_GLUCOSE_SPECIMEN_SOURCE", "SDK_TO_PLATFORM_BLOOD_GLUCOSE_SPECIMEN_SOURCE", "z", "getPLATFORM_TO_SDK_GLUCOSE_SPECIMEN_SOURCE", "PLATFORM_TO_SDK_GLUCOSE_SPECIMEN_SOURCE", "A", "getSDK_TO_PLATFORM_BLOOD_GLUCOSE_RELATION_TO_MEAL", "SDK_TO_PLATFORM_BLOOD_GLUCOSE_RELATION_TO_MEAL", "B", "getPLATFORM_TO_SDK_BLOOD_GLUCOSE_RELATION_TO_MEAL", "PLATFORM_TO_SDK_BLOOD_GLUCOSE_RELATION_TO_MEAL", "C", "getSDK_TO_PLATFORM_EXERCISE_CATEGORY", "SDK_TO_PLATFORM_EXERCISE_CATEGORY", "D", "getPLATFORM_TO_SDK_EXERCISE_CATEGORY", "PLATFORM_TO_SDK_EXERCISE_CATEGORY", "E", "getSDK_TO_PLATFORM_SLEEP_STAGE_TYPE", "SDK_TO_PLATFORM_SLEEP_STAGE_TYPE", "F", "getPLATFORM_TO_SDK_SLEEP_STAGE_TYPE", "PLATFORM_TO_SDK_SLEEP_STAGE_TYPE", "G", "getSDK_TO_PLATFORM_EXERCISE_SEGMENT_TYPE", "SDK_TO_PLATFORM_EXERCISE_SEGMENT_TYPE", "H", "getPLATFORM_TO_SDK_EXERCISE_SEGMENT_TYPE", "PLATFORM_TO_SDK_EXERCISE_SEGMENT_TYPE", "I", "getSDK_TO_PLATFORM_RECORDING_METHOD", "SDK_TO_PLATFORM_RECORDING_METHOD", "J", "getPLATFORM_TO_SDK_RECORDING_METHOD", "PLATFORM_TO_SDK_RECORDING_METHOD", "connect-client_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@RequiresApi(api = 34)
@RestrictTo({RestrictTo.Scope.LIBRARY})
@SourceDebugExtension({"SMAP\nIntDefMappings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IntDefMappings.kt\nandroidx/health/connect/client/impl/platform/records/IntDefMappingsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,715:1\n1179#2,2:716\n1253#2,4:718\n*S KotlinDebug\n*F\n+ 1 IntDefMappings.kt\nandroidx/health/connect/client/impl/platform/records/IntDefMappingsKt\n*L\n713#1:716,2\n713#1:718,4\n*E\n"})
public final class IntDefMappingsKt {
    public static final Map A;
    public static final Map B;
    public static final Map C;
    public static final Map D;
    public static final Map E;
    public static final Map F;
    public static final Map G;
    public static final Map H;
    public static final Map I;
    public static final Map J;
    public static final Map a;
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
    public static final Map n;
    public static final Map o;
    public static final Map p;
    public static final Map q;
    public static final Map r;
    public static final Map s;
    public static final Map t;
    public static final Map u;
    public static final Map v;
    public static final Map w;
    public static final Map x;
    public static final Map y;
    public static final Map z;

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to(5, 5), TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4), TuplesKt.to(6, 6));
        a = mapMapOf;
        b = reversed(mapMapOf);
        Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4));
        c = mapMapOf2;
        d = reversed(mapMapOf2);
        Map mapMapOf3 = MapsKt.mapOf(TuplesKt.to(0, 58), TuplesKt.to(2, 1), TuplesKt.to(4, 2), TuplesKt.to(5, 3), TuplesKt.to(8, 4), TuplesKt.to(9, 5), TuplesKt.to(10, 6), TuplesKt.to(11, 7), TuplesKt.to(13, 8), TuplesKt.to(14, 9), TuplesKt.to(16, 10), TuplesKt.to(25, 60), TuplesKt.to(26, 11), TuplesKt.to(27, 12), TuplesKt.to(28, 13), TuplesKt.to(29, 14), TuplesKt.to(31, 15), TuplesKt.to(32, 16), TuplesKt.to(33, 17), TuplesKt.to(34, 18), TuplesKt.to(35, 19), TuplesKt.to(36, 20), TuplesKt.to(37, 21), TuplesKt.to(38, 22), TuplesKt.to(39, 23), TuplesKt.to(44, 24), TuplesKt.to(46, 25), TuplesKt.to(47, 26), TuplesKt.to(48, 27), TuplesKt.to(50, 28), TuplesKt.to(51, 29), TuplesKt.to(52, 30), TuplesKt.to(53, 31), TuplesKt.to(54, 61), TuplesKt.to(55, 32), TuplesKt.to(56, 33), TuplesKt.to(57, 34), TuplesKt.to(58, 35), TuplesKt.to(59, 36), TuplesKt.to(60, 37), TuplesKt.to(61, 38), TuplesKt.to(62, 39), TuplesKt.to(63, 40), TuplesKt.to(64, 41), TuplesKt.to(65, 42), TuplesKt.to(66, 43), TuplesKt.to(68, 44), TuplesKt.to(69, 59), TuplesKt.to(70, 45), TuplesKt.to(71, 46), TuplesKt.to(72, 47), TuplesKt.to(73, 48), TuplesKt.to(74, 49), TuplesKt.to(75, 50), TuplesKt.to(76, 51), TuplesKt.to(78, 52), TuplesKt.to(79, 53), TuplesKt.to(80, 54), TuplesKt.to(81, 55), TuplesKt.to(82, 56), TuplesKt.to(83, 57));
        e = mapMapOf3;
        f = reversed(mapMapOf3);
        Map mapMapOf4 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4));
        g = mapMapOf4;
        h = reversed(mapMapOf4);
        Map mapMapOf5 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4), TuplesKt.to(5, 5));
        i = mapMapOf5;
        j = reversed(mapMapOf5);
        Map mapMapOf6 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3));
        k = mapMapOf6;
        l = reversed(mapMapOf6);
        Map mapMapOf7 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4), TuplesKt.to(5, 5), TuplesKt.to(6, 6), TuplesKt.to(7, 7), TuplesKt.to(8, 8), TuplesKt.to(9, 9), TuplesKt.to(10, 10));
        m = mapMapOf7;
        n = reversed(mapMapOf7);
        Map mapMapOf8 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4));
        o = mapMapOf8;
        p = reversed(mapMapOf8);
        Map mapMapOf9 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(0, 0));
        q = mapMapOf9;
        r = reversed(mapMapOf9);
        Map mapMapOf10 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3));
        s = mapMapOf10;
        t = reversed(mapMapOf10);
        Map mapMapOf11 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2));
        u = mapMapOf11;
        v = reversed(mapMapOf11);
        Map mapMapOf12 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3));
        w = mapMapOf12;
        x = reversed(mapMapOf12);
        Map mapMapOf13 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4), TuplesKt.to(5, 5), TuplesKt.to(6, 6));
        y = mapMapOf13;
        z = reversed(mapMapOf13);
        Map mapMapOf14 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4));
        A = mapMapOf14;
        B = reversed(mapMapOf14);
        Map mapMapOf15 = MapsKt.mapOf(TuplesKt.to(0, 0), TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4), TuplesKt.to(5, 5));
        C = mapMapOf15;
        D = reversed(mapMapOf15);
        Map mapMapOf16 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3), TuplesKt.to(4, 4), TuplesKt.to(5, 5), TuplesKt.to(6, 6), TuplesKt.to(7, 7));
        E = mapMapOf16;
        F = reversed(mapMapOf16);
        Map mapMapOf17 = MapsKt.mapOf(TuplesKt.to(1, 26), TuplesKt.to(2, 27), TuplesKt.to(3, 28), TuplesKt.to(4, 1), TuplesKt.to(5, 29), TuplesKt.to(6, 2), TuplesKt.to(7, 3), TuplesKt.to(8, 4), TuplesKt.to(9, 30), TuplesKt.to(10, 31), TuplesKt.to(11, 32), TuplesKt.to(12, 33), TuplesKt.to(13, 5), TuplesKt.to(14, 6), TuplesKt.to(15, 7), TuplesKt.to(16, 8), TuplesKt.to(17, 34), TuplesKt.to(18, 9), TuplesKt.to(19, 10), TuplesKt.to(20, 11), TuplesKt.to(21, 12), TuplesKt.to(22, 13), TuplesKt.to(23, 35), TuplesKt.to(24, 62), TuplesKt.to(25, 36), TuplesKt.to(26, 37), TuplesKt.to(27, 38), TuplesKt.to(28, 39), TuplesKt.to(29, 40), TuplesKt.to(30, 41), TuplesKt.to(31, 42), TuplesKt.to(32, 43), TuplesKt.to(33, 44), TuplesKt.to(34, 45), TuplesKt.to(35, 46), TuplesKt.to(36, 47), TuplesKt.to(37, 48), TuplesKt.to(38, 64), TuplesKt.to(39, 67), TuplesKt.to(40, 14), TuplesKt.to(41, 49), TuplesKt.to(42, 50), TuplesKt.to(43, 51), TuplesKt.to(44, 66), TuplesKt.to(45, 15), TuplesKt.to(46, 16), TuplesKt.to(47, 17), TuplesKt.to(48, 52), TuplesKt.to(49, 53), TuplesKt.to(50, 54), TuplesKt.to(51, 55), TuplesKt.to(52, 18), TuplesKt.to(53, 19), TuplesKt.to(54, 20), TuplesKt.to(55, 57), TuplesKt.to(56, 58), TuplesKt.to(57, 59), TuplesKt.to(58, 56), TuplesKt.to(59, 60), TuplesKt.to(60, 21), TuplesKt.to(61, 61), TuplesKt.to(62, 22), TuplesKt.to(63, 23), TuplesKt.to(64, 24), TuplesKt.to(65, 63), TuplesKt.to(66, 25), TuplesKt.to(67, 65));
        G = mapMapOf17;
        H = reversed(mapMapOf17);
        Map mapMapOf18 = MapsKt.mapOf(TuplesKt.to(1, 1), TuplesKt.to(2, 2), TuplesKt.to(3, 3));
        I = mapMapOf18;
        J = reversed(mapMapOf18);
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_BLOOD_GLUCOSE_RELATION_TO_MEAL() {
        return B;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_BLOOD_PRESSURE_BODY_POSITION() {
        return d;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_BLOOD_PRESSURE_MEASUREMENT_LOCATION() {
        return p;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_BODY_TEMPERATURE_MEASUREMENT_LOCATION() {
        return n;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_CERVICAL_MUCUS_APPEARANCE() {
        return b;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_CERVICAL_MUCUS_SENSATION() {
        return t;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_EXERCISE_CATEGORY() {
        return D;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_EXERCISE_SEGMENT_TYPE() {
        return H;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_EXERCISE_SESSION_TYPE() {
        return f;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_GLUCOSE_SPECIMEN_SOURCE() {
        return z;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_MEAL_TYPE() {
        return h;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_MENSTRUATION_FLOW_TYPE() {
        return l;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_OVULATION_TEST_RESULT() {
        return r;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_RECORDING_METHOD() {
        return J;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_SEXUAL_ACTIVITY_PROTECTION_USED() {
        return v;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_SKIN_TEMPERATURE_MEASUREMENT_LOCATION() {
        return x;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_SLEEP_STAGE_TYPE() {
        return F;
    }

    @NotNull
    public static final Map<Integer, Integer> getPLATFORM_TO_SDK_VO2_MAX_MEASUREMENT_METHOD() {
        return j;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_BLOOD_GLUCOSE_RELATION_TO_MEAL() {
        return A;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_BLOOD_GLUCOSE_SPECIMEN_SOURCE() {
        return y;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_BLOOD_PRESSURE_BODY_POSITION() {
        return c;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_BLOOD_PRESSURE_MEASUREMENT_LOCATION() {
        return o;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_BODY_TEMPERATURE_MEASUREMENT_LOCATION() {
        return m;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_CERVICAL_MUCUS_APPEARANCE() {
        return a;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_CERVICAL_MUCUS_SENSATION() {
        return s;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_EXERCISE_CATEGORY() {
        return C;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_EXERCISE_SEGMENT_TYPE() {
        return G;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_EXERCISE_SESSION_TYPE() {
        return e;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_MEAL_TYPE() {
        return g;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_MENSTRUATION_FLOW_TYPE() {
        return k;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_OVULATION_TEST_RESULT() {
        return q;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_RECORDING_METHOD() {
        return I;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_SEXUAL_ACTIVITY_PROTECTION_USED() {
        return u;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_SKIN_TEMPERATURE_MEASUREMENT_LOCATION() {
        return w;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_SLEEP_STAGE_TYPE() {
        return E;
    }

    @NotNull
    public static final Map<Integer, Integer> getSDK_TO_PLATFORM_VO2_MAX_MEASUREMENT_METHOD() {
        return i;
    }

    private static final Map<Integer, Integer> reversed(Map<Integer, Integer> map) {
        Set<Map.Entry<Integer, Integer>> setEntrySet = map.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Pair pair = TuplesKt.to(Integer.valueOf(((Number) entry.getValue()).intValue()), Integer.valueOf(((Number) entry.getKey()).intValue()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static final int toPlatformBloodGlucoseRelationToMeal(int i2) {
        Integer num = (Integer) A.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformBloodGlucoseSpecimenSource(int i2) {
        Integer num = (Integer) y.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformBloodPressureBodyPosition(int i2) {
        Integer num = (Integer) c.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformBloodPressureMeasurementLocation(int i2) {
        Integer num = (Integer) o.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformBodyTemperatureMeasurementLocation(int i2) {
        Integer num = (Integer) m.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformCervicalMucusAppearance(int i2) {
        Integer num = (Integer) a.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformCervicalMucusSensation(int i2) {
        Integer num = (Integer) s.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformExerciseCategory(int i2) {
        Integer num = (Integer) y.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformExerciseSegmentType(int i2) {
        Integer num = (Integer) G.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformExerciseSessionType(int i2) {
        Integer num = (Integer) e.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformMealType(int i2) {
        Integer num = (Integer) g.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformMenstruationFlow(int i2) {
        Integer num = (Integer) k.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformOvulationTestResult(int i2) {
        Integer num = (Integer) q.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformRecordingMethod(int i2) {
        Integer num = (Integer) I.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformSexualActivityProtectionUsed(int i2) {
        Integer num = (Integer) u.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformSkinTemperatureMeasurementLocation(int i2) {
        Integer num = (Integer) w.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformSleepStageType(int i2) {
        Integer num = (Integer) E.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toPlatformVo2MaxMeasurementMethod(int i2) {
        Integer num = (Integer) i.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkBloodGlucoseSpecimenSource(int i2) {
        Integer num = (Integer) z.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkBloodPressureBodyPosition(int i2) {
        Integer num = (Integer) d.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkBloodPressureMeasurementLocation(int i2) {
        Integer num = (Integer) p.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkBodyTemperatureMeasurementLocation(int i2) {
        Integer num = (Integer) n.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkCervicalMucusAppearance(int i2) {
        Integer num = (Integer) b.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkCervicalMucusSensation(int i2) {
        Integer num = (Integer) t.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkExerciseCategory(int i2) {
        Integer num = (Integer) D.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkExerciseSegmentType(int i2) {
        Integer num = (Integer) H.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkExerciseSessionType(int i2) {
        Integer num = (Integer) f.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkMealType(int i2) {
        Integer num = (Integer) h.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkMenstruationFlow(int i2) {
        Integer num = (Integer) l.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkOvulationTestResult(int i2) {
        Integer num = (Integer) r.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkProtectionUsed(int i2) {
        Integer num = (Integer) v.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkRecordingMethod(int i2) {
        Integer num = (Integer) J.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkRelationToMeal(int i2) {
        Integer num = (Integer) B.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkSkinTemperatureMeasurementLocation(int i2) {
        Integer num = (Integer) x.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkSleepStageType(int i2) {
        Integer num = (Integer) F.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static final int toSdkVo2MaxMeasurementMethod(int i2) {
        Integer num = (Integer) j.get(Integer.valueOf(i2));
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }
}
