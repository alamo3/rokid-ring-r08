package androidx.health.connect.client.feature;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.pm.PackageInfoCompat;
import androidx.health.connect.client.HealthConnectFeatures;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Landroidx/health/connect/client/feature/HealthConnectFeaturesApkImpl;", "Landroidx/health/connect/client/HealthConnectFeatures;", "Landroid/content/Context;", "context", "", "providerPackageName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "", "feature", "getFeatureStatus", "(I)I", "b", "Landroid/content/Context;", "c", "Ljava/lang/String;", "d", "Companion", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class HealthConnectFeaturesApkImpl implements HealthConnectFeatures {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String providerPackageName;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0081\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\u00020\u0004*\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"Landroidx/health/connect/client/feature/HealthConnectFeaturesApkImpl$Companion;", "", "()V", "getFeatureStatus", "", "", "Landroidx/health/connect/client/feature/HealthConnectVersionInfo;", "context", "Landroid/content/Context;", "providerPackageName", "", "feature", "getFeatureStatus$connect_client_release", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @VisibleForTesting
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @VisibleForTesting
        public final int getFeatureStatus$connect_client_release(@NotNull Map<Integer, HealthConnectVersionInfo> map, @NotNull Context context, @NotNull String providerPackageName, int i) {
            Intrinsics.checkNotNullParameter(map, "<this>");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(providerPackageName, "providerPackageName");
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(providerPackageName, 0);
                Intrinsics.checkNotNullExpressionValue(packageInfo, "{\n                    co…ame, 0)\n                }");
                long longVersionCode = PackageInfoCompat.getLongVersionCode(packageInfo);
                HealthConnectVersionInfo healthConnectVersionInfo = map.get(Integer.valueOf(i));
                Long apkVersionCode = healthConnectVersionInfo != null ? healthConnectVersionInfo.getApkVersionCode() : null;
                return (apkVersionCode == null || apkVersionCode.longValue() > longVersionCode) ? 1 : 2;
            } catch (PackageManager.NameNotFoundException unused) {
                throw new IllegalStateException("Provider APK not installed!");
            }
        }

        private Companion() {
        }
    }

    public HealthConnectFeaturesApkImpl(@NotNull Context context, @NotNull String providerPackageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(providerPackageName, "providerPackageName");
        this.context = context;
        this.providerPackageName = providerPackageName;
    }

    @Override // androidx.health.connect.client.HealthConnectFeatures
    public int getFeatureStatus(int feature) {
        return INSTANCE.getFeatureStatus$connect_client_release(HealthConnectFeatures.INSTANCE.getFEATURE_TO_VERSION_INFO_MAP$connect_client_release(), this.context, this.providerPackageName, feature);
    }
}
