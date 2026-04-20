package com.qcwireless.smart.ui.device.screen;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomTimeDialog;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityScreenLightBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.device.remind.longsit.LongSitViewModel;
import com.qcwireless.smart.ui.device.screen.ScreenLightActivity;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/device/screen/ScreenLightActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "title", "", "time", "type", "showTimeDialog", "(Ljava/lang/String;II)V", "Lcom/qcwireless/smart/databinding/ActivityScreenLightBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityScreenLightBinding;", "binding", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "b", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/device/remind/longsit/LongSitViewModel;", "c", "Lkotlin/Lazy;", "getLongSitViewModel", "()Lcom/qcwireless/smart/ui/device/remind/longsit/LongSitViewModel;", "longSitViewModel", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenLightActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenLightActivity.kt\ncom/qcwireless/smart/ui/device/screen/ScreenLightActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,134:1\n54#2,3:135\n*S KotlinDebug\n*F\n+ 1 ScreenLightActivity.kt\ncom/qcwireless/smart/ui/device/screen/ScreenLightActivity\n*L\n28#1:135,3\n*E\n"})
public final class ScreenLightActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityScreenLightBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy longSitViewModel;

    public ScreenLightActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.longSitViewModel = LazyKt.lazy(new Function0<LongSitViewModel>() { // from class: com.qcwireless.smart.ui.device.screen.ScreenLightActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.remind.longsit.LongSitViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final LongSitViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(LongSitViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LongSitViewModel getLongSitViewModel() {
        return (LongSitViewModel) this.longSitViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$0(ActivityScreenLightBinding this_run, ScreenLightActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_run.e.setBackgroundResource(R.mipmap.qc_check_off);
        this_run.d.setBackgroundResource(R.mipmap.qc_check_on);
        ViewKt.gone(this_run.h);
        ViewKt.gone(this_run.g);
        DeviceSetting deviceSetting = this$0.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setLightAllDay(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2$lambda$1(ActivityScreenLightBinding this_run, ScreenLightActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_run.d.setBackgroundResource(R.mipmap.qc_check_off);
        this_run.e.setBackgroundResource(R.mipmap.qc_check_on);
        ViewKt.visible(this_run.h);
        ViewKt.visible(this_run.g);
        DeviceSetting deviceSetting = this$0.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setLightAllDay(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDialog$lambda$4(int i, ScreenLightActivity this$0, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (i == 1) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setLightStart(i2);
            ActivityScreenLightBinding activityScreenLightBinding = this$0.binding;
            if (activityScreenLightBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityScreenLightBinding = null;
            }
            QSettingItem qSettingItem = activityScreenLightBinding.h;
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting3;
            }
            qSettingItem.setRightText(DateUtil.dayMinToStr(deviceSetting.getLightStart()));
            return;
        }
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSetting4.setLightEnd(i2);
        ActivityScreenLightBinding activityScreenLightBinding2 = this$0.binding;
        if (activityScreenLightBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenLightBinding2 = null;
        }
        QSettingItem qSettingItem2 = activityScreenLightBinding2.g;
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        qSettingItem2.setRightText(DateUtil.dayMinToStr(deviceSetting.getLightEnd()));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityScreenLightBinding activityScreenLightBindingInflate = ActivityScreenLightBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityScreenLightBindingInflate, "inflate(...)");
        this.binding = activityScreenLightBindingInflate;
        if (activityScreenLightBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenLightBindingInflate = null;
        }
        ConstraintLayout root = activityScreenLightBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityScreenLightBinding activityScreenLightBinding = this.binding;
        ActivityScreenLightBinding activityScreenLightBinding2 = null;
        if (activityScreenLightBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenLightBinding = null;
        }
        activityScreenLightBinding.i.h.setText(getString(R.string.ring_text_mine_186));
        activityScreenLightBinding.i.g.setText(getString(R.string.qc_text_79));
        ViewKt.visible(activityScreenLightBinding.i.g);
        activityScreenLightBinding.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.c6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenLightActivity.setupViews$lambda$2$lambda$0(activityScreenLightBinding, this, view);
            }
        });
        activityScreenLightBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.c6.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ScreenLightActivity.setupViews$lambda$2$lambda$1(activityScreenLightBinding, this, view);
            }
        });
        activityScreenLightBinding.h.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.screen.ScreenLightActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceSetting deviceSetting = null;
                if (!BleOperateManager.getInstance().isConnected()) {
                    String string = this.a.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                ScreenLightActivity screenLightActivity = this.a;
                String string2 = screenLightActivity.getString(R.string.qc_text_39);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                DeviceSetting deviceSetting2 = this.a.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting = deviceSetting2;
                }
                screenLightActivity.showTimeDialog(string2, deviceSetting.getLightStart(), 1);
            }
        });
        activityScreenLightBinding.g.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.screen.ScreenLightActivity$setupViews$1$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                DeviceSetting deviceSetting = null;
                if (!BleOperateManager.getInstance().isConnected()) {
                    String string = this.a.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                ScreenLightActivity screenLightActivity = this.a;
                String string2 = screenLightActivity.getString(R.string.qc_text_40);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                DeviceSetting deviceSetting2 = this.a.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting = deviceSetting2;
                }
                screenLightActivity.showTimeDialog(string2, deviceSetting.getLightEnd(), 2);
            }
        });
        LiveData<DeviceSetting> uiStatue = getLongSitViewModel().getUiStatue();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.screen.ScreenLightActivity.setupViews.2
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
                ActivityScreenLightBinding activityScreenLightBinding3 = ScreenLightActivity.this.binding;
                DeviceSetting deviceSetting2 = null;
                if (activityScreenLightBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityScreenLightBinding3 = null;
                }
                ScreenLightActivity screenLightActivity = ScreenLightActivity.this;
                Intrinsics.checkNotNull(deviceSetting);
                screenLightActivity.deviceSetting = deviceSetting;
                DeviceSetting deviceSetting3 = screenLightActivity.deviceSetting;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting3 = null;
                }
                if (deviceSetting3.getLightAllDay()) {
                    activityScreenLightBinding3.b.performClick();
                } else {
                    activityScreenLightBinding3.c.performClick();
                }
                QSettingItem qSettingItem = activityScreenLightBinding3.h;
                DeviceSetting deviceSetting4 = screenLightActivity.deviceSetting;
                if (deviceSetting4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting4 = null;
                }
                qSettingItem.setRightText(DateUtil.dayMinToStr(deviceSetting4.getLightStart()));
                QSettingItem qSettingItem2 = activityScreenLightBinding3.g;
                DeviceSetting deviceSetting5 = screenLightActivity.deviceSetting;
                if (deviceSetting5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting2 = deviceSetting5;
                }
                qSettingItem2.setRightText(DateUtil.dayMinToStr(deviceSetting2.getLightEnd()));
            }
        };
        uiStatue.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ScreenLightActivity.setupViews$lambda$3(function1, obj);
            }
        });
        getLongSitViewModel().getLongSitSetting(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        ActivityScreenLightBinding activityScreenLightBinding3 = this.binding;
        if (activityScreenLightBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityScreenLightBinding2 = activityScreenLightBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityScreenLightBinding2.i.g}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.screen.ScreenLightActivity.setupViews.3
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
                ActivityScreenLightBinding activityScreenLightBinding4 = ScreenLightActivity.this.binding;
                DeviceSetting deviceSetting = null;
                if (activityScreenLightBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityScreenLightBinding4 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityScreenLightBinding4.i.g)) {
                    DeviceSetting deviceSetting2 = ScreenLightActivity.this.deviceSetting;
                    if (deviceSetting2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting2 = null;
                    }
                    if (!deviceSetting2.getLightAllDay()) {
                        DeviceSetting deviceSetting3 = ScreenLightActivity.this.deviceSetting;
                        if (deviceSetting3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                            deviceSetting3 = null;
                        }
                        int lightStart = deviceSetting3.getLightStart();
                        DeviceSetting deviceSetting4 = ScreenLightActivity.this.deviceSetting;
                        if (deviceSetting4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                            deviceSetting4 = null;
                        }
                        if (lightStart >= deviceSetting4.getLightEnd()) {
                            String string = ScreenLightActivity.this.getString(R.string.qc_text_293);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                            return;
                        }
                    }
                    LongSitViewModel longSitViewModel = ScreenLightActivity.this.getLongSitViewModel();
                    String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                    DeviceSetting deviceSetting5 = ScreenLightActivity.this.deviceSetting;
                    if (deviceSetting5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    } else {
                        deviceSetting = deviceSetting5;
                    }
                    longSitViewModel.saveScreenLightSetting(deviceAddressNoClear, deviceSetting);
                    ScreenLightActivity.this.finish();
                }
            }
        });
    }

    public final void showTimeDialog(@NotNull String title, int time, final int type) {
        Intrinsics.checkNotNullParameter(title, "title");
        BottomTimeDialog.Builder builder = new BottomTimeDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_time_selector);
        BottomTimeDialog bottomTimeDialogCreate = builder.create();
        bottomTimeDialogCreate.setListener(new BottomTimeDialog.TimeListener() { // from class: com.realsil.sdk.bbpro.c6.d
            @Override // com.qcwireless.smart.base.dialog.BottomTimeDialog.TimeListener
            public final void min(int i) {
                ScreenLightActivity.showTimeDialog$lambda$4(type, this, i);
            }
        });
        bottomTimeDialogCreate.initData(this);
        bottomTimeDialogCreate.setTitle(title);
        bottomTimeDialogCreate.setCurrTime(time / 60, time % 60);
        bottomTimeDialogCreate.show();
    }
}
