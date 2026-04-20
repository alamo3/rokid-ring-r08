package com.qcwireless.smart.ui.device;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.firebase.messaging.Constants;
import com.hjq.permissions.OnPermissionCallback;
import com.hjq.permissions.XXPermissions;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.oudmon.ble.base.util.AppUtil;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDialog;
import com.qcwireless.smart.base.dialog.BottomListDialog;
import com.qcwireless.smart.base.dialog.CenterDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.DataSyncEvent;
import com.qcwireless.smart.base.event.DevTestEvent;
import com.qcwireless.smart.base.event.DeviceToAppSyncEvent;
import com.qcwireless.smart.base.event.DeviceUnitEvent;
import com.qcwireless.smart.base.event.FirmCheckEvent;
import com.qcwireless.smart.base.event.FirmUpdateEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MessagePermissionEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.event.WatchFaceDownloadEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.permission.PermissionUtilKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.AndroidVersion;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentDeviceBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.thread.ThreadManager;
import com.qcwireless.smart.ui.base.util.LocationUtils;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSwitchView;
import com.qcwireless.smart.ui.device.DeviceFragment;
import com.qcwireless.smart.ui.device.DeviceFragment.CameraPermissionCallback;
import com.qcwireless.smart.ui.device.album.AlbumActivity;
import com.qcwireless.smart.ui.device.camera.CameraActivity;
import com.qcwireless.smart.ui.device.connect.DeviceBindActivity;
import com.qcwireless.smart.ui.device.connect.DeviceConnectWarmingActivity;
import com.qcwireless.smart.ui.device.contact.ContactActivity;
import com.qcwireless.smart.ui.device.dfu.DeviceFirmwareUpdateActivity;
import com.qcwireless.smart.ui.device.disturb.DisturbActivity;
import com.qcwireless.smart.ui.device.ebook.EbookManagerActivity;
import com.qcwireless.smart.ui.device.more.MoreSettingActivity;
import com.qcwireless.smart.ui.device.music.JieLiMusicManagerActivity;
import com.qcwireless.smart.ui.device.music.MusicManagerActivity;
import com.qcwireless.smart.ui.device.record.RecordListActivity;
import com.qcwireless.smart.ui.device.remind.AiReminderActivity;
import com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel;
import com.qcwireless.smart.ui.device.vm.DeviceViewModel;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.scwang.smart.refresh.layout.api.RefreshLayout;
import com.scwang.smart.refresh.layout.listener.OnRefreshListener;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 R2\u00020\u0001:\u0007STUVWXYB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\u00020\u00042\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0003J\r\u0010(\u001a\u00020\u0004¢\u0006\u0004\b(\u0010\u0003J)\u0010.\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020)2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u0010\u0003R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>R\u0016\u0010B\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010F\u001a\u00060CR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010J\u001a\u00060GR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0016\u0010M\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P¨\u0006Z"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "", "checkAppError", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "it", "initDeviceSetting", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initSupportFunction", "showNotificationDialog", "refreshUI", "readBattery", "showUnbindDialog", "", "isNotificationListenerEnabled", "()Z", "", "", "permissions", "showPermissionWarmingDialog", "(Ljava/util/List;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "showUnitDialog", "showWeatherDialog", "showTimeFormatDialog", "", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(IILandroid/content/Intent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentDeviceBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDeviceBinding;", "binding", "Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "b", "Lkotlin/Lazy;", "getDeviceViewModel", "()Lcom/qcwireless/smart/ui/device/vm/DeviceViewModel;", "deviceViewModel", "Lcom/qcwireless/smart/ui/device/vm/DeviceSettingViewModel;", "c", "getDeviceSettingVm", "()Lcom/qcwireless/smart/ui/device/vm/DeviceSettingViewModel;", "deviceSettingVm", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/device/DeviceFragment$MyFwRunnable;", "e", "Lcom/qcwireless/smart/ui/device/DeviceFragment$MyFwRunnable;", "myFwRunnable", "Lcom/qcwireless/smart/ui/device/DeviceFragment$MyRunnable;", "f", "Lcom/qcwireless/smart/ui/device/DeviceFragment$MyRunnable;", "myRunnable", "g", "I", "fwVersionCount", "Landroid/os/Handler;", "h", "Landroid/os/Handler;", "handler", "i", "BluetoothPermissionCallback", "CallPermissionCallback", "CameraPermissionCallback", "Companion", "LocationPermissionCallback", "MyFwRunnable", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFragment.kt\ncom/qcwireless/smart/ui/device/DeviceFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,1191:1\n54#2,3:1192\n54#2,3:1195\n37#3,2:1198\n*S KotlinDebug\n*F\n+ 1 DeviceFragment.kt\ncom/qcwireless/smart/ui/device/DeviceFragment\n*L\n91#1:1192,3\n92#1:1195,3\n1052#1:1198,2\n*E\n"})
public final class DeviceFragment extends BaseFragment {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDeviceBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy deviceViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy deviceSettingVm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MyFwRunnable myFwRunnable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MyRunnable myRunnable;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int fwVersionCount;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$BluetoothPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/DeviceFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class BluetoothPermissionCallback implements OnPermissionCallback {
        public BluetoothPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                XXPermissions.startPermissionActivity(DeviceFragment.this.getActivity(), permissions);
                String string = DeviceFragment.this.getString(R.string.qc_text_458);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (all) {
                DeviceFragment.this.showUnbindDialog();
                return;
            }
            String string = DeviceFragment.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$CallPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/DeviceFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class CallPermissionCallback implements OnPermissionCallback {
        public CallPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            FragmentDeviceBinding fragmentDeviceBinding = DeviceFragment.this.binding;
            DeviceSetting deviceSetting = null;
            if (fragmentDeviceBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding = null;
            }
            fragmentDeviceBinding.w.setChecked(false);
            DeviceSetting deviceSetting2 = DeviceFragment.this.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setCallSwitch(false);
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setCallPushEnable(false);
            companion.getInstance().save();
            String string = DeviceFragment.this.getString(R.string.qc_text_77);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            DeviceSettingViewModel deviceSettingVm = DeviceFragment.this.getDeviceSettingVm();
            String deviceAddress = companion.getInstance().getDeviceAddress();
            DeviceSetting deviceSetting3 = DeviceFragment.this.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting3;
            }
            deviceSettingVm.saveDeviceSetting(deviceAddress, deviceSetting);
            if (never) {
                XXPermissions.startPermissionActivity(DeviceFragment.this.getActivity(), permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            DeviceSetting deviceSetting = null;
            if (all) {
                FragmentDeviceBinding fragmentDeviceBinding = DeviceFragment.this.binding;
                if (fragmentDeviceBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding = null;
                }
                fragmentDeviceBinding.w.setChecked(true);
                DeviceSetting deviceSetting2 = DeviceFragment.this.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting2 = null;
                }
                deviceSetting2.setCallSwitch(true);
                UserConfig.INSTANCE.getInstance().setCallPushEnable(true);
            } else {
                FragmentDeviceBinding fragmentDeviceBinding2 = DeviceFragment.this.binding;
                if (fragmentDeviceBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding2 = null;
                }
                fragmentDeviceBinding2.w.setChecked(false);
                DeviceSetting deviceSetting3 = DeviceFragment.this.deviceSetting;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting3 = null;
                }
                deviceSetting3.setCallSwitch(false);
                UserConfig.INSTANCE.getInstance().setCallPushEnable(false);
                String string = DeviceFragment.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().save();
            DeviceSettingViewModel deviceSettingVm = DeviceFragment.this.getDeviceSettingVm();
            String deviceAddress = companion.getInstance().getDeviceAddress();
            DeviceSetting deviceSetting4 = DeviceFragment.this.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting4;
            }
            deviceSettingVm.saveDeviceSetting(deviceAddress, deviceSetting);
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$CameraPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/DeviceFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFragment.kt\ncom/qcwireless/smart/ui/device/DeviceFragment$CameraPermissionCallback\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1191:1\n29#2,9:1192\n38#2,2:1202\n86#2,38:1204\n40#2:1242\n1#3:1201\n*S KotlinDebug\n*F\n+ 1 DeviceFragment.kt\ncom/qcwireless/smart/ui/device/DeviceFragment$CameraPermissionCallback\n*L\n1108#1:1192,9\n1108#1:1202,2\n1108#1:1204,38\n1108#1:1242\n1108#1:1201\n*E\n"})
    public final class CameraPermissionCallback implements OnPermissionCallback {
        public CameraPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            if (never) {
                String string = DeviceFragment.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                XXPermissions.startPermissionActivity(DeviceFragment.this.getActivity(), permissions);
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (!all) {
                String string = DeviceFragment.this.getString(R.string.qc_text_77);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return;
            }
            DeviceFragment deviceFragment = DeviceFragment.this;
            FragmentActivity activity = deviceFragment.getActivity();
            if (activity != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(activity, (Class<?>) CameraActivity.class);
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
                deviceFragment.startActivity(intent);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/device/DeviceFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceFragment newInstance() {
            return new DeviceFragment();
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u001e\u0010\n\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016¨\u0006\f"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$LocationPermissionCallback;", "Lcom/hjq/permissions/OnPermissionCallback;", "(Lcom/qcwireless/smart/ui/device/DeviceFragment;)V", "onDenied", "", "permissions", "", "", "never", "", "onGranted", "all", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nDeviceFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFragment.kt\ncom/qcwireless/smart/ui/device/DeviceFragment$LocationPermissionCallback\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1191:1\n29#2,9:1192\n38#2,2:1202\n86#2,38:1204\n40#2:1242\n1#3:1201\n*S KotlinDebug\n*F\n+ 1 DeviceFragment.kt\ncom/qcwireless/smart/ui/device/DeviceFragment$LocationPermissionCallback\n*L\n1125#1:1192,9\n1125#1:1202,2\n1125#1:1204,38\n1125#1:1242\n1125#1:1201\n*E\n"})
    public final class LocationPermissionCallback implements OnPermissionCallback {
        public LocationPermissionCallback() {
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onDenied(@NotNull List<String> permissions, boolean never) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            super.onDenied(permissions, never);
            XLog.i(permissions);
            XLog.i(Boolean.valueOf(never));
            if (never) {
                try {
                    DeviceFragment.this.showPermissionWarmingDialog(permissions);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

        @Override // com.hjq.permissions.OnPermissionCallback
        public void onGranted(@NotNull List<String> permissions, boolean all) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            QCApplication.Companion companion = QCApplication.INSTANCE;
            companion.getGetInstance().getLocationOnce(companion.getApplication());
            DeviceFragment deviceFragment = DeviceFragment.this;
            FragmentActivity activity = deviceFragment.getActivity();
            if (activity != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(activity, (Class<?>) DeviceBindActivity.class);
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
                deviceFragment.startActivity(intent);
            }
            XLog.i(permissions);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$MyFwRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/DeviceFragment;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyFwRunnable implements Runnable {
        public MyFwRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DeviceFragment.this.fwVersionCount++;
            if (DeviceFragment.this.fwVersionCount < 5) {
                XLog.i("获取固件件版本号");
                if (UserConfig.INSTANCE.getInstance().getFmVersion().length() == 0) {
                    CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadFmRequest());
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/DeviceFragment$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/DeviceFragment;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FragmentDeviceBinding fragmentDeviceBinding = DeviceFragment.this.binding;
            FragmentDeviceBinding fragmentDeviceBinding2 = null;
            if (fragmentDeviceBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding = null;
            }
            if (fragmentDeviceBinding.L.isRefreshing()) {
                FragmentDeviceBinding fragmentDeviceBinding3 = DeviceFragment.this.binding;
                if (fragmentDeviceBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDeviceBinding2 = fragmentDeviceBinding3;
                }
                fragmentDeviceBinding2.L.finishRefresh();
                DeviceFragment.this.getDeviceSettingVm().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
            }
        }
    }

    public DeviceFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.deviceViewModel = LazyKt.lazy(new Function0<DeviceViewModel>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.vm.DeviceViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeviceViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DeviceViewModel.class), qualifier, b);
            }
        });
        final byte b2 = 0 == true ? 1 : 0;
        final byte b3 = 0 == true ? 1 : 0;
        this.deviceSettingVm = LazyKt.lazy(new Function0<DeviceSettingViewModel>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeviceSettingViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DeviceSettingViewModel.class), b2, b3);
            }
        });
        this.myFwRunnable = new MyFwRunnable();
        this.myRunnable = new MyRunnable();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.DeviceFragment$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    private final void checkAppError() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                invoke2(deviceFragment);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceFragment ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                        invoke2(deviceFragment);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        FragmentDeviceBinding fragmentDeviceBinding = null;
                        if (QCApplication.INSTANCE.getGetInstance().getPingHwServer()) {
                            FragmentDeviceBinding fragmentDeviceBinding2 = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                fragmentDeviceBinding = fragmentDeviceBinding2;
                            }
                            ViewKt.gone(fragmentDeviceBinding.b);
                            return;
                        }
                        FragmentDeviceBinding fragmentDeviceBinding3 = ktxRunOnUi.binding;
                        if (fragmentDeviceBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentDeviceBinding = fragmentDeviceBinding3;
                        }
                        ViewKt.visible(fragmentDeviceBinding.b);
                    }
                });
                NetWorkUtils.Companion companion = NetWorkUtils.INSTANCE;
                if (companion.isOnline()) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.3
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                            invoke2(deviceFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDeviceBinding fragmentDeviceBinding = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding = null;
                            }
                            ViewKt.gone(fragmentDeviceBinding.d);
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                            invoke2(deviceFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDeviceBinding fragmentDeviceBinding = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding = null;
                            }
                            ViewKt.visible(fragmentDeviceBinding.d);
                        }
                    });
                }
                if (QCApplication.INSTANCE.getGetInstance().getPingHwServer()) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.4
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                            invoke2(deviceFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDeviceBinding fragmentDeviceBinding = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding = null;
                            }
                            ViewKt.gone(fragmentDeviceBinding.g);
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.5
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                            invoke2(deviceFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDeviceBinding fragmentDeviceBinding = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding = null;
                            }
                            ViewKt.visible(fragmentDeviceBinding.g);
                        }
                    });
                }
                if (companion.isNetworkAvailable(ktxRunOnBgSingle.getActivity())) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.7
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                            invoke2(deviceFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDeviceBinding fragmentDeviceBinding = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding = null;
                            }
                            ViewKt.gone(fragmentDeviceBinding.c);
                        }
                    });
                } else {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new Function1<DeviceFragment, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.checkAppError.1.6
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment deviceFragment) {
                            invoke2(deviceFragment);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull DeviceFragment ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            FragmentDeviceBinding fragmentDeviceBinding = ktxRunOnUi.binding;
                            FragmentDeviceBinding fragmentDeviceBinding2 = null;
                            if (fragmentDeviceBinding == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding = null;
                            }
                            ViewKt.visible(fragmentDeviceBinding.c);
                            FragmentDeviceBinding fragmentDeviceBinding3 = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                                fragmentDeviceBinding3 = null;
                            }
                            ViewKt.gone(fragmentDeviceBinding3.g);
                            FragmentDeviceBinding fragmentDeviceBinding4 = ktxRunOnUi.binding;
                            if (fragmentDeviceBinding4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("binding");
                            } else {
                                fragmentDeviceBinding2 = fragmentDeviceBinding4;
                            }
                            ViewKt.gone(fragmentDeviceBinding2.f);
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceSettingViewModel getDeviceSettingVm() {
        return (DeviceSettingViewModel) this.deviceSettingVm.getValue();
    }

    private final DeviceViewModel getDeviceViewModel() {
        return (DeviceViewModel) this.deviceViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initDeviceSetting(DeviceSetting it) {
        FragmentDeviceBinding fragmentDeviceBinding = this.binding;
        FragmentDeviceBinding fragmentDeviceBinding2 = null;
        if (fragmentDeviceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding = null;
        }
        if (it.getMetricUnit() == 0) {
            fragmentDeviceBinding.J.setRightText(getString(R.string.qc_text_23));
        } else {
            fragmentDeviceBinding.J.setRightText(getString(R.string.qc_text_24));
        }
        if (it.getTimeFormat() == 0) {
            FragmentDeviceBinding fragmentDeviceBinding3 = this.binding;
            if (fragmentDeviceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding3 = null;
            }
            fragmentDeviceBinding3.I.setRightText(getString(R.string.qc_text_26));
        } else {
            FragmentDeviceBinding fragmentDeviceBinding4 = this.binding;
            if (fragmentDeviceBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding4 = null;
            }
            fragmentDeviceBinding4.I.setRightText(getString(R.string.qc_text_25));
        }
        if (it.getWeatherFormat() == 0) {
            fragmentDeviceBinding.K.setRightText(getString(R.string.qc_text_27));
        } else {
            fragmentDeviceBinding.K.setRightText(getString(R.string.qc_text_28));
        }
        if (it.getDisturbSwitch()) {
            if (it.getDisturbManualSwitch()) {
                fragmentDeviceBinding.z.setRightText(getString(R.string.qc_text_567));
            } else {
                fragmentDeviceBinding.z.setRightText(DateUtil.dayMinToStr(it.getDisturbStart()) + "~" + DateUtil.dayMinToStr(it.getDisturbEnd()));
            }
        } else if (it.getDisturbManualSwitch()) {
            fragmentDeviceBinding.z.setRightText(getString(R.string.qc_text_567));
        } else {
            fragmentDeviceBinding.z.setRightText(getString(R.string.qc_text_21));
        }
        try {
            boolean zIsNotificationListenerEnabled = isNotificationListenerEnabled();
            if (UserConfig.INSTANCE.getInstance().getMessagePushEnable() && zIsNotificationListenerEnabled) {
                FragmentDeviceBinding fragmentDeviceBinding5 = this.binding;
                if (fragmentDeviceBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding5 = null;
                }
                fragmentDeviceBinding5.E.setRightText(getString(R.string.qc_text_22));
                FragmentDeviceBinding fragmentDeviceBinding6 = this.binding;
                if (fragmentDeviceBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDeviceBinding2 = fragmentDeviceBinding6;
                }
                fragmentDeviceBinding2.E.setErrorIcon(false);
            } else {
                FragmentDeviceBinding fragmentDeviceBinding7 = this.binding;
                if (fragmentDeviceBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding7 = null;
                }
                fragmentDeviceBinding7.E.setErrorIcon(true);
                FragmentDeviceBinding fragmentDeviceBinding8 = this.binding;
                if (fragmentDeviceBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDeviceBinding2 = fragmentDeviceBinding8;
                }
                fragmentDeviceBinding2.E.setRightText(getString(R.string.qc_text_21));
            }
        } catch (Exception unused) {
        }
        fragmentDeviceBinding.C.setChecked(it.getWristSense());
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (PermissionUtilKt.hasCallPhonePermission((FragmentActivity) activity)) {
            UserConfig.INSTANCE.getInstance().setCallPushEnable(it.getCallSwitch());
            fragmentDeviceBinding.w.setChecked(it.getCallSwitch());
        } else {
            fragmentDeviceBinding.w.setChecked(false);
            UserConfig.INSTANCE.getInstance().setCallPushEnable(false);
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().save();
        if (!BleOperateManager.getInstance().isConnected()) {
            fragmentDeviceBinding.P.setText("--");
            return;
        }
        fragmentDeviceBinding.P.setText(QCApplication.INSTANCE.getCONTEXT().getString(R.string.qc_text_33, companion.getInstance().getBattery()) + "%");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initSupportFunction() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String deviceAddress = companion.getInstance().getDeviceAddress();
        FragmentDeviceBinding fragmentDeviceBinding = null;
        if (deviceAddress == null || deviceAddress.length() == 0) {
            FragmentDeviceBinding fragmentDeviceBinding2 = this.binding;
            if (fragmentDeviceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDeviceBinding = fragmentDeviceBinding2;
            }
            ViewKt.gone(fragmentDeviceBinding.y);
            return;
        }
        try {
            if (companion.getInstance().getSupportContact()) {
                FragmentDeviceBinding fragmentDeviceBinding3 = this.binding;
                if (fragmentDeviceBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding3 = null;
                }
                ViewKt.visible(fragmentDeviceBinding3.y);
                return;
            }
            FragmentDeviceBinding fragmentDeviceBinding4 = this.binding;
            if (fragmentDeviceBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding4 = null;
            }
            ViewKt.gone(fragmentDeviceBinding4.y);
        } catch (Exception unused) {
            FragmentDeviceBinding fragmentDeviceBinding5 = this.binding;
            if (fragmentDeviceBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDeviceBinding = fragmentDeviceBinding5;
            }
            ViewKt.gone(fragmentDeviceBinding.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isNotificationListenerEnabled() {
        QCApplication.Companion companion = QCApplication.INSTANCE;
        String packageName = companion.getCONTEXT().getPackageName();
        String string = Settings.Secure.getString(companion.getCONTEXT().getContentResolver(), "enabled_notification_listeners");
        if (!TextUtils.isEmpty(string)) {
            Intrinsics.checkNotNull(string);
            for (String str : (String[]) new Regex(":").split(string, 0).toArray(new String[0])) {
                ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                if (componentNameUnflattenFromString != null && TextUtils.equals(packageName, componentNameUnflattenFromString.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$0(DeviceFragment this$0, RefreshLayout it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        if (BleOperateManager.getInstance().isConnected()) {
            this$0.getDeviceSettingVm().syncDeviceSettings();
            if (UserConfig.INSTANCE.getInstance().getFmVersion().length() > 0) {
                this$0.getDeviceViewModel().checkOta();
            }
            this$0.checkAppError();
            this$0.handler.removeCallbacks(this$0.myRunnable);
            this$0.handler.postDelayed(this$0.myRunnable, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            return;
        }
        FragmentDeviceBinding fragmentDeviceBinding = this$0.binding;
        if (fragmentDeviceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding = null;
        }
        fragmentDeviceBinding.L.finishRefresh();
        String string = this$0.getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$6$lambda$4(DeviceFragment this$0, FragmentDeviceBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        DeviceSetting deviceSetting = null;
        if (z) {
            Activity activity = this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            PermissionUtilKt.requestCallPhonePermission((FragmentActivity) activity, this$0.new CallPermissionCallback());
        } else {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setCallSwitch(false);
            this_run.w.setChecked(false);
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setCallPushEnable(false);
            companion.getInstance().save();
        }
        DeviceSettingViewModel deviceSettingVm = this$0.getDeviceSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting3;
        }
        deviceSettingVm.saveDeviceSetting(deviceAddressNoClear, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$6$lambda$5(DeviceFragment this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setWristSense(z);
        DeviceSettingViewModel deviceSettingVm = this$0.getDeviceSettingVm();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        deviceSettingVm.execGesture(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$7(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @SuppressLint({"SetTextI18n"})
    private final void readBattery() {
        if (BleOperateManager.getInstance().isConnected()) {
            CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.f5.j
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    DeviceFragment.readBattery$lambda$12(this.a, (BatteryRsp) baseRspCmd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readBattery$lambda$12(DeviceFragment this$0, BatteryRsp batteryRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
            companion.getInstance().save();
            if (this$0.getActivity() == null) {
                return;
            }
            FragmentDeviceBinding fragmentDeviceBinding = this$0.binding;
            if (fragmentDeviceBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding = null;
            }
            fragmentDeviceBinding.P.setText(this$0.getString(R.string.qc_text_33, companion.getInstance().getBattery()) + "%");
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0228  */
    @android.annotation.SuppressLint({"SetTextI18n"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void refreshUI() {
        /*
            Method dump skipped, instruction units count: 628
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.DeviceFragment.refreshUI():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshUI$lambda$11$lambda$10(FragmentDeviceBinding this_run, BatteryRsp batteryRsp) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
        companion.getInstance().save();
        this_run.P.setText(QCApplication.INSTANCE.getCONTEXT().getString(R.string.qc_text_33, String.valueOf(batteryRsp.getBatteryValue())) + "%");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showNotificationDialog() {
        CenterDialog.Builder builder = new CenterDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_notification);
        final CenterDialog centerDialogCreate = builder.create();
        centerDialogCreate.show();
        View contentView = centerDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        ((TextView) contentView.findViewById(R.id.tv_confirm)).setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f5.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceFragment.showNotificationDialog$lambda$9(centerDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showNotificationDialog$lambda$9(CenterDialog centerDialog, DeviceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        centerDialog.dismiss();
        try {
            this$0.startActivityForResult(new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"), 100);
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPermissionWarmingDialog(final List<String> permissions) {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_permission_warming);
        final BottomDialog bottomDialogCreate = builder.create();
        Intrinsics.checkNotNull(bottomDialogCreate);
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_dialog_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_dialog_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f5.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceFragment.showPermissionWarmingDialog$lambda$21(bottomDialogCreate, this, permissions, view);
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f5.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceFragment.showPermissionWarmingDialog$lambda$22(bottomDialogCreate, this, permissions, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$21(BottomDialog bottomDialog, DeviceFragment this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity(this$0.getActivity(), (List<String>) permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPermissionWarmingDialog$lambda$22(BottomDialog bottomDialog, DeviceFragment this$0, List permissions, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(permissions, "$permissions");
        Intrinsics.checkNotNull(bottomDialog);
        bottomDialog.dismiss();
        XXPermissions.startPermissionActivity(this$0.getActivity(), (List<String>) permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeFormatDialog$lambda$18(DeviceFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (i == 0) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setTimeFormat(0);
            FragmentDeviceBinding fragmentDeviceBinding = this$0.binding;
            if (fragmentDeviceBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding = null;
            }
            fragmentDeviceBinding.I.setRightText(this$0.getString(R.string.qc_text_26));
        } else if (i == 1) {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setTimeFormat(1);
            FragmentDeviceBinding fragmentDeviceBinding2 = this$0.binding;
            if (fragmentDeviceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding2 = null;
            }
            fragmentDeviceBinding2.I.setRightText(this$0.getString(R.string.qc_text_25));
        }
        DeviceSettingViewModel deviceSettingVm = this$0.getDeviceSettingVm();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSettingVm.execUnit(deviceSetting4);
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        deviceSettingVm.initDialogData(deviceSetting5);
        String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
        Intrinsics.checkNotNull(deviceAddress);
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting6;
        }
        deviceSettingVm.saveDeviceSetting(deviceAddress, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showUnbindDialog() {
        BottomDialog.Builder builder = new BottomDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_unbind);
        final BottomDialog bottomDialogCreate = builder.create();
        bottomDialogCreate.show();
        View contentView = bottomDialogCreate.getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "getContentView(...)");
        TextView textView = (TextView) contentView.findViewById(R.id.tv_cancel);
        TextView textView2 = (TextView) contentView.findViewById(R.id.tv_confirm);
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f5.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bottomDialogCreate.dismiss();
            }
        });
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.f5.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeviceFragment.showUnbindDialog$lambda$20(bottomDialogCreate, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnbindDialog$lambda$20(BottomDialog bottomDialog, DeviceFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        bottomDialog.dismiss();
        DeviceSettingRepository.INSTANCE.getGetInstance().saveSyncHistoryDataInfo(0L);
        this$0.getDeviceViewModel().unBindDevice();
        FragmentDeviceBinding fragmentDeviceBinding = this$0.binding;
        FragmentDeviceBinding fragmentDeviceBinding2 = null;
        if (fragmentDeviceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding = null;
        }
        ViewKt.gone(fragmentDeviceBinding.l);
        FragmentDeviceBinding fragmentDeviceBinding3 = this$0.binding;
        if (fragmentDeviceBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding3 = null;
        }
        ViewKt.visible(fragmentDeviceBinding3.m);
        FragmentDeviceBinding fragmentDeviceBinding4 = this$0.binding;
        if (fragmentDeviceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding4 = null;
        }
        ViewKt.gone(fragmentDeviceBinding4.j);
        FragmentDeviceBinding fragmentDeviceBinding5 = this$0.binding;
        if (fragmentDeviceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeviceBinding2 = fragmentDeviceBinding5;
        }
        ViewKt.gone(fragmentDeviceBinding2.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnitDialog$lambda$14(DeviceFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (i == 0) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setMetricUnit(0);
            FragmentDeviceBinding fragmentDeviceBinding = this$0.binding;
            if (fragmentDeviceBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding = null;
            }
            fragmentDeviceBinding.J.setRightText(this$0.getString(R.string.qc_text_23));
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setMetric(true);
            companion.getInstance().save();
        } else if (i == 1) {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setMetricUnit(1);
            FragmentDeviceBinding fragmentDeviceBinding2 = this$0.binding;
            if (fragmentDeviceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding2 = null;
            }
            fragmentDeviceBinding2.J.setRightText(this$0.getString(R.string.qc_text_24));
            UserConfig.Companion companion2 = UserConfig.INSTANCE;
            companion2.getInstance().setMetric(false);
            companion2.getInstance().save();
        }
        DeviceSettingViewModel deviceSettingVm = this$0.getDeviceSettingVm();
        EventBus.getDefault().post(new DeviceUnitEvent());
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSettingVm.execUnit(deviceSetting4);
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        deviceSettingVm.initDialogData(deviceSetting5);
        String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
        Intrinsics.checkNotNull(deviceAddress);
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting6;
        }
        deviceSettingVm.saveDeviceSetting(deviceAddress, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWeatherDialog$lambda$16(DeviceFragment this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (i == 0) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setWeatherFormat(0);
            FragmentDeviceBinding fragmentDeviceBinding = this$0.binding;
            if (fragmentDeviceBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding = null;
            }
            fragmentDeviceBinding.K.setRightText(this$0.getString(R.string.qc_text_27));
            UserConfig.INSTANCE.getInstance().setTemperature(false);
        } else if (i == 1) {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setWeatherFormat(1);
            FragmentDeviceBinding fragmentDeviceBinding2 = this$0.binding;
            if (fragmentDeviceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding2 = null;
            }
            fragmentDeviceBinding2.K.setRightText(this$0.getString(R.string.qc_text_28));
            UserConfig.INSTANCE.getInstance().setTemperature(true);
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().save();
        DeviceSettingViewModel deviceSettingVm = this$0.getDeviceSettingVm();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSettingVm.execWeather(deviceSetting4);
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        deviceSettingVm.initDialogData(deviceSetting5);
        String deviceAddress = companion.getInstance().getDeviceAddress();
        Intrinsics.checkNotNull(deviceAddress);
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting6;
        }
        deviceSettingVm.saveDeviceSetting(deviceAddress, deviceSetting);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        refreshUI();
        final FragmentDeviceBinding fragmentDeviceBinding = null;
        if (BleOperateManager.getInstance().isConnected()) {
            FragmentDeviceBinding fragmentDeviceBinding2 = this.binding;
            if (fragmentDeviceBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding2 = null;
            }
            ViewKt.visible(fragmentDeviceBinding2.r);
        } else {
            FragmentDeviceBinding fragmentDeviceBinding3 = this.binding;
            if (fragmentDeviceBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding3 = null;
            }
            ViewKt.gone(fragmentDeviceBinding3.r);
        }
        FragmentDeviceBinding fragmentDeviceBinding4 = this.binding;
        if (fragmentDeviceBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding4 = null;
        }
        fragmentDeviceBinding4.L.setOnRefreshListener(new OnRefreshListener() { // from class: com.realsil.sdk.bbpro.f5.n
            @Override // com.scwang.smart.refresh.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                DeviceFragment.loadDataOnce$lambda$0(this.a, refreshLayout);
            }
        });
        DeviceViewModel deviceViewModel = getDeviceViewModel();
        deviceViewModel.init();
        LiveData<DeviceViewModel.DeviceFragmentUI> uiState = deviceViewModel.getUiState();
        final Function1<DeviceViewModel.DeviceFragmentUI, Unit> function1 = new Function1<DeviceViewModel.DeviceFragmentUI, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceViewModel.DeviceFragmentUI deviceFragmentUI) {
                invoke2(deviceFragmentUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceViewModel.DeviceFragmentUI deviceFragmentUI) {
                DeviceFragment deviceFragment;
                FragmentActivity activity;
                int refreshType = deviceFragmentUI.getRefreshType();
                FragmentDeviceBinding fragmentDeviceBinding5 = null;
                if (refreshType == 1) {
                    if (deviceFragmentUI.getConnect()) {
                        FragmentDeviceBinding fragmentDeviceBinding6 = this.this$0.binding;
                        if (fragmentDeviceBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentDeviceBinding5 = fragmentDeviceBinding6;
                        }
                        ViewKt.gone(fragmentDeviceBinding5.n);
                        return;
                    }
                    FragmentDeviceBinding fragmentDeviceBinding7 = this.this$0.binding;
                    if (fragmentDeviceBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding7 = null;
                    }
                    ViewKt.visible(fragmentDeviceBinding7.n);
                    FragmentDeviceBinding fragmentDeviceBinding8 = this.this$0.binding;
                    if (fragmentDeviceBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDeviceBinding5 = fragmentDeviceBinding8;
                    }
                    fragmentDeviceBinding5.P.setText("--");
                    return;
                }
                if (refreshType != 2) {
                    return;
                }
                XLog.i(deviceFragmentUI);
                if (deviceFragmentUI.getShowDfuButton()) {
                    FragmentDeviceBinding fragmentDeviceBinding9 = this.this$0.binding;
                    if (fragmentDeviceBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding9 = null;
                    }
                    ViewKt.visible(fragmentDeviceBinding9.e);
                } else {
                    FragmentDeviceBinding fragmentDeviceBinding10 = this.this$0.binding;
                    if (fragmentDeviceBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding10 = null;
                    }
                    ViewKt.gone(fragmentDeviceBinding10.e);
                }
                if (deviceFragmentUI.getRetCode() == 60001) {
                    FragmentDeviceBinding fragmentDeviceBinding11 = this.this$0.binding;
                    if (fragmentDeviceBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding11 = null;
                    }
                    ViewKt.visible(fragmentDeviceBinding11.f);
                } else {
                    FragmentDeviceBinding fragmentDeviceBinding12 = this.this$0.binding;
                    if (fragmentDeviceBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding12 = null;
                    }
                    ViewKt.gone(fragmentDeviceBinding12.f);
                }
                if (deviceFragmentUI.getShowDfuButton() && BleOperateManager.getInstance().isConnected()) {
                    FragmentDeviceBinding fragmentDeviceBinding13 = this.this$0.binding;
                    if (fragmentDeviceBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding13 = null;
                    }
                    ViewKt.visible(fragmentDeviceBinding13.j);
                } else {
                    FragmentDeviceBinding fragmentDeviceBinding14 = this.this$0.binding;
                    if (fragmentDeviceBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding14 = null;
                    }
                    ViewKt.gone(fragmentDeviceBinding14.j);
                }
                if (UserConfig.INSTANCE.getInstance().getDevelopment()) {
                    FragmentDeviceBinding fragmentDeviceBinding15 = this.this$0.binding;
                    if (fragmentDeviceBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDeviceBinding5 = fragmentDeviceBinding15;
                    }
                    ViewKt.visible(fragmentDeviceBinding5.q);
                } else {
                    FragmentDeviceBinding fragmentDeviceBinding16 = this.this$0.binding;
                    if (fragmentDeviceBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDeviceBinding5 = fragmentDeviceBinding16;
                    }
                    ViewKt.gone(fragmentDeviceBinding5.q);
                }
                if (BleOperateManager.getInstance().isConnected() && deviceFragmentUI.getDfuType() == 2 && (activity = (deviceFragment = this.this$0).getActivity()) != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) DeviceFirmwareUpdateActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f5.o
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFragment.loadDataOnce$lambda$2$lambda$1(function1, obj);
            }
        });
        LiveData<DeviceSetting> uiState2 = getDeviceSettingVm().getUiState();
        final Function1<DeviceSetting, Unit> function12 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.loadDataOnce.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSetting deviceSetting) {
                invoke2(deviceSetting);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceSetting deviceSetting) {
                DeviceFragment deviceFragment = DeviceFragment.this;
                Intrinsics.checkNotNull(deviceSetting);
                deviceFragment.deviceSetting = deviceSetting;
                DeviceFragment.this.initSupportFunction();
                DeviceFragment.this.initDeviceSetting(deviceSetting);
            }
        };
        uiState2.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f5.p
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFragment.loadDataOnce$lambda$3(function12, obj);
            }
        });
        FragmentDeviceBinding fragmentDeviceBinding5 = this.binding;
        if (fragmentDeviceBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding5 = null;
        }
        TextView textView = fragmentDeviceBinding5.i;
        FragmentDeviceBinding fragmentDeviceBinding6 = this.binding;
        if (fragmentDeviceBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding6 = null;
        }
        TextView textView2 = fragmentDeviceBinding6.R;
        FragmentDeviceBinding fragmentDeviceBinding7 = this.binding;
        if (fragmentDeviceBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding7 = null;
        }
        View view = fragmentDeviceBinding7.n;
        FragmentDeviceBinding fragmentDeviceBinding8 = this.binding;
        if (fragmentDeviceBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding8 = null;
        }
        TextView textView3 = fragmentDeviceBinding8.j;
        FragmentDeviceBinding fragmentDeviceBinding9 = this.binding;
        if (fragmentDeviceBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding9 = null;
        }
        ImageView imageView = fragmentDeviceBinding9.r;
        FragmentDeviceBinding fragmentDeviceBinding10 = this.binding;
        if (fragmentDeviceBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding10 = null;
        }
        GlobalKt.setOnClickListener(new View[]{textView, textView2, view, textView3, imageView, fragmentDeviceBinding10.h}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.loadDataOnce.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view2) {
                invoke2(view2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                boolean zAreEqual;
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                FragmentDeviceBinding fragmentDeviceBinding11 = DeviceFragment.this.binding;
                FragmentDeviceBinding fragmentDeviceBinding12 = null;
                if (fragmentDeviceBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding11 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDeviceBinding11.n)) {
                    if (SyncStatus.INSTANCE.getGetInstance().getSync()) {
                        String string = DeviceFragment.this.getString(R.string.qc_text_236);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        return;
                    }
                    if (!BleOperateManager.getInstance().isConnected()) {
                        String string2 = DeviceFragment.this.getString(R.string.qc_text_75);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        return;
                    }
                    FragmentDeviceBinding fragmentDeviceBinding13 = DeviceFragment.this.binding;
                    if (fragmentDeviceBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDeviceBinding12 = fragmentDeviceBinding13;
                    }
                    ViewKt.gone(fragmentDeviceBinding12.n);
                    try {
                        if (BluetoothUtils.isEnabledBluetooth(DeviceFragment.this.getActivity())) {
                            return;
                        }
                        Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
                        if (ContextCompat.checkSelfPermission(DeviceFragment.this.getActivity(), "android.permission.BLUETOOTH_CONNECT") != 0) {
                            return;
                        }
                        DeviceFragment.this.getActivity().startActivityForResult(intent, 300);
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                FragmentDeviceBinding fragmentDeviceBinding14 = DeviceFragment.this.binding;
                if (fragmentDeviceBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding14 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDeviceBinding14.i)) {
                    zAreEqual = true;
                } else {
                    FragmentDeviceBinding fragmentDeviceBinding15 = DeviceFragment.this.binding;
                    if (fragmentDeviceBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding15 = null;
                    }
                    zAreEqual = Intrinsics.areEqual(setOnClickListener, fragmentDeviceBinding15.h);
                }
                if (zAreEqual) {
                    if (!LocationUtils.isGPSEnable(DeviceFragment.this.getActivity())) {
                        String string3 = DeviceFragment.this.getString(R.string.qc_text_291);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        GlobalKt.showToast$default(string3, 0, 1, null);
                        DeviceFragment.this.startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                        return;
                    }
                    if (!StringsKt.equals(Build.BRAND, "oppo", true)) {
                        Activity activity = DeviceFragment.this.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        PermissionUtilKt.requestLocationPermission((FragmentActivity) activity, DeviceFragment.this.new LocationPermissionCallback());
                        return;
                    }
                    if (!AndroidVersion.isAndroid12()) {
                        Activity activity2 = DeviceFragment.this.getActivity();
                        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                        PermissionUtilKt.requestLocationPermission((FragmentActivity) activity2, DeviceFragment.this.new LocationPermissionCallback());
                        return;
                    }
                    DeviceFragment deviceFragment = DeviceFragment.this;
                    FragmentActivity activity3 = deviceFragment.getActivity();
                    if (activity3 != null) {
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent2 = new Intent(activity3, (Class<?>) DeviceBindActivity.class);
                        for (Pair pair : arrayList) {
                            if (pair != null) {
                                String str = (String) pair.getFirst();
                                Object second = pair.getSecond();
                                if (second instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                                } else if (second instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                                } else if (second instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                                } else if (second instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                                } else if (second instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                                } else if (second instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                                } else if (second instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                                } else if (second instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                                } else if (second instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (String) second), "putExtra(...)");
                                } else if (second instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (CharSequence) second), "putExtra(...)");
                                } else if (second instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Parcelable) second), "putExtra(...)");
                                } else if (second instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (boolean[]) second), "putExtra(...)");
                                } else if (second instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (byte[]) second), "putExtra(...)");
                                } else if (second instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (short[]) second), "putExtra(...)");
                                } else if (second instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (char[]) second), "putExtra(...)");
                                } else if (second instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (int[]) second), "putExtra(...)");
                                } else if (second instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (long[]) second), "putExtra(...)");
                                } else if (second instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (float[]) second), "putExtra(...)");
                                } else if (second instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (double[]) second), "putExtra(...)");
                                } else if (second instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Bundle) second), "putExtra(...)");
                                } else if (second instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str, (Parcelable) second), "putExtra(...)");
                                } else {
                                    Unit unit = Unit.a;
                                }
                            }
                        }
                        deviceFragment.startActivity(intent2);
                        Unit unit2 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDeviceBinding fragmentDeviceBinding16 = DeviceFragment.this.binding;
                if (fragmentDeviceBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding16 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDeviceBinding16.R)) {
                    if (!AndroidVersion.isAndroid12()) {
                        DeviceFragment.this.showUnbindDialog();
                        return;
                    }
                    Activity activity4 = DeviceFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    PermissionUtilKt.requestBluetoothPermission((FragmentActivity) activity4, DeviceFragment.this.new BluetoothPermissionCallback());
                    return;
                }
                FragmentDeviceBinding fragmentDeviceBinding17 = DeviceFragment.this.binding;
                if (fragmentDeviceBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding17 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDeviceBinding17.r)) {
                    DeviceFragment deviceFragment2 = DeviceFragment.this;
                    FragmentActivity activity5 = deviceFragment2.getActivity();
                    if (activity5 != null) {
                        ArrayList<Pair> arrayList2 = new ArrayList();
                        Intent intent3 = new Intent(activity5, (Class<?>) DeviceConnectWarmingActivity.class);
                        for (Pair pair2 : arrayList2) {
                            if (pair2 != null) {
                                String str2 = (String) pair2.getFirst();
                                Object second2 = pair2.getSecond();
                                if (second2 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                                } else if (second2 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                                } else if (second2 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                                } else if (second2 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                                } else if (second2 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                                } else if (second2 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                                } else if (second2 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                                } else if (second2 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                                } else if (second2 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (String) second2), "putExtra(...)");
                                } else if (second2 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                                } else if (second2 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                                } else if (second2 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                                } else if (second2 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (byte[]) second2), "putExtra(...)");
                                } else if (second2 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (short[]) second2), "putExtra(...)");
                                } else if (second2 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (char[]) second2), "putExtra(...)");
                                } else if (second2 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (int[]) second2), "putExtra(...)");
                                } else if (second2 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (long[]) second2), "putExtra(...)");
                                } else if (second2 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (float[]) second2), "putExtra(...)");
                                } else if (second2 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (double[]) second2), "putExtra(...)");
                                } else if (second2 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Bundle) second2), "putExtra(...)");
                                } else if (second2 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                                } else {
                                    Unit unit3 = Unit.a;
                                }
                            }
                        }
                        deviceFragment2.startActivity(intent3);
                        Unit unit4 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDeviceBinding fragmentDeviceBinding18 = DeviceFragment.this.binding;
                if (fragmentDeviceBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding18 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDeviceBinding18.j)) {
                    String battery = UserConfig.INSTANCE.getInstance().getBattery();
                    Integer numValueOf = battery != null ? Integer.valueOf(Integer.parseInt(battery)) : null;
                    Intrinsics.checkNotNull(numValueOf);
                    if (numValueOf.intValue() < 10) {
                        String string4 = DeviceFragment.this.getString(R.string.qc_text_524);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        GlobalKt.showToast$default(string4, 0, 1, null);
                        return;
                    }
                    if (!BleOperateManager.getInstance().isConnected()) {
                        String string5 = DeviceFragment.this.getString(R.string.qc_text_75);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        GlobalKt.showToast$default(string5, 0, 1, null);
                        return;
                    }
                    if (!NetWorkUtils.INSTANCE.isNetworkAvailable(DeviceFragment.this.getActivity())) {
                        String string6 = DeviceFragment.this.getString(R.string.qc_text_223);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        GlobalKt.showToast$default(string6, 0, 1, null);
                        return;
                    }
                    DeviceFragment deviceFragment3 = DeviceFragment.this;
                    FragmentActivity activity6 = deviceFragment3.getActivity();
                    if (activity6 != null) {
                        ArrayList<Pair> arrayList3 = new ArrayList();
                        Intent intent4 = new Intent(activity6, (Class<?>) DeviceFirmwareUpdateActivity.class);
                        for (Pair pair3 : arrayList3) {
                            if (pair3 != null) {
                                String str3 = (String) pair3.getFirst();
                                Object second3 = pair3.getSecond();
                                if (second3 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Number) second3).intValue()), "putExtra(...)");
                                } else if (second3 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Number) second3).byteValue()), "putExtra(...)");
                                } else if (second3 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Character) second3).charValue()), "putExtra(...)");
                                } else if (second3 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Number) second3).shortValue()), "putExtra(...)");
                                } else if (second3 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Boolean) second3).booleanValue()), "putExtra(...)");
                                } else if (second3 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Number) second3).longValue()), "putExtra(...)");
                                } else if (second3 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Number) second3).floatValue()), "putExtra(...)");
                                } else if (second3 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, ((Number) second3).doubleValue()), "putExtra(...)");
                                } else if (second3 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (String) second3), "putExtra(...)");
                                } else if (second3 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (CharSequence) second3), "putExtra(...)");
                                } else if (second3 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (Parcelable) second3), "putExtra(...)");
                                } else if (second3 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (Serializable) second3), "putExtra(...)");
                                } else if (second3 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (Serializable) second3), "putExtra(...)");
                                } else if (second3 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (Serializable) second3), "putExtra(...)");
                                } else if (second3 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (boolean[]) second3), "putExtra(...)");
                                } else if (second3 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (byte[]) second3), "putExtra(...)");
                                } else if (second3 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (short[]) second3), "putExtra(...)");
                                } else if (second3 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (char[]) second3), "putExtra(...)");
                                } else if (second3 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (int[]) second3), "putExtra(...)");
                                } else if (second3 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (long[]) second3), "putExtra(...)");
                                } else if (second3 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (float[]) second3), "putExtra(...)");
                                } else if (second3 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (double[]) second3), "putExtra(...)");
                                } else if (second3 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (Bundle) second3), "putExtra(...)");
                                } else if (second3 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str3, (Parcelable) second3), "putExtra(...)");
                                } else {
                                    Unit unit5 = Unit.a;
                                }
                            }
                        }
                        deviceFragment3.startActivity(intent4);
                        Unit unit6 = Unit.a;
                    }
                }
            }
        });
        FragmentDeviceBinding fragmentDeviceBinding11 = this.binding;
        if (fragmentDeviceBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeviceBinding = fragmentDeviceBinding11;
        }
        fragmentDeviceBinding.w.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.f5.b
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DeviceFragment.loadDataOnce$lambda$6$lambda$4(this.a, fragmentDeviceBinding, compoundButton, z);
            }
        });
        fragmentDeviceBinding.E.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                if (this.a.isNotificationListenerEnabled()) {
                    return;
                }
                this.a.showNotificationDialog();
            }
        });
        fragmentDeviceBinding.u.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) AiReminderActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        fragmentDeviceBinding.z.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) DisturbActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        fragmentDeviceBinding.y.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$5
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Bundle bundle = new Bundle();
                bundle.putInt("type", 1);
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) ContactActivity.class);
                    intent.setFlags(1);
                    intent.putExtras(bundle);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        fragmentDeviceBinding.v.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$6
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) AlbumActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        fragmentDeviceBinding.G.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$7
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                if (UserConfig.INSTANCE.getInstance().getJieLiMusic()) {
                    DeviceFragment deviceFragment = this.a;
                    FragmentActivity activity = deviceFragment.getActivity();
                    if (activity != null) {
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent = new Intent(activity, (Class<?>) JieLiMusicManagerActivity.class);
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
                        deviceFragment.startActivity(intent);
                        return;
                    }
                    return;
                }
                DeviceFragment deviceFragment2 = this.a;
                FragmentActivity activity2 = deviceFragment2.getActivity();
                if (activity2 != null) {
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent2 = new Intent(activity2, (Class<?>) MusicManagerActivity.class);
                    for (Pair pair2 : arrayList2) {
                        if (pair2 != null) {
                            String str2 = (String) pair2.getFirst();
                            Object second2 = pair2.getSecond();
                            if (second2 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                            } else if (second2 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                            } else if (second2 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                            } else if (second2 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                            } else if (second2 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                            } else if (second2 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                            } else if (second2 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                            } else if (second2 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                            } else if (second2 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                            } else if (second2 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                            } else if (second2 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                            } else if (second2 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                            } else if (second2 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                            } else if (second2 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                            } else if (second2 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                            } else if (second2 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                            } else if (second2 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                            } else if (second2 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                            } else if (second2 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                            } else if (second2 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                            } else if (second2 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                            } else {
                                Unit unit2 = Unit.a;
                            }
                        }
                    }
                    deviceFragment2.startActivity(intent2);
                }
            }
        });
        fragmentDeviceBinding.A.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$8
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) EbookManagerActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        fragmentDeviceBinding.H.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$9
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) RecordListActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        fragmentDeviceBinding.C.setQSettingItemCheckListener(new QSwitchView.OnSwitchStateChangeListener() { // from class: com.realsil.sdk.bbpro.f5.c
            @Override // com.qcwireless.smart.ui.base.view.QSwitchView.OnSwitchStateChangeListener
            public final void onSwitchStateChange(boolean z) {
                DeviceFragment.loadDataOnce$lambda$6$lambda$5(this.a, z);
            }
        });
        fragmentDeviceBinding.B.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$11
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.getDeviceSettingVm().findWatch();
                String string = this.a.getString(R.string.qc_text_270);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
        });
        fragmentDeviceBinding.x.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$12
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                Activity activity = this.a.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                PermissionUtilKt.requestCameraPermission((FragmentActivity) activity, this.a.new CameraPermissionCallback());
            }
        });
        fragmentDeviceBinding.K.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$13
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showWeatherDialog();
            }
        });
        fragmentDeviceBinding.J.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$14
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showUnitDialog();
            }
        });
        fragmentDeviceBinding.I.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$15
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showTimeFormatDialog();
            }
        });
        fragmentDeviceBinding.F.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$5$16
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceFragment deviceFragment = this.a;
                FragmentActivity activity = deviceFragment.getActivity();
                if (activity != null) {
                    ArrayList<Pair> arrayList = new ArrayList();
                    Intent intent = new Intent(activity, (Class<?>) MoreSettingActivity.class);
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
                    deviceFragment.startActivity(intent);
                }
            }
        });
        getDeviceSettingVm().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        LiveData<DeviceViewModel.DevicePictureUI> picUiState = getDeviceViewModel().getPicUiState();
        final Function1<DeviceViewModel.DevicePictureUI, Unit> function13 = new Function1<DeviceViewModel.DevicePictureUI, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.loadDataOnce.6
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceViewModel.DevicePictureUI devicePictureUI) {
                invoke2(devicePictureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final DeviceViewModel.DevicePictureUI devicePictureUI) {
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = R.mipmap.ring_icon_1;
                if (UserConfig.INSTANCE.getInstance().getIsBindBand()) {
                    intRef.element = R.mipmap.band_icon_1;
                }
                if (devicePictureUI.getLocalUrl().length() <= 0) {
                    RequestBuilder requestBuilderError = Glide.with(DeviceFragment.this).load(devicePictureUI.getUrl()).placeholder(intRef.element).dontAnimate().error(intRef.element);
                    FragmentDeviceBinding fragmentDeviceBinding12 = DeviceFragment.this.binding;
                    if (fragmentDeviceBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding12 = null;
                    }
                    requestBuilderError.into(fragmentDeviceBinding12.s);
                    return;
                }
                RequestBuilder requestBuilderPlaceholder = Glide.with(QCApplication.INSTANCE.getCONTEXT()).asBitmap().load("file://" + devicePictureUI.getLocalUrl()).placeholder(intRef.element);
                final DeviceFragment deviceFragment = DeviceFragment.this;
                requestBuilderPlaceholder.into(new CustomTarget<Bitmap>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment.loadDataOnce.6.1
                    @Override // com.bumptech.glide.request.target.Target
                    public void onLoadCleared(@Nullable Drawable placeholder) {
                    }

                    @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                    public void onLoadFailed(@Nullable Drawable errorDrawable) {
                        super.onLoadFailed(errorDrawable);
                        final DeviceViewModel.DevicePictureUI devicePictureUI2 = devicePictureUI;
                        final DeviceFragment deviceFragment2 = deviceFragment;
                        final Ref.IntRef intRef2 = intRef;
                        ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.device.DeviceFragment$loadDataOnce$6$1$onLoadFailed$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(DeviceFragment.AnonymousClass6.AnonymousClass1 anonymousClass1) {
                                invoke2(anonymousClass1);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull DeviceFragment.AnonymousClass6.AnonymousClass1 ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                XLog.i(devicePictureUI2.getUrl());
                                RequestBuilder requestBuilderError2 = Glide.with(deviceFragment2.getActivity()).load(devicePictureUI2.getUrl()).placeholder(intRef2.element).error(intRef2.element);
                                FragmentDeviceBinding fragmentDeviceBinding13 = deviceFragment2.binding;
                                if (fragmentDeviceBinding13 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    fragmentDeviceBinding13 = null;
                                }
                                requestBuilderError2.into(fragmentDeviceBinding13.s);
                            }
                        });
                    }

                    @Override // com.bumptech.glide.request.target.Target
                    public /* bridge */ /* synthetic */ void onResourceReady(Object obj, Transition transition) {
                        onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
                    }

                    public void onResourceReady(@NotNull Bitmap resource, @Nullable Transition<? super Bitmap> transition) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        FragmentDeviceBinding fragmentDeviceBinding13 = deviceFragment.binding;
                        if (fragmentDeviceBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentDeviceBinding13 = null;
                        }
                        fragmentDeviceBinding13.s.setImageBitmap(resource);
                    }
                });
            }
        };
        picUiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.f5.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFragment.loadDataOnce$lambda$7(function13, obj);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100) {
            isNotificationListenerEnabled();
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentDeviceBinding fragmentDeviceBindingInflate = FragmentDeviceBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentDeviceBindingInflate, "inflate(...)");
        this.binding = fragmentDeviceBindingInflate;
        EventBus.getDefault().register(this);
        FragmentDeviceBinding fragmentDeviceBinding = this.binding;
        if (fragmentDeviceBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeviceBinding = null;
        }
        return fragmentDeviceBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if ((messageEvent instanceof RefreshEvent) && Intrinsics.areEqual(DeviceFragment.class, ((RefreshEvent) messageEvent).getActivityClass())) {
            readBattery();
            DeviceSettingViewModel deviceSettingVm = getDeviceSettingVm();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            deviceSettingVm.initData(companion.getInstance().getDeviceAddressNoClear());
            XLog.i("2");
            refreshUI();
            if (companion.getInstance().getFmVersion().length() > 0) {
                getDeviceViewModel().checkOta();
            }
            checkAppError();
        }
        XLog.i(messageEvent.getClass().getName());
        if (messageEvent instanceof WatchFaceDownloadEvent ? true : messageEvent instanceof FirmUpdateEvent ? true : messageEvent instanceof BluetoothEvent) {
            refreshUI();
            return;
        }
        FragmentDeviceBinding fragmentDeviceBinding = null;
        if (messageEvent instanceof MessagePermissionEvent) {
            try {
                boolean zIsNotificationListenerEnabled = isNotificationListenerEnabled();
                if (UserConfig.INSTANCE.getInstance().getMessagePushEnable() && zIsNotificationListenerEnabled) {
                    FragmentDeviceBinding fragmentDeviceBinding2 = this.binding;
                    if (fragmentDeviceBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDeviceBinding2 = null;
                    }
                    fragmentDeviceBinding2.E.setRightText(getString(R.string.qc_text_22));
                    FragmentDeviceBinding fragmentDeviceBinding3 = this.binding;
                    if (fragmentDeviceBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDeviceBinding = fragmentDeviceBinding3;
                    }
                    fragmentDeviceBinding.E.setErrorIcon(false);
                    return;
                }
                FragmentDeviceBinding fragmentDeviceBinding4 = this.binding;
                if (fragmentDeviceBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding4 = null;
                }
                fragmentDeviceBinding4.E.setErrorIcon(true);
                FragmentDeviceBinding fragmentDeviceBinding5 = this.binding;
                if (fragmentDeviceBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDeviceBinding = fragmentDeviceBinding5;
                }
                fragmentDeviceBinding.E.setRightText(getString(R.string.qc_text_21));
                return;
            } catch (Exception unused) {
                return;
            }
        }
        if (messageEvent instanceof FirmCheckEvent ? true : messageEvent instanceof DevTestEvent) {
            if (AppUtil.isBackground(getContext()) && AppUtil.isApplicationBroughtToBackground(getContext())) {
                return;
            }
            String fmVersion = UserConfig.INSTANCE.getInstance().getFmVersion();
            if (fmVersion.length() > 0) {
                getDeviceViewModel().checkOta();
                List listSplit$default = StringsKt.split$default((CharSequence) fmVersion, new String[]{"_"}, false, 0, 6, (Object) null);
                String str = listSplit$default.size() >= 2 ? (String) listSplit$default.get(1) : "";
                FragmentDeviceBinding fragmentDeviceBinding6 = this.binding;
                if (fragmentDeviceBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDeviceBinding = fragmentDeviceBinding6;
                }
                fragmentDeviceBinding.S.setText(str);
                return;
            }
            return;
        }
        if (!(messageEvent instanceof DataSyncEvent)) {
            if (messageEvent instanceof DeviceToAppSyncEvent) {
                getDeviceSettingVm().syncDeviceSettingsFromDevice(((DeviceToAppSyncEvent) messageEvent).getType());
                return;
            }
            return;
        }
        if (!BleOperateManager.getInstance().isConnected()) {
            FragmentDeviceBinding fragmentDeviceBinding7 = this.binding;
            if (fragmentDeviceBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDeviceBinding = fragmentDeviceBinding7;
            }
            ViewKt.visible(fragmentDeviceBinding.n);
            return;
        }
        if (((DataSyncEvent) messageEvent).getStatus()) {
            FragmentDeviceBinding fragmentDeviceBinding8 = this.binding;
            if (fragmentDeviceBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDeviceBinding = fragmentDeviceBinding8;
            }
            ViewKt.visible(fragmentDeviceBinding.n);
            return;
        }
        getDeviceSettingVm().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        FragmentDeviceBinding fragmentDeviceBinding9 = this.binding;
        if (fragmentDeviceBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeviceBinding = fragmentDeviceBinding9;
        }
        ViewKt.gone(fragmentDeviceBinding.n);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        FragmentDeviceBinding fragmentDeviceBinding = null;
        if (BleOperateManager.getInstance().isConnected()) {
            if (SyncStatus.INSTANCE.getGetInstance().getSync()) {
                FragmentDeviceBinding fragmentDeviceBinding2 = this.binding;
                if (fragmentDeviceBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding2 = null;
                }
                ViewKt.visible(fragmentDeviceBinding2.n);
            } else {
                FragmentDeviceBinding fragmentDeviceBinding3 = this.binding;
                if (fragmentDeviceBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding3 = null;
                }
                ViewKt.gone(fragmentDeviceBinding3.n);
            }
            FragmentDeviceBinding fragmentDeviceBinding4 = this.binding;
            if (fragmentDeviceBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding4 = null;
            }
            ViewKt.gone(fragmentDeviceBinding4.r);
        } else {
            FragmentDeviceBinding fragmentDeviceBinding5 = this.binding;
            if (fragmentDeviceBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding5 = null;
            }
            ViewKt.visible(fragmentDeviceBinding5.n);
            FragmentDeviceBinding fragmentDeviceBinding6 = this.binding;
            if (fragmentDeviceBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding6 = null;
            }
            fragmentDeviceBinding6.P.setText("--");
            ThreadManager.getInstance().wakeUp();
            FragmentDeviceBinding fragmentDeviceBinding7 = this.binding;
            if (fragmentDeviceBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding7 = null;
            }
            ViewKt.visible(fragmentDeviceBinding7.r);
        }
        try {
            boolean zIsNotificationListenerEnabled = isNotificationListenerEnabled();
            if (UserConfig.INSTANCE.getInstance().getMessagePushEnable() && zIsNotificationListenerEnabled) {
                FragmentDeviceBinding fragmentDeviceBinding8 = this.binding;
                if (fragmentDeviceBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDeviceBinding8 = null;
                }
                fragmentDeviceBinding8.E.setRightText(getString(R.string.qc_text_22));
                FragmentDeviceBinding fragmentDeviceBinding9 = this.binding;
                if (fragmentDeviceBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDeviceBinding = fragmentDeviceBinding9;
                }
                fragmentDeviceBinding.E.setErrorIcon(false);
                return;
            }
            FragmentDeviceBinding fragmentDeviceBinding10 = this.binding;
            if (fragmentDeviceBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDeviceBinding10 = null;
            }
            fragmentDeviceBinding10.E.setErrorIcon(true);
            FragmentDeviceBinding fragmentDeviceBinding11 = this.binding;
            if (fragmentDeviceBinding11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDeviceBinding = fragmentDeviceBinding11;
            }
            fragmentDeviceBinding.E.setRightText(getString(R.string.qc_text_21));
        } catch (Exception unused) {
        }
    }

    public final void showTimeFormatDialog() {
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        bottomListDialogCreate.show();
        bottomListDialogCreate.initView();
        bottomListDialogCreate.setSubTitle(getString(R.string.qc_text_38));
        bottomListDialogCreate.setData(getDeviceSettingVm().getTimeList());
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.f5.a
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                DeviceFragment.showTimeFormatDialog$lambda$18(this.a, i);
            }
        });
    }

    public final void showUnitDialog() {
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        bottomListDialogCreate.show();
        bottomListDialogCreate.initView();
        bottomListDialogCreate.setSubTitle(getString(R.string.qc_text_34));
        bottomListDialogCreate.setData(getDeviceSettingVm().getUnitList());
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.f5.l
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                DeviceFragment.showUnitDialog$lambda$14(this.a, i);
            }
        });
    }

    public final void showWeatherDialog() {
        BottomListDialog bottomListDialogCreate = new BottomListDialog.Builder(getActivity()).create();
        bottomListDialogCreate.show();
        bottomListDialogCreate.initView();
        bottomListDialogCreate.setSubTitle(getString(R.string.qc_text_34));
        bottomListDialogCreate.setData(getDeviceSettingVm().getWeatherUnitList());
        bottomListDialogCreate.setListener(new BottomListDialog.DialogItemClickListener() { // from class: com.realsil.sdk.bbpro.f5.m
            @Override // com.qcwireless.smart.base.dialog.BottomListDialog.DialogItemClickListener
            public final void onSelected(int i) {
                DeviceFragment.showWeatherDialog$lambda$16(this.a, i);
            }
        });
    }
}
