package com.qcwireless.smart.base.permission;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b\u001a\u000e\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0016\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011\u001a\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011\u001a\u0016\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0011¨\u0006\u001b"}, d2 = {"hasBgLocationPermission", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "hasBluetooth", "hasCallPhonePermission", "hasCameraPermission", "context", "Landroid/content/Context;", "hasContactPermission", "hasLocationPermission", "hasReadPhoneStatePermission", "hasSMSPermission", "requestAlertWindowPermission", "", "requestAllPermission", "callback", "Lcom/hjq/permissions/OnPermissionCallback;", "requestBgLocation", "requestCallback", "requestBluetoothPermission", "requestCallPhonePermission", "requestCameraPermission", "requestExternalStorage", "requestLocationPermission", "requestReadPhoneStatePermission", "requestSMSPermission", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class PermissionUtilKt {
    public static final boolean hasBgLocationPermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return XXPermissions.isGranted(activity, "android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public static final boolean hasBluetooth(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.BLUETOOTH_SCAN");
        arrayList.add("android.permission.BLUETOOTH_CONNECT");
        arrayList.add("android.permission.BLUETOOTH_ADVERTISE");
        return XXPermissions.isGranted(activity, arrayList);
    }

    public static final boolean hasCallPhonePermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_PHONE_STATE");
        arrayList.add("android.permission.READ_CALL_LOG");
        arrayList.add("android.permission.CALL_PHONE");
        arrayList.add("android.permission.ANSWER_PHONE_CALLS");
        return XXPermissions.isGranted(activity, arrayList);
    }

    public static final boolean hasCameraPermission(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.CAMERA");
        return XXPermissions.isGranted(context, arrayList);
    }

    public static final boolean hasContactPermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return XXPermissions.isGranted(activity, "android.permission.READ_CONTACTS");
    }

    public static final boolean hasLocationPermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return XXPermissions.isGranted(activity, "android.permission.ACCESS_FINE_LOCATION");
    }

    public static final boolean hasReadPhoneStatePermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_PHONE_STATE");
        return XXPermissions.isGranted(activity, arrayList);
    }

    public static final boolean hasSMSPermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.READ_SMS");
        arrayList.add("android.permission.RECEIVE_SMS");
        return XXPermissions.isGranted(activity, arrayList);
    }

    public static final void requestAlertWindowPermission(@NotNull FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        XXPermissions.with(activity).permission("android.permission.SYSTEM_ALERT_WINDOW");
    }

    public static final void requestAllPermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XXPermissions.with(activity).permission("android.permission.READ_MEDIA_IMAGES").request(callback);
    }

    public static final void requestBgLocation(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.ACCESS_COARSE_LOCATION").permission("android.permission.ACCESS_FINE_LOCATION").request(requestCallback);
    }

    public static final void requestBluetoothPermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.BLUETOOTH_SCAN").permission("android.permission.BLUETOOTH_CONNECT").permission("android.permission.BLUETOOTH_ADVERTISE").permission("android.permission.ACCESS_FINE_LOCATION").request(requestCallback);
    }

    public static final void requestCallPhonePermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.READ_PHONE_STATE").permission("android.permission.READ_CALL_LOG").permission("android.permission.CALL_PHONE").permission("android.permission.ANSWER_PHONE_CALLS").request(requestCallback);
    }

    public static final void requestCameraPermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.CAMERA").request(requestCallback);
    }

    public static final void requestExternalStorage(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.WRITE_EXTERNAL_STORAGE").request(requestCallback);
    }

    public static final void requestLocationPermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.ACCESS_COARSE_LOCATION").permission("android.permission.ACCESS_FINE_LOCATION").request(requestCallback);
    }

    public static final void requestReadPhoneStatePermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.READ_PHONE_STATE").request(requestCallback);
    }

    public static final void requestSMSPermission(@NotNull FragmentActivity activity, @NotNull OnPermissionCallback requestCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        XXPermissions.with(activity).permission("android.permission.READ_SMS").permission("android.permission.RECEIVE_SMS").request(requestCallback);
    }
}
