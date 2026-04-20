package androidx.health.connect.client.records;

import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.units.Temperature;
import androidx.health.connect.client.units.TemperatureDelta;
import androidx.health.connect.client.units.TemperatureKt;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b!\u0018\u0000 82\u00020\u0001:\u00029:BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u0019¨\u0006;"}, d2 = {"Landroidx/health/connect/client/records/SkinTemperatureRecord;", "Landroidx/health/connect/client/records/IntervalRecord;", "Ljava/time/Instant;", "startTime", "Ljava/time/ZoneOffset;", "startZoneOffset", "endTime", "endZoneOffset", "Landroidx/health/connect/client/records/metadata/Metadata;", "metadata", "", "Landroidx/health/connect/client/records/SkinTemperatureRecord$Delta;", "deltas", "Landroidx/health/connect/client/units/Temperature;", "baseline", "", "measurementLocation", "<init>", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;Ljava/util/List;Landroidx/health/connect/client/units/Temperature;I)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "b", "Ljava/time/ZoneOffset;", "getStartZoneOffset", "()Ljava/time/ZoneOffset;", "c", "getEndTime", "d", "getEndZoneOffset", "e", "Landroidx/health/connect/client/records/metadata/Metadata;", "getMetadata", "()Landroidx/health/connect/client/records/metadata/Metadata;", "f", "Ljava/util/List;", "getDeltas", "()Ljava/util/List;", "g", "Landroidx/health/connect/client/units/Temperature;", "getBaseline", "()Landroidx/health/connect/client/units/Temperature;", "h", "I", "getMeasurementLocation", "i", "Companion", "Delta", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkinTemperatureRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkinTemperatureRecord.kt\nandroidx/health/connect/client/records/SkinTemperatureRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n1#2:262\n2310#3,14:263\n1940#3,14:277\n*S KotlinDebug\n*F\n+ 1 SkinTemperatureRecord.kt\nandroidx/health/connect/client/records/SkinTemperatureRecord\n*L\n84#1:263,14\n87#1:277,14\n*E\n"})
public final class SkinTemperatureRecord implements IntervalRecord {
    public static final Temperature j = TemperatureKt.getCelsius(0.0d);
    public static final Temperature k = TemperatureKt.getCelsius(4.94E-322d);
    public static final AggregateMetric l;
    public static final AggregateMetric m;
    public static final AggregateMetric n;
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
    public final List deltas;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Temperature baseline;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final int measurementLocation;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Landroidx/health/connect/client/records/SkinTemperatureRecord$Delta;", "", "Ljava/time/Instant;", "time", "Landroidx/health/connect/client/units/TemperatureDelta;", "delta", "<init>", "(Ljava/time/Instant;Landroidx/health/connect/client/units/TemperatureDelta;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getTime", "()Ljava/time/Instant;", "b", "Landroidx/health/connect/client/units/TemperatureDelta;", "getDelta", "()Landroidx/health/connect/client/units/TemperatureDelta;", "c", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Delta {
        public static final TemperatureDelta d;
        public static final TemperatureDelta e;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Instant time;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final TemperatureDelta delta;

        static {
            TemperatureDelta.Companion companion = TemperatureDelta.INSTANCE;
            d = companion.celsius(-30.0d);
            e = companion.celsius(30.0d);
        }

        public Delta(@NotNull Instant time, @NotNull TemperatureDelta delta) {
            Intrinsics.checkNotNullParameter(time, "time");
            Intrinsics.checkNotNullParameter(delta, "delta");
            this.time = time;
            this.delta = delta;
            UtilsKt.requireNotLess(delta, d, "delta");
            UtilsKt.requireNotMore(delta, e, "delta");
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(Delta.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type androidx.health.connect.client.records.SkinTemperatureRecord.Delta");
            Delta delta = (Delta) other;
            return Intrinsics.areEqual(this.time, delta.time) && Intrinsics.areEqual(this.delta, delta.delta);
        }

        @NotNull
        public final TemperatureDelta getDelta() {
            return this.delta;
        }

        @NotNull
        public final Instant getTime() {
            return this.time;
        }

        public int hashCode() {
            return (this.time.hashCode() * 31) + this.delta.hashCode();
        }

        @NotNull
        public String toString() {
            return "Delta(time=" + this.time + ", delta=" + this.delta + ')';
        }
    }

    static {
        AggregateMetric.Companion companion = AggregateMetric.INSTANCE;
        AggregateMetric.AggregationType aggregationType = AggregateMetric.AggregationType.AVERAGE;
        TemperatureDelta.Companion companion2 = TemperatureDelta.INSTANCE;
        l = companion.doubleMetric$connect_client_release("SkinTemperature", aggregationType, "temperatureDelta", new SkinTemperatureRecord$Companion$TEMPERATURE_DELTA_AVG$1(companion2));
        m = companion.doubleMetric$connect_client_release("SkinTemperature", AggregateMetric.AggregationType.MINIMUM, "temperatureDelta", new SkinTemperatureRecord$Companion$TEMPERATURE_DELTA_MIN$1(companion2));
        n = companion.doubleMetric$connect_client_release("SkinTemperature", AggregateMetric.AggregationType.MAXIMUM, "temperatureDelta", new SkinTemperatureRecord$Companion$TEMPERATURE_DELTA_MAX$1(companion2));
        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("finger", 1), TuplesKt.to("toe", 2), TuplesKt.to("wrist", 3));
        o = mapMapOf;
        p = UtilsKt.reverse(mapMapOf);
    }

