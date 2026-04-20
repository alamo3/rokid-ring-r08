package androidx.health.connect.client.feature;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ&\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "", "", "buildVersionCode", "sdkExtensionVersion", "<init>", "(ILjava/lang/Integer;)V", "component1", "()I", "component2", "()Ljava/lang/Integer;", "copy", "(ILjava/lang/Integer;)Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getBuildVersionCode", "b", "Ljava/lang/Integer;", "getSdkExtensionVersion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class HealthConnectPlatformVersion {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int buildVersionCode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Integer sdkExtensionVersion;

    public HealthConnectPlatformVersion(int i, @Nullable Integer num) {
        this.buildVersionCode = i;
        this.sdkExtensionVersion = num;
    }

    public static /* synthetic */ HealthConnectPlatformVersion copy$default(HealthConnectPlatformVersion healthConnectPlatformVersion, int i, Integer num, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = healthConnectPlatformVersion.buildVersionCode;
        }
        if ((i2 & 2) != 0) {
            num = healthConnectPlatformVersion.sdkExtensionVersion;
        }
        return healthConnectPlatformVersion.copy(i, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getBuildVersionCode() {
        return this.buildVersionCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getSdkExtensionVersion() {
        return this.sdkExtensionVersion;
    }

    @NotNull
    public final HealthConnectPlatformVersion copy(int buildVersionCode, @Nullable Integer sdkExtensionVersion) {
        return new HealthConnectPlatformVersion(buildVersionCode, sdkExtensionVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthConnectPlatformVersion)) {
            return false;
        }
        HealthConnectPlatformVersion healthConnectPlatformVersion = (HealthConnectPlatformVersion) other;
        return this.buildVersionCode == healthConnectPlatformVersion.buildVersionCode && Intrinsics.areEqual(this.sdkExtensionVersion, healthConnectPlatformVersion.sdkExtensionVersion);
    }

    public final int getBuildVersionCode() {
        return this.buildVersionCode;
    }

    @Nullable
    public final Integer getSdkExtensionVersion() {
        return this.sdkExtensionVersion;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.buildVersionCode) * 31;
        Integer num = this.sdkExtensionVersion;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    @NotNull
    public String toString() {
        return "HealthConnectPlatformVersion(buildVersionCode=" + this.buildVersionCode + ", sdkExtensionVersion=" + this.sdkExtensionVersion + ')';
    }

    public /* synthetic */ HealthConnectPlatformVersion(int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? null : num);
    }
}
