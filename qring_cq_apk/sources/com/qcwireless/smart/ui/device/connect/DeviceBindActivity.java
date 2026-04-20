package com.qcwireless.smart.ui.device.connect;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ActivityUtils;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.bluetooth.BleAction;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.scan.BleScannerHelper;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.event.DoUnbindDeviceEvent;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityDeviceBindBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.connect.DeviceBindActivity;
import com.qcwireless.smart.ui.device.connect.adapter.DeviceListAdapter;
import com.qcwireless.smart.ui.device.connect.bean.SmartWatch;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 L2\u00020\u0001:\u0005MNOPQB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0013\u0010\u0003J)\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010/\u001a\u00060,R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00103\u001a\u000600R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00109\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010*R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010E\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010@R\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010K\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010@¨\u0006R"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "setAnim1", "setAnim2", "showBluetoothRestartDialog", "Landroid/view/View;", "view", "showPopMenu", "(Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "setupViews", "onPause", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "Lcom/qcwireless/smart/databinding/ActivityDeviceBindBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityDeviceBindBinding;", "binding", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel;", "b", "Lkotlin/Lazy;", "getDeviceViewModel", "()Lcom/qcwireless/smart/ui/device/connect/DeviceBindViewModel;", "deviceViewModel", "Lcom/qcwireless/smart/ui/device/connect/adapter/DeviceListAdapter;", "c", "Lcom/qcwireless/smart/ui/device/connect/adapter/DeviceListAdapter;", "adapter", "d", "I", "scanSize", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$MyRunnable;", "e", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$MyRunnable;", "runnable", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$MyReceiver;", "f", "Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$MyReceiver;", "myBleReceiver", "Landroid/bluetooth/BluetoothAdapter;", "g", "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "h", "connectFailNumber", "Landroid/widget/PopupWindow;", "i", "Landroid/widget/PopupWindow;", "popupWindow", "", "j", "Z", "isScanBand", "k", "needUnbindDevice", "l", "isCombineScanDevice", "Landroid/os/Handler;", "m", "Landroid/os/Handler;", "myHandler", "n", "isFirstEnter", "o", "BluetoothPermissionCallback", "Companion", "MyReceiver", "MyRunnable", "PermissionCallback", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceBindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceBindActivity.kt\ncom/qcwireless/smart/ui/device/connect/DeviceBindActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,433:1\n54#2,3:434\n16#3,9:437\n25#3,2:447\n86#3,38:449\n27#3:487\n16#3,9:488\n25#3,2:498\n86#3,38:500\n27#3:538\n1#4:446\n1#4:497\n*S KotlinDebug\n*F\n+ 1 DeviceBindActivity.kt\ncom/qcwireless/smart/ui/device/connect/DeviceBindActivity\n*L\n72#1:434,3\n156#1:437,9\n156#1:447,2\n156#1:449,38\n156#1:487\n346#1:488,9\n346#1:498,2\n346#1:500,38\n346#1:538\n156#1:446\n346#1:497\n*E\n"})
public final class DeviceBindActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityDeviceBindBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy deviceViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DeviceListAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int scanSize;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MyRunnable runnable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MyReceiver myBleReceiver;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int connectFailNumber;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public PopupWindow popupWindow;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean isScanBand;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean needUnbindDevice;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean isCombineScanDevice;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Handler myHandler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isFirstEnter;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$BluetoothPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BluetoothPermissionCallback implements OnPermissionCallback {
        public BluetoothPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                DeviceBindActivity.this.finish();
                XXPermissions.startPermissionActivity((Activity) DeviceBindActivity.this, permissions);
                String string = DeviceBindActivity.this.getString(R.string.qc_text_458);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                DeviceBindActivity.this.getDeviceViewModel().getBandScanConfig(DeviceBindActivity.this.isScanBand, GlobalKt.getAppName(), DeviceBindActivity.this.isCombineScanDevice);
                return;
            }
            String string = DeviceBindActivity.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$MyReceiver;", "Lcom/oudmon/ble/base/bluetooth/QCBluetoothCallbackCloneReceiver;", "(Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity;)V", "bleStatus", "", "status", "", "newState", "connectStatue", "device", "Landroid/bluetooth/BluetoothDevice;", "connected", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyReceiver extends QCBluetoothCallbackCloneReceiver {
        public MyReceiver() {
        }

        @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
        public void bleStatus(int status, int newState) {
            super.bleStatus(status, newState);
            if (status > 0) {
                DeviceBindActivity.this.connectFailNumber++;
                if (DeviceBindActivity.this.connectFailNumber > 4) {
                    DeviceBindActivity.this.showBluetoothRestartDialog();
                }
            }
        }

        @Override // com.oudmon.ble.base.bluetooth.QCBluetoothCallbackCloneReceiver
        public void connectStatue(@Nullable BluetoothDevice device, boolean connected) {
            if (connected) {
                DeviceBindActivity.this.connectFailNumber = 0;
                DeviceBindActivity.this.dismissLoadingDialog();
                DeviceBindActivity.this.finish();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActivityDeviceBindBinding activityDeviceBindBinding = DeviceBindActivity.this.binding;
            ActivityDeviceBindBinding activityDeviceBindBinding2 = null;
            if (activityDeviceBindBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityDeviceBindBinding = null;
            }
            activityDeviceBindBinding.h.setText(DeviceBindActivity.this.getString(R.string.qc_text_32));
            ActivityDeviceBindBinding activityDeviceBindBinding3 = DeviceBindActivity.this.binding;
            if (activityDeviceBindBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityDeviceBindBinding3 = null;
            }
            activityDeviceBindBinding3.d.clearAnimation();
            ActivityDeviceBindBinding activityDeviceBindBinding4 = DeviceBindActivity.this.binding;
            if (activityDeviceBindBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityDeviceBindBinding4 = null;
            }
            activityDeviceBindBinding4.e.clearAnimation();
            BleScannerHelper.getInstance().stopScan(QCApplication.INSTANCE.getCONTEXT());
            if (DeviceBindActivity.this.scanSize <= 0) {
                try {
                    if (DeviceBindActivity.this.isFinishing() || !(ActivityUtils.getTopActivity() instanceof DeviceBindActivity)) {
                        return;
                    }
                    DeviceBindActivity deviceBindActivity = DeviceBindActivity.this;
                    ActivityDeviceBindBinding activityDeviceBindBinding5 = deviceBindActivity.binding;
                    if (activityDeviceBindBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityDeviceBindBinding2 = activityDeviceBindBinding5;
                    }
                    TextView tvRightText = activityDeviceBindBinding2.g.g;
                    Intrinsics.checkNotNullExpressionValue(tvRightText, "tvRightText");
                    deviceBindActivity.showPopMenu(tvRightText);
                } catch (Exception unused) {
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity$PermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/connect/DeviceBindActivity;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class PermissionCallback implements OnPermissionCallback {
        public PermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                String string = DeviceBindActivity.this.getString(R.string.qc_text_386);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                XXPermissions.startPermissionActivity((Activity) DeviceBindActivity.this, permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                DeviceBindActivity.this.getDeviceViewModel().getBandScanConfig(DeviceBindActivity.this.isScanBand, GlobalKt.getAppName(), DeviceBindActivity.this.isCombineScanDevice);
                return;
            }
            String string = DeviceBindActivity.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    public DeviceBindActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.deviceViewModel = LazyKt.lazy(new Function0<DeviceBindViewModel>() { // from class: com.qcwireless.smart.ui.device.connect.DeviceBindActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.connect.DeviceBindViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeviceBindViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DeviceBindViewModel.class), qualifier, b);
            }
        });
        this.runnable = new MyRunnable();
        this.myBleReceiver = new MyReceiver();
        this.isCombineScanDevice = true;
        final Looper mainLooper = Looper.getMainLooper();
        this.myHandler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.connect.DeviceBindActivity$myHandler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceBindViewModel getDeviceViewModel() {
        return (DeviceBindViewModel) this.deviceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onDestroy$lambda$8() {
        CommandHandle.getInstance().executeReqCmdNoCallback(new SimpleKeyReq((byte) 16));
        BleScannerHelper.getInstance().stopScan(QCApplication.INSTANCE.getCONTEXT());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnim1() {
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.3f, 1.0f, 1.3f, 1, 0.5f, 1, 0.5f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.5f);
        scaleAnimation.setDuration(800L);
        scaleAnimation.setRepeatCount(-1);
        alphaAnimation.setRepeatCount(-1);
        animationSet.setDuration(800L);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(alphaAnimation);
        ActivityDeviceBindBinding activityDeviceBindBinding = this.binding;
        if (activityDeviceBindBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceBindBinding = null;
        }
        activityDeviceBindBinding.d.startAnimation(animationSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAnim2() {
        AnimationSet animationSet = new AnimationSet(true);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.3f, 1.5f, 1.3f, 1.5f, 1, 0.5f, 1, 0.5f);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.5f, 0.1f);
        scaleAnimation.setDuration(800L);
        scaleAnimation.setRepeatCount(-1);
        alphaAnimation.setRepeatCount(-1);
        animationSet.setDuration(800L);
        animationSet.addAnimation(scaleAnimation);
        animationSet.addAnimation(alphaAnimation);
        ActivityDeviceBindBinding activityDeviceBindBinding = this.binding;
        if (activityDeviceBindBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceBindBinding = null;
        }
        activityDeviceBindBinding.e.startAnimation(animationSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(DeviceBindActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(DeviceBindActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) DeviceConnectWarmingActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$7$lambda$6(DeviceBindActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        if (this$0.needUnbindDevice) {
            EventBus.getDefault().post(new DoUnbindDeviceEvent());
        }
        this$0.myHandler.removeCallbacks(this$0.runnable);
        SmartWatch smartWatch = this$0.getDeviceViewModel().getDeviceList().get(i);
        XLog.i(smartWatch);
        this$0.showLoadingDialog();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setGpsPermission(new DateUtil().getUnixTimestamp() + ((long) 300));
        companion.getInstance().setBindBand(smartWatch.getTypeDevice() != 0);
        companion.getInstance().setBindDevice(false);
        companion.getInstance().save();
        BleOperateManager.getInstance().connectDirectly(smartWatch.getDeviceAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBluetoothRestartDialog() {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_bluetooth_warming);
        final CenterDialog centerDialogCreate = builder.create();
        centerDialogCreate.show();
        View contentView = centerDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceBindActivity.showBluetoothRestartDialog$lambda$9(centerDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showBluetoothRestartDialog$lambda$9(CenterDialog centerDialog, DeviceBindActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        centerDialog.dismiss();
        if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(this$0, "android.permission.BLUETOOTH_CONNECT") == 0) {
            BluetoothAdapter bluetoothAdapter = this$0.bluetoothAdapter;
            if (bluetoothAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bluetoothAdapter");
                bluetoothAdapter = null;
            }
            bluetoothAdapter.disable();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPopMenu(View view) {
        ActivityDeviceBindBinding activityDeviceBindBinding = null;
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.popwindow_layout_scan, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.popupWindow = new PopupWindow(viewInflate, (int) GlobalKt.dp2px(this, 120.0f), -2, true);
        ((TextView) viewInflate.findViewById(R.id.tv_add)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DeviceBindActivity.showPopMenu$lambda$10(this.a, view2);
            }
        });
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
            popupWindow = null;
        }
        popupWindow.setTouchable(true);
        int width = view.getWidth();
        PopupWindow popupWindow2 = this.popupWindow;
        if (popupWindow2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
            popupWindow2 = null;
        }
        popupWindow2.dismiss();
        PopupWindow popupWindow3 = this.popupWindow;
        if (popupWindow3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
            popupWindow3 = null;
        }
        ActivityDeviceBindBinding activityDeviceBindBinding2 = this.binding;
        if (activityDeviceBindBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceBindBinding = activityDeviceBindBinding2;
        }
        popupWindow3.showAsDropDown(activityDeviceBindBinding.g.g, (-((int) GlobalKt.dp2px(this, 120.0f))) + width, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPopMenu$lambda$10(DeviceBindActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PopupWindow popupWindow = this$0.popupWindow;
        if (popupWindow == null) {
            Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
            popupWindow = null;
        }
        popupWindow.dismiss();
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) DeviceConnectWarmingActivity.class);
        for (Pair pair : arrayList) {
            if (pair != null) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                if (second instanceof Integer) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                } else if (second instanceof Byte) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                } else if (second instanceof Character) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                } else if (second instanceof Short) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                } else if (second instanceof Boolean) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                } else if (second instanceof Long) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                } else if (second instanceof Float) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                } else if (second instanceof Double) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                } else if (second instanceof String) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                } else if (second instanceof CharSequence) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                } else if (second instanceof Parcelable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else if (second instanceof Object[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof ArrayList) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof Serializable) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                } else if (second instanceof boolean[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                } else if (second instanceof byte[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                } else if (second instanceof short[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                } else if (second instanceof char[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                } else if (second instanceof int[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                } else if (second instanceof long[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                } else if (second instanceof float[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                } else if (second instanceof double[]) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                } else if (second instanceof Bundle) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                } else if (second instanceof Intent) {
                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                } else {
                    Unit unit = Unit.a;
                }
            }
        }
        this$0.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001) {
            if (resultCode == -1) {
                XLog.i("打开蓝牙");
            } else {
                XLog.i("用户拒绝");
                finish();
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDeviceBindBinding activityDeviceBindBindingInflate = ActivityDeviceBindBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDeviceBindBindingInflate, "inflate(...)");
        this.binding = activityDeviceBindBindingInflate;
        if (activityDeviceBindBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceBindBindingInflate = null;
        }
        ConstraintLayout root = activityDeviceBindBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        this.isCombineScanDevice = UserConfig.INSTANCE.getInstance().getIsCombineScanDevice();
        this.isScanBand = getIntent().getBooleanExtra("is_scan_band", false);
        this.needUnbindDevice = getIntent().getBooleanExtra("need_unbind_device", false);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.myHandler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.k5.h
            @Override // java.lang.Runnable
            public final void run() {
                DeviceBindActivity.onDestroy$lambda$8();
            }
        }, 1000L);
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.myBleReceiver);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            PopupWindow popupWindow2 = null;
            if (popupWindow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
                popupWindow = null;
            }
            if (popupWindow.isShowing()) {
                PopupWindow popupWindow3 = this.popupWindow;
                if (popupWindow3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("popupWindow");
                } else {
                    popupWindow2 = popupWindow3;
                }
                popupWindow2.dismiss();
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        try {
            if (this.isFirstEnter && !BluetoothUtils.isEnabledBluetooth(this)) {
                Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
                if (Build.VERSION.SDK_INT >= 31 && ContextCompat.checkSelfPermission(this, "android.permission.BLUETOOTH_CONNECT") != 0) {
                    XLog.i("---------");
                    startActivityForResult(intent, 1001);
                    return;
                }
                startActivityForResult(intent, 1001);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        XLog.i(Boolean.valueOf(PermissionUtilKt.hasBluetooth(this)));
        if (PermissionUtilKt.hasBluetooth(this)) {
            PermissionUtilKt.requestLocationPermission(this, new PermissionCallback());
        } else {
            PermissionUtilKt.requestBluetoothPermission(this, new BluetoothPermissionCallback());
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        Intrinsics.checkNotNullExpressionValue(defaultAdapter, "getDefaultAdapter(...)");
        this.bluetoothAdapter = defaultAdapter;
        IntentFilter intentFilter = BleAction.getIntentFilter();
        Intrinsics.checkNotNullExpressionValue(intentFilter, "getIntentFilter(...)");
        LocalBroadcastManager.getInstance(QCApplication.INSTANCE.getCONTEXT()).registerReceiver(this.myBleReceiver, intentFilter);
        setAnim1();
        setAnim2();
        this.adapter = new DeviceListAdapter(this, getDeviceViewModel().getDeviceList());
        ActivityDeviceBindBinding activityDeviceBindBinding = this.binding;
        ActivityDeviceBindBinding activityDeviceBindBinding2 = null;
        if (activityDeviceBindBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceBindBinding = null;
        }
        activityDeviceBindBinding.b.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityDeviceBindBinding.b;
        DeviceListAdapter deviceListAdapter = this.adapter;
        if (deviceListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            deviceListAdapter = null;
        }
        recyclerView.setAdapter(deviceListAdapter);
        activityDeviceBindBinding.g.h.setText(getString(R.string.qc_text_9));
        ViewKt.visible(activityDeviceBindBinding.g.g);
        activityDeviceBindBinding.g.g.setBackgroundResource(R.mipmap.device_warming);
        activityDeviceBindBinding.g.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k5.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceBindActivity.setupViews$lambda$2$lambda$0(this.a, view);
            }
        });
        activityDeviceBindBinding.g.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.k5.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceBindActivity.setupViews$lambda$2$lambda$1(this.a, view);
            }
        });
        DeviceListAdapter deviceListAdapter2 = this.adapter;
        if (deviceListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            deviceListAdapter2 = null;
        }
        deviceListAdapter2.notifyDataSetChanged();
        final DeviceBindViewModel deviceViewModel = getDeviceViewModel();
        MutableLiveData<SmartWatch> deviceLiveData = deviceViewModel.getDeviceLiveData();
        final Function1<SmartWatch, Unit> function1 = new Function1<SmartWatch, Unit>() { // from class: com.qcwireless.smart.ui.device.connect.DeviceBindActivity$setupViews$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SmartWatch smartWatch) {
                invoke2(smartWatch);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SmartWatch smartWatch) {
                if (deviceViewModel.getDeviceList().contains(smartWatch)) {
                    return;
                }
                this.scanSize++;
                List<SmartWatch> deviceList = deviceViewModel.getDeviceList();
                Intrinsics.checkNotNull(smartWatch);
                deviceList.add(0, smartWatch);
                List<SmartWatch> deviceList2 = deviceViewModel.getDeviceList();
                if (deviceList2.size() > 1) {
                    CollectionsKt.sortWith(deviceList2, new Comparator() { // from class: com.qcwireless.smart.ui.device.connect.DeviceBindActivity$setupViews$2$1$invoke$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((SmartWatch) t2).getRssi()), Integer.valueOf(((SmartWatch) t).getRssi()));
                        }
                    });
                }
                DeviceListAdapter deviceListAdapter3 = this.adapter;
                ActivityDeviceBindBinding activityDeviceBindBinding3 = null;
                if (deviceListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    deviceListAdapter3 = null;
                }
                deviceListAdapter3.notifyDataSetChanged();
                if (this.scanSize > 30) {
                    ActivityDeviceBindBinding activityDeviceBindBinding4 = this.binding;
                    if (activityDeviceBindBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDeviceBindBinding4 = null;
                    }
                    activityDeviceBindBinding4.h.setText(this.getString(R.string.qc_text_32));
                    ActivityDeviceBindBinding activityDeviceBindBinding5 = this.binding;
                    if (activityDeviceBindBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDeviceBindBinding5 = null;
                    }
                    activityDeviceBindBinding5.d.clearAnimation();
                    ActivityDeviceBindBinding activityDeviceBindBinding6 = this.binding;
                    if (activityDeviceBindBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityDeviceBindBinding3 = activityDeviceBindBinding6;
                    }
                    activityDeviceBindBinding3.e.clearAnimation();
                    BleScannerHelper.getInstance().stopScan(QCApplication.INSTANCE.getCONTEXT());
                }
            }
        };
        deviceLiveData.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k5.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceBindActivity.setupViews$lambda$5$lambda$3(function1, obj);
            }
        });
        MutableLiveData<Boolean> startBandScanLD = deviceViewModel.getStartBandScanLD();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.device.connect.DeviceBindActivity$setupViews$2$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                ActivityDeviceBindBinding activityDeviceBindBinding3 = this.this$0.binding;
                if (activityDeviceBindBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDeviceBindBinding3 = null;
                }
                activityDeviceBindBinding3.f.performClick();
            }
        };
        startBandScanLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.k5.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceBindActivity.setupViews$lambda$5$lambda$4(function12, obj);
            }
        });
        DeviceListAdapter deviceListAdapter3 = this.adapter;
        if (deviceListAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            deviceListAdapter3 = null;
        }
        deviceListAdapter3.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.k5.g
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                DeviceBindActivity.setupViews$lambda$7$lambda$6(this.a, baseQuickAdapter, view, i);
            }
        });
        ActivityDeviceBindBinding activityDeviceBindBinding3 = this.binding;
        if (activityDeviceBindBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceBindBinding2 = activityDeviceBindBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityDeviceBindBinding2.f}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.connect.DeviceBindActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                DeviceBindActivity.this.getDeviceViewModel().getDeviceList().clear();
                DeviceListAdapter deviceListAdapter4 = DeviceBindActivity.this.adapter;
                if (deviceListAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    deviceListAdapter4 = null;
                }
                deviceListAdapter4.notifyDataSetChanged();
                BleScannerHelper.getInstance().reSetCallback();
                List<SmartWatch> listAddSystemBondedDevice = DeviceBindActivity.this.getDeviceViewModel().addSystemBondedDevice();
                if (listAddSystemBondedDevice.size() > 0) {
                    DeviceBindActivity.this.getDeviceViewModel().getDeviceList().addAll(listAddSystemBondedDevice);
                }
                if (!BluetoothUtils.isEnabledBluetooth(DeviceBindActivity.this)) {
                    DeviceBindActivity.this.isFirstEnter = true;
                    if (Build.VERSION.SDK_INT < 31 || ContextCompat.checkSelfPermission(DeviceBindActivity.this, "android.permission.BLUETOOTH_CONNECT") == 0) {
                        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
                        Activity activity = DeviceBindActivity.this.getActivity();
                        Intrinsics.checkNotNull(activity);
                        activity.startActivityForResult(intent, 1001);
                        return;
                    }
                    return;
                }
                DeviceBindActivity.this.scanSize = 0;
                ActivityDeviceBindBinding activityDeviceBindBinding4 = DeviceBindActivity.this.binding;
                if (activityDeviceBindBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDeviceBindBinding4 = null;
                }
                activityDeviceBindBinding4.h.setText(DeviceBindActivity.this.getString(R.string.qc_text_31));
                BleScannerHelper.getInstance().setScanFilter(QJavaApplication.getInstance().getDeviceKeys());
                BleScannerHelper.getInstance().scanDevice(QCApplication.INSTANCE.getCONTEXT(), null, DeviceBindActivity.this.getDeviceViewModel().getBleScanCallback());
                DeviceBindActivity.this.myHandler.removeCallbacks(DeviceBindActivity.this.runnable);
                DeviceBindActivity.this.myHandler.postDelayed(DeviceBindActivity.this.runnable, 15000L);
                DeviceBindActivity.this.setAnim1();
                DeviceBindActivity.this.setAnim2();
            }
        });
    }
}
