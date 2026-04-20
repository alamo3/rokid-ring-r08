package androidx.health.connect.client.feature;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000b¨\u0006\u001e"}, d2 = {"Landroidx/health/connect/client/feature/HealthConnectVersionInfo;", "", "", "apkVersionCode", "Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "platformVersion", "<init>", "(Ljava/lang/Long;Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;)V", "component1", "()Ljava/lang/Long;", "component2", "()Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "copy", "(Ljava/lang/Long;Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;)Landroidx/health/connect/client/feature/HealthConnectVersionInfo;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "getApkVersionCode", "b", "Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "getPlatformVersion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HealthConnectVersionInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final Long apkVersionCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final HealthConnectPlatformVersion platformVersion;

    public HealthConnectVersionInfo(@Nullable Long l, @NotNull HealthConnectPlatformVersion platformVersion) {
        Intrinsics.checkNotNullParameter(platformVersion, "platformVersion");
        this.apkVersionCode = l;
        this.platformVersion = platformVersion;
    }

    public static /* synthetic */ HealthConnectVersionInfo copy$default(HealthConnectVersionInfo healthConnectVersionInfo, Long l, HealthConnectPlatformVersion healthConnectPlatformVersion, int i, Object obj) {
        if ((i & 1) != 0) {
            l = healthConnectVersionInfo.apkVersionCode;
        }
        if ((i & 2) != 0) {
            healthConnectPlatformVersion = healthConnectVersionInfo.platformVersion;
        }
        return healthConnectVersionInfo.copy(l, healthConnectPlatformVersion);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getApkVersionCode() {
        return this.apkVersionCode;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HealthConnectPlatformVersion getPlatformVersion() {
        return this.platformVersion;
    }

    @NotNull
    public final HealthConnectVersionInfo copy(@Nullable Long apkVersionCode, @NotNull HealthConnectPlatformVersion platformVersion) {
        Intrinsics.checkNotNullParameter(platformVersion, "platformVersion");
        return new HealthConnectVersionInfo(apkVersionCode, platformVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthConnectVersionInfo)) {
            return false;
        }
        HealthConnectVersionInfo healthConnectVersionInfo = (HealthConnectVersionInfo) other;
        return Intrinsics.areEqual(this.apkVersionCode, healthConnectVersionInfo.apkVersionCode) && Intrinsics.areEqual(this.platformVersion, healthConnectVersionInfo.platformVersion);
    }

    @Nullable
    public final Long getApkVersionCode() {
        return this.apkVersionCode;
    }

    @NotNull
    public final HealthConnectPlatformVersion getPlatformVersion() {
        return this.platformVersion;
    }

    public int hashCode() {
        Long l = this.apkVersionCode;
        return ((l == null ? 0 : l.hashCode()) * 31) + this.platformVersion.hashCode();
    }

    @NotNull
    public String toString() {
        return "HealthConnectVersionInfo(apkVersionCode=" + this.apkVersionCode + ", platformVersion=" + this.platformVersion + ')';
    }

    public /* synthetic */ HealthConnectVersionInfo(Long l, HealthConnectPlatformVersion healthConnectPlatformVersion, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, healthConnectPlatformVersion);
    }
}
