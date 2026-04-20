package com.qcwireless.smart.ui.device.dfu;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.DfuHandle;
import com.oudmon.ble.base.util.AppUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.FirmUpdateEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.OTAFileStatusEvent;
import com.qcwireless.smart.base.ktx.SystemServiceExtKt;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityDeviceFirmwareUpdateChinaBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.response.device.FirmwareOtaResp;
import com.qcwireless.smart.ui.base.util.NetWorkUtils;
import com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity;
import com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003J!\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001d\u0010\u0003R\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001b\u0010+\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u00100\u001a\b\u0018\u00010,R\u00020-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\u000601R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00108\u001a\u0002058\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006I"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "name", "", "startOta", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onResume", "onAttachedToWindow", "otaFail", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "appDisconnect", "onDestroy", "", "a", "J", "FLAG_HOMEKEY_DISPATCHED", "Lcom/qcwireless/smart/databinding/ActivityDeviceFirmwareUpdateChinaBinding;", "b", "Lcom/qcwireless/smart/databinding/ActivityDeviceFirmwareUpdateChinaBinding;", "binding", "Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel;", "c", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/dfu/vm/DeviceFirmwareUpdateViewModel;", "viewModel", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "d", "Landroid/os/PowerManager$WakeLock;", "wakeLock", "Lcom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity$MyRunnable;", "e", "Lcom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity$MyRunnable;", "runnable", "Lcom/oudmon/ble/base/communication/DfuHandle;", "f", "Lcom/oudmon/ble/base/communication/DfuHandle;", "dfuHandle", "g", "Ljava/lang/String;", "progressValue", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "h", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "resp", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "handler", "Lcom/oudmon/ble/base/communication/DfuHandle$IOpResult;", "j", "Lcom/oudmon/ble/base/communication/DfuHandle$IOpResult;", "dfuOpResult", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChinaDeviceFirmwareUpdateActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChinaDeviceFirmwareUpdateActivity.kt\ncom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,276:1\n54#2,3:277\n*S KotlinDebug\n*F\n+ 1 ChinaDeviceFirmwareUpdateActivity.kt\ncom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity\n*L\n45#1:277,3\n*E\n"})
public final class ChinaDeviceFirmwareUpdateActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final long FLAG_HOMEKEY_DISPATCHED = 2147483648L;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public ActivityDeviceFirmwareUpdateChinaBinding binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public PowerManager.WakeLock wakeLock;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MyRunnable runnable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DfuHandle dfuHandle;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String progressValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public FirmwareOtaResp resp;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final DfuHandle.IOpResult dfuOpResult;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/dfu/ChinaDeviceFirmwareUpdateActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ChinaDeviceFirmwareUpdateActivity.this.otaFail();
        }
    }

    public ChinaDeviceFirmwareUpdateActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DeviceFirmwareUpdateViewModel>() { // from class: com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.dfu.vm.DeviceFirmwareUpdateViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DeviceFirmwareUpdateViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DeviceFirmwareUpdateViewModel.class), qualifier, b);
            }
        });
        this.runnable = new MyRunnable();
        this.progressValue = "0";
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
        this.dfuOpResult = new ChinaDeviceFirmwareUpdateActivity$dfuOpResult$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DeviceFirmwareUpdateViewModel getViewModel() {
        return (DeviceFirmwareUpdateViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(ChinaDeviceFirmwareUpdateActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding = null;
        if (!NetWorkUtils.INSTANCE.isNetworkAvailable(this$0)) {
            String string = this$0.getString(R.string.qc_text_223);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding2 = this$0.binding;
        if (activityDeviceFirmwareUpdateChinaBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBinding2 = null;
        }
        ViewKt.gone(activityDeviceFirmwareUpdateChinaBinding2.d.d);
        DeviceFirmwareUpdateViewModel viewModel = this$0.getViewModel();
        FirmwareOtaResp firmwareOtaResp = this$0.resp;
        if (firmwareOtaResp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("resp");
            firmwareOtaResp = null;
        }
        viewModel.saveDeviceDfuInformation(firmwareOtaResp);
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding3 = this$0.binding;
        if (activityDeviceFirmwareUpdateChinaBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceFirmwareUpdateChinaBinding = activityDeviceFirmwareUpdateChinaBinding3;
        }
        activityDeviceFirmwareUpdateChinaBinding.b.setEnabled(false);
        this$0.handler.removeCallbacks(this$0.runnable);
        this$0.handler.postDelayed(this$0.runnable, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(ChinaDeviceFirmwareUpdateActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startOta(String name) {
        File file = new File(FileUtils.a.getBinDirFile(), name);
        if (file.exists()) {
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            if (absolutePath.length() == 0) {
                otaFail();
            }
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            DfuHandle dfuHandle = null;
            if (!StringsKt.contains$default((CharSequence) absolutePath2, (CharSequence) "bin", false, 2, (Object) null)) {
                otaFail();
            }
            if (Intrinsics.areEqual(file.getAbsolutePath(), "")) {
                otaFail();
                return;
            }
            DfuHandle dfuHandle2 = this.dfuHandle;
            if (dfuHandle2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
                dfuHandle2 = null;
            }
            if (dfuHandle2.checkFile(file.getAbsolutePath())) {
                DfuHandle dfuHandle3 = this.dfuHandle;
                if (dfuHandle3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
                } else {
                    dfuHandle = dfuHandle3;
                }
                dfuHandle.start(this.dfuOpResult);
            }
        }
    }

    public final void appDisconnect() {
        EventBus.getDefault().post(new FirmUpdateEvent());
        if (BleOperateManager.getInstance().isConnected()) {
            BleOperateManager.getInstance().disconnect();
        }
        String string = getString(R.string.qc_text_239);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        this.progressValue = "0";
        getViewModel().cancelTask();
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        getWindow().addFlags((int) this.FLAG_HOMEKEY_DISPATCHED);
        super.onAttachedToWindow();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBindingInflate = ActivityDeviceFirmwareUpdateChinaBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDeviceFirmwareUpdateChinaBindingInflate, "inflate(...)");
        this.binding = activityDeviceFirmwareUpdateChinaBindingInflate;
        if (activityDeviceFirmwareUpdateChinaBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBindingInflate = null;
        }
        NestedScrollView root = activityDeviceFirmwareUpdateChinaBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        getWindow().addFlags(128);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getWindow().clearFlags((int) this.FLAG_HOMEKEY_DISPATCHED);
        getViewModel().cancelTask();
        PowerManager.WakeLock wakeLock = this.wakeLock;
        if (wakeLock != null) {
            wakeLock.release();
        }
        this.handler.removeCallbacks(this.runnable);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @Nullable KeyEvent event) {
        if (keyCode == 4 || keyCode == 3) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof BluetoothEvent) {
            if (((BluetoothEvent) messageEvent).getConnect()) {
                return;
            }
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            this.progressValue = "0";
            this.handler.removeCallbacks(this.runnable);
            getViewModel().cancelTask();
            finish();
            return;
        }
        if (messageEvent instanceof OTAFileStatusEvent) {
            try {
                if (!AppUtil.isBackground(this) && !AppUtil.isApplicationBroughtToBackground(this)) {
                    return;
                }
                this.handler.removeCallbacks(this.runnable);
                this.handler.postDelayed(this.runnable, 10000L);
                if (((OTAFileStatusEvent) messageEvent).getType() == 3 && ((OTAFileStatusEvent) messageEvent).getSuccess()) {
                    startOta(((OTAFileStatusEvent) messageEvent).getFileName());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (BleOperateManager.getInstance().isConnected()) {
            QCApplication.INSTANCE.getGetInstance().setUpdating(1);
        } else {
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            this.progressValue = "0";
            this.handler.removeCallbacks(this.runnable);
            getViewModel().cancelTask();
            finish();
        }
        if (NetWorkUtils.INSTANCE.isNetworkAvailable(this)) {
            return;
        }
        String string = getString(R.string.qc_text_223);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    public final void otaFail() {
        ThreadExtKt.ktxRunOnUi(this, new Function1<ChinaDeviceFirmwareUpdateActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity.otaFail.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity) {
                invoke2(chinaDeviceFirmwareUpdateActivity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull ChinaDeviceFirmwareUpdateActivity ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                String string = ktxRunOnUi.getString(R.string.qc_text_238);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                ktxRunOnUi.getViewModel().cancelTask();
                ktxRunOnUi.finish();
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"InvalidWakeLockTag"})
    public void setupViews() {
        super.setupViews();
        DfuHandle dfuHandle = DfuHandle.getInstance();
        Intrinsics.checkNotNullExpressionValue(dfuHandle, "getInstance(...)");
        this.dfuHandle = dfuHandle;
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding = null;
        if (dfuHandle == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dfuHandle");
            dfuHandle = null;
        }
        dfuHandle.initCallback();
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding2 = this.binding;
        if (activityDeviceFirmwareUpdateChinaBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBinding2 = null;
        }
        activityDeviceFirmwareUpdateChinaBinding2.d.h.setText(getString(R.string.qc_text_29));
        if (SystemServiceExtKt.getPowerManager(this) != null) {
            PowerManager powerManager = SystemServiceExtKt.getPowerManager(this);
            Intrinsics.checkNotNull(powerManager);
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(536870913, "DeviceFirmwareUpdateActivity");
            this.wakeLock = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.acquire(600000L);
            }
        }
        getViewModel().checkOtaChina();
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding3 = this.binding;
        if (activityDeviceFirmwareUpdateChinaBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDeviceFirmwareUpdateChinaBinding3 = null;
        }
        activityDeviceFirmwareUpdateChinaBinding3.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n5.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChinaDeviceFirmwareUpdateActivity.setupViews$lambda$1(this.a, view);
            }
        });
        ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding4 = this.binding;
        if (activityDeviceFirmwareUpdateChinaBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDeviceFirmwareUpdateChinaBinding = activityDeviceFirmwareUpdateChinaBinding4;
        }
        activityDeviceFirmwareUpdateChinaBinding.d.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.n5.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChinaDeviceFirmwareUpdateActivity.setupViews$lambda$2(this.a, view);
            }
        });
        LiveData<FirmwareOtaResp> updateUiInfo = getViewModel().getUpdateUiInfo();
        final Function1<FirmwareOtaResp, Unit> function1 = new Function1<FirmwareOtaResp, Unit>() { // from class: com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(FirmwareOtaResp firmwareOtaResp) {
                invoke2(firmwareOtaResp);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(FirmwareOtaResp firmwareOtaResp) {
                ChinaDeviceFirmwareUpdateActivity chinaDeviceFirmwareUpdateActivity = ChinaDeviceFirmwareUpdateActivity.this;
                Intrinsics.checkNotNull(firmwareOtaResp);
                chinaDeviceFirmwareUpdateActivity.resp = firmwareOtaResp;
                ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding5 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding6 = null;
                if (activityDeviceFirmwareUpdateChinaBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDeviceFirmwareUpdateChinaBinding5 = null;
                }
                ViewKt.visible(activityDeviceFirmwareUpdateChinaBinding5.b);
                if (firmwareOtaResp.getUpdateDesc().length() <= 0) {
                    ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding7 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                    if (activityDeviceFirmwareUpdateChinaBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityDeviceFirmwareUpdateChinaBinding6 = activityDeviceFirmwareUpdateChinaBinding7;
                    }
                    ViewKt.gone(activityDeviceFirmwareUpdateChinaBinding6.i);
                    return;
                }
                ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding8 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                if (activityDeviceFirmwareUpdateChinaBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDeviceFirmwareUpdateChinaBinding8 = null;
                }
                activityDeviceFirmwareUpdateChinaBinding8.h.setText(firmwareOtaResp.getUpdateDesc());
                ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding9 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                if (activityDeviceFirmwareUpdateChinaBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityDeviceFirmwareUpdateChinaBinding6 = activityDeviceFirmwareUpdateChinaBinding9;
                }
                ViewKt.visible(activityDeviceFirmwareUpdateChinaBinding6.i);
            }
        };
        updateUiInfo.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n5.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChinaDeviceFirmwareUpdateActivity.setupViews$lambda$3(function1, obj);
            }
        });
        LiveData<DeviceFirmwareUpdateViewModel.FirmwareUI> uiState = getViewModel().getUiState();
        final Function1<DeviceFirmwareUpdateViewModel.FirmwareUI, Unit> function12 = new Function1<DeviceFirmwareUpdateViewModel.FirmwareUI, Unit>() { // from class: com.qcwireless.smart.ui.device.dfu.ChinaDeviceFirmwareUpdateActivity.setupViews.5
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceFirmwareUpdateViewModel.FirmwareUI firmwareUI) {
                invoke2(firmwareUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DeviceFirmwareUpdateViewModel.FirmwareUI firmwareUI) {
                if (firmwareUI != null) {
                    ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding5 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                    ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding6 = null;
                    if (activityDeviceFirmwareUpdateChinaBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDeviceFirmwareUpdateChinaBinding5 = null;
                    }
                    activityDeviceFirmwareUpdateChinaBinding5.g.setText(String.valueOf(firmwareUI.getProgressBar()));
                    ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding7 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                    if (activityDeviceFirmwareUpdateChinaBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDeviceFirmwareUpdateChinaBinding7 = null;
                    }
                    activityDeviceFirmwareUpdateChinaBinding7.c.setPercentage((int) firmwareUI.getProgressBar());
                    ChinaDeviceFirmwareUpdateActivity.this.handler.removeCallbacks(ChinaDeviceFirmwareUpdateActivity.this.runnable);
                    ChinaDeviceFirmwareUpdateActivity.this.handler.postDelayed(ChinaDeviceFirmwareUpdateActivity.this.runnable, 10000L);
                    ActivityDeviceFirmwareUpdateChinaBinding activityDeviceFirmwareUpdateChinaBinding8 = ChinaDeviceFirmwareUpdateActivity.this.binding;
                    if (activityDeviceFirmwareUpdateChinaBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityDeviceFirmwareUpdateChinaBinding6 = activityDeviceFirmwareUpdateChinaBinding8;
                    }
                    activityDeviceFirmwareUpdateChinaBinding6.e.setText(ChinaDeviceFirmwareUpdateActivity.this.getString(R.string.qc_text_359));
                    if (firmwareUI.getSuccess()) {
                        XLog.i(firmwareUI.getFileName());
                        ChinaDeviceFirmwareUpdateActivity.this.startOta(firmwareUI.getFileName());
                    }
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n5.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ChinaDeviceFirmwareUpdateActivity.setupViews$lambda$4(function12, obj);
            }
        });
    }
}
