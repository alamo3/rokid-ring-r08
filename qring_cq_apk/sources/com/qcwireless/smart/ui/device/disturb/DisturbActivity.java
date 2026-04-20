package com.qcwireless.smart.ui.device.disturb;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomTimeDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityDisturbBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSwitchView;
import com.qcwireless.smart.ui.device.disturb.DisturbActivity;
import com.qcwireless.smart.ui.device.disturb.DisturbViewModel;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/disturb/DisturbActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "readDisturbFromDevice", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "", "title", "", "time", "type", "showTimeDialog", "(Ljava/lang/String;II)V", "Lcom/qcwireless/smart/databinding/ActivityDisturbBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityDisturbBinding;", "binding", "Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel;", "b", "Lkotlin/Lazy;", "getDisturbViewModel", "()Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel;", "disturbViewModel", "Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel$DisturbUI;", "c", "Lcom/qcwireless/smart/ui/device/disturb/DisturbViewModel$DisturbUI;", "disturb", "", "d", "Z", "manualDND", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDisturbActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DisturbActivity.kt\ncom/qcwireless/smart/ui/device/disturb/DisturbActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,149:1\n54#2,3:150\n*S KotlinDebug\n*F\n+ 1 DisturbActivity.kt\ncom/qcwireless/smart/ui/device/disturb/DisturbActivity\n*L\n30#1:150,3\n*E\n"})
public final class DisturbActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityDisturbBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy disturbViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DisturbViewModel.DisturbUI disturb;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean manualDND;

    public DisturbActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.disturbViewModel = LazyKt.lazy(new Function0<DisturbViewModel>() { // from class: com.qcwireless.smart.ui.device.disturb.DisturbActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.disturb.DisturbViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DisturbViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DisturbViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DisturbViewModel getDisturbViewModel() {
        return (DisturbViewModel) this.disturbViewModel.getValue();
    }

    private final void readDisturbFromDevice() {
        DisturbViewModel disturbViewModel = getDisturbViewModel();
        String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
        Intrinsics.checkNotNull(deviceAddress);
        disturbViewModel.getDisturbSwitch(deviceAddress);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(DisturbActivity this$0, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DisturbViewModel.DisturbUI disturbUI = this$0.disturb;
        ActivityDisturbBinding activityDisturbBinding = null;
        if (disturbUI == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disturb");
            disturbUI = null;
        }
        disturbUI.setSwitch(z);
        if (z) {
            ActivityDisturbBinding activityDisturbBinding2 = this$0.binding;
            if (activityDisturbBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityDisturbBinding = activityDisturbBinding2;
            }
            ViewKt.visible(activityDisturbBinding.b);
            return;
        }
        ActivityDisturbBinding activityDisturbBinding3 = this$0.binding;
        if (activityDisturbBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDisturbBinding = activityDisturbBinding3;
        }
        ViewKt.gone(activityDisturbBinding.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDialog$lambda$4(int i, DisturbActivity this$0, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityDisturbBinding activityDisturbBinding = null;
        if (i == 1) {
            DisturbViewModel.DisturbUI disturbUI = this$0.disturb;
            if (disturbUI == null) {
                Intrinsics.throwUninitializedPropertyAccessException("disturb");
                disturbUI = null;
            }
            disturbUI.setStart(i2);
            ActivityDisturbBinding activityDisturbBinding2 = this$0.binding;
            if (activityDisturbBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityDisturbBinding = activityDisturbBinding2;
            }
            activityDisturbBinding.e.setRightText(DateUtil.dayMinToStr(i2));
            return;
        }
        DisturbViewModel.DisturbUI disturbUI2 = this$0.disturb;
        if (disturbUI2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disturb");
            disturbUI2 = null;
        }
        disturbUI2.setEnd(i2);
        ActivityDisturbBinding activityDisturbBinding3 = this$0.binding;
        if (activityDisturbBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDisturbBinding = activityDisturbBinding3;
        }
        activityDisturbBinding.d.setRightText(DateUtil.dayMinToStr(i2));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDisturbBinding activityDisturbBindingInflate = ActivityDisturbBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDisturbBindingInflate, "inflate(...)");
        this.binding = activityDisturbBindingInflate;
        if (activityDisturbBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDisturbBindingInflate = null;
        }
        LinearLayout root = activityDisturbBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (!(messageEvent instanceof BluetoothEvent)) {
            if (messageEvent instanceof ManualRefreshEvent) {
                this.manualDND = true;
                readDisturbFromDevice();
                return;
            }
            return;
        }
        if (((BluetoothEvent) messageEvent).getConnect()) {
            return;
        }
        String string = getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
        finish();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        DisturbViewModel disturbViewModel = getDisturbViewModel();
        String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
        Intrinsics.checkNotNull(deviceAddress);
        disturbViewModel.getDisturbSwitch(deviceAddress);
        ActivityDisturbBinding activityDisturbBinding = this.binding;
        ActivityDisturbBinding activityDisturbBinding2 = null;
        if (activityDisturbBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDisturbBinding = null;
        }
        activityDisturbBinding.h.h.setText(getString(R.string.qc_text_13));
        ViewKt.visible(activityDisturbBinding.h.g);
        activityDisturbBinding.h.g.setText(getString(R.string.qc_text_79));
        activityDisturbBinding.f.setQSettingItemCheckListener(new QSwitchView.OnSwitchStateChangeListener() { // from class: com.realsil.sdk.bbpro.o5.b
            @Override // com.qcwireless.smart.ui.base.view.QSwitchView.OnSwitchStateChangeListener
            public final void onSwitchStateChange(boolean z) {
                DisturbActivity.setupViews$lambda$1$lambda$0(this.a, z);
            }
        });
        activityDisturbBinding.e.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.disturb.DisturbActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DisturbActivity disturbActivity = this.a;
                String string = disturbActivity.getString(R.string.qc_text_39);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DisturbViewModel.DisturbUI disturbUI = this.a.disturb;
                if (disturbUI == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disturb");
                    disturbUI = null;
                }
                disturbActivity.showTimeDialog(string, disturbUI.getStart(), 1);
            }
        });
        activityDisturbBinding.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.disturb.DisturbActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DisturbActivity disturbActivity = this.a;
                String string = disturbActivity.getString(R.string.qc_text_40);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DisturbViewModel.DisturbUI disturbUI = this.a.disturb;
                if (disturbUI == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disturb");
                    disturbUI = null;
                }
                disturbActivity.showTimeDialog(string, disturbUI.getEnd(), 2);
            }
        });
        LiveData<DisturbViewModel.DisturbUI> uiState = getDisturbViewModel().getUiState();
        final Function1<DisturbViewModel.DisturbUI, Unit> function1 = new Function1<DisturbViewModel.DisturbUI, Unit>() { // from class: com.qcwireless.smart.ui.device.disturb.DisturbActivity$setupViews$2$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DisturbViewModel.DisturbUI disturbUI) {
                invoke2(disturbUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DisturbViewModel.DisturbUI disturbUI) {
                DisturbActivity disturbActivity = this.this$0;
                Intrinsics.checkNotNull(disturbUI);
                disturbActivity.disturb = disturbUI;
                DisturbViewModel.DisturbUI disturbUI2 = this.this$0.disturb;
                ActivityDisturbBinding activityDisturbBinding3 = null;
                if (disturbUI2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("disturb");
                    disturbUI2 = null;
                }
                if (disturbUI2.getSwitch()) {
                    ActivityDisturbBinding activityDisturbBinding4 = this.this$0.binding;
                    if (activityDisturbBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDisturbBinding4 = null;
                    }
                    ViewKt.visible(activityDisturbBinding4.b);
                } else {
                    ActivityDisturbBinding activityDisturbBinding5 = this.this$0.binding;
                    if (activityDisturbBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDisturbBinding5 = null;
                    }
                    ViewKt.gone(activityDisturbBinding5.b);
                }
                ActivityDisturbBinding activityDisturbBinding6 = this.this$0.binding;
                if (activityDisturbBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDisturbBinding6 = null;
                }
                activityDisturbBinding6.f.setChecked(disturbUI.getSwitch());
                ActivityDisturbBinding activityDisturbBinding7 = this.this$0.binding;
                if (activityDisturbBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDisturbBinding7 = null;
                }
                activityDisturbBinding7.e.setRightText(DateUtil.dayMinToStr(disturbUI.getStart()));
                ActivityDisturbBinding activityDisturbBinding8 = this.this$0.binding;
                if (activityDisturbBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDisturbBinding8 = null;
                }
                activityDisturbBinding8.d.setRightText(DateUtil.dayMinToStr(disturbUI.getEnd()));
                if (this.this$0.manualDND) {
                    ActivityDisturbBinding activityDisturbBinding9 = this.this$0.binding;
                    if (activityDisturbBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDisturbBinding9 = null;
                    }
                    ViewKt.visible(activityDisturbBinding9.g);
                    ActivityDisturbBinding activityDisturbBinding10 = this.this$0.binding;
                    if (activityDisturbBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityDisturbBinding10 = null;
                    }
                    activityDisturbBinding10.g.setRightIconGone();
                    if (disturbUI.getManualSwitch()) {
                        ActivityDisturbBinding activityDisturbBinding11 = this.this$0.binding;
                        if (activityDisturbBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityDisturbBinding3 = activityDisturbBinding11;
                        }
                        activityDisturbBinding3.g.setRightText(this.this$0.getString(R.string.qc_text_567));
                        return;
                    }
                    ActivityDisturbBinding activityDisturbBinding12 = this.this$0.binding;
                    if (activityDisturbBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityDisturbBinding3 = activityDisturbBinding12;
                    }
                    activityDisturbBinding3.g.setRightText(this.this$0.getString(R.string.qc_text_21));
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.o5.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DisturbActivity.setupViews$lambda$3$lambda$2(function1, obj);
            }
        });
        ActivityDisturbBinding activityDisturbBinding3 = this.binding;
        if (activityDisturbBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDisturbBinding2 = activityDisturbBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityDisturbBinding2.h.g}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.disturb.DisturbActivity.setupViews.3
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
                ActivityDisturbBinding activityDisturbBinding4 = DisturbActivity.this.binding;
                DisturbViewModel.DisturbUI disturbUI = null;
                if (activityDisturbBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDisturbBinding4 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityDisturbBinding4.h.g)) {
                    DisturbViewModel disturbViewModel2 = DisturbActivity.this.getDisturbViewModel();
                    String deviceAddress2 = UserConfig.INSTANCE.getInstance().getDeviceAddress();
                    Intrinsics.checkNotNull(deviceAddress2);
                    DisturbViewModel.DisturbUI disturbUI2 = DisturbActivity.this.disturb;
                    if (disturbUI2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("disturb");
                    } else {
                        disturbUI = disturbUI2;
                    }
                    disturbViewModel2.saveDisturbSwitch(deviceAddress2, disturbUI);
                    DisturbActivity.this.finish();
                }
            }
        });
    }

    public final void showTimeDialog(@NotNull String title, int time, final int type) {
        Intrinsics.checkNotNullParameter(title, "title");
        BottomTimeDialog.Builder builder = new BottomTimeDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_time_selector);
        BottomTimeDialog bottomTimeDialogCreate = builder.create();
        bottomTimeDialogCreate.setListener(new BottomTimeDialog.TimeListener() { // from class: com.realsil.sdk.bbpro.o5.a
            @Override // com.qcwireless.smart.base.dialog.BottomTimeDialog.TimeListener
            public final void min(int i) {
                DisturbActivity.showTimeDialog$lambda$4(type, this, i);
            }
        });
        bottomTimeDialogCreate.initData(this);
        bottomTimeDialogCreate.setTitle(title);
        bottomTimeDialogCreate.setCurrTime(time / 60, time % 60);
        bottomTimeDialogCreate.show();
    }
}
