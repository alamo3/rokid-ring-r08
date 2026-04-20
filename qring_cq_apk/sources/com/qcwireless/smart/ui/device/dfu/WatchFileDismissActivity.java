package com.qcwireless.smart.ui.device.dfu;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.view.KeyEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.util.AppUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.OTAFileStatusEvent;
import com.qcwireless.smart.base.ktx.SystemServiceExtKt;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityWatchFileDismissBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.response.device.DeviceMissFileResp;
import com.qcwireless.smart.ui.base.repository.device.OTAFileStatus;
import com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity;
import com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel;
import com.squareup.moshi.Types;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0015¢\u0006\u0004\b\t\u0010\u0003J!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010$\u001a\b\u0018\u00010 R\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010,\u001a\u00060)R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "keyCode", "Landroid/view/KeyEvent;", "event", "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityWatchFileDismissBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityWatchFileDismissBinding;", "binding", "Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/device/dfu/vm/WatchFileDismissViewModel;", "viewModel", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "c", "Landroid/os/PowerManager$WakeLock;", "wakeLock", "", "d", "Ljava/lang/String;", "progressValue", "Lcom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity$MyRunnable;", "e", "Lcom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity$MyRunnable;", "runnable", "f", "Z", "downloading", "Landroid/os/Handler;", "g", "Landroid/os/Handler;", "handler", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWatchFileDismissActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WatchFileDismissActivity.kt\ncom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,200:1\n54#2,3:201\n1#3:204\n42#4,2:205\n*S KotlinDebug\n*F\n+ 1 WatchFileDismissActivity.kt\ncom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity\n*L\n36#1:201,3\n59#1:205,2\n*E\n"})
public final class WatchFileDismissActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityWatchFileDismissBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public PowerManager.WakeLock wakeLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String progressValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MyRunnable runnable;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean downloading;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/device/dfu/WatchFileDismissActivity;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = WatchFileDismissActivity.this.getString(R.string.qc_text_238);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ActivityWatchFileDismissBinding activityWatchFileDismissBinding = null;
            GlobalKt.showToast$default(string, 0, 1, null);
            ActivityWatchFileDismissBinding activityWatchFileDismissBinding2 = WatchFileDismissActivity.this.binding;
            if (activityWatchFileDismissBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWatchFileDismissBinding = activityWatchFileDismissBinding2;
            }
            activityWatchFileDismissBinding.d.setText(WatchFileDismissActivity.this.getString(R.string.qc_text_238));
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            WatchFileDismissActivity.this.getViewModel().cancelTask();
            WatchFileDismissActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity$setupViews$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/repository/device/OTAFileStatus;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass2 extends Lambda implements Function1<OTAFileStatus, Unit> {
        public AnonymousClass2() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(WatchFileDismissActivity this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            this$0.getViewModel().cancelTask();
            this$0.finish();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OTAFileStatus oTAFileStatus) {
            invoke2(oTAFileStatus);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(OTAFileStatus oTAFileStatus) {
            if (oTAFileStatus.getOtaSuccess()) {
                WatchFileDismissActivity.this.handler.removeCallbacks(WatchFileDismissActivity.this.runnable);
                QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                String string = WatchFileDismissActivity.this.getString(R.string.qc_text_239);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                WatchFileDismissActivity.this.getViewModel().cancelTask();
                WatchFileDismissActivity.this.finish();
            } else {
                WatchFileDismissActivity.this.handler.removeCallbacks(WatchFileDismissActivity.this.runnable);
                WatchFileDismissActivity.this.handler.postDelayed(WatchFileDismissActivity.this.runnable, 10000L);
                WatchFileDismissActivity.this.progressValue = String.valueOf(oTAFileStatus.getProgressBar());
                ActivityWatchFileDismissBinding activityWatchFileDismissBinding = WatchFileDismissActivity.this.binding;
                if (activityWatchFileDismissBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchFileDismissBinding = null;
                }
                activityWatchFileDismissBinding.g.setText(String.valueOf(oTAFileStatus.getProgressBar()));
                ActivityWatchFileDismissBinding activityWatchFileDismissBinding2 = WatchFileDismissActivity.this.binding;
                if (activityWatchFileDismissBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchFileDismissBinding2 = null;
                }
                activityWatchFileDismissBinding2.b.setPercentage(oTAFileStatus.getProgressBar());
                QCApplication.INSTANCE.getGetInstance().setUpdating(2);
                ActivityWatchFileDismissBinding activityWatchFileDismissBinding3 = WatchFileDismissActivity.this.binding;
                if (activityWatchFileDismissBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWatchFileDismissBinding3 = null;
                }
                activityWatchFileDismissBinding3.d.setText(WatchFileDismissActivity.this.getString(R.string.qc_text_360));
            }
            if (oTAFileStatus.getFileExists()) {
                return;
            }
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            String string2 = WatchFileDismissActivity.this.getString(R.string.qc_text_240);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            GlobalKt.showToast$default(string2, 0, 1, null);
            WatchFileDismissActivity.this.handler.removeCallbacks(WatchFileDismissActivity.this.runnable);
            Handler handler = WatchFileDismissActivity.this.handler;
            final WatchFileDismissActivity watchFileDismissActivity = WatchFileDismissActivity.this;
            handler.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.device.dfu.a
                @Override // java.lang.Runnable
                public final void run() {
                    WatchFileDismissActivity.AnonymousClass2.invoke$lambda$0(watchFileDismissActivity);
                }
            }, 2000L);
        }
    }

    public WatchFileDismissActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<WatchFileDismissViewModel>() { // from class: com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.dfu.vm.WatchFileDismissViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WatchFileDismissViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(WatchFileDismissViewModel.class), qualifier, b);
            }
        });
        this.progressValue = "0";
        this.runnable = new MyRunnable();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WatchFileDismissViewModel getViewModel() {
        return (WatchFileDismissViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWatchFileDismissBinding activityWatchFileDismissBindingInflate = ActivityWatchFileDismissBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityWatchFileDismissBindingInflate, "inflate(...)");
        this.binding = activityWatchFileDismissBindingInflate;
        if (activityWatchFileDismissBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWatchFileDismissBindingInflate = null;
        }
        ConstraintLayout root = activityWatchFileDismissBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        getWindow().addFlags(128);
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
        ActivityWatchFileDismissBinding activityWatchFileDismissBinding = null;
        if (messageEvent instanceof BluetoothEvent) {
            if (((BluetoothEvent) messageEvent).getConnect()) {
                return;
            }
            this.handler.removeCallbacks(this.runnable);
            QCApplication.INSTANCE.getGetInstance().setUpdating(0);
            String string = getString(R.string.qc_text_238);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            ActivityWatchFileDismissBinding activityWatchFileDismissBinding2 = this.binding;
            if (activityWatchFileDismissBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWatchFileDismissBinding = activityWatchFileDismissBinding2;
            }
            activityWatchFileDismissBinding.d.setText(getString(R.string.qc_text_238));
            getViewModel().cancelTask();
            finish();
            return;
        }
        if (messageEvent instanceof OTAFileStatusEvent) {
            try {
                if (AppUtil.isBackground(this) || AppUtil.isApplicationBroughtToBackground(this)) {
                    this.handler.removeCallbacks(this.runnable);
                    this.handler.postDelayed(this.runnable, 10000L);
                    if (((OTAFileStatusEvent) messageEvent).getType() == 2 && ((OTAFileStatusEvent) messageEvent).getSuccess()) {
                        this.handler.removeCallbacks(this.runnable);
                        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
                        String string2 = getString(R.string.qc_text_239);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        GlobalKt.showToast$default(string2, 0, 1, null);
                        getViewModel().cancelTask();
                        finish();
                    } else if (((OTAFileStatusEvent) messageEvent).getType() == 1 && ((OTAFileStatusEvent) messageEvent).getSuccess()) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(new DeviceMissFileResp(((OTAFileStatusEvent) messageEvent).getFileName(), "", "", "", null, 16, null));
                        ((OTAFileStatusEvent) messageEvent).getFileName();
                        getViewModel().startDismissFileOTA(arrayList);
                    }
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
            QCApplication.INSTANCE.getGetInstance().setUpdating(2);
            return;
        }
        QCApplication.INSTANCE.getGetInstance().setUpdating(0);
        String string = getString(R.string.qc_text_238);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ActivityWatchFileDismissBinding activityWatchFileDismissBinding = null;
        GlobalKt.showToast$default(string, 0, 1, null);
        ActivityWatchFileDismissBinding activityWatchFileDismissBinding2 = this.binding;
        if (activityWatchFileDismissBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWatchFileDismissBinding = activityWatchFileDismissBinding2;
        }
        activityWatchFileDismissBinding.d.setText(getString(R.string.qc_text_238));
        getViewModel().cancelTask();
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    @SuppressLint({"InvalidWakeLockTag"})
    public void setupViews() {
        List arrayList;
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        ActivityWatchFileDismissBinding activityWatchFileDismissBinding = null;
        String string = extras != null ? extras.getString("fileNames") : null;
        Bundle extras2 = getIntent().getExtras();
        Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("background")) : null;
        if (string != null) {
            MoshiUtils moshiUtils = MoshiUtils.a;
            ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, String.class);
            Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
            arrayList = (List) moshiUtils.fromJson(string, parameterizedTypeNewParameterizedType);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
        } else {
            arrayList = null;
        }
        XLog.i(arrayList);
        if (arrayList != null && arrayList.size() > 0 && ((numValueOf == null || numValueOf.intValue() != 1) && !this.downloading)) {
            XLog.i("--------下载UI文件数据");
            this.downloading = true;
            getViewModel().downloadFile((ArrayList) arrayList);
        }
        if (numValueOf != null && numValueOf.intValue() == 1) {
            getViewModel().initFileHandler();
        }
        ActivityWatchFileDismissBinding activityWatchFileDismissBinding2 = this.binding;
        if (activityWatchFileDismissBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWatchFileDismissBinding = activityWatchFileDismissBinding2;
        }
        activityWatchFileDismissBinding.c.h.setText(getString(R.string.qc_text_294));
        ViewKt.gone(activityWatchFileDismissBinding.c.d);
        if (SystemServiceExtKt.getPowerManager(this) != null) {
            PowerManager powerManager = SystemServiceExtKt.getPowerManager(this);
            Intrinsics.checkNotNull(powerManager);
            PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(536870913, "DeviceFirmwareUpdateActivity");
            this.wakeLock = wakeLockNewWakeLock;
            if (wakeLockNewWakeLock != null) {
                wakeLockNewWakeLock.acquire(600000L);
            }
        }
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.runnable, 10000L);
        LiveData<OTAFileStatus> uiState = getViewModel().getUiState();
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n5.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFileDismissActivity.setupViews$lambda$2(anonymousClass2, obj);
            }
        });
        LiveData<WatchFileDismissViewModel.DismissFileFirmwareUI> dismissFileState = getViewModel().getDismissFileState();
        final Function1<WatchFileDismissViewModel.DismissFileFirmwareUI, Unit> function1 = new Function1<WatchFileDismissViewModel.DismissFileFirmwareUI, Unit>() { // from class: com.qcwireless.smart.ui.device.dfu.WatchFileDismissActivity.setupViews.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WatchFileDismissViewModel.DismissFileFirmwareUI dismissFileFirmwareUI) {
                invoke2(dismissFileFirmwareUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WatchFileDismissViewModel.DismissFileFirmwareUI dismissFileFirmwareUI) {
                if (dismissFileFirmwareUI != null) {
                    ActivityWatchFileDismissBinding activityWatchFileDismissBinding3 = WatchFileDismissActivity.this.binding;
                    ActivityWatchFileDismissBinding activityWatchFileDismissBinding4 = null;
                    if (activityWatchFileDismissBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityWatchFileDismissBinding3 = null;
                    }
                    activityWatchFileDismissBinding3.g.setText(String.valueOf(dismissFileFirmwareUI.getProgressBar()));
                    ActivityWatchFileDismissBinding activityWatchFileDismissBinding5 = WatchFileDismissActivity.this.binding;
                    if (activityWatchFileDismissBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityWatchFileDismissBinding5 = null;
                    }
                    activityWatchFileDismissBinding5.b.setPercentage((int) dismissFileFirmwareUI.getProgressBar());
                    WatchFileDismissActivity.this.handler.removeCallbacks(WatchFileDismissActivity.this.runnable);
                    WatchFileDismissActivity.this.handler.postDelayed(WatchFileDismissActivity.this.runnable, 10000L);
                    ActivityWatchFileDismissBinding activityWatchFileDismissBinding6 = WatchFileDismissActivity.this.binding;
                    if (activityWatchFileDismissBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityWatchFileDismissBinding4 = activityWatchFileDismissBinding6;
                    }
                    activityWatchFileDismissBinding4.d.setText(WatchFileDismissActivity.this.getString(R.string.qc_text_359));
                    if (dismissFileFirmwareUI.getSuccess()) {
                        XLog.i(dismissFileFirmwareUI.getFileName());
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new DeviceMissFileResp(dismissFileFirmwareUI.getFileName(), "", "", "", null, 16, null));
                        dismissFileFirmwareUI.getFileName();
                        WatchFileDismissActivity.this.getViewModel().startDismissFileOTA(arrayList2);
                    }
                }
            }
        };
        dismissFileState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.n5.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WatchFileDismissActivity.setupViews$lambda$3(function1, obj);
            }
        });
    }
}
