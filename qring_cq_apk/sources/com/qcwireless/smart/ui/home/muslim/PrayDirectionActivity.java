package com.qcwireless.smart.ui.home.muslim;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.annotation.RequiresPermission;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.baidu.location.BDAbstractLocationListener;
import com.baidu.location.BDLocation;
import com.baidu.location.LocationClient;
import com.baidu.location.LocationClientOption;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.hjq.permissions.OnPermissionCallback;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.ActivityPrayDirectionBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity;
import com.qcwireless.smart.ui.home.muslim.utils.MuslimUtilKt;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0014\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002:\u0002efB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0012J\u0019\u0010 \u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0014¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0007¢\u0006\u0004\b\"\u0010\u0004J\r\u0010#\u001a\u00020\u0007¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0007H\u0007¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0007H\u0014¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0007H\u0014¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0007H\u0014¢\u0006\u0004\b'\u0010\u0004J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J!\u00100\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0007H\u0014¢\u0006\u0004\b2\u0010\u0004R\u0016\u00106\u001a\u0002038\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105R$\u0010>\u001a\u0004\u0018\u0001078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010I\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010HR\u0018\u0010O\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010S\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010U\u001a\u00020P8\u0002X\u0082D¢\u0006\u0006\n\u0004\bT\u0010RR\u0016\u0010W\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010HR\u0016\u0010[\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0016\u0010_\u001a\u00020X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010ZR\u0014\u0010b\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010d\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010a¨\u0006g"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "Landroid/hardware/SensorEventListener;", "<init>", "()V", "Lcom/google/android/gms/location/FusedLocationProviderClient;", "fusedLocationClient", "", "requestNewLocationData", "(Lcom/google/android/gms/location/FusedLocationProviderClient;)V", "", "latitude", "longitude", "refreshLocation", "(DD)V", "", "newDegree", "updateCompass", "(F)V", "vibratePhone", "degree", "updateDegreeText", "angle", "updateIndicatorPosition", "", "gravity", "processAccelerometerData", "([F)V", "processRotationMatrix", "updateCompassSmoothly", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "getMuslimLocation", "getLocationByGoogle", "reqSystemLocation", "onResume", "onPause", "setupViews", "Landroid/hardware/SensorEvent;", "event", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "Landroid/hardware/Sensor;", "p0", "", "p1", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityPrayDirectionBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityPrayDirectionBinding;", "binding", "Lcom/baidu/location/LocationClient;", "b", "Lcom/baidu/location/LocationClient;", "getMLocationClient", "()Lcom/baidu/location/LocationClient;", "setMLocationClient", "(Lcom/baidu/location/LocationClient;)V", "mLocationClient", "Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity$MyLocationListener;", "c", "Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity$MyLocationListener;", "mLocationListener", "Landroid/hardware/SensorManager;", "d", "Landroid/hardware/SensorManager;", "sensorManager", "e", "F", "currentDegree", "f", "targetDegree", "Landroid/animation/ValueAnimator;", "g", "Landroid/animation/ValueAnimator;", "animator", "", "h", "J", "lastUpdateTime", "i", "animationDuration", "j", "maiJaDirection", "", "k", "Z", "hasRotationVector", "l", "hasGameRotationVector", "m", "isVibrated", "n", "[F", "rotationMatrix", "o", "orientationValues", "LocationPermissionCallback", "MyLocationListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PrayDirectionActivity extends BaseActivity implements SensorEventListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityPrayDirectionBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public LocationClient mLocationClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MyLocationListener mLocationListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public SensorManager sensorManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public float currentDegree;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public float targetDegree;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public ValueAnimator animator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long lastUpdateTime;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float maiJaDirection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean hasRotationVector;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean hasGameRotationVector;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean isVibrated;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final long animationDuration = 300;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final float[] rotationMatrix = new float[9];

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final float[] orientationValues = new float[3];

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\r\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0010\u001a\u00020\f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity$LocationPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "Ljava/lang/ref/WeakReference;", "Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity;", "weakContext", "<init>", "(Ljava/lang/ref/WeakReference;)V", "", "", "permissions", "", "all", "", "onGranted", "(Ljava/util/List;Z)V", "never", "onDenied", "a", "Ljava/lang/ref/WeakReference;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class LocationPermissionCallback implements OnPermissionCallback {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final WeakReference weakContext;

        public LocationPermissionCallback(@NotNull WeakReference<PrayDirectionActivity> weakContext) {
            Intrinsics.checkNotNullParameter(weakContext, "weakContext");
            this.weakContext = weakContext;
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            XLog.i(permissions);
            XLog.i(Boolean.valueOf(never));
            if (never) {
                try {
                    XLog.i("权限被拒绝");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            PrayDirectionActivity prayDirectionActivity = (PrayDirectionActivity) this.weakContext.get();
            if (prayDirectionActivity != null) {
                prayDirectionActivity.getMuslimLocation();
            }
            XLog.i(permissions);
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity$MyLocationListener;", "Lcom/baidu/location/BDAbstractLocationListener;", "Ljava/lang/ref/WeakReference;", "Lcom/qcwireless/smart/ui/home/muslim/PrayDirectionActivity;", "fragment", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Lcom/baidu/location/BDLocation;", "location", "", "onReceiveLocation", "(Lcom/baidu/location/BDLocation;)V", "b", "Ljava/lang/ref/WeakReference;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class MyLocationListener extends BDAbstractLocationListener {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final WeakReference fragment;

        public MyLocationListener(@NotNull WeakReference<PrayDirectionActivity> fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            this.fragment = fragment;
        }

        @Override // com.baidu.location.BDAbstractLocationListener
        public void onReceiveLocation(@Nullable BDLocation location) {
            if (location == null) {
                PrayDirectionActivity prayDirectionActivity = (PrayDirectionActivity) this.fragment.get();
                if (prayDirectionActivity != null) {
                    prayDirectionActivity.getLocationByGoogle();
                    return;
                }
                return;
            }
            location.getLocType();
            if (location.getLatitude() == Double.MIN_VALUE) {
                PrayDirectionActivity prayDirectionActivity2 = (PrayDirectionActivity) this.fragment.get();
                if (prayDirectionActivity2 != null) {
                    prayDirectionActivity2.getLocationByGoogle();
                }
            } else {
                PrayDirectionActivity prayDirectionActivity3 = (PrayDirectionActivity) this.fragment.get();
                if (prayDirectionActivity3 != null) {
                    prayDirectionActivity3.refreshLocation(location.getLatitude(), location.getLongitude());
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setLastPrayLocation(location.getLatitude() + "," + location.getLongitude());
                companion.getInstance().save();
            }
            XLog.e("baidu location:" + location.getLocType() + location.getLatitude() + "---" + location.getLongitude() + "---" + location.getCity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getLocationByGoogle$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final void processAccelerometerData(float[] gravity) {
        float f = 360;
        float degrees = (((float) Math.toDegrees((float) Math.atan2(-gravity[1], -gravity[0]))) + f) % f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastUpdateTime > 1000) {
            this.lastUpdateTime = jCurrentTimeMillis;
            updateCompassSmoothly(degrees);
        }
    }

    private final void processRotationMatrix() {
        SensorManager.getOrientation(this.rotationMatrix, this.orientationValues);
        float f = 360;
        float degrees = (((float) Math.toDegrees(this.orientationValues[0])) + f) % f;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastUpdateTime > 100) {
            this.lastUpdateTime = jCurrentTimeMillis;
            updateCompassSmoothly(degrees);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshLocation(double latitude, double longitude) {
        this.maiJaDirection = MuslimUtilKt.calculateQibla(latitude, longitude);
        ActivityPrayDirectionBinding activityPrayDirectionBinding = this.binding;
        if (activityPrayDirectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding = null;
        }
        activityPrayDirectionBinding.m.setText(MuslimUtilKt.formatToTwoDecimalPlaces(this.maiJaDirection) + "°");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reqSystemLocation$lambda$2(PrayDirectionActivity this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(location, "location");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PrayDirectionActivity$reqSystemLocation$1$1(this$0, location, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reqSystemLocation$lambda$3(PrayDirectionActivity this$0, Location location) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(location, "location");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new PrayDirectionActivity$reqSystemLocation$2$1(this$0, location, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestNewLocationData(final FusedLocationProviderClient fusedLocationClient) {
        LocationRequest locationRequestCreate = LocationRequest.create();
        locationRequestCreate.setPriority(100);
        locationRequestCreate.setInterval(10000L);
        locationRequestCreate.setFastestInterval(DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
        locationRequestCreate.setNumUpdates(1);
        Intrinsics.checkNotNullExpressionValue(locationRequestCreate, "apply(...)");
        try {
            fusedLocationClient.requestLocationUpdates(locationRequestCreate, new LocationCallback() { // from class: com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity.requestNewLocationData.1
                @Override // com.google.android.gms.location.LocationCallback
                public void onLocationResult(@NotNull LocationResult locationResult) {
                    Intrinsics.checkNotNullParameter(locationResult, "locationResult");
                    Location lastLocation = locationResult.getLastLocation();
                    Double dValueOf = lastLocation != null ? Double.valueOf(lastLocation.getLatitude()) : null;
                    Double dValueOf2 = lastLocation != null ? Double.valueOf(lastLocation.getLongitude()) : null;
                    XLog.d("Location", "New Latitude: " + dValueOf + ", Longitude: " + dValueOf2);
                    fusedLocationClient.removeLocationUpdates(this);
                    if (lastLocation == null) {
                        String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
                        if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
                            this.reqSystemLocation();
                            return;
                        }
                        XLog.i("获取缓存的定位信息");
                        List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
                        this.refreshLocation(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                        return;
                    }
                    XLog.i("保存缓存的定位信息");
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setLastPrayLocation(dValueOf + "," + dValueOf2);
                    companion.getInstance().save();
                }
            }, Looper.getMainLooper());
        } catch (SecurityException e) {
            XLog.e("Location", "Security Exception: " + e.getMessage());
        }
    }

    private final void updateCompass(float newDegree) {
        float f = this.currentDegree;
        float f2 = newDegree - f;
        if (f2 > 180.0f) {
            f2 -= 360;
        }
        if (f2 < -180.0f) {
            f2 += 360;
        }
        this.targetDegree = f + f2;
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ActivityPrayDirectionBinding activityPrayDirectionBinding = this.binding;
        ActivityPrayDirectionBinding activityPrayDirectionBinding2 = null;
        if (activityPrayDirectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityPrayDirectionBinding.g, "rotation", this.currentDegree, this.targetDegree);
        objectAnimatorOfFloat.setDuration(this.animationDuration);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.s6.v1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                PrayDirectionActivity.updateCompass$lambda$5$lambda$4(this.a, valueAnimator2);
            }
        });
        objectAnimatorOfFloat.start();
        this.animator = objectAnimatorOfFloat;
        float f3 = this.maiJaDirection;
        if (f3 == 0.0f) {
            return;
        }
        float f4 = 360;
        float f5 = ((f3 - newDegree) + f4) % f4;
        ActivityPrayDirectionBinding activityPrayDirectionBinding3 = this.binding;
        if (activityPrayDirectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPrayDirectionBinding2 = activityPrayDirectionBinding3;
        }
        activityPrayDirectionBinding2.i.setRotation(f5);
        boolean z = Math.abs(newDegree - this.maiJaDirection) < 1.0f;
        if (z && !this.isVibrated) {
            vibratePhone();
            this.isVibrated = true;
        } else {
            if (z) {
                return;
            }
            this.isVibrated = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCompass$lambda$5$lambda$4(PrayDirectionActivity this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.currentDegree = fFloatValue;
        this$0.updateDegreeText(fFloatValue);
        this$0.updateIndicatorPosition(this$0.currentDegree);
    }

    private final void updateCompassSmoothly(float newDegree) {
        float f = this.currentDegree;
        float f2 = newDegree - f;
        if (f2 > 180.0f) {
            f2 -= 360;
        }
        if (f2 < -180.0f) {
            f2 += 360;
        }
        this.targetDegree = f + f2;
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ActivityPrayDirectionBinding activityPrayDirectionBinding = this.binding;
        ActivityPrayDirectionBinding activityPrayDirectionBinding2 = null;
        if (activityPrayDirectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(activityPrayDirectionBinding.g, "rotation", this.currentDegree, this.targetDegree);
        objectAnimatorOfFloat.setDuration(this.animationDuration);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.realsil.sdk.bbpro.s6.y1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                PrayDirectionActivity.updateCompassSmoothly$lambda$8$lambda$7(this.a, valueAnimator2);
            }
        });
        objectAnimatorOfFloat.start();
        this.animator = objectAnimatorOfFloat;
        float f3 = this.maiJaDirection;
        if (f3 == 0.0f) {
            return;
        }
        float f4 = 360;
        float f5 = ((f3 - newDegree) + f4) % f4;
        ActivityPrayDirectionBinding activityPrayDirectionBinding3 = this.binding;
        if (activityPrayDirectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPrayDirectionBinding2 = activityPrayDirectionBinding3;
        }
        activityPrayDirectionBinding2.i.setRotation(f5);
        boolean z = Math.abs(newDegree - this.maiJaDirection) < 1.0f;
        if (z && !this.isVibrated) {
            vibratePhone();
            this.isVibrated = true;
        } else {
            if (z) {
                return;
            }
            this.isVibrated = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateCompassSmoothly$lambda$8$lambda$7(PrayDirectionActivity this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        this$0.currentDegree = fFloatValue;
        this$0.updateDegreeText(fFloatValue);
        this$0.updateIndicatorPosition(this$0.currentDegree);
    }

    private final void updateDegreeText(float degree) {
        int iRoundToInt = MathKt.roundToInt(degree);
        if (iRoundToInt > 360) {
            iRoundToInt -= 360;
        } else if (iRoundToInt < 0) {
            iRoundToInt += 360;
        }
        ActivityPrayDirectionBinding activityPrayDirectionBinding = this.binding;
        if (activityPrayDirectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding = null;
        }
        activityPrayDirectionBinding.k.setText(iRoundToInt + "°");
    }

    private final void updateIndicatorPosition(float angle) {
        ActivityPrayDirectionBinding activityPrayDirectionBinding = this.binding;
        ActivityPrayDirectionBinding activityPrayDirectionBinding2 = null;
        if (activityPrayDirectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding = null;
        }
        ViewGroup.LayoutParams layoutParams = activityPrayDirectionBinding.e.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        float f = (360 - this.maiJaDirection) + angle;
        layoutParams2.r = f;
        ActivityPrayDirectionBinding activityPrayDirectionBinding3 = this.binding;
        if (activityPrayDirectionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding3 = null;
        }
        activityPrayDirectionBinding3.e.setLayoutParams(layoutParams2);
        ActivityPrayDirectionBinding activityPrayDirectionBinding4 = this.binding;
        if (activityPrayDirectionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding4 = null;
        }
        activityPrayDirectionBinding4.e.setRotation(f);
        ActivityPrayDirectionBinding activityPrayDirectionBinding5 = this.binding;
        if (activityPrayDirectionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPrayDirectionBinding2 = activityPrayDirectionBinding5;
        }
        activityPrayDirectionBinding2.i.setRotation(f);
    }

    private final void vibratePhone() {
        Object systemService = getSystemService("vibrator");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
        ((Vibrator) systemService).vibrate(VibrationEffect.createOneShot(50L, -1));
    }

    public final void getLocationByGoogle() {
        final FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) this);
        Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        if (ContextCompat.checkSelfPermission(this, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            XLog.i("没有权限");
            return;
        }
        try {
            Task<Location> lastLocation = fusedLocationProviderClient.getLastLocation();
            final Function1<Location, Unit> function1 = new Function1<Location, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity.getLocationByGoogle.1

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity$getLocationByGoogle$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.PrayDirectionActivity$getLocationByGoogle$1$1", f = "PrayDirectionActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                public static final class C03071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Location $location;
                    int label;
                    final /* synthetic */ PrayDirectionActivity this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03071(PrayDirectionActivity prayDirectionActivity, Location location, Continuation<? super C03071> continuation) {
                        super(2, continuation);
                        this.this$0 = prayDirectionActivity;
                        this.$location = location;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C03071(this.this$0, this.$location, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        this.this$0.refreshLocation(this.$location.getLatitude(), this.$location.getLongitude());
                        return Unit.a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C03071) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Location location) {
                    invoke2(location);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Location location) {
                    if (location != null) {
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new C03071(PrayDirectionActivity.this, location, null), 3, null);
                        return;
                    }
                    String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
                    if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
                        PrayDirectionActivity.this.requestNewLocationData(fusedLocationProviderClient);
                        return;
                    }
                    XLog.i("获取缓存的定位信息");
                    List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
                    PrayDirectionActivity.this.refreshLocation(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)));
                }
            };
            lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.realsil.sdk.bbpro.s6.z1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    PrayDirectionActivity.getLocationByGoogle$lambda$0(function1, obj);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final LocationClient getMLocationClient() {
        return this.mLocationClient;
    }

    public final void getMuslimLocation() {
        this.mLocationListener = new MyLocationListener(new WeakReference(this));
        if (this.mLocationClient == null) {
            this.mLocationClient = new LocationClient(getApplicationContext());
        }
        LocationClient locationClient = this.mLocationClient;
        Intrinsics.checkNotNull(locationClient);
        locationClient.registerLocationListener(this.mLocationListener);
        LocationClientOption locationClientOption = new LocationClientOption();
        locationClientOption.setLocationMode(LocationClientOption.LocationMode.Hight_Accuracy);
        locationClientOption.setCoorType(BDLocation.BDLOCATION_COOR_TYPE_GCJ02);
        locationClientOption.setIsNeedAddress(true);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setNeedDeviceDirect(false);
        locationClientOption.setLocationNotify(false);
        locationClientOption.setIgnoreKillProcess(true);
        locationClientOption.setIsNeedLocationDescribe(false);
        locationClientOption.setIsNeedLocationPoiList(false);
        locationClientOption.SetIgnoreCacheException(false);
        locationClientOption.setOpenGnss(true);
        locationClientOption.setIsNeedAltitude(false);
        locationClientOption.isOnceLocation = true;
        locationClientOption.autoNotifyMinTimeInterval = 60000;
        locationClientOption.timeOut = 20000;
        LocationClient locationClient2 = this.mLocationClient;
        if (locationClient2 != null) {
            Intrinsics.checkNotNull(locationClient2);
            locationClient2.setLocOption(locationClientOption);
            LocationClient locationClient3 = this.mLocationClient;
            Intrinsics.checkNotNull(locationClient3);
            locationClient3.stop();
            LocationClient locationClient4 = this.mLocationClient;
            Intrinsics.checkNotNull(locationClient4);
            locationClient4.start();
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(@Nullable Sensor p0, int p1) {
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPrayDirectionBinding activityPrayDirectionBindingInflate = ActivityPrayDirectionBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityPrayDirectionBindingInflate, "inflate(...)");
        this.binding = activityPrayDirectionBindingInflate;
        if (activityPrayDirectionBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBindingInflate = null;
        }
        ConstraintLayout root = activityPrayDirectionBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        Object systemService = getSystemService("sensor");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        this.sensorManager = (SensorManager) systemService;
        PermissionUtilKt.requestLocationPermission(this, new LocationPermissionCallback(new WeakReference(this)));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        sensorManager.unregisterListener(this);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        SensorManager sensorManager = this.sensorManager;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        sensorManager.unregisterListener(this);
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SensorManager sensorManager = this.sensorManager;
        SensorManager sensorManager2 = null;
        if (sensorManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager = null;
        }
        this.hasRotationVector = sensorManager.getDefaultSensor(11) != null;
        SensorManager sensorManager3 = this.sensorManager;
        if (sensorManager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager3 = null;
        }
        boolean z = sensorManager3.getDefaultSensor(15) != null;
        this.hasGameRotationVector = z;
        if (this.hasRotationVector) {
            SensorManager sensorManager4 = this.sensorManager;
            if (sensorManager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager4 = null;
            }
            SensorManager sensorManager5 = this.sensorManager;
            if (sensorManager5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            } else {
                sensorManager2 = sensorManager5;
            }
            sensorManager4.registerListener(this, sensorManager2.getDefaultSensor(11), 2);
            return;
        }
        if (z) {
            SensorManager sensorManager6 = this.sensorManager;
            if (sensorManager6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                sensorManager6 = null;
            }
            SensorManager sensorManager7 = this.sensorManager;
            if (sensorManager7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            } else {
                sensorManager2 = sensorManager7;
            }
            sensorManager6.registerListener(this, sensorManager2.getDefaultSensor(15), 2);
            return;
        }
        SensorManager sensorManager8 = this.sensorManager;
        if (sensorManager8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
            sensorManager8 = null;
        }
        SensorManager sensorManager9 = this.sensorManager;
        if (sensorManager9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
        } else {
            sensorManager2 = sensorManager9;
        }
        sensorManager8.registerListener(this, sensorManager2.getDefaultSensor(1), 2);
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(@NotNull SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int type = event.sensor.getType();
        if (type != 1) {
            if (type == 11 || type == 15) {
                SensorManager.getRotationMatrixFromVector(this.rotationMatrix, event.values);
                processRotationMatrix();
                return;
            }
            return;
        }
        if (this.hasRotationVector || this.hasGameRotationVector) {
            return;
        }
        float[] values = event.values;
        Intrinsics.checkNotNullExpressionValue(values, "values");
        processAccelerometerData(values);
    }

    @RequiresPermission(allOf = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"})
    public final void reqSystemLocation() {
        XLog.i("无法获取位置信息,请求系统定位");
        Object systemService = getSystemService("location");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        LocationManager locationManager = (LocationManager) systemService;
        if (locationManager.isProviderEnabled("gps")) {
            locationManager.requestLocationUpdates("gps", DeviceOrientationRequest.OUTPUT_PERIOD_FAST, 10.0f, new LocationListener() { // from class: com.realsil.sdk.bbpro.s6.w1
                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    PrayDirectionActivity.reqSystemLocation$lambda$2(this.a, location);
                }
            });
        } else {
            locationManager.requestLocationUpdates("network", DeviceOrientationRequest.OUTPUT_PERIOD_FAST, 10.0f, new LocationListener() { // from class: com.realsil.sdk.bbpro.s6.x1
                @Override // android.location.LocationListener
                public final void onLocationChanged(Location location) {
                    PrayDirectionActivity.reqSystemLocation$lambda$3(this.a, location);
                }
            });
        }
    }

    public final void setMLocationClient(@Nullable LocationClient locationClient) {
        this.mLocationClient = locationClient;
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        setStatusBarBackground(R.color.step_bg);
        ActivityPrayDirectionBinding activityPrayDirectionBinding = this.binding;
        if (activityPrayDirectionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPrayDirectionBinding = null;
        }
        activityPrayDirectionBinding.j.h.setText(getString(R.string.qc_muslim_6));
    }
}
