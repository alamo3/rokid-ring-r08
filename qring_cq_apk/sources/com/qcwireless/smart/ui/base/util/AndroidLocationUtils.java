package com.qcwireless.smart.ui.base.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0016\u001a\n \u0013*\u0004\u0018\u00010\u00120\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/qcwireless/smart/ui/base/util/AndroidLocationUtils;", "", "<init>", "()V", "Lcom/qcwireless/smart/ui/base/util/Callback;", "callback", "Landroid/location/LocationListener;", "getLocationListener", "(Lcom/qcwireless/smart/ui/base/util/Callback;)Landroid/location/LocationListener;", "Landroid/content/Context;", "context", "", "getLocationByNetwork", "(Landroid/content/Context;Lcom/qcwireless/smart/ui/base/util/Callback;)V", "getLocation", "", "isLocationProviderEnabled", "(Landroid/content/Context;)Z", "", "kotlin.jvm.PlatformType", "b", "Ljava/lang/String;", "TAG", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AndroidLocationUtils {
    public static final AndroidLocationUtils a = new AndroidLocationUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final String TAG = LocationUtils.class.getSimpleName();

    private AndroidLocationUtils() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final void getLocationByNetwork(Context context, Callback callback) {
        LocationListener locationListener = getLocationListener(callback);
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        try {
            if (locationManager.isProviderEnabled("network")) {
                locationManager.requestLocationUpdates("network", 3000L, 10.0f, locationListener);
            }
        } catch (Exception e) {
            XLog.e(e.getMessage());
        }
    }

    private final LocationListener getLocationListener(final Callback callback) {
        return new LocationListener() { // from class: com.qcwireless.smart.ui.base.util.AndroidLocationUtils.getLocationListener.1
            @Override // android.location.LocationListener
            public void onLocationChanged(@NotNull Location location) {
                Intrinsics.checkNotNullParameter(location, "location");
                XLog.e("1111111111");
                callback.onLocationChanged(location);
            }

            @Override // android.location.LocationListener
            public void onProviderDisabled(@NotNull String provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                XLog.e("1111onProviderDisabled");
            }

            @Override // android.location.LocationListener
            public void onProviderEnabled(@NotNull String provider) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                XLog.e("11111onProviderEnabled");
            }

            @Override // android.location.LocationListener
            public void onStatusChanged(@NotNull String provider, int status, @NotNull Bundle extras) {
                Intrinsics.checkNotNullParameter(provider, "provider");
                Intrinsics.checkNotNullParameter(extras, "extras");
                XLog.e("11111onStatusChanged");
            }
        };
    }

    @SuppressLint({"MissingPermission"})
    public final void getLocation(@NotNull final Context context, @NotNull final Callback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final LocationListener locationListener = getLocationListener(callback);
        try {
            ThreadExtKt.ktxRunOnUi(this, new Function1<AndroidLocationUtils, Unit>() { // from class: com.qcwireless.smart.ui.base.util.AndroidLocationUtils.getLocation.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AndroidLocationUtils androidLocationUtils) {
                    invoke2(androidLocationUtils);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull AndroidLocationUtils ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    Object systemService = context.getSystemService("location");
                    Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
                    LocationManager locationManager = (LocationManager) systemService;
                    if (locationManager.isProviderEnabled("gps")) {
                        locationManager.requestLocationUpdates("gps", 3000L, 100.0f, locationListener);
                    } else {
                        ktxRunOnUi.getLocationByNetwork(context, callback);
                    }
                }
            });
        } catch (Exception e) {
            XLog.e(e.getMessage());
        }
    }

    public final boolean isLocationProviderEnabled(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }
}
