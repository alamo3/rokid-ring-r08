package androidx.health.connect.client;

import androidx.annotation.RestrictTo;
import androidx.health.connect.client.feature.HealthConnectPlatformVersion;
import androidx.health.connect.client.feature.HealthConnectVersionInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.annotation.AnnotationRetention;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0007J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/health/connect/client/HealthConnectFeatures;", "", "", "feature", "getFeatureStatus", "(I)I", "a", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface HealthConnectFeatures {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.a;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R&\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0012"}, d2 = {"Landroidx/health/connect/client/HealthConnectFeatures$Companion;", "", "<init>", "()V", "Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "b", "Landroidx/health/connect/client/feature/HealthConnectPlatformVersion;", "SDK_EXT_13_PLATFORM_VERSION", "", "", "Landroidx/health/connect/client/feature/HealthConnectVersionInfo;", "c", "Ljava/util/Map;", "getFEATURE_TO_VERSION_INFO_MAP$connect_client_release", "()Ljava/util/Map;", "FEATURE_TO_VERSION_INFO_MAP", "Feature", "FeatureStatus", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public static final /* synthetic */ Companion a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public static final HealthConnectPlatformVersion SDK_EXT_13_PLATFORM_VERSION;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Map FEATURE_TO_VERSION_INFO_MAP;

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/health/connect/client/HealthConnectFeatures$Companion$Feature;", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface Feature {
        }

        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Landroidx/health/connect/client/HealthConnectFeatures$Companion$FeatureStatus;", "", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        @Retention(RetentionPolicy.SOURCE)
        @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public @interface FeatureStatus {
        }

        static {
            HealthConnectPlatformVersion healthConnectPlatformVersion = new HealthConnectPlatformVersion(34, 13);
            SDK_EXT_13_PLATFORM_VERSION = healthConnectPlatformVersion;
            FEATURE_TO_VERSION_INFO_MAP = MapsKt.mapOf(TuplesKt.to(1, new HealthConnectVersionInfo(171302L, healthConnectPlatformVersion)), TuplesKt.to(2, new HealthConnectVersionInfo(null, healthConnectPlatformVersion, 1, null)), TuplesKt.to(4, new HealthConnectVersionInfo(171302L, healthConnectPlatformVersion)), TuplesKt.to(3, new HealthConnectVersionInfo(null, healthConnectPlatformVersion, 1, null)));
        }

        private Companion() {
        }

        @NotNull
        public final Map<Integer, HealthConnectVersionInfo> getFEATURE_TO_VERSION_INFO_MAP$connect_client_release() {
            return FEATURE_TO_VERSION_INFO_MAP;
        }
    }

    int getFeatureStatus(int feature);
}
