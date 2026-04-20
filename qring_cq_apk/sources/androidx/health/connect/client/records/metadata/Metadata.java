package androidx.health.connect.client.records.metadata;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.time.Instant;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b#\u0018\u0000 32\u00020\u0001:\u00014BQ\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u0018R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102¨\u00065"}, d2 = {"Landroidx/health/connect/client/records/metadata/Metadata;", "", "", "recordingMethod", "", "id", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "dataOrigin", "Ljava/time/Instant;", "lastModifiedTime", "clientRecordId", "", "clientRecordVersion", "Landroidx/health/connect/client/records/metadata/Device;", "device", "<init>", "(ILjava/lang/String;Landroidx/health/connect/client/records/metadata/DataOrigin;Ljava/time/Instant;Ljava/lang/String;JLandroidx/health/connect/client/records/metadata/Device;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "I", "getRecordingMethod", "getRecordingMethod$annotations", "()V", "b", "Ljava/lang/String;", "getId", "c", "Landroidx/health/connect/client/records/metadata/DataOrigin;", "getDataOrigin", "()Landroidx/health/connect/client/records/metadata/DataOrigin;", "d", "Ljava/time/Instant;", "getLastModifiedTime", "()Ljava/time/Instant;", "e", "getClientRecordId", "f", "J", "getClientRecordVersion", "()J", "g", "Landroidx/health/connect/client/records/metadata/Device;", "getDevice", "()Landroidx/health/connect/client/records/metadata/Device;", "h", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class Metadata {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int recordingMethod;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String id;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final DataOrigin dataOrigin;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Instant lastModifiedTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String clientRecordId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final long clientRecordVersion;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Device device;

    @kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0019B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0007J\u0010\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J\"\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007J\u0018\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0007J\u0014\u0010\u0015\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J&\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001c\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u0014\u0010\u0017\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J&\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007J\u001c\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Landroidx/health/connect/client/records/metadata/Metadata$Companion;", "", "()V", "EMPTY_ID", "", "RECORDING_METHOD_ACTIVELY_RECORDED", "", "RECORDING_METHOD_AUTOMATICALLY_RECORDED", "RECORDING_METHOD_MANUAL_ENTRY", "RECORDING_METHOD_UNKNOWN", "activelyRecorded", "Landroidx/health/connect/client/records/metadata/Metadata;", "device", "Landroidx/health/connect/client/records/metadata/Device;", "clientRecordId", "clientRecordVersion", "", "activelyRecordedWithId", "id", "autoRecorded", "autoRecordedWithId", "manualEntry", "manualEntryWithId", "unknownRecordingMethod", "unknownRecordingMethodWithId", "RecordingMethod", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {

        @kotlin.Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/health/connect/client/records/metadata/Metadata$Companion$RecordingMethod;", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface RecordingMethod {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Metadata activelyRecorded$default(Companion companion, Device device, String str, long j, int i, Object obj) {
            if ((i & 4) != 0) {
                j = 0;
            }
            return companion.activelyRecorded(device, str, j);
        }

        public static /* synthetic */ Metadata autoRecorded$default(Companion companion, Device device, String str, long j, int i, Object obj) {
            if ((i & 4) != 0) {
                j = 0;
            }
            return companion.autoRecorded(device, str, j);
        }

        public static /* synthetic */ Metadata manualEntry$default(Companion companion, Device device, int i, Object obj) {
            if ((i & 1) != 0) {
                device = null;
            }
            return companion.manualEntry(device);
        }

        public static /* synthetic */ Metadata manualEntryWithId$default(Companion companion, String str, Device device, int i, Object obj) {
            if ((i & 2) != 0) {
                device = null;
            }
            return companion.manualEntryWithId(str, device);
        }

        public static /* synthetic */ Metadata unknownRecordingMethod$default(Companion companion, Device device, int i, Object obj) {
            if ((i & 1) != 0) {
                device = null;
            }
            return companion.unknownRecordingMethod(device);
        }

        public static /* synthetic */ Metadata unknownRecordingMethodWithId$default(Companion companion, String str, Device device, int i, Object obj) {
            if ((i & 2) != 0) {
                device = null;
            }
            return companion.unknownRecordingMethodWithId(str, device);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata activelyRecorded(@NotNull Device device, @NotNull String clientRecordId) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return activelyRecorded$default(this, device, clientRecordId, 0L, 4, null);
        }

        @JvmStatic
        @NotNull
        public final Metadata activelyRecordedWithId(@NotNull String id, @NotNull Device device) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(device, "device");
            return new Metadata(1, id, null, null, null, 0L, device, 60, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata autoRecorded(@NotNull Device device, @NotNull String clientRecordId) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return autoRecorded$default(this, device, clientRecordId, 0L, 4, null);
        }

        @JvmStatic
        @NotNull
        public final Metadata autoRecordedWithId(@NotNull String id, @NotNull Device device) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(device, "device");
            return new Metadata(2, id, null, null, null, 0L, device, 60, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntry() {
            return manualEntry$default(this, null, 1, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntryWithId(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return manualEntryWithId$default(this, id, null, 2, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethod() {
            return unknownRecordingMethod$default(this, null, 1, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethodWithId(@NotNull String id) {
            Intrinsics.checkNotNullParameter(id, "id");
            return unknownRecordingMethodWithId$default(this, id, null, 2, null);
        }

        private Companion() {
        }

        public static /* synthetic */ Metadata manualEntry$default(Companion companion, String str, long j, Device device, int i, Object obj) {
            if ((i & 2) != 0) {
                j = 0;
            }
            if ((i & 4) != 0) {
                device = null;
            }
            return companion.manualEntry(str, j, device);
        }

        public static /* synthetic */ Metadata unknownRecordingMethod$default(Companion companion, String str, long j, Device device, int i, Object obj) {
            if ((i & 2) != 0) {
                j = 0;
            }
            if ((i & 4) != 0) {
                device = null;
            }
            return companion.unknownRecordingMethod(str, j, device);
        }

        @JvmStatic
        @NotNull
        public final Metadata activelyRecorded(@NotNull Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            return new Metadata(1, null, null, null, null, 0L, device, 62, null);
        }

        @JvmStatic
        @NotNull
        public final Metadata autoRecorded(@NotNull Device device) {
            Intrinsics.checkNotNullParameter(device, "device");
            return new Metadata(2, null, null, null, null, 0L, device, 62, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntry(@NotNull String clientRecordId) {
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return manualEntry$default(this, clientRecordId, 0L, null, 6, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntryWithId(@NotNull String id, @Nullable Device device) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Metadata(3, id, null, null, null, 0L, device, 60, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethod(@NotNull String clientRecordId) {
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return unknownRecordingMethod$default(this, clientRecordId, 0L, null, 6, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethodWithId(@NotNull String id, @Nullable Device device) {
            Intrinsics.checkNotNullParameter(id, "id");
            return new Metadata(0, id, null, null, null, 0L, device, 60, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata activelyRecorded(@NotNull Device device, @NotNull String clientRecordId, long clientRecordVersion) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return new Metadata(1, null, null, null, clientRecordId, clientRecordVersion, device, 14, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata autoRecorded(@NotNull Device device, @NotNull String clientRecordId, long clientRecordVersion) {
            Intrinsics.checkNotNullParameter(device, "device");
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return new Metadata(2, null, null, null, clientRecordId, clientRecordVersion, device, 14, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntry(@NotNull String clientRecordId, long j) {
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return manualEntry$default(this, clientRecordId, j, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethod(@NotNull String clientRecordId, long j) {
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return unknownRecordingMethod$default(this, clientRecordId, j, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntry(@Nullable Device device) {
            return new Metadata(3, null, null, null, null, 0L, device, 62, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethod(@Nullable Device device) {
            return new Metadata(0, null, null, null, null, 0L, device, 62, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata manualEntry(@NotNull String clientRecordId, long clientRecordVersion, @Nullable Device device) {
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return new Metadata(3, null, null, null, clientRecordId, clientRecordVersion, device, 14, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Metadata unknownRecordingMethod(@NotNull String clientRecordId, long clientRecordVersion, @Nullable Device device) {
            Intrinsics.checkNotNullParameter(clientRecordId, "clientRecordId");
            return new Metadata(0, null, null, null, clientRecordId, clientRecordVersion, device, 14, null);
        }
    }

    public Metadata(int i, @NotNull String id, @NotNull DataOrigin dataOrigin, @NotNull Instant lastModifiedTime, @Nullable String str, long j, @Nullable Device device) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(dataOrigin, "dataOrigin");
        Intrinsics.checkNotNullParameter(lastModifiedTime, "lastModifiedTime");
        this.recordingMethod = i;
        this.id = id;
        this.dataOrigin = dataOrigin;
        this.lastModifiedTime = lastModifiedTime;
        this.clientRecordId = str;
        this.clientRecordVersion = j;
        this.device = device;
    }

    @JvmStatic
    @NotNull
    public static final Metadata activelyRecorded(@NotNull Device device) {
        return INSTANCE.activelyRecorded(device);
    }

    @JvmStatic
    @NotNull
    public static final Metadata activelyRecordedWithId(@NotNull String str, @NotNull Device device) {
        return INSTANCE.activelyRecordedWithId(str, device);
    }

    @JvmStatic
    @NotNull
    public static final Metadata autoRecorded(@NotNull Device device) {
        return INSTANCE.autoRecorded(device);
    }

    @JvmStatic
    @NotNull
    public static final Metadata autoRecordedWithId(@NotNull String str, @NotNull Device device) {
        return INSTANCE.autoRecordedWithId(str, device);
    }

    public static /* synthetic */ void getRecordingMethod$annotations() {
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntry() {
        return INSTANCE.manualEntry();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntryWithId(@NotNull String str) {
        return INSTANCE.manualEntryWithId(str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethod() {
        return INSTANCE.unknownRecordingMethod();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethodWithId(@NotNull String str) {
        return INSTANCE.unknownRecordingMethodWithId(str);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Metadata)) {
            return false;
        }
        Metadata metadata = (Metadata) other;
        return Intrinsics.areEqual(this.id, metadata.id) && Intrinsics.areEqual(this.dataOrigin, metadata.dataOrigin) && Intrinsics.areEqual(this.lastModifiedTime, metadata.lastModifiedTime) && Intrinsics.areEqual(this.clientRecordId, metadata.clientRecordId) && this.clientRecordVersion == metadata.clientRecordVersion && Intrinsics.areEqual(this.device, metadata.device) && this.recordingMethod == metadata.recordingMethod;
    }

    @Nullable
    public final String getClientRecordId() {
        return this.clientRecordId;
    }

    public final long getClientRecordVersion() {
        return this.clientRecordVersion;
    }

    @NotNull
    public final DataOrigin getDataOrigin() {
        return this.dataOrigin;
    }

    @Nullable
    public final Device getDevice() {
        return this.device;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final Instant getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public final int getRecordingMethod() {
        return this.recordingMethod;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.dataOrigin.hashCode()) * 31) + this.lastModifiedTime.hashCode()) * 31;
        String str = this.clientRecordId;
        int iHashCode2 = (((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + Long.hashCode(this.clientRecordVersion)) * 31;
        Device device = this.device;
        return ((iHashCode2 + (device != null ? device.hashCode() : 0)) * 31) + Integer.hashCode(this.recordingMethod);
    }

    @NotNull
    public String toString() {
        return "Metadata(id='" + this.id + "', dataOrigin=" + this.dataOrigin + ", lastModifiedTime=" + this.lastModifiedTime + ", clientRecordId=" + this.clientRecordId + ", clientRecordVersion=" + this.clientRecordVersion + ", device=" + this.device + ", recordingMethod=" + this.recordingMethod + ')';
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata activelyRecorded(@NotNull Device device, @NotNull String str) {
        return INSTANCE.activelyRecorded(device, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata autoRecorded(@NotNull Device device, @NotNull String str) {
        return INSTANCE.autoRecorded(device, str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntry(@Nullable Device device) {
        return INSTANCE.manualEntry(device);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntryWithId(@NotNull String str, @Nullable Device device) {
        return INSTANCE.manualEntryWithId(str, device);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethod(@Nullable Device device) {
        return INSTANCE.unknownRecordingMethod(device);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethodWithId(@NotNull String str, @Nullable Device device) {
        return INSTANCE.unknownRecordingMethodWithId(str, device);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata activelyRecorded(@NotNull Device device, @NotNull String str, long j) {
        return INSTANCE.activelyRecorded(device, str, j);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata autoRecorded(@NotNull Device device, @NotNull String str, long j) {
        return INSTANCE.autoRecorded(device, str, j);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntry(@NotNull String str) {
        return INSTANCE.manualEntry(str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethod(@NotNull String str) {
        return INSTANCE.unknownRecordingMethod(str);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntry(@NotNull String str, long j) {
        return INSTANCE.manualEntry(str, j);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethod(@NotNull String str, long j) {
        return INSTANCE.unknownRecordingMethod(str, j);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata manualEntry(@NotNull String str, long j, @Nullable Device device) {
        return INSTANCE.manualEntry(str, j, device);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Metadata unknownRecordingMethod(@NotNull String str, long j, @Nullable Device device) {
        return INSTANCE.unknownRecordingMethod(str, j, device);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Metadata(int i, String str, DataOrigin dataOrigin, Instant instant, String str2, long j, Device device, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        Instant EPOCH;
        String str3 = (i2 & 2) != 0 ? "" : str;
        DataOrigin dataOrigin2 = (i2 & 4) != 0 ? new DataOrigin("") : dataOrigin;
        if ((i2 & 8) != 0) {
            EPOCH = Instant.EPOCH;
            Intrinsics.checkNotNullExpressionValue(EPOCH, "EPOCH");
        } else {
            EPOCH = instant;
        }
        this(i, str3, dataOrigin2, EPOCH, (i2 & 16) != 0 ? null : str2, (i2 & 32) != 0 ? 0L : j, (i2 & 64) == 0 ? device : null);
    }
}
