package com.qcwireless.smart.ui.home.muslim;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimTargetReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimTargetRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.MuslimNotificationDialog;
import com.qcwireless.smart.base.dialog.WearingDetectionDialog;
import com.qcwireless.smart.base.event.DeviceCustomerPraiseCountEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityGoalCustomerStartBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import com.qcwireless.smart.ui.base.view.CircularProgressBar;
import com.qcwireless.smart.ui.home.muslim.CustomerGoalStartActivity;
import com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM;
import java.util.UUID;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J!\u0010\t\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0003J\u000f\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0019\u0010\u0003R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010)\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010 R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00101\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00100R\u001b\u00109\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/CustomerGoalStartActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "iniView", "saveDataToDB", "Lkotlin/Function0;", "finishAction", "showFinishDialog", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/qcwireless/smart/base/event/DeviceCustomerPraiseCountEvent;", "event", "onEventMainThread", "(Lcom/qcwireless/smart/base/event/DeviceCustomerPraiseCountEvent;)V", "", "content", "title", "showCmdRemindDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "onBackPressed", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityGoalCustomerStartBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityGoalCustomerStartBinding;", "binding", "", "b", "I", "mTargetIndex", "c", "mTargetNum", "d", "tempCount", "e", "offsetRefreshCount", "f", "currentCount", "", "g", "Z", "finishTarget", "", "h", "J", "startTime", "i", "endTime", "Lcom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM;", "j", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/CustomerPraiseVM;", "mViewModel", "k", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomerGoalStartActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomerGoalStartActivity.kt\ncom/qcwireless/smart/ui/home/muslim/CustomerGoalStartActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,243:1\n54#2,3:244\n*S KotlinDebug\n*F\n+ 1 CustomerGoalStartActivity.kt\ncom/qcwireless/smart/ui/home/muslim/CustomerGoalStartActivity\n*L\n53#1:244,3\n*E\n"})
public final class CustomerGoalStartActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityGoalCustomerStartBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int mTargetIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int mTargetNum;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int tempCount;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int offsetRefreshCount = 1;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int currentCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean finishTarget;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long startTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long endTime;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.muslim.CustomerGoalStartActivity$showFinishDialog$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C09811 extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ Function0<Unit> $finishAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09811(Function0<Unit> function0) {
            super(1);
            this.$finishAction = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Function0 function0, MuslimTargetRsp muslimTargetRsp) {
            XLog.i(new Gson().toJson(muslimTargetRsp));
            if (function0 != null) {
                function0.invoke();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            invoke2(view);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull View it) {
            Intrinsics.checkNotNullParameter(it, "it");
            CommandHandle commandHandle = CommandHandle.getInstance();
            MuslimTargetReq muslimTargetReq = new MuslimTargetReq(false, CustomerGoalStartActivity.this.mTargetNum, CustomerGoalStartActivity.this.mTargetIndex, false);
            final Function0<Unit> function0 = this.$finishAction;
            commandHandle.executeReqCmd(muslimTargetReq, new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.muslim.a
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    CustomerGoalStartActivity.C09811.invoke$lambda$0(function0, (MuslimTargetRsp) baseRspCmd);
                }
            });
        }
    }

    public CustomerGoalStartActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<CustomerPraiseVM>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerGoalStartActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final CustomerPraiseVM invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(CustomerPraiseVM.class), qualifier, b);
            }
        });
    }

    private final CustomerPraiseVM getMViewModel() {
        return (CustomerPraiseVM) this.mViewModel.getValue();
    }

    private final void iniView() {
        ActivityGoalCustomerStartBinding activityGoalCustomerStartBinding = this.binding;
        if (activityGoalCustomerStartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalCustomerStartBinding = null;
        }
        activityGoalCustomerStartBinding.c.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomerGoalStartActivity.iniView$lambda$2$lambda$0(this.a, view);
            }
        });
        activityGoalCustomerStartBinding.e.setText(String.valueOf(this.mTargetNum));
        int i = this.mTargetNum;
        this.offsetRefreshCount = i > 300 ? 10 : i > 200 ? 5 : i > 100 ? 2 : 1;
        if (i != 0) {
            activityGoalCustomerStartBinding.b.setMaxProgress(i);
        }
        this.startTime = System.currentTimeMillis();
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(false, this.mTargetNum, this.mTargetIndex, true), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.i
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                CustomerGoalStartActivity.iniView$lambda$2$lambda$1((MuslimTargetRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$2$lambda$0(final CustomerGoalStartActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (BleOperateManager.getInstance().isConnected()) {
            this$0.showFinishDialog(new Function0<Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerGoalStartActivity$iniView$1$1$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (this.this$0.currentCount == this.this$0.mTargetNum) {
                        this.this$0.endTime = System.currentTimeMillis();
                        this.this$0.saveDataToDB();
                    }
                    this.this$0.finish();
                }
            });
            return;
        }
        String string = this$0.getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void iniView$lambda$2$lambda$1(MuslimTargetRsp muslimTargetRsp) {
        XLog.i(new Gson().toJson(muslimTargetRsp));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveDataToDB() {
        if (this.currentCount != this.mTargetNum) {
            return;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        getMViewModel().insertPraise(new CustomerPraiseEntity(string, UserConfig.INSTANCE.getInstance().getDeviceAddress(), System.currentTimeMillis(), this.startTime, this.endTime, this.currentCount));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCmdRemindDialog$lambda$3(FragmentActivity activity, MuslimNotificationDialog dialog) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (activity.isFinishing() || activity.getSupportFragmentManager().isStateSaved()) {
            return;
        }
        dialog.show(activity.getSupportFragmentManager(), "praiseCountDialog");
    }

    private final void showFinishDialog(Function0<Unit> finishAction) {
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        WearingDetectionDialog.Builder builder = new WearingDetectionDialog.Builder();
        String string2 = getString(R.string.qc_text_46);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        WearingDetectionDialog.Builder confirmMessage = builder.setConfirmMessage(string2);
        String string3 = getString(R.string.qc_text_47);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        WearingDetectionDialog.Builder cancelMessage = confirmMessage.setCancelMessage(string3);
        String string4 = getString(R.string.qc_muslim_75);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        WearingDetectionDialog wearingDetectionDialogBuild = cancelMessage.setContent(string4).build();
        wearingDetectionDialogBuild.show(getSupportFragmentManager(), "wearing_confirm");
        wearingDetectionDialogBuild.setOnConfirmListener(new C09811(finishAction));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void showFinishDialog$default(CustomerGoalStartActivity customerGoalStartActivity, Function0 function0, int i, Object obj) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        customerGoalStartActivity.showFinishDialog(function0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.finishTarget) {
            super.onBackPressed();
        } else {
            showFinishDialog(new Function0<Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerGoalStartActivity.onBackPressed.1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    CustomerGoalStartActivity.this.endTime = System.currentTimeMillis();
                    CustomerGoalStartActivity.this.saveDataToDB();
                    CustomerGoalStartActivity.this.finish();
                }
            });
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGoalCustomerStartBinding activityGoalCustomerStartBindingInflate = ActivityGoalCustomerStartBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityGoalCustomerStartBindingInflate, "inflate(...)");
        this.binding = activityGoalCustomerStartBindingInflate;
        if (activityGoalCustomerStartBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalCustomerStartBindingInflate = null;
        }
        ConstraintLayout root = activityGoalCustomerStartBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        this.mTargetNum = getIntent().getIntExtra("temp_target_num", 0);
        this.mTargetIndex = getIntent().getIntExtra("temp_target_index", 0);
        iniView();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventMainThread(@NotNull DeviceCustomerPraiseCountEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.currentCount = event.getCount();
        this.finishTarget = event.getCount() == this.mTargetNum;
        ActivityGoalCustomerStartBinding activityGoalCustomerStartBinding = this.binding;
        ActivityGoalCustomerStartBinding activityGoalCustomerStartBinding2 = null;
        if (activityGoalCustomerStartBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGoalCustomerStartBinding = null;
        }
        activityGoalCustomerStartBinding.d.setText(String.valueOf(event.getCount()));
        int i = this.tempCount + 1;
        this.tempCount = i;
        if (i == this.offsetRefreshCount || event.getCount() == this.mTargetNum || event.getCount() == 1) {
            this.tempCount = 0;
            ActivityGoalCustomerStartBinding activityGoalCustomerStartBinding3 = this.binding;
            if (activityGoalCustomerStartBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityGoalCustomerStartBinding2 = activityGoalCustomerStartBinding3;
            }
            CircularProgressBar progressValue = activityGoalCustomerStartBinding2.b;
            Intrinsics.checkNotNullExpressionValue(progressValue, "progressValue");
            CircularProgressBar.setProgressWithAnimation$default(progressValue, event.getCount(), 0L, null, 6, null);
        }
        if (event.getCount() == this.mTargetNum) {
            this.endTime = System.currentTimeMillis();
            String string = getString(R.string.qc_muslim_73);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.qc_muslim_74);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            showCmdRemindDialog(string, string2);
            saveDataToDB();
        }
    }

    public final void showCmdRemindDialog(@NotNull String content, @NotNull String title) {
        View decorView;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        MuslimNotificationDialog.Builder builder = new MuslimNotificationDialog.Builder();
        String string = getString(R.string.qc_muslim_72);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        final MuslimNotificationDialog muslimNotificationDialogBuild = builder.setConfirmMessage(string).setTitle(title).setContent(content).build();
        Activity activity = ActivityHelper.a.topActivity();
        final FragmentActivity fragmentActivity = activity instanceof FragmentActivity ? (FragmentActivity) activity : null;
        if (fragmentActivity == null) {
            return;
        }
        if (fragmentActivity.getSupportFragmentManager().isStateSaved()) {
            Window window = fragmentActivity.getWindow();
            if (window != null && (decorView = window.getDecorView()) != null) {
                decorView.post(new Runnable() { // from class: com.realsil.sdk.bbpro.s6.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        CustomerGoalStartActivity.showCmdRemindDialog$lambda$3(fragmentActivity, muslimNotificationDialogBuild);
                    }
                });
            }
        } else {
            muslimNotificationDialogBuild.show(fragmentActivity.getSupportFragmentManager(), "praiseCountDialog");
        }
        muslimNotificationDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.CustomerGoalStartActivity.showCmdRemindDialog.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
                CustomerGoalStartActivity.this.finish();
            }
        });
    }
}
