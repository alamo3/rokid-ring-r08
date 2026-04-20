package com.qcwireless.smart.ui.base.receiver;

import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.DeviceManager;
import com.oudmon.ble.base.bluetooth.spp.jieli.SppHandle;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.SetTimeReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.SetTimeRsp;
import com.oudmon.ble.base.communication.rsp.TodaySportDataRsp;
import com.oudmon.ble.base.scan.BleScannerHelper;
import com.oudmon.ble.base.util.AppUtil;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.BluetoothSppEvent;
import com.qcwireless.smart.base.event.DeviceSyncTodayStepsEvent;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.receiver.BluetoothReceiver;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.thread.ThreadManager;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.base.watch.DeviceReconnect;
import com.qcwireless.smart.ui.friends.event.GSenserMessageEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/base/receiver/BluetoothReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "", "delayTime", "", "beginConnect", "(I)V", "connectAgain", "disConnectDevice", "reConnect", "onOffBle", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "a", "Z", "bleOpen", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "mHandler", "c", "I", "numConnect", "Landroid/bluetooth/BluetoothDevice;", "d", "Landroid/bluetooth/BluetoothDevice;", "btDevice", "e", "btReconnect", "Ljava/lang/Runnable;", "f", "Ljava/lang/Runnable;", "classicBluetoothRunnable", "g", "uiRunnable", "h", "connectRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BluetoothReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public BluetoothDevice btDevice;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int btReconnect;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean bleOpen = true;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Handler mHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int numConnect = 1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Runnable classicBluetoothRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.w4.b
        @Override // java.lang.Runnable
        public final void run() {
            BluetoothReceiver.classicBluetoothRunnable$lambda$1(this.a);
        }
    };

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Runnable uiRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.w4.c
        @Override // java.lang.Runnable
        public final void run() {
            BluetoothReceiver.uiRunnable$lambda$2();
        }
    };

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Runnable connectRunnable = new Runnable() { // from class: com.realsil.sdk.bbpro.w4.d
        @Override // java.lang.Runnable
        public final void run() {
            BluetoothReceiver.connectRunnable$lambda$4(this.a);
        }
    };

    private final void beginConnect(int delayTime) {
        this.mHandler.removeCallbacks(this.connectRunnable);
        if (this.bleOpen) {
            this.mHandler.postDelayed(this.connectRunnable, delayTime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void classicBluetoothRunnable$lambda$1(BluetoothReceiver this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        BluetoothDevice bluetoothDevice = this$0.btDevice;
        if (bluetoothDevice != null) {
            Intrinsics.checkNotNull(bluetoothDevice);
            String address = bluetoothDevice.getAddress();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            if (StringsKt.equals(address, companion.getInstance().getClassicBluetoothMac(), true)) {
                this$0.btReconnect++;
                if (companion.getInstance().getJieLiMusic()) {
                    BleOperateManager.getInstance().createBondBluetoothJieLi(this$0.btDevice);
                } else {
                    BleOperateManager.getInstance().createBondBlueTooth(this$0.btDevice);
                }
            }
        }
    }

    private final void connectAgain(int delayTime) {
        if (!this.bleOpen || this.numConnect > 20) {
            return;
        }
        this.mHandler.postDelayed(this.connectRunnable, delayTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void connectRunnable$lambda$4(BluetoothReceiver this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (TextUtils.isEmpty(UserConfig.INSTANCE.getInstance().getDeviceAddress()) || BleOperateManager.getInstance().isConnected()) {
            this$0.numConnect = 1;
            return;
        }
        this$0.reConnect();
        int i = this$0.numConnect;
        int i2 = i + (i / 10) + 1;
        this$0.numConnect = i2;
        this$0.connectAgain(((i2 / 10) + 1) * 60000);
    }

    private final void disConnectDevice() {
        this.mHandler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.w4.e
            @Override // java.lang.Runnable
            public final void run() {
                BluetoothReceiver.disConnectDevice$lambda$3();
            }
        }, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void disConnectDevice$lambda$3() {
        if (BleOperateManager.getInstance().isConnected()) {
            BleOperateManager.getInstance().disconnect();
        }
        try {
            new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
        } catch (Exception unused) {
        }
    }

    private final void onOffBle() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onReceive$lambda$0(SetTimeRsp setTimeRsp) {
    }

    private final void reConnect() {
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        bleOperateManager.setReConnectMac(companion.getInstance().getDeviceAddress());
        DeviceReconnect.INSTANCE.getGetInstance().connectWithScanValidation(companion.getInstance().getDeviceAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void uiRunnable$lambda$2() {
        if (!BleOperateManager.getInstance().isConnected()) {
            if (UserConfig.INSTANCE.getInstance().getChinaApp()) {
                new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
            }
            ThreadManager.getInstance().wakeUp();
            return;
        }
        if (!AppUtil.isBackground(QJavaApplication.getInstance().getApplication()) && !AppUtil.isApplicationBroughtToBackground(QJavaApplication.getInstance().getApplication())) {
            EventBus.getDefault().post(new DeviceSyncTodayStepsEvent());
            return;
        }
        try {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            if (companion.getInstance().getLastSyncTodaySteps() <= 0 || companion.getInstance().getLastSyncTodaySteps() >= new DateUtil().getUnixTimestamp()) {
                StepDetailRepository.INSTANCE.getGetInstance().syncTodayStep(new BaseDeviceResult<TodaySportDataRsp>() { // from class: com.qcwireless.smart.ui.base.receiver.BluetoothReceiver$uiRunnable$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull TodaySportDataRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        try {
                            UserConfig.Companion companion2 = UserConfig.INSTANCE;
                            companion2.getInstance().setLastSyncTodaySteps(new DateUtil().getUnixTimestamp() + ((long) 180));
                            companion2.getInstance().save();
                            PreUtil.putInt("com.qc.today_steps", t.getSportTotal().getTotalSteps());
                            new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
                return;
            }
            XLog.i("三分钟限制" + companion.getInstance().getLastSyncTodaySteps());
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        BluetoothDevice bluetoothDevice;
        BluetoothDevice bluetoothDevice2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -2128145023:
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        QCApplication.INSTANCE.getGetInstance().setScreenOn(false);
                        XLog.i("ACTION_SCREEN_OFF");
                        EventBus.getDefault().post(new GSenserMessageEvent(""));
                        return;
                    }
                    return;
                case -1980154005:
                    if (!action.equals("android.intent.action.BATTERY_OKAY")) {
                        return;
                    }
                    break;
                case -1530327060:
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                        if (intExtra == 10) {
                            this.numConnect = 1;
                            this.bleOpen = false;
                            onOffBle();
                            BleOperateManager.getInstance().setBluetoothTurnOff(false);
                            XLog.i("蓝牙关闭了 --> ");
                            disConnectDevice();
                            EventBus.getDefault().post(new BluetoothEvent(false));
                            return;
                        }
                        if (intExtra != 12) {
                            return;
                        }
                        XLog.i("蓝牙开启了 --> ");
                        BleOperateManager.getInstance().setBluetoothTurnOff(true);
                        this.bleOpen = true;
                        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
                        UserConfig.Companion companion = UserConfig.INSTANCE;
                        bleOperateManager.setReConnectMac(companion.getInstance().getDeviceAddress());
                        DeviceReconnect.INSTANCE.getGetInstance().connectWithScanValidation(companion.getInstance().getDeviceAddress());
                        beginConnect(2000);
                        this.mHandler.removeCallbacks(this.uiRunnable);
                        this.mHandler.post(this.uiRunnable);
                        String deviceAddress = companion.getInstance().getDeviceAddress();
                        if (deviceAddress == null || deviceAddress.length() == 0) {
                            BleScannerHelper.getInstance().removeMacSystemBond(companion.getInstance().getClassicBluetoothMac());
                            return;
                        }
                        return;
                    }
                    return;
                case -1513032534:
                    if (!action.equals("android.intent.action.TIME_TICK")) {
                        return;
                    }
                    break;
                case -1454123155:
                    if (action.equals("android.intent.action.SCREEN_ON")) {
                        XLog.i("ACTION_SCREEN_ON");
                        QCApplication.INSTANCE.getGetInstance().setScreenOn(true);
                        EventBus.getDefault().post(new GSenserMessageEvent(""));
                        return;
                    }
                    return;
                case -1172645946:
                    if (!action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                        return;
                    }
                    break;
                case -873536848:
                    if (!action.equals("android.intent.action.INPUT_METHOD_CHANGED")) {
                        return;
                    }
                    break;
                case -403228793:
                    if (!action.equals("android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
                        return;
                    }
                    break;
                case -301431627:
                    if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                        BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        if (bluetoothDevice3 != null) {
                            XLog.i("蓝牙连接成功--> " + bluetoothDevice3.getName() + "--" + bluetoothDevice3.getAddress());
                        }
                        String deviceAddress2 = UserConfig.INSTANCE.getInstance().getDeviceAddress();
                        Intrinsics.checkNotNull(bluetoothDevice3);
                        if (TextUtils.isEmpty(bluetoothDevice3.getAddress()) || !StringsKt.equals(bluetoothDevice3.getAddress(), deviceAddress2, true)) {
                            return;
                        }
                        XLog.i("system-connect-ok");
                        this.numConnect = 1;
                        if (BleOperateManager.getInstance().isConnected()) {
                            return;
                        }
                        beginConnect(5000);
                        ThreadManager.getInstance().wakeUp();
                        return;
                    }
                    return;
                case -286614297:
                    if (!action.equals("android.intent.action.CAMERA_BUTTON")) {
                        return;
                    }
                    break;
                case 505380757:
                    if (action.equals("android.intent.action.TIME_SET")) {
                        XLog.i("手机系统改时间");
                        CommandHandle.getInstance().executeReqCmd(new SetTimeReq(0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.w4.a
                            @Override // com.oudmon.ble.base.communication.ICommandResponse
                            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                                BluetoothReceiver.onReceive$lambda$0((SetTimeRsp) baseRspCmd);
                            }
                        });
                        return;
                    }
                    return;
                case 823795052:
                    if (action.equals("android.intent.action.USER_PRESENT")) {
                        beginConnect(2000);
                        return;
                    }
                    return;
                case 1041332296:
                    if (!action.equals("android.intent.action.DATE_CHANGED")) {
                        return;
                    }
                    break;
                case 1167529923:
                    if (action.equals("android.bluetooth.device.action.FOUND") && (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null) {
                        String address = bluetoothDevice.getAddress();
                        UserConfig.Companion companion2 = UserConfig.INSTANCE;
                        if (StringsKt.equals(address, companion2.getInstance().getClassicBluetoothMac(), true)) {
                            String deviceAddress3 = DeviceManager.getInstance().getDeviceAddress();
                            Intrinsics.checkNotNullExpressionValue(deviceAddress3, "getDeviceAddress(...)");
                            if (deviceAddress3.length() > 0) {
                                this.btDevice = bluetoothDevice;
                                if (companion2.getInstance().getRtkMcuSupport()) {
                                    XLog.i("---------connectRtkSPP");
                                    BleOperateManager.getInstance().connectRtkSPP(bluetoothDevice);
                                    return;
                                }
                                if (companion2.getInstance().getMusicSupport() && !companion2.getInstance().getJieLiMusic()) {
                                    BleOperateManager.getInstance().connectRtkSPP(bluetoothDevice);
                                    return;
                                }
                                if (!companion2.getInstance().getJieLiMusic()) {
                                    this.mHandler.postDelayed(this.classicBluetoothRunnable, 3000L);
                                    BleOperateManager.getInstance().createBondBlueTooth(bluetoothDevice);
                                    return;
                                } else {
                                    XLog.i("-------杰里配对");
                                    this.mHandler.postDelayed(this.classicBluetoothRunnable, 3000L);
                                    BleOperateManager.getInstance().createBondBluetoothJieLi(bluetoothDevice);
                                    return;
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 1821585647:
                    if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED") && BluetoothUtils.isEnabledBluetooth(context) && (bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) != null) {
                        String deviceAddress4 = UserConfig.INSTANCE.getInstance().getDeviceAddress();
                        if (TextUtils.isEmpty(bluetoothDevice2.getAddress()) || !StringsKt.equals$default(deviceAddress4, bluetoothDevice2.getAddress(), false, 2, null)) {
                            return;
                        }
                        EventBus.getDefault().post(new BluetoothSppEvent(false));
                        XLog.i("system-disconnect-ok");
                        this.numConnect = 1;
                        connectAgain(22000);
                        this.mHandler.post(this.uiRunnable);
                        return;
                    }
                    return;
                case 2116862345:
                    if (action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                        BluetoothDevice bluetoothDevice4 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                        switch (intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", -1)) {
                            case 10:
                                Intrinsics.checkNotNull(bluetoothDevice4);
                                XLog.i("蓝牙配对失败--> " + bluetoothDevice4.getAddress());
                                String address2 = bluetoothDevice4.getAddress();
                                UserConfig.Companion companion3 = UserConfig.INSTANCE;
                                if (StringsKt.equals(address2, companion3.getInstance().getClassicBluetoothMac(), true) && this.btReconnect >= 1 && companion3.getInstance().getDeviceAddress().length() > 0) {
                                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                                    String str = String.format(GlobalKt.getString(R.string.qc_text_512), Arrays.copyOf(new Object[]{bluetoothDevice4.getName()}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                    GlobalKt.showToast$default(str, 0, 1, null);
                                }
                                break;
                            case 11:
                                XLog.i("蓝牙正在配对--> ");
                                break;
                            case 12:
                                XLog.i("蓝牙配对成功--> ");
                                if (bluetoothDevice4 != null) {
                                    String address3 = bluetoothDevice4.getAddress();
                                    UserConfig.Companion companion4 = UserConfig.INSTANCE;
                                    if (StringsKt.equals(address3, companion4.getInstance().getClassicBluetoothMac(), true)) {
                                        if (companion4.getInstance().getMusicSupport() && !companion4.getInstance().getJieLiMusic()) {
                                            XLog.i("系统配对成功,连接RtkSpp");
                                            BleOperateManager.getInstance().connectRtkSPP(bluetoothDevice4);
                                        } else if (companion4.getInstance().getJieLiMusic()) {
                                            XLog.i("系统配对成功,连接杰里Spp");
                                            SppHandle.getInstance().connect(bluetoothDevice4);
                                        }
                                        this.mHandler.removeCallbacks(this.classicBluetoothRunnable);
                                    }
                                }
                                break;
                        }
                        this.mHandler.removeCallbacks(this.uiRunnable);
                        this.mHandler.post(this.uiRunnable);
                        return;
                    }
                    return;
                default:
                    return;
            }
            this.mHandler.removeCallbacks(this.uiRunnable);
            this.mHandler.postDelayed(this.uiRunnable, 1000L);
        }
    }
}