    public SkinTemperatureRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull List<Delta> deltas, @Nullable Temperature temperature, int i) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(deltas, "deltas");
        this.startTime = startTime;
        this.startZoneOffset = zoneOffset;
        this.endTime = endTime;
        this.endZoneOffset = zoneOffset2;
        this.metadata = metadata;
        this.deltas = deltas;
        this.baseline = temperature;
        this.measurementLocation = i;
        if (!getStartTime().isBefore(getEndTime())) {
            throw new IllegalArgumentException("startTime must be before endTime.");
        }
        if (temperature != null) {
            UtilsKt.requireNotLess(temperature, j, "temperature");
            UtilsKt.requireNotMore(temperature, k, "temperature");
        }
        if (deltas.isEmpty()) {
            return;
        }
        Iterator<T> it = deltas.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            Instant time = ((Delta) next).getTime();
            do {
                Object next2 = it.next();
                Instant time2 = ((Delta) next2).getTime();
                if (time.compareTo(time2) > 0) {
                    next = next2;
                    time = time2;
                }
            } while (it.hasNext());
        }
        if (((Delta) next).getTime().isBefore(getStartTime())) {
            throw new IllegalArgumentException("deltas can not be out of parent time range.");
        }
        Iterator it2 = this.deltas.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next3 = it2.next();
        if (it2.hasNext()) {
            Instant time3 = ((Delta) next3).getTime();
            do {
                Object next4 = it2.next();
                Instant time4 = ((Delta) next4).getTime();
                if (time3.compareTo(time4) < 0) {
                    next3 = next4;
                    time3 = time4;
                }
            } while (it2.hasNext());
        }
        if (!((Delta) next3).getTime().isBefore(getEndTime())) {
            throw new IllegalArgumentException("deltas can not be out of parent time range.");
        }
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkinTemperatureRecord)) {
            return false;
        }
        SkinTemperatureRecord skinTemperatureRecord = (SkinTemperatureRecord) other;
        return Intrinsics.areEqual(getStartTime(), skinTemperatureRecord.getStartTime()) && Intrinsics.areEqual(getEndTime(), skinTemperatureRecord.getEndTime()) && Intrinsics.areEqual(getStartZoneOffset(), skinTemperatureRecord.getStartZoneOffset()) && Intrinsics.areEqual(getEndZoneOffset(), skinTemperatureRecord.getEndZoneOffset()) && Intrinsics.areEqual(this.baseline, skinTemperatureRecord.baseline) && this.measurementLocation == skinTemperatureRecord.measurementLocation && Intrinsics.areEqual(this.deltas, skinTemperatureRecord.deltas) && Intrinsics.areEqual(getMetadata(), skinTemperatureRecord.getMetadata());
    }

    @Nullable
    public final Temperature getBaseline() {
        return this.baseline;
    }

    @NotNull
    public final List<Delta> getDeltas() {
        return this.deltas;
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

    public final int getMeasurementLocation() {
        return this.measurementLocation;
    }

    @Override // androidx.health.connect.client.records.IntervalRecord, androidx.health.connect.client.records.Record
    @NotNull
    public androidx.health.connect.client.records.metadata.Metadata getMetadata() {
        return this.metadata;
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

    public int hashCode() {
        int iHashCode = ((getStartTime().hashCode() * 31) + getEndTime().hashCode()) * 31;
        ZoneOffset startZoneOffset = getStartZoneOffset();
        int iHashCode2 = (iHashCode + (startZoneOffset != null ? startZoneOffset.hashCode() : 0)) * 31;
        ZoneOffset endZoneOffset = getEndZoneOffset();
        int iHashCode3 = (iHashCode2 + (endZoneOffset != null ? endZoneOffset.hashCode() : 0)) * 31;
        Temperature temperature = this.baseline;
        return ((((((iHashCode3 + (temperature != null ? temperature.hashCode() : 0)) * 31) + Integer.hashCode(this.measurementLocation)) * 31) + this.deltas.hashCode()) * 31) + getMetadata().hashCode();
    }

    @NotNull
    public String toString() {
        return "SkinTemperatureRecord(startTime=" + getStartTime() + ", startZoneOffset=" + getStartZoneOffset() + ", endTime=" + getEndTime() + ", endZoneOffset=" + getEndZoneOffset() + ", deltas=" + this.deltas + ", baseline=" + this.baseline + ", measurementLocation=" + this.measurementLocation + ", metadata=" + getMetadata() + ')';
    }

    public /* synthetic */ SkinTemperatureRecord(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, androidx.health.connect.client.records.metadata.Metadata metadata, List list, Temperature temperature, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, instant2, zoneOffset2, metadata, list, (i2 & 64) != 0 ? null : temperature, (i2 & 128) != 0 ? 0 : i);
    }
}
