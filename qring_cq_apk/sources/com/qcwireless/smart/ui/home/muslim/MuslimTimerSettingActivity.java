package com.qcwireless.smart.ui.home.muslim;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimRemindReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimRemindRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.MuslimOffsetTimeDialog;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityMuslimTimerSettingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.home.muslim.MuslimTimerSettingActivity;
import com.qcwireless.smart.ui.home.muslim.bean.RefreshWorshipTimeEvent;
import com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 +2\u00020\u0001:\u0001,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0003R\u0016\u0010\u0013\u001a\u00020\u00108\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0016R\u0016\u0010!\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0016R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010(\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010*\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'¨\u0006-"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimTimerSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "observer", "initView", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "isOffsetTime", "showScreenDialog", "(Z)V", "setCmdTime", "Lcom/qcwireless/smart/databinding/ActivityMuslimTimerSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityMuslimTimerSettingBinding;", "binding", "", "b", "I", "timerIndex", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "c", "Lkotlin/Lazy;", "getMViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "mViewModel", "d", "mAdvanceTime", "e", "mOffsetTime", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "f", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "mCurrentWorshipTime", "g", "Z", "isModifyOffsetTime", "h", "noNeedSwitchCallback", "i", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimTimerSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimTimerSettingActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimTimerSettingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n54#2,3:213\n262#3,2:216\n262#3,2:218\n1872#4,3:220\n1872#4,3:223\n*S KotlinDebug\n*F\n+ 1 MuslimTimerSettingActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimTimerSettingActivity\n*L\n28#1:213,3\n102#1:216,2\n103#1:218,2\n135#1:220,3\n144#1:223,3\n*E\n"})
public final class MuslimTimerSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityMuslimTimerSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int timerIndex;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy mViewModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int mAdvanceTime;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int mOffsetTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public WorshipTimeEntity mCurrentWorshipTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public boolean isModifyOffsetTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public boolean noNeedSwitchCallback;

    public MuslimTimerSettingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.mViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTimerSettingActivity$special$$inlined$viewModel$default$1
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

    @SuppressLint({"SetTextI18n"})
    private final void initView() {
        CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(true, this.timerIndex), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.h1
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimTimerSettingActivity.initView$lambda$4(this.a, (MuslimRemindRsp) baseRspCmd);
            }
        });
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding = this.binding;
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding2 = null;
        if (activityMuslimTimerSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBinding = null;
        }
        TextView textView = activityMuslimTimerSettingBinding.h.h;
        int i = this.timerIndex;
        textView.setText(i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? getString(R.string.qc_muslim_33_1_title) : getString(R.string.qc_muslim_33_6_title) : getString(R.string.qc_muslim_33_5_title) : getString(R.string.qc_muslim_33_4_title) : getString(R.string.qc_muslim_33_3_title) : getString(R.string.qc_muslim_33_2_title) : getString(R.string.qc_muslim_33_1_title));
        TextView textView2 = activityMuslimTimerSettingBinding.k;
        int i2 = this.timerIndex;
        textView2.setText(i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? getString(R.string.qc_muslim_33_1) : getString(R.string.qc_muslim_33_6) : getString(R.string.qc_muslim_33_5) : getString(R.string.qc_muslim_33_4) : getString(R.string.qc_muslim_33_3) : getString(R.string.qc_muslim_33_2) : getString(R.string.qc_muslim_33_1));
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding3 = this.binding;
        if (activityMuslimTimerSettingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBinding3 = null;
        }
        TextView tvOffsetHint = activityMuslimTimerSettingBinding3.n;
        Intrinsics.checkNotNullExpressionValue(tvOffsetHint, "tvOffsetHint");
        tvOffsetHint.setVisibility(this.timerIndex != 1 ? 0 : 8);
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding4 = this.binding;
        if (activityMuslimTimerSettingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBinding4 = null;
        }
        ConstraintLayout clsOffset = activityMuslimTimerSettingBinding4.c;
        Intrinsics.checkNotNullExpressionValue(clsOffset, "clsOffset");
        clsOffset.setVisibility(this.timerIndex != 1 ? 0 : 8);
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding5 = this.binding;
        if (activityMuslimTimerSettingBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBinding5 = null;
        }
        activityMuslimTimerSettingBinding5.g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s6.i1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MuslimTimerSettingActivity.initView$lambda$6(this.a, compoundButton, z);
            }
        });
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding6 = this.binding;
        if (activityMuslimTimerSettingBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBinding6 = null;
        }
        activityMuslimTimerSettingBinding6.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimTimerSettingActivity.initView$lambda$7(this.a, view);
            }
        });
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding7 = this.binding;
        if (activityMuslimTimerSettingBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityMuslimTimerSettingBinding2 = activityMuslimTimerSettingBinding7;
        }
        activityMuslimTimerSettingBinding2.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.s6.k1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MuslimTimerSettingActivity.initView$lambda$8(this.a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$4(MuslimTimerSettingActivity this$0, MuslimRemindRsp muslimRemindRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("开关状态：" + muslimRemindRsp.getTimerIndex() + "," + muslimRemindRsp.getTimerEnable());
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding = this$0.binding;
        if (activityMuslimTimerSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBinding = null;
        }
        this$0.noNeedSwitchCallback = true;
        activityMuslimTimerSettingBinding.g.setChecked(muslimRemindRsp.getTimerEnable() != 0);
        this$0.mAdvanceTime = muslimRemindRsp.getAdvanceTime() - 100;
        this$0.mOffsetTime = muslimRemindRsp.getOffsetTime() - 100;
        activityMuslimTimerSettingBinding.i.setText(this$0.mAdvanceTime + this$0.getString(R.string.qc_text_8029));
        activityMuslimTimerSettingBinding.m.setText(this$0.mOffsetTime + this$0.getString(R.string.qc_text_8029));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6(MuslimTimerSettingActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!BleOperateManager.getInstance().isConnected()) {
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        } else {
            WorshipTimeEntity worshipTimeEntity = this$0.mCurrentWorshipTime;
            if (worshipTimeEntity != null) {
                worshipTimeEntity.setReminded(z);
            }
            this$0.isModifyOffsetTime = false;
            this$0.setCmdTime();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7(MuslimTimerSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showScreenDialog(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8(MuslimTimerSettingActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showScreenDialog(false);
    }

    private final void observer() {
        MuslimViewModel mViewModel = getMViewModel();
        MutableLiveData<WorshipTimeEntity> oneWorshipTimeLD = mViewModel.getOneWorshipTimeLD();
        final Function1<WorshipTimeEntity, Unit> function1 = new Function1<WorshipTimeEntity, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTimerSettingActivity$observer$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WorshipTimeEntity worshipTimeEntity) {
                invoke2(worshipTimeEntity);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable WorshipTimeEntity worshipTimeEntity) {
                this.this$0.mCurrentWorshipTime = worshipTimeEntity;
            }
        };
        oneWorshipTimeLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.f1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimTimerSettingActivity.observer$lambda$2$lambda$0(function1, obj);
            }
        });
        MutableLiveData<Boolean> updateWorshipTimeLD = mViewModel.getUpdateWorshipTimeLD();
        final Function1<Boolean, Unit> function12 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTimerSettingActivity$observer$1$2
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
                EventBus.getDefault().post(new RefreshWorshipTimeEvent(false, this.this$0.timerIndex, this.this$0.isModifyOffsetTime));
            }
        };
        updateWorshipTimeLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.g1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimTimerSettingActivity.observer$lambda$2$lambda$1(function12, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$2$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$2$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setCmdTime$lambda$11(MuslimTimerSettingActivity this$0, MuslimRemindRsp muslimRemindRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("设置闹钟 单个：" + muslimRemindRsp);
        this$0.dismissLoadingDialog();
        MuslimViewModel mViewModel = this$0.getMViewModel();
        WorshipTimeEntity worshipTimeEntity = this$0.mCurrentWorshipTime;
        Intrinsics.checkNotNull(worshipTimeEntity);
        mViewModel.updateWorshipTime(worshipTimeEntity);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBindingInflate = ActivityMuslimTimerSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityMuslimTimerSettingBindingInflate, "inflate(...)");
        this.binding = activityMuslimTimerSettingBindingInflate;
        if (activityMuslimTimerSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityMuslimTimerSettingBindingInflate = null;
        }
        ConstraintLayout root = activityMuslimTimerSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
        this.timerIndex = getIntent().getIntExtra("index_timer", 0);
        observer();
        getMViewModel().queryTodayWorshipTimeByIndex(this.timerIndex);
        initView();
    }

    public final void setCmdTime() {
        if (this.mCurrentWorshipTime != null) {
            int i = this.timerIndex;
            ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding = this.binding;
            if (activityMuslimTimerSettingBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityMuslimTimerSettingBinding = null;
            }
            boolean zIsChecked = activityMuslimTimerSettingBinding.g.isChecked();
            WorshipTimeEntity worshipTimeEntity = this.mCurrentWorshipTime;
            Intrinsics.checkNotNull(worshipTimeEntity);
            int worshipTime = worshipTimeEntity.getWorshipTime() / 60;
            WorshipTimeEntity worshipTimeEntity2 = this.mCurrentWorshipTime;
            Intrinsics.checkNotNull(worshipTimeEntity2);
            int worshipTime2 = worshipTimeEntity2.getWorshipTime() % 60;
            WorshipTimeEntity worshipTimeEntity3 = this.mCurrentWorshipTime;
            Intrinsics.checkNotNull(worshipTimeEntity3);
            int offsetTime = worshipTimeEntity3.getOffsetTime();
            WorshipTimeEntity worshipTimeEntity4 = this.mCurrentWorshipTime;
            Intrinsics.checkNotNull(worshipTimeEntity4);
            MuslimRemindReq muslimRemindReq = new MuslimRemindReq(i, zIsChecked ? 1 : 0, worshipTime, worshipTime2, offsetTime, worshipTimeEntity4.getAdvanceTime());
            showLoadingDialog();
            CommandHandle.getInstance().executeReqCmd(muslimRemindReq, new ICommandResponse() { // from class: com.realsil.sdk.bbpro.s6.l1
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    MuslimTimerSettingActivity.setCmdTime$lambda$11(this.a, (MuslimRemindRsp) baseRspCmd);
                }
            });
        }
    }

    public final void showScreenDialog(final boolean isOffsetTime) {
        int i;
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        if (isOffsetTime) {
            for (int i3 = -60; i3 < 61; i3++) {
                arrayList.add(Integer.valueOf(i3));
            }
            i = 0;
            for (Object obj : arrayList) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((Number) obj).intValue() == this.mOffsetTime) {
                    i = i2;
                }
                i2 = i4;
            }
        } else {
            for (int i5 = -30; i5 < 31; i5++) {
                arrayList.add(Integer.valueOf(i5));
            }
            i = 0;
            for (Object obj2 : arrayList) {
                int i6 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                if (((Number) obj2).intValue() == this.mAdvanceTime) {
                    i = i2;
                }
                i2 = i6;
            }
        }
        MuslimOffsetTimeDialog.Builder builder = new MuslimOffsetTimeDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_muslim_offset_time);
        MuslimOffsetTimeDialog muslimOffsetTimeDialogCreate = builder.create();
        muslimOffsetTimeDialogCreate.setListener(new MuslimOffsetTimeDialog.SelectTimeListener() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimTimerSettingActivity.showScreenDialog.3
            @Override // com.qcwireless.smart.base.dialog.MuslimOffsetTimeDialog.SelectTimeListener
            @SuppressLint({"SetTextI18n"})
            public void onSelect(@Nullable Integer value, int index) {
                ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding = null;
                if (!BleOperateManager.getInstance().isConnected()) {
                    String string = MuslimTimerSettingActivity.this.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                if (value == null || MuslimTimerSettingActivity.this.mCurrentWorshipTime == null) {
                    return;
                }
                if (isOffsetTime) {
                    MuslimTimerSettingActivity.this.mOffsetTime = value.intValue();
                    ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding2 = MuslimTimerSettingActivity.this.binding;
                    if (activityMuslimTimerSettingBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMuslimTimerSettingBinding = activityMuslimTimerSettingBinding2;
                    }
                    activityMuslimTimerSettingBinding.m.setText(MuslimTimerSettingActivity.this.mOffsetTime + MuslimTimerSettingActivity.this.getString(R.string.qc_text_8029));
                    WorshipTimeEntity worshipTimeEntity = MuslimTimerSettingActivity.this.mCurrentWorshipTime;
                    Intrinsics.checkNotNull(worshipTimeEntity);
                    worshipTimeEntity.setOffsetTime(value.intValue() + 100);
                } else {
                    MuslimTimerSettingActivity.this.mAdvanceTime = value.intValue();
                    WorshipTimeEntity worshipTimeEntity2 = MuslimTimerSettingActivity.this.mCurrentWorshipTime;
                    Intrinsics.checkNotNull(worshipTimeEntity2);
                    worshipTimeEntity2.setAdvanceTime(value.intValue() + 100);
                    ActivityMuslimTimerSettingBinding activityMuslimTimerSettingBinding3 = MuslimTimerSettingActivity.this.binding;
                    if (activityMuslimTimerSettingBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityMuslimTimerSettingBinding = activityMuslimTimerSettingBinding3;
                    }
                    activityMuslimTimerSettingBinding.i.setText(MuslimTimerSettingActivity.this.mAdvanceTime + MuslimTimerSettingActivity.this.getString(R.string.qc_text_8029));
                }
                MuslimTimerSettingActivity.this.isModifyOffsetTime = isOffsetTime;
                MuslimTimerSettingActivity.this.setCmdTime();
            }
        });
        muslimOffsetTimeDialogCreate.initData(this, arrayList);
        muslimOffsetTimeDialogCreate.setCurr(i);
        muslimOffsetTimeDialogCreate.getTvTitle().setText(getString(isOffsetTime ? R.string.qc_muslim_32 : R.string.qc_muslim_31));
        muslimOffsetTimeDialogCreate.show();
    }
}
