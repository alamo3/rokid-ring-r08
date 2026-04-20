package androidx.health.connect.client.records;

import com.realsil.sdk.bbpro.equalizer.EqConstants;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.TemporalAmount;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b-\u0018\u0000 H2\u00020\u0001:\u0001IBu\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0016Bc\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u0017BO\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0015\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010&\u001a\u0004\b.\u0010(R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u0010*\u001a\u0004\b0\u0010,R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b\u000b\u00107R\u001d\u0010\r\u001a\u00020\f8\u0006¢\u0006\u0012\n\u0004\b8\u00109\u0012\u0004\b;\u0010<\u001a\u0004\b:\u0010\"R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010$R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010$R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\bF\u0010>\u001a\u0004\bG\u0010$¨\u0006J"}, d2 = {"Landroidx/health/connect/client/records/PlannedExerciseSessionRecord;", "Landroidx/health/connect/client/records/IntervalRecord;", "Ljava/time/Instant;", "startTime", "Ljava/time/ZoneOffset;", "startZoneOffset", "endTime", "endZoneOffset", "Landroidx/health/connect/client/records/metadata/Metadata;", "metadata", "", "hasExplicitTime", "", "exerciseType", "", "completedExerciseSessionId", "", "Landroidx/health/connect/client/records/PlannedExerciseBlock;", "blocks", "title", "notes", "<init>", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;ZILjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/time/Instant;Ljava/time/ZoneOffset;Ljava/time/Instant;Ljava/time/ZoneOffset;Landroidx/health/connect/client/records/metadata/Metadata;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "Ljava/time/LocalDate;", "startDate", "Ljava/time/Duration;", "duration", "(Landroidx/health/connect/client/records/metadata/Metadata;Ljava/time/LocalDate;Ljava/time/Duration;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/time/Instant;", "getStartTime", "()Ljava/time/Instant;", "b", "Ljava/time/ZoneOffset;", "getStartZoneOffset", "()Ljava/time/ZoneOffset;", "c", "getEndTime", "d", "getEndZoneOffset", "e", "Landroidx/health/connect/client/records/metadata/Metadata;", "getMetadata", "()Landroidx/health/connect/client/records/metadata/Metadata;", "f", "Z", "()Z", "g", "I", "getExerciseType", "getExerciseType$annotations", "()V", "h", "Ljava/lang/String;", "getCompletedExerciseSessionId", "i", "Ljava/util/List;", "getBlocks", "()Ljava/util/List;", "j", "getTitle", "k", "getNotes", "l", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlannedExerciseSessionRecord implements IntervalRecord {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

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
    public final boolean hasExplicitTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final int exerciseType;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String completedExerciseSessionId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final List blocks;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String title;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final String notes;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\u00020\u0004*\u00020\u0005H\u0002J\f\u0010\u0006\u001a\u00020\u0005*\u00020\u0007H\u0002¨\u0006\b"}, d2 = {"Landroidx/health/connect/client/records/PlannedExerciseSessionRecord$Companion;", "", "()V", "getOffset", "Ljava/time/ZoneOffset;", "Ljava/time/Instant;", "toPhysicalTimeAtNoon", "Ljava/time/LocalDate;", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final ZoneOffset getOffset(Instant instant) {
            ZoneOffset offset = ZoneId.systemDefault().getRules().getOffset(instant);
            Intrinsics.checkNotNullExpressionValue(offset, "systemDefault().rules.getOffset(this)");
            return offset;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Instant toPhysicalTimeAtNoon(LocalDate localDate) {
            Instant instant = localDate.atTime(LocalTime.NOON).atZone(ZoneId.systemDefault()).toInstant();
            Intrinsics.checkNotNullExpressionValue(instant, "this.atTime(LocalTime.NO…temDefault()).toInstant()");
            return instant;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlannedExerciseSessionRecord(@NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull LocalDate startDate, @NotNull Duration duration, @NotNull List<PlannedExerciseBlock> blocks, int i) {
        this(metadata, startDate, duration, blocks, i, (String) null, (String) null, 96, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
    }

    public static /* synthetic */ void getExerciseType$annotations() {
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlannedExerciseSessionRecord)) {
            return false;
        }
        PlannedExerciseSessionRecord plannedExerciseSessionRecord = (PlannedExerciseSessionRecord) other;
        return Intrinsics.areEqual(getStartTime(), plannedExerciseSessionRecord.getStartTime()) && Intrinsics.areEqual(getStartZoneOffset(), plannedExerciseSessionRecord.getStartZoneOffset()) && Intrinsics.areEqual(getEndTime(), plannedExerciseSessionRecord.getEndTime()) && Intrinsics.areEqual(getEndZoneOffset(), plannedExerciseSessionRecord.getEndZoneOffset()) && this.hasExplicitTime == plannedExerciseSessionRecord.hasExplicitTime && Intrinsics.areEqual(this.blocks, plannedExerciseSessionRecord.blocks) && Intrinsics.areEqual(this.title, plannedExerciseSessionRecord.title) && Intrinsics.areEqual(this.notes, plannedExerciseSessionRecord.notes) && this.exerciseType == plannedExerciseSessionRecord.exerciseType && Intrinsics.areEqual(getMetadata(), plannedExerciseSessionRecord.getMetadata());
    }

    @NotNull
    public final List<PlannedExerciseBlock> getBlocks() {
        return this.blocks;
    }

    @Nullable
    public final String getCompletedExerciseSessionId() {
        return this.completedExerciseSessionId;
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

    public final int getExerciseType() {
        return this.exerciseType;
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

    @JvmName(name = "hasExplicitTime")
    /* JADX INFO: renamed from: hasExplicitTime, reason: from getter */
    public final boolean getHasExplicitTime() {
        return this.hasExplicitTime;
    }

    public int hashCode() {
        int iHashCode = getStartTime().hashCode() * 31;
        ZoneOffset startZoneOffset = getStartZoneOffset();
        int iHashCode2 = (((iHashCode + (startZoneOffset != null ? startZoneOffset.hashCode() : 0)) * 31) + getEndTime().hashCode()) * 31;
        ZoneOffset endZoneOffset = getEndZoneOffset();
        int iHashCode3 = (((((iHashCode2 + (endZoneOffset != null ? endZoneOffset.hashCode() : 0)) * 31) + Boolean.hashCode(this.hasExplicitTime)) * 31) + this.blocks.hashCode()) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.notes;
        int iHashCode5 = (((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.exerciseType) * 31;
        String str3 = this.completedExerciseSessionId;
        return ((iHashCode5 + (str3 != null ? str3.hashCode() : 0)) * 31) + getMetadata().hashCode();
    }

    @NotNull
    public String toString() {
        return "PlannedExerciseSessionRecord(startTime=" + getStartTime() + ", startZoneOffset=" + getStartZoneOffset() + ", endTime=" + getEndTime() + ", endZoneOffset=" + getEndZoneOffset() + ", hasExplicitTime=" + this.hasExplicitTime + ", title=" + this.title + ", notes=" + this.notes + ", exerciseType=" + this.exerciseType + ", completedExerciseSessionId=" + this.completedExerciseSessionId + ", metadata=" + getMetadata() + ", blocks=" + this.blocks + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlannedExerciseSessionRecord(@NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull LocalDate startDate, @NotNull Duration duration, @NotNull List<PlannedExerciseBlock> blocks, int i, @Nullable String str) {
        this(metadata, startDate, duration, blocks, i, str, (String) null, 64, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlannedExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull List<PlannedExerciseBlock> blocks, int i) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, blocks, i, (String) null, (String) null, 384, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlannedExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull List<PlannedExerciseBlock> blocks, int i, @Nullable String str) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, blocks, i, str, (String) null, 256, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
    }

    public PlannedExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, boolean z, int i, @Nullable String str, @NotNull List<PlannedExerciseBlock> blocks, @Nullable String str2, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        this.startTime = startTime;
        this.startZoneOffset = zoneOffset;
        this.endTime = endTime;
        this.endZoneOffset = zoneOffset2;
        this.metadata = metadata;
        this.hasExplicitTime = z;
        this.exerciseType = i;
        this.completedExerciseSessionId = str;
        this.blocks = blocks;
        this.title = str2;
        this.notes = str3;
        if (!getStartTime().isBefore(getEndTime())) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    public /* synthetic */ PlannedExerciseSessionRecord(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, androidx.health.connect.client.records.metadata.Metadata metadata, boolean z, int i, String str, List list, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, instant2, zoneOffset2, metadata, z, i, str, (List<PlannedExerciseBlock>) list, (i2 & 512) != 0 ? null : str2, (i2 & EqConstants.CodeIndex.REALTIME_EQ_2) != 0 ? null : str3);
    }

    public /* synthetic */ PlannedExerciseSessionRecord(Instant instant, ZoneOffset zoneOffset, Instant instant2, ZoneOffset zoneOffset2, androidx.health.connect.client.records.metadata.Metadata metadata, List list, int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(instant, zoneOffset, instant2, zoneOffset2, metadata, (List<PlannedExerciseBlock>) list, i, (i2 & 128) != 0 ? null : str, (i2 & 256) != 0 ? null : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlannedExerciseSessionRecord(@NotNull Instant startTime, @Nullable ZoneOffset zoneOffset, @NotNull Instant endTime, @Nullable ZoneOffset zoneOffset2, @NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull List<PlannedExerciseBlock> blocks, int i, @Nullable String str, @Nullable String str2) {
        this(startTime, zoneOffset, endTime, zoneOffset2, metadata, true, i, (String) null, blocks, str, str2);
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
    }

    public /* synthetic */ PlannedExerciseSessionRecord(androidx.health.connect.client.records.metadata.Metadata metadata, LocalDate localDate, Duration duration, List list, int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(metadata, localDate, duration, (List<PlannedExerciseBlock>) list, i, (i2 & 32) != 0 ? null : str, (i2 & 64) != 0 ? null : str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @JvmOverloads
    public PlannedExerciseSessionRecord(@NotNull androidx.health.connect.client.records.metadata.Metadata metadata, @NotNull LocalDate startDate, @NotNull Duration duration, @NotNull List<PlannedExerciseBlock> blocks, int i, @Nullable String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(duration, "duration");
        Intrinsics.checkNotNullParameter(blocks, "blocks");
        Companion companion = INSTANCE;
        Instant physicalTimeAtNoon = companion.toPhysicalTimeAtNoon(startDate);
        ZoneOffset offset = companion.getOffset(companion.toPhysicalTimeAtNoon(startDate));
        Instant instantPlus = companion.toPhysicalTimeAtNoon(startDate).plus((TemporalAmount) duration);
        Intrinsics.checkNotNullExpressionValue(instantPlus, "startDate.toPhysicalTimeAtNoon().plus(duration)");
        Instant instantPlus2 = companion.toPhysicalTimeAtNoon(startDate).plus((TemporalAmount) duration);
        Intrinsics.checkNotNullExpressionValue(instantPlus2, "startDate.toPhysicalTimeAtNoon().plus(duration)");
        this(physicalTimeAtNoon, offset, instantPlus, companion.getOffset(instantPlus2), metadata, false, i, (String) null, blocks, str, str2);
    }
}
