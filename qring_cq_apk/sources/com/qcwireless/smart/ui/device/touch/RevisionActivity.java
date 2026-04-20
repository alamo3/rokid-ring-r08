package com.qcwireless.smart.ui.device.touch;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.AppRevisionReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener;
import com.oudmon.ble.base.communication.rsp.AppRevisionResp;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.oudmon.ble.base.communication.rsp.DeviceNotifyRsp;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityRevisionBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.touch.RevisionActivity;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\u00060\u0014R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001aR\u0016\u0010!\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001aR\u0016\u0010#\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001aR\u0018\u0010'\u001a\u00060$R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010+\u001a\u00060(R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00063"}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/RevisionActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onStop", "Lcom/qcwireless/smart/databinding/ActivityRevisionBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRevisionBinding;", "binding", "Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$MyDeviceNotifyListener;", "b", "Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$MyDeviceNotifyListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "c", "Z", "psData", "d", "bioData", "e", "btnClick", "f", "isSuccess", "g", "startToTest", "Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$TimeoutRunnable;", "h", "Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$TimeoutRunnable;", "runnable", "Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$MyChangingDeviceNotifyListener;", "i", "Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$MyChangingDeviceNotifyListener;", "deviceNotifyListener", "Landroid/os/Handler;", "j", "Landroid/os/Handler;", "handler", "MyChangingDeviceNotifyListener", "MyDeviceNotifyListener", "TimeoutRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RevisionActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRevisionBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean psData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean bioData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean btnClick;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean isSuccess;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean startToTest;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public MyChangingDeviceNotifyListener deviceNotifyListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public MyDeviceNotifyListener listener = new MyDeviceNotifyListener();

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final TimeoutRunnable runnable = new TimeoutRunnable();

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$MyChangingDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/responseImpl/DeviceNotifyListener;", "(Lcom/qcwireless/smart/ui/device/touch/RevisionActivity;)V", "onDataResponse", "", "resultEntity", "Lcom/oudmon/ble/base/communication/rsp/DeviceNotifyRsp;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyChangingDeviceNotifyListener extends DeviceNotifyListener {
        public MyChangingDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.responseImpl.DeviceNotifyListener, com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@Nullable DeviceNotifyRsp resultEntity) {
            Intrinsics.checkNotNull(resultEntity);
            if (resultEntity.getStatus() == 0) {
                SyncStatus.Companion companion = SyncStatus.INSTANCE;
                if (!companion.getGetInstance().getSync() && !companion.getGetInstance().getSyncSportPlus()) {
                    QCApplication.Companion companion2 = QCApplication.INSTANCE;
                    if (companion2.getGetInstance().getUpdating() != 1 && companion2.getGetInstance().getUpdating() != 2 && companion2.getGetInstance().getUpdating() != 3) {
                        XLog.i("设备触发刷新，数据类型:" + resultEntity.getDataType());
                        BleOperateManager.getInstance().removeOthersListener();
                        if (resultEntity.getDataType() == 12) {
                            XLog.i(ByteUtil.bytesToString(resultEntity.getLoadData()));
                            int iBytes2Int = BLEDataFormatUtils.bytes2Int(new byte[]{resultEntity.getLoadData()[2]});
                            if (!RevisionActivity.this.startToTest || iBytes2Int <= 0) {
                                return;
                            }
                            final RevisionActivity revisionActivity = RevisionActivity.this;
                            ThreadExtKt.ktxRunOnUi(this, new Function1<MyChangingDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.device.touch.RevisionActivity$MyChangingDeviceNotifyListener$onDataResponse$1
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(RevisionActivity.MyChangingDeviceNotifyListener myChangingDeviceNotifyListener) {
                                    invoke2(myChangingDeviceNotifyListener);
                                    return Unit.a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(@NotNull RevisionActivity.MyChangingDeviceNotifyListener ktxRunOnUi) {
                                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                    String string = revisionActivity.getString(R.string.qc_text_801022);
                                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                    ActivityRevisionBinding activityRevisionBinding = null;
                                    GlobalKt.showToast$default(string, 0, 1, null);
                                    revisionActivity.btnClick = false;
                                    ActivityRevisionBinding activityRevisionBinding2 = revisionActivity.binding;
                                    if (activityRevisionBinding2 == null) {
                                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    } else {
                                        activityRevisionBinding = activityRevisionBinding2;
                                    }
                                    activityRevisionBinding.b.setText(revisionActivity.getString(R.string.qc_text_801015));
                                    CommandHandle.getInstance().executeReqCmdNoCallback(AppRevisionReq.getWriteInstance(2));
                                }
                            });
                            return;
                        }
                        return;
                    }
                }
                XLog.i("正在数据同步或者固件升级...");
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$MyDeviceNotifyListener;", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "Lcom/oudmon/ble/base/communication/rsp/AppRevisionResp;", "(Lcom/qcwireless/smart/ui/device/touch/RevisionActivity;)V", "onDataResponse", "", "resultEntity", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyDeviceNotifyListener implements ICommandResponse<AppRevisionResp> {
        public MyDeviceNotifyListener() {
        }

        @Override // com.oudmon.ble.base.communication.ICommandResponse
        public void onDataResponse(@NotNull AppRevisionResp resultEntity) {
            Intrinsics.checkNotNullParameter(resultEntity, "resultEntity");
            XLog.i(resultEntity);
            if (resultEntity.getDataType() == 1 && resultEntity.getResult() == 1) {
                RevisionActivity.this.psData = true;
            }
            if (resultEntity.getDataType() == 2 && resultEntity.getResult() == 1) {
                RevisionActivity.this.bioData = true;
            }
            if (RevisionActivity.this.psData && RevisionActivity.this.bioData) {
                final RevisionActivity revisionActivity = RevisionActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<MyDeviceNotifyListener, Unit>() { // from class: com.qcwireless.smart.ui.device.touch.RevisionActivity$MyDeviceNotifyListener$onDataResponse$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(RevisionActivity.MyDeviceNotifyListener myDeviceNotifyListener) {
                        invoke2(myDeviceNotifyListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull RevisionActivity.MyDeviceNotifyListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        revisionActivity.psData = false;
                        revisionActivity.bioData = false;
                        revisionActivity.btnClick = false;
                        revisionActivity.startToTest = false;
                        if (revisionActivity.isSuccess) {
                            return;
                        }
                        revisionActivity.isSuccess = true;
                        String string = revisionActivity.getString(R.string.qc_text_801017);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        ActivityRevisionBinding activityRevisionBinding = null;
                        GlobalKt.showToast$default(string, 0, 1, null);
                        ActivityRevisionBinding activityRevisionBinding2 = revisionActivity.binding;
                        if (activityRevisionBinding2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityRevisionBinding = activityRevisionBinding2;
                        }
                        activityRevisionBinding.b.setText(revisionActivity.getString(R.string.qc_text_801015));
                    }
                });
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/touch/RevisionActivity$TimeoutRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/touch/RevisionActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class TimeoutRunnable implements Runnable {
        public TimeoutRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            final RevisionActivity revisionActivity = RevisionActivity.this;
            ThreadExtKt.ktxRunOnUi(this, new Function1<TimeoutRunnable, Unit>() { // from class: com.qcwireless.smart.ui.device.touch.RevisionActivity$TimeoutRunnable$run$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RevisionActivity.TimeoutRunnable timeoutRunnable) {
                    invoke2(timeoutRunnable);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull RevisionActivity.TimeoutRunnable ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    revisionActivity.btnClick = false;
                    revisionActivity.startToTest = false;
                    ActivityRevisionBinding activityRevisionBinding = revisionActivity.binding;
                    if (activityRevisionBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityRevisionBinding = null;
                    }
                    activityRevisionBinding.b.setText(revisionActivity.getString(R.string.qc_text_801020));
                    String string = revisionActivity.getString(R.string.qc_text_801018);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    CommandHandle.getInstance().executeReqCmdNoCallback(AppRevisionReq.getWriteInstance(2));
                }
            });
        }
    }

    public RevisionActivity() {
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.touch.RevisionActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(final RevisionActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.d6.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                RevisionActivity.setupViews$lambda$1$lambda$0(this.a, (BatteryRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(RevisionActivity this$0, BatteryRsp batteryRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (batteryRsp.isCharging()) {
            ThreadExtKt.ktxRunOnUi(this$0, new Function1<RevisionActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.touch.RevisionActivity$setupViews$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RevisionActivity revisionActivity) {
                    invoke2(revisionActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull RevisionActivity ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = ktxRunOnUi.getString(R.string.qc_text_801022);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
            return;
        }
        this$0.handler.removeCallbacks(this$0.runnable);
        this$0.psData = false;
        this$0.bioData = false;
        ActivityRevisionBinding activityRevisionBinding = null;
        if (this$0.btnClick) {
            CommandHandle.getInstance().executeReqCmdNoCallback(AppRevisionReq.getWriteInstance(2));
            ActivityRevisionBinding activityRevisionBinding2 = this$0.binding;
            if (activityRevisionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityRevisionBinding = activityRevisionBinding2;
            }
            activityRevisionBinding.b.setText(this$0.getString(R.string.qc_text_801020));
            this$0.startToTest = false;
        } else {
            this$0.isSuccess = false;
            this$0.startToTest = true;
            this$0.handler.postDelayed(this$0.runnable, 120000L);
            ActivityRevisionBinding activityRevisionBinding3 = this$0.binding;
            if (activityRevisionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityRevisionBinding = activityRevisionBinding3;
            }
            activityRevisionBinding.b.setText(this$0.getString(R.string.qc_text_801016));
            CommandHandle.getInstance().executeReqCmdNoCallback(AppRevisionReq.getWriteInstance(6));
        }
        this$0.btnClick = !this$0.btnClick;
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityRevisionBinding activityRevisionBindingInflate = ActivityRevisionBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRevisionBindingInflate, "inflate(...)");
        this.binding = activityRevisionBindingInflate;
        if (activityRevisionBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRevisionBindingInflate = null;
        }
        ConstraintLayout root = activityRevisionBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent) || ((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        MyChangingDeviceNotifyListener myChangingDeviceNotifyListener = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            finish();
        }
        this.deviceNotifyListener = new MyChangingDeviceNotifyListener();
        BleOperateManager bleOperateManager = BleOperateManager.getInstance();
        MyChangingDeviceNotifyListener myChangingDeviceNotifyListener2 = this.deviceNotifyListener;
        if (myChangingDeviceNotifyListener2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceNotifyListener");
        } else {
            myChangingDeviceNotifyListener = myChangingDeviceNotifyListener2;
        }
        bleOperateManager.addOutDeviceListener(12, myChangingDeviceNotifyListener);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        this.handler.removeCallbacks(this.runnable);
        BleOperateManager.getInstance().removeNotifyListener(-223);
        CommandHandle.getInstance().executeReqCmdNoCallback(AppRevisionReq.getWriteInstance(2));
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityRevisionBinding activityRevisionBinding = this.binding;
        ActivityRevisionBinding activityRevisionBinding2 = null;
        if (activityRevisionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRevisionBinding = null;
        }
        activityRevisionBinding.e.h.setText(getString(R.string.qc_text_80107));
        RequestBuilder<GifDrawable> requestBuilderLoad = Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.mipmap.ring_1));
        ActivityRevisionBinding activityRevisionBinding3 = this.binding;
        if (activityRevisionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRevisionBinding3 = null;
        }
        requestBuilderLoad.into(activityRevisionBinding3.d);
        RequestBuilder<GifDrawable> requestBuilderLoad2 = Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.mipmap.ring_2));
        ActivityRevisionBinding activityRevisionBinding4 = this.binding;
        if (activityRevisionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRevisionBinding4 = null;
        }
        requestBuilderLoad2.into(activityRevisionBinding4.c);
        BleOperateManager.getInstance().addNotifyListener(-223, this.listener);
        ActivityRevisionBinding activityRevisionBinding5 = this.binding;
        if (activityRevisionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityRevisionBinding2 = activityRevisionBinding5;
        }
        activityRevisionBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RevisionActivity.setupViews$lambda$1(this.a, view);
            }
        });
    }
}
