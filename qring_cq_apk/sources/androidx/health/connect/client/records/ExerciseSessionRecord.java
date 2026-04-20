package androidx.health.connect.client.records;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.records.ExerciseRoute;
import androidx.health.connect.client.records.ExerciseRouteResult;
import androidx.health.connect.client.records.ExerciseSessionRecord;
import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\u0018\u0000 K2\u00020\u0001:\u0002LMB\u008b\u0001\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u0018B\u008d\u0001\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\u0012\n\u0004\b5\u00106\u0012\u0004\b8\u00109\u001a\u0004\b7\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010$R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b=\u0010;\u001a\u0004\b>\u0010$R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010@\u001a\u0004\bD\u0010BR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\bJ\u0010$¨\u0006N"}, d2 = {"Landroidx/health/connect/client/records/ExerciseSessionRecord;", "Landroidx/health/connect/client/records/IntervalRecord;", "Ljava/time/Instant;", "startTime", "Ljava/time/ZoneOffset;", "startZoneOffset", "endTime", "endZoneOffset", "Landroidx/health/connect/client/records/metadata/Metadata;", "metadata", "", "exerciseType", "", "title", "notes", "", "Landroidx/health/connect/client/records/ExerciseSegment;", "segments", "Landroidx/health/connect/client/records/ExerciseLap;", "laps", "Landroidx/health/connect/client/records/ExerciseRouteResult;", "exerciseRouteResult", "plannedExerciseSessionId", "<init>", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/health/connect/client/records/ExerciseRouteResult;Ljava/lang/String;)V", "Landroidx/health/connect/client/records/ExerciseRoute;", "exerciseRoute", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Landroidx/health/connect/client/records/ExerciseRoute;Ljava/lang/String;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "b", "Ljava/time/ZoneOffset;", "getStartZoneOffset", "()Ljava/time/ZoneOffset;", "c", "getEndTime", "d", "getEndZoneOffset", "e", "Landroidx/health/connect/client/records/metadata/Metadata;", "getMetadata", "()Landroidx/health/connect/client/records/metadata/Metadata;", "f", "I", "getExerciseType", "getExerciseType$annotations", "()V", "g", "Ljava/lang/String;", "getTitle", "h", "getNotes", "i", "Ljava/util/List;", "getSegments", "()Ljava/util/List;", "j", "getLaps", "k", "Landroidx/health/connect/client/records/ExerciseRouteResult;", "getExerciseRouteResult", "()Landroidx/health/connect/client/records/ExerciseRouteResult;", "l", "getPlannedExerciseSessionId", "m", "Companion", "ExerciseTypes", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExerciseSessionRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ExerciseSessionRecord.kt\nandroidx/health/connect/client/records/ExerciseSessionRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,446:1\n1#2:447\n2310#3,14:448\n1940#3,14:462\n1208#3,2:476\n1238#3,4:478\n*S KotlinDebug\n*F\n+ 1 ExerciseSessionRecord.kt\nandroidx/health/connect/client/records/ExerciseSessionRecord\n*L\n149#1:448,14\n150#1:462,14\n372#1:476,2\n372#1:478,4\n*E\n"})
public final class ExerciseSessionRecord implements IntervalRecord {
    public static final AggregateMetric n = AggregateMetric.INSTANCE.durationMetric$connect_client_release("ActiveTime", AggregateMetric.AggregationType.TOTAL, "time");
    public static final Map o;
    public static final Map p;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Instant startTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ZoneOffset startZoneOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Instant endTime;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ZoneOffset endZoneOffset;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final androidx.health.connect.client.records.metadata.Metadata metadata;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int exerciseType;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String notes;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List segments;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final List laps;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final ExerciseRouteResult exerciseRouteResult;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final String plannedExerciseSessionId;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/health/connect/client/records/ExerciseSessionRecord$ExerciseTypes;", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface ExerciseTypes {
    }

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("back_extension", 13), TuplesKt.to("badminton", 2), TuplesKt.to("barbell_shoulder_press", 70), TuplesKt.to("baseball", 4), TuplesKt.to("basketball", 5), TuplesKt.to("bench_press", 70), TuplesKt.to("bench_sit_up", 13), TuplesKt.to("biking", 8), TuplesKt.to("biking_stationary", 9), TuplesKt.to("boot_camp", 10), TuplesKt.to("boxing", 11), TuplesKt.to("burpee", 13), TuplesKt.to("cricket", 14), TuplesKt.to("crunch", 13), TuplesKt.to("dancing", 16), TuplesKt.to("deadlift", 70), TuplesKt.to("dumbbell_curl_left_arm", 70), TuplesKt.to("dumbbell_curl_right_arm", 70), TuplesKt.to("dumbbell_front_raise", 70), TuplesKt.to("dumbbell_lateral_raise", 70), TuplesKt.to("dumbbell_triceps_extension_left_arm", 70), TuplesKt.to("dumbbell_triceps_extension_right_arm", 70), TuplesKt.to("dumbbell_triceps_extension_two_arm", 70), TuplesKt.to("elliptical", 25), TuplesKt.to("exercise_class", 26), TuplesKt.to("fencing", 27), TuplesKt.to("football_american", 28), TuplesKt.to("football_australian", 29), TuplesKt.to("forward_twist", 13), TuplesKt.to("frisbee_disc", 31), TuplesKt.to("golf", 32), TuplesKt.to("guided_breathing", 33), TuplesKt.to("gymnastics", 34), TuplesKt.to("handball", 35), TuplesKt.to("hiking", 37), TuplesKt.to("ice_hockey", 38), TuplesKt.to("ice_skating", 39), TuplesKt.to("jumping_jack", 36), TuplesKt.to("jump_rope", 36), TuplesKt.to("lat_pull_down", 70), TuplesKt.to("lunge", 13), TuplesKt.to("martial_arts", 44), TuplesKt.to("paddling", 46), TuplesKt.to("para_gliding", 47), TuplesKt.to("pilates", 48), TuplesKt.to("plank", 13), TuplesKt.to("racquetball", 50), TuplesKt.to("rock_climbing", 51), TuplesKt.to("roller_hockey", 52), TuplesKt.to("rowing", 53), TuplesKt.to("rowing_machine", 54), TuplesKt.to("rugby", 55), TuplesKt.to("running", 56), TuplesKt.to("running_treadmill", 57), TuplesKt.to("sailing", 58), TuplesKt.to("scuba_diving", 59), TuplesKt.to("skating", 60), TuplesKt.to("skiing", 61), TuplesKt.to("snowboarding", 62), TuplesKt.to("snowshoeing", 63), TuplesKt.to("soccer", 64), TuplesKt.to("softball", 65), TuplesKt.to("squash", 66), TuplesKt.to("squat", 13), TuplesKt.to("stair_climbing", 68), TuplesKt.to("stair_climbing_machine", 69), TuplesKt.to("stretching", 71), TuplesKt.to("surfing", 72), TuplesKt.to("swimming_open_water", 73), TuplesKt.to("swimming_pool", 74), TuplesKt.to("table_tennis", 75), TuplesKt.to("tennis", 76), TuplesKt.to("upper_twist", 13), TuplesKt.to("volleyball", 78), TuplesKt.to("walking", 79), TuplesKt.to("water_polo", 80), TuplesKt.to("weightlifting", 81), TuplesKt.to("wheelchair", 82), TuplesKt.to("workout", 0), TuplesKt.to("yoga", 83), TuplesKt.to("calisthenics", 13), TuplesKt.to("high_intensity_interval_training", 36), TuplesKt.to("strength_training", 70));
        o = mapMapOf;
        Set<Map.Entry> setEntrySet = mapMapOf.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(Integer.valueOf(((Number) entry.getValue()).intValue()), (String) entry.getKey());
        }
        p = linkedHashMap;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, (String) null, (String) null, (List) null, (List) null, (ExerciseRoute) null, (String) null, 4032, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$2(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int _init_$lambda$7(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    public static /* synthetic */ void getExerciseType$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExerciseSessionRecord)) {
            return false;
        }
        ExerciseSessionRecord exerciseSessionRecord = (ExerciseSessionRecord) other;
        return this.exerciseType == exerciseSessionRecord.exerciseType && Intrinsics.areEqual(this.title, exerciseSessionRecord.title) && Intrinsics.areEqual(this.notes, exerciseSessionRecord.notes) && Intrinsics.areEqual(getStartTime(), exerciseSessionRecord.getStartTime()) && Intrinsics.areEqual(getStartZoneOffset(), exerciseSessionRecord.getStartZoneOffset()) && Intrinsics.areEqual(getEndTime(), exerciseSessionRecord.getEndTime()) && Intrinsics.areEqual(getEndZoneOffset(), exerciseSessionRecord.getEndZoneOffset()) && Intrinsics.areEqual(getMetadata(), exerciseSessionRecord.getMetadata()) && Intrinsics.areEqual(this.segments, exerciseSessionRecord.segments) && Intrinsics.areEqual(this.laps, exerciseSessionRecord.laps) && Intrinsics.areEqual(this.exerciseRouteResult, exerciseSessionRecord.exerciseRouteResult);
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @NotNull
    public Instant getEndTime() {
        return this.endTime;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @Nullable
    public ZoneOffset getEndZoneOffset() {
        return this.endZoneOffset;
    }

    @NotNull
    public final ExerciseRouteResult getExerciseRouteResult() {
        return this.exerciseRouteResult;
    }

    public final int getExerciseType() {
        return this.exerciseType;
    }

    @NotNull
    public final List<ExerciseLap> getLaps() {
        return this.laps;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord, androidx.health.connect.client.records.Record
    @NotNull
    public androidx.health.connect.client.records.metadata.Metadata getMetadata() {
        return this.metadata;
    }

    @Nullable
    public final String getNotes() {
        return this.notes;
    }

    @Nullable
    public final String getPlannedExerciseSessionId() {
        return this.plannedExerciseSessionId;
    }

    @NotNull
    public final List<ExerciseSegment> getSegments() {
        return this.segments;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @NotNull
    public Instant getStartTime() {
        return this.startTime;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord
    @Nullable
    public ZoneOffset getStartZoneOffset() {
        return this.startZoneOffset;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.exerciseType) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.notes;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        ZoneOffset startZoneOffset = getStartZoneOffset();
        int iHashCode4 = (((iHashCode3 + (startZoneOffset != null ? startZoneOffset.hashCode() : 0)) * 31) + getEndTime().hashCode()) * 31;
        ZoneOffset endZoneOffset = getEndZoneOffset();
        return ((((iHashCode4 + (endZoneOffset != null ? endZoneOffset.hashCode() : 0)) * 31) + getMetadata().hashCode()) * 31) + this.exerciseRouteResult.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExerciseSessionRecord(startTime=" + getStartTime() + ", startZoneOffset=" + getStartZoneOffset() + ", endTime=" + getEndTime() + ", endZoneOffset=" + getEndZoneOffset() + ", exerciseType=" + this.exerciseType + ", title=" + this.title + ", notes=" + this.notes + ", metadata=" + getMetadata() + ", segments=" + this.segments + ", laps=" + this.laps + ", exerciseRouteResult=" + this.exerciseRouteResult + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, str, (String) null, (List) null, (List) null, (ExerciseRoute) null, (String) null, 3968, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str, @Nullable String str2) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, str, str2, (List) null, (List) null, (ExerciseRoute) null, (String) null, 3840, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str, @Nullable String str2, @NotNull List<ExerciseSegment> segments) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, str, str2, segments, (List) null, (ExerciseRoute) null, (String) null, 3584, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(segments, "segments");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str, @Nullable String str2, @NotNull List<ExerciseSegment> segments, @NotNull List<ExerciseLap> laps) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, str, str2, segments, laps, (ExerciseRoute) null, (String) null, 3072, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(laps, "laps");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str, @Nullable String str2, @NotNull List<ExerciseSegment> segments, @NotNull List<ExerciseLap> laps, @Nullable ExerciseRoute exerciseRoute) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, str, str2, segments, laps, exerciseRoute, (String) null, EqConstants.CodeIndex.GAMING_MODE_EQ, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(laps, "laps");
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str, @Nullable String str2, @NotNull List<ExerciseSegment> segments, @NotNull List<ExerciseLap> laps, @NotNull ExerciseRouteResult exerciseRouteResult, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(laps, "laps");
        Intrinsics.checkNotNullParameter(exerciseRouteResult, "exerciseRouteResult");
        this.startTime = startTime;
        this.startZoneOffset = zoneOffset;
        this.endTime = endTime;
        this.endZoneOffset = zoneOffset2;
        this.metadata = metadata;
        this.exerciseType = i;
        this.title = str;
        this.notes = str2;
        this.segments = segments;
        this.laps = laps;
        this.exerciseRouteResult = exerciseRouteResult;
        this.plannedExerciseSessionId = str3;
        if (getStartTime().isBefore(getEndTime())) {
            int i2 = 0;
            if (!segments.isEmpty()) {
                final ExerciseSessionRecord$sortedSegments$1 exerciseSessionRecord$sortedSegments$1 = new Function2<ExerciseSegment, ExerciseSegment, Integer>() { // from class: androidx.health.connect.client.records.ExerciseSessionRecord$sortedSegments$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Integer invoke(ExerciseSegment exerciseSegment, ExerciseSegment exerciseSegment2) {
                        return Integer.valueOf(exerciseSegment.getStartTime().compareTo(exerciseSegment2.getStartTime()));
                    }
                };
                List listSortedWith = CollectionsKt.sortedWith(segments, new Comparator() { // from class: com.realsil.sdk.bbpro.x1.a
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ExerciseSessionRecord._init_$lambda$2(exerciseSessionRecord$sortedSegments$1, obj, obj2);
                    }
                });
                int lastIndex = CollectionsKt.getLastIndex(listSortedWith);
                int i3 = 0;
                while (i3 < lastIndex) {
                    Instant endTime2 = ((ExerciseSegment) listSortedWith.get(i3)).getEndTime();
                    i3++;
                    if (endTime2.isAfter(((ExerciseSegment) listSortedWith.get(i3)).getStartTime())) {
                        throw new IllegalArgumentException("segments can not overlap.");
                    }
                }
                if (!((ExerciseSegment) CollectionsKt.first(listSortedWith)).getStartTime().isBefore(getStartTime())) {
                    if (!((ExerciseSegment) CollectionsKt.last(listSortedWith)).getEndTime().isAfter(getEndTime())) {
                        Iterator it = listSortedWith.iterator();
                        while (it.hasNext()) {
                            if (!((ExerciseSegment) it.next()).isCompatibleWith$connect_client_release(this.exerciseType)) {
                                throw new IllegalArgumentException("segmentType and sessionType is not compatible.");
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("segments can not be out of parent time range.");
                    }
                } else {
                    throw new IllegalArgumentException("segments can not be out of parent time range.");
                }
            }
            if (!this.laps.isEmpty()) {
                List list = this.laps;
                final ExerciseSessionRecord$sortedLaps$1 exerciseSessionRecord$sortedLaps$1 = new Function2<ExerciseLap, ExerciseLap, Integer>() { // from class: androidx.health.connect.client.records.ExerciseSessionRecord$sortedLaps$1
                    @Override // kotlin.jvm.functions.Function2
                    public final Integer invoke(ExerciseLap exerciseLap, ExerciseLap exerciseLap2) {
                        return Integer.valueOf(exerciseLap.getStartTime().compareTo(exerciseLap2.getStartTime()));
                    }
                };
                List listSortedWith2 = CollectionsKt.sortedWith(list, new Comparator() { // from class: com.realsil.sdk.bbpro.x1.b
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ExerciseSessionRecord._init_$lambda$7(exerciseSessionRecord$sortedLaps$1, obj, obj2);
                    }
                });
                int lastIndex2 = CollectionsKt.getLastIndex(listSortedWith2);
                while (i2 < lastIndex2) {
                    Instant endTime3 = ((ExerciseLap) listSortedWith2.get(i2)).getEndTime();
                    i2++;
                    if (endTime3.isAfter(((ExerciseLap) listSortedWith2.get(i2)).getStartTime())) {
                        throw new IllegalArgumentException("laps can not overlap.");
                    }
                }
                if (!((ExerciseLap) CollectionsKt.first(listSortedWith2)).getStartTime().isBefore(getStartTime())) {
                    if (((ExerciseLap) CollectionsKt.last(listSortedWith2)).getEndTime().isAfter(getEndTime())) {
                        throw new IllegalArgumentException("laps can not be out of parent time range.");
                    }
                } else {
                    throw new IllegalArgumentException("laps can not be out of parent time range.");
                }
            }
            ExerciseRouteResult exerciseRouteResult2 = this.exerciseRouteResult;
            if (!(exerciseRouteResult2 instanceof ExerciseRouteResult.Data) || ((ExerciseRouteResult.Data) exerciseRouteResult2).getExerciseRoute().getRoute().isEmpty()) {
                return;
            }
            List<ExerciseRoute.Location> route = ((ExerciseRouteResult.Data) this.exerciseRouteResult).getExerciseRoute().getRoute();
            Iterator<T> it2 = route.iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    Instant time = ((ExerciseRoute.Location) next).getTime();
                    do {
                        Object next2 = it2.next();
                        Instant time2 = ((ExerciseRoute.Location) next2).getTime();
                        if (time.compareTo(time2) > 0) {
                            next = next2;
                            time = time2;
                        }
                    } while (it2.hasNext());
                }
                Instant time3 = ((ExerciseRoute.Location) next).getTime();
                Iterator<T> it3 = route.iterator();
                if (it3.hasNext()) {
                    Object next3 = it3.next();
                    if (it3.hasNext()) {
                        Instant time4 = ((ExerciseRoute.Location) next3).getTime();
                        do {
                            Object next4 = it3.next();
                            Instant time5 = ((ExerciseRoute.Location) next4).getTime();
                            if (time4.compareTo(time5) < 0) {
                                next3 = next4;
                                time4 = time5;
                            }
                        } while (it3.hasNext());
                    }
                    Instant time6 = ((ExerciseRoute.Location) next3).getTime();
                    if (time3.isBefore(getStartTime()) || !time6.isBefore(getEndTime())) {
                        throw new IllegalArgumentException("route can not be out of parent time range.");
                    }
                    return;
                }
                throw new NoSuchElementException();
            }
            throw new NoSuchElementException();
        }
        throw new IllegalArgumentException("startTime must be before endTime.");
    }

    public /* synthetic */ ExerciseSessionRecord(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, androidx.health.connect.client.records.metadata.Metadata metadata, int i, String str, String str2, List list, List list2, ExerciseRouteResult exerciseRouteResult, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, instant2, zoneOffset2, metadata, i, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? null : str2, (List<ExerciseSegment>) ((i2 & 256) != 0 ? CollectionsKt.emptyList() : list), (List<ExerciseLap>) ((i2 & 512) != 0 ? CollectionsKt.emptyList() : list2), (i2 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? new ExerciseRouteResult.NoData() : exerciseRouteResult, (i2 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? null : str3);
    }

    public /* synthetic */ ExerciseSessionRecord(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, androidx.health.connect.client.records.metadata.Metadata metadata, int i, String str, String str2, List list, List list2, ExerciseRoute exerciseRoute, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, instant2, zoneOffset2, metadata, i, (i2 & 64) != 0 ? null : str, (i2 & 128) != 0 ? null : str2, (List<ExerciseSegment>) ((i2 & 256) != 0 ? CollectionsKt.emptyList() : list), (List<ExerciseLap>) ((i2 & 512) != 0 ? CollectionsKt.emptyList() : list2), (i2 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? null : exerciseRoute, (i2 & EqConstants.CodeIndex.GAMING_MODE_EQ) != 0 ? null : str3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, int i, @Nullable String str, @Nullable String str2, @NotNull List<ExerciseSegment> segments, @NotNull List<ExerciseLap> laps, @Nullable ExerciseRoute exerciseRoute, @Nullable String str3) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, i, str, str2, segments, laps, exerciseRoute != null ? new ExerciseRouteResult.Data(exerciseRoute) : new ExerciseRouteResult.NoData(), str3);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(segments, "segments");
        Intrinsics.checkNotNullParameter(laps, "laps");
    }
}
