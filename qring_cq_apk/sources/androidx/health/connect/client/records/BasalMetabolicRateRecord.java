package androidx.health.connect.client.records;

import androidx.health.connect.client.aggregate.AggregateMetric;
import androidx.health.connect.client.units.Energy;
import androidx.health.connect.client.units.Power;
import androidx.health.connect.client.units.PowerKt;
import java.time.Instant;
import java.time.ZoneOffset;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u0000 '2\u00020\u0001:\u0001(B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006)"}, d2 = {"Landroidx/health/connect/client/records/BasalMetabolicRateRecord;", "Landroidx/health/connect/client/records/InstantaneousRecord;", "Ljava/time/Instant;", "time", "Ljava/time/ZoneOffset;", "zoneOffset", "Landroidx/health/connect/client/units/Power;", "basalMetabolicRate", "Landroidx/health/connect/client/records/metadata/Metadata;", "metadata", "<init>", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/units/Power;Landroidx/health/connect/client/records/metadata/Metadata;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getTime", "()Ljava/time/Instant;", "b", "Ljava/time/ZoneOffset;", "getZoneOffset", "()Ljava/time/ZoneOffset;", "c", "Landroidx/health/connect/client/units/Power;", "getBasalMetabolicRate", "()Landroidx/health/connect/client/units/Power;", "d", "Landroidx/health/connect/client/records/metadata/Metadata;", "getMetadata", "()Landroidx/health/connect/client/records/metadata/Metadata;", "e", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class BasalMetabolicRateRecord implements InstantaneousRecord {
    public static final Power f = PowerKt.getKilocaloriesPerDay(4.9407E-320d);
    public static final AggregateMetric g = AggregateMetric.INSTANCE.doubleMetric$connect_client_release("BasalCaloriesBurned", AggregateMetric.AggregationType.TOTAL, "energy", new BasalMetabolicRateRecord$Companion$BASAL_CALORIES_TOTAL$1(Energy.INSTANCE));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Instant time;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ZoneOffset zoneOffset;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Power basalMetabolicRate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final androidx.health.connect.client.records.metadata.Metadata metadata;

    public BasalMetabolicRateRecord(@NotNull Instant time, @Nullable ZoneOffset zoneOffset, @NotNull Power basalMetabolicRate, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata) {
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(basalMetabolicRate, "basalMetabolicRate");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        this.time = time;
        this.zoneOffset = zoneOffset;
        this.basalMetabolicRate = basalMetabolicRate;
        this.metadata = metadata;
        UtilsKt.requireNotLess(basalMetabolicRate, basalMetabolicRate.zero$connect_client_release(), "bmr");
        UtilsKt.requireNotMore(basalMetabolicRate, f, "bmr");
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BasalMetabolicRateRecord)) {
            return false;
        }
        BasalMetabolicRateRecord basalMetabolicRateRecord = (BasalMetabolicRateRecord) other;
        return Intrinsics.areEqual(this.basalMetabolicRate, basalMetabolicRateRecord.basalMetabolicRate) && Intrinsics.areEqual(getTime(), basalMetabolicRateRecord.getTime()) && Intrinsics.areEqual(getZoneOffset(), basalMetabolicRateRecord.getZoneOffset()) && Intrinsics.areEqual(getMetadata(), basalMetabolicRateRecord.getMetadata());
    }

    @NotNull
    public final Power getBasalMetabolicRate() {
        return this.basalMetabolicRate;
    }

    @Override // androidx.health.connect.client.records.InstantaneousRecord, androidx.health.connect.client.records.Record
    @NotNull
    public androidx.health.connect.client.records.metadata.Metadata getMetadata() {
        return this.metadata;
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
        int iHashCode = ((this.basalMetabolicRate.hashCode() * 31) + getTime().hashCode()) * 31;
        ZoneOffset zoneOffset = getZoneOffset();
        return ((iHashCode + (zoneOffset != null ? zoneOffset.hashCode() : 0)) * 31) + getMetadata().hashCode();
    }

    @NotNull
    public String toString() {
        return "BasalMetabolicRateRecord(time=" + getTime() + ", zoneOffset=" + getZoneOffset() + ", basalMetabolicRate=" + this.basalMetabolicRate + ", metadata=" + getMetadata() + ')';
    }
}
