package androidx.health.connect.client.records;

import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.impl.platform.records.RecordConvertersKt;
import androidx.health.connect.client.units.Pressure;
import androidx.health.connect.client.units.PressureKt;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b#\u0018\u0000 42\u00020\u0001:\u000556789BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001d\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\u0012\n\u0004\b,\u0010-\u0012\u0004\b/\u00100\u001a\u0004\b.\u0010\u0016R\u001d\u0010\r\u001a\u00020\u000b8\u0006¢\u0006\u0012\n\u0004\b1\u0010-\u0012\u0004\b3\u00100\u001a\u0004\b2\u0010\u0016¨\u0006:"}, d2 = {"Landroidx/health/connect/client/records/BloodPressureRecord;", "Landroidx/health/connect/client/records/InstantaneousRecord;", "Ljava/time/Instant;", "time", "Ljava/time/ZoneOffset;", "zoneOffset", "Landroidx/health/connect/client/records/metadata/Metadata;", "metadata", "Landroidx/health/connect/client/units/Pressure;", "systolic", "diastolic", "", "bodyPosition", "measurementLocation", "<init>", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;Landroidx/health/connect/client/units/Pressure;Landroidx/health/connect/client/units/Pressure;II)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getTime", "()Ljava/time/Instant;", "b", "Ljava/time/ZoneOffset;", "getZoneOffset", "()Ljava/time/ZoneOffset;", "c", "Landroidx/health/connect/client/records/metadata/Metadata;", "getMetadata", "()Landroidx/health/connect/client/records/metadata/Metadata;", "d", "Landroidx/health/connect/client/units/Pressure;", "getSystolic", "()Landroidx/health/connect/client/units/Pressure;", "e", "getDiastolic", "f", "I", "getBodyPosition", "getBodyPosition$annotations", "()V", "g", "getMeasurementLocation", "getMeasurementLocation$annotations", "h", "BodyPosition", "BodyPositions", "Companion", "MeasurementLocation", "MeasurementLocations", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BloodPressureRecord implements InstantaneousRecord {
    public static final Map i;
    public static final Map j;
    public static final Map k;
    public static final Map l;
    public static final Pressure m;
    public static final Pressure n;
    public static final Pressure o;
    public static final Pressure p;
    public static final AggregateMetric q;
    public static final AggregateMetric r;
    public static final AggregateMetric s;
    public static final AggregateMetric t;
    public static final AggregateMetric u;
    public static final AggregateMetric v;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Instant time;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ZoneOffset zoneOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final androidx.health.connect.client.records.metadata.Metadata metadata;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Pressure systolic;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Pressure diastolic;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final int bodyPosition;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int measurementLocation;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/health/connect/client/records/BloodPressureRecord$BodyPosition;", "", "<init>", "()V", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class BodyPosition {
        public static final BodyPosition a = new BodyPosition();

        private BodyPosition() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/health/connect/client/records/BloodPressureRecord$BodyPositions;", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface BodyPositions {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/health/connect/client/records/BloodPressureRecord$MeasurementLocation;", "", "<init>", "()V", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class MeasurementLocation {
        public static final MeasurementLocation a = new MeasurementLocation();

        private MeasurementLocation() {
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/health/connect/client/records/BloodPressureRecord$MeasurementLocations;", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public @interface MeasurementLocations {
    }

    static {
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("left_upper_arm", 3), TuplesKt.to("left_wrist", 1), TuplesKt.to("right_upper_arm", 4), TuplesKt.to("right_wrist", 2));
        i = mapMapOf;
        j = UtilsKt.reverse(mapMapOf);
        Map mapMapOf2 = MapsKt.mapOf(TuplesKt.to("lying_down", 3), TuplesKt.to("reclining", 4), TuplesKt.to("sitting_down", 2), TuplesKt.to("standing_up", 1));
        k = mapMapOf2;
        l = UtilsKt.reverse(mapMapOf2);
        m = PressureKt.getMillimetersOfMercury(9.9E-323d);
        n = PressureKt.getMillimetersOfMercury(9.9E-322d);
        o = PressureKt.getMillimetersOfMercury(4.9E-323d);
        p = PressureKt.getMillimetersOfMercury(8.9E-322d);
        AggregateMetric.Companion companion = AggregateMetric.INSTANCE;
        AggregateMetric.AggregationType aggregationType = AggregateMetric.AggregationType.AVERAGE;
        Pressure.Companion companion2 = Pressure.INSTANCE;
        q = companion.doubleMetric$connect_client_release("BloodPressure", aggregationType, "systolic", new BloodPressureRecord$Companion$SYSTOLIC_AVG$1(companion2));
        AggregateMetric.AggregationType aggregationType2 = AggregateMetric.AggregationType.MINIMUM;
        r = companion.doubleMetric$connect_client_release("BloodPressure", aggregationType2, "systolic", new BloodPressureRecord$Companion$SYSTOLIC_MIN$1(companion2));
        AggregateMetric.AggregationType aggregationType3 = AggregateMetric.AggregationType.MAXIMUM;
        s = companion.doubleMetric$connect_client_release("BloodPressure", aggregationType3, "systolic", new BloodPressureRecord$Companion$SYSTOLIC_MAX$1(companion2));
        t = companion.doubleMetric$connect_client_release("BloodPressure", aggregationType, "diastolic", new BloodPressureRecord$Companion$DIASTOLIC_AVG$1(companion2));
        u = companion.doubleMetric$connect_client_release("BloodPressure", aggregationType2, "diastolic", new BloodPressureRecord$Companion$DIASTOLIC_MIN$1(companion2));
        v = companion.doubleMetric$connect_client_release("BloodPressure", aggregationType3, "diastolic", new BloodPressureRecord$Companion$DIASTOLIC_MAX$1(companion2));
    }

    public BloodPressureRecord(@NotNull Instant time, @Nullable ZoneOffset zoneOffset, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull Pressure systolic, @NotNull Pressure diastolic, int i2, int i3) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(systolic, "systolic");
        Intrinsics.checkNotNullParameter(diastolic, "diastolic");
        this.time = time;
        this.zoneOffset = zoneOffset;
        this.metadata = metadata;
        this.systolic = systolic;
        this.diastolic = diastolic;
        this.bodyPosition = i2;
        this.measurementLocation = i3;
        if (Build.VERSION.SDK_INT >= 34) {
            RecordConvertersKt.toPlatformRecord(this);
            return;
        }
        UtilsKt.requireNotLess(systolic, m, "systolic");
        UtilsKt.requireNotMore(systolic, n, "systolic");
        UtilsKt.requireNotLess(diastolic, o, "diastolic");
        UtilsKt.requireNotMore(diastolic, p, "diastolic");
    }

    public static /* synthetic */ void getBodyPosition$annotations() {
    }

    public static /* synthetic */ void getMeasurementLocation$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BloodPressureRecord)) {
            return false;
        }
        BloodPressureRecord bloodPressureRecord = (BloodPressureRecord) other;
        return Intrinsics.areEqual(this.systolic, bloodPressureRecord.systolic) && Intrinsics.areEqual(this.diastolic, bloodPressureRecord.diastolic) && this.bodyPosition == bloodPressureRecord.bodyPosition && this.measurementLocation == bloodPressureRecord.measurementLocation && Intrinsics.areEqual(getTime(), bloodPressureRecord.getTime()) && Intrinsics.areEqual(getZoneOffset(), bloodPressureRecord.getZoneOffset()) && Intrinsics.areEqual(getMetadata(), bloodPressureRecord.getMetadata());
    }

    public final int getBodyPosition() {
        return this.bodyPosition;
    }

    @NotNull
    public final Pressure getDiastolic() {
        return this.diastolic;
    }

    public final int getMeasurementLocation() {
        return this.measurementLocation;
    }

    @Override // androidx.health.connect.client.records.InstantaneousRecord, androidx.health.connect.client.records.Record
    @NotNull
    public androidx.health.connect.client.records.metadata.Metadata getMetadata() {
        return this.metadata;
    }

    @NotNull
    public final Pressure getSystolic() {
        return this.systolic;
    }

    @Override // androidx.health.connect.client.records.InstantaneousRecord
    @NotNull
    public Instant getTime() {
        return this.time;
    }

    @Override // androidx.health.connect.client.records.InstantaneousRecord
    @Nullable
    public ZoneOffset getZoneOffset() {
        return this.zoneOffset;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.systolic.hashCode() * 31) + this.diastolic.hashCode()) * 31) + this.bodyPosition) * 31) + this.measurementLocation) * 31) + getTime().hashCode()) * 31;
        ZoneOffset zoneOffset = getZoneOffset();
        return ((iHashCode + (zoneOffset != null ? zoneOffset.hashCode() : 0)) * 31) + getMetadata().hashCode();
    }

    @NotNull
    public String toString() {
        return "BloodPressureRecord(time=" + getTime() + ", zoneOffset=" + getZoneOffset() + ", systolic=" + this.systolic + ", diastolic=" + this.diastolic + ", bodyPosition=" + this.bodyPosition + ", measurementLocation=" + this.measurementLocation + ", metadata=" + getMetadata() + ')';
    }

    public /* synthetic */ BloodPressureRecord(Instant instant, ZoneOffset zoneOffset, androidx.health.connect.client.records.metadata.Metadata metadata, Pressure pressure, Pressure pressure2, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, metadata, pressure, pressure2, (i4 & 32) != 0 ? 0 : i2, (i4 & 64) != 0 ? 0 : i3);
    }
}
