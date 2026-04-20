package com.qcwireless.smart.ui.home.muslim;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimRemindReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimRemindRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityMuslimTypeAsrBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.home.muslim.MuslimTypeAsrActivity;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshCalcTypeEvent;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshWorshipTimeEvent;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import java.util.List;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0003J\r\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001d¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimTypeAsrActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "saveConfirm", "calcWorshipTime", "Lcom/qcwireless/smart/databinding/ActivityMuslimTypeAsrBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMuslimTypeAsrBinding;", "binding", "", "b", "Z", "isShafi", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "c", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "", "d", "I", "algorithmIndex", "e", "asrAlgorithmIndex", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimTypeAsrActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimTypeAsrActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimTypeAsrActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,122:1\n54#2,3:123\n*S KotlinDebug\n*F\n+ 1 MuslimTypeAsrActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimTypeAsrActivity\n*L\n29#1:123,3\n*E\n"})
public final class MuslimTypeAsrActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMuslimTypeAsrBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean isShafi = true;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int algorithmIndex;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int asrAlgorithmIndex;

    public MuslimTypeAsrActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTypeAsrActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MuslimViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MuslimViewModel.class), qualifier, b);
            }
        });
    }

    private final MuslimViewModel getMViewModel() {
        return (MuslimViewModel) this.mViewModel.getValue();
    }

    private final void initView() {
        final ActivityMuslimTypeAsrBinding activityMuslimTypeAsrBinding = this.binding;
        if (activityMuslimTypeAsrBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTypeAsrBinding = null;
        }
        activityMuslimTypeAsrBinding.f.h.setText(getString(R.string.qc_muslim_36));
        ViewKt.visible(activityMuslimTypeAsrBinding.f.g);
        activityMuslimTypeAsrBinding.f.g.setText(getString(R.string.qc_text_79));
        activityMuslimTypeAsrBinding.f.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimTypeAsrActivity.initView$lambda$5$lambda$2(this.a, view);
            }
        });
        if (this.asrAlgorithmIndex == 0) {
            activityMuslimTypeAsrBinding.e.setImageResource(R.mipmap.qc_check_on);
            activityMuslimTypeAsrBinding.d.setImageResource(R.mipmap.qc_check_off);
        } else {
            activityMuslimTypeAsrBinding.e.setImageResource(R.mipmap.qc_check_off);
            activityMuslimTypeAsrBinding.d.setImageResource(R.mipmap.qc_check_on);
        }
        activityMuslimTypeAsrBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.o1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimTypeAsrActivity.initView$lambda$5$lambda$3(this.a, activityMuslimTypeAsrBinding, view);
            }
        });
        activityMuslimTypeAsrBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimTypeAsrActivity.initView$lambda$5$lambda$4(this.a, activityMuslimTypeAsrBinding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$2(MuslimTypeAsrActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.saveConfirm();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$3(MuslimTypeAsrActivity this$0, ActivityMuslimTypeAsrBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this$0.isShafi = true;
        this_run.e.setImageResource(R.mipmap.qc_check_on);
        this_run.d.setImageResource(R.mipmap.qc_check_off);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$5$lambda$4(MuslimTypeAsrActivity this$0, ActivityMuslimTypeAsrBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        this$0.isShafi = false;
        this_run.e.setImageResource(R.mipmap.qc_check_off);
        this_run.d.setImageResource(R.mipmap.qc_check_on);
    }

    private final void observer() {
        MutableLiveData<Boolean> worshipTimeCalculateSuccessLD = getMViewModel().getWorshipTimeCalculateSuccessLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTypeAsrActivity$observer$1$1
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
                this.this$0.dismissLoadingDialog();
                EventBus.getDefault().post(new RefreshWorshipTimeEvent(true, 0, false, 6, null));
                EventBus.getDefault().post(new RefreshCalcTypeEvent());
                this.this$0.finish();
            }
        };
        worshipTimeCalculateSuccessLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.m1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimTypeAsrActivity.observer$lambda$1$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveConfirm$lambda$6(MuslimTypeAsrActivity this$0, MuslimRemindRsp muslimRemindRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.calcWorshipTime();
    }

    public final void calcWorshipTime() {
        String lastPrayLocation = UserConfig.INSTANCE.getInstance().getLastPrayLocation();
        if (lastPrayLocation.length() <= 0 || !StringsKt.contains$default((CharSequence) lastPrayLocation, (CharSequence) ",", false, 2, (Object) null)) {
            String string = getString(R.string.qc_muslim_51);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else {
            XLog.i("获取缓存的定位信息");
            List listSplit$default = StringsKt.split$default((CharSequence) lastPrayLocation, new String[]{","}, false, 0, 6, (Object) null);
            getMViewModel().calculateWorshipTime(Double.parseDouble((String) listSplit$default.get(0)), Double.parseDouble((String) listSplit$default.get(1)), true);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMuslimTypeAsrBinding activityMuslimTypeAsrBindingInflate = ActivityMuslimTypeAsrBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMuslimTypeAsrBindingInflate, "inflate(...)");
        this.binding = activityMuslimTypeAsrBindingInflate;
        if (activityMuslimTypeAsrBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTypeAsrBindingInflate = null;
        }
        ConstraintLayout root = activityMuslimTypeAsrBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        this.algorithmIndex = getIntent().getIntExtra("algorithm_index", 0);
        this.asrAlgorithmIndex = getIntent().getIntExtra("algorithm_asr_index", 0);
        observer();
        initView();
    }

    public final void saveConfirm() {
        showLoadingDialog();
        this.asrAlgorithmIndex = !this.isShafi ? 1 : 0;
        CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(this.algorithmIndex, this.asrAlgorithmIndex), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.q1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimTypeAsrActivity.saveConfirm$lambda$6(this.a, (MuslimRemindRsp) baseRspCmd);
            }
        });
    }
}
