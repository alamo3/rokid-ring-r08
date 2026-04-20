package com.qcwireless.smart.ui.device.screen;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomWheelViewDialog;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RingWearDataEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityScreenSettingBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.qcwireless.smart.ui.device.remind.longsit.LongSitViewModel;
import com.qcwireless.smart.ui.device.screen.ScreenSettingActivity;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/qcwireless/smart/ui/device/screen/ScreenSettingActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "curr", "showLeftOrLightDialog", "(I)V", "maxCurr", "showLightDialog", "(II)V", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityScreenSettingBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityScreenSettingBinding;", "binding", "Lcom/qcwireless/smart/ui/device/remind/longsit/LongSitViewModel;", "b", "Lkotlin/Lazy;", "getLongSitViewModel", "()Lcom/qcwireless/smart/ui/device/remind/longsit/LongSitViewModel;", "longSitViewModel", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "c", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "", "d", "Z", "left", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScreenSettingActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScreenSettingActivity.kt\ncom/qcwireless/smart/ui/device/screen/ScreenSettingActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,208:1\n54#2,3:209\n*S KotlinDebug\n*F\n+ 1 ScreenSettingActivity.kt\ncom/qcwireless/smart/ui/device/screen/ScreenSettingActivity\n*L\n33#1:209,3\n*E\n"})
public final class ScreenSettingActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityScreenSettingBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy longSitViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean left;

    public ScreenSettingActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.longSitViewModel = LazyKt.lazy(new Function0<LongSitViewModel>() { // from class: com.qcwireless.smart.ui.device.screen.ScreenSettingActivity$special$$inlined$viewModel$default$1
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
        this.left = true;
    }

    private final LongSitViewModel getLongSitViewModel() {
        return (LongSitViewModel) this.longSitViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(ScreenSettingActivity this$0, ActivityScreenSettingBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        XLog.i("----2");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setScreenSetting(z);
        if (z) {
            ViewKt.visible(this_run.f);
            ViewKt.visible(this_run.e);
            ViewKt.visible(this_run.d);
            this_run.c.setUnderLineVisible(true);
        } else {
            ViewKt.gone(this_run.f);
            ViewKt.gone(this_run.e);
            ViewKt.gone(this_run.d);
            this_run.c.setUnderLineVisible(false);
        }
        LongSitViewModel longSitViewModel = this$0.getLongSitViewModel();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        longSitViewModel.saveScreenLightSetting(deviceAddressNoClear, deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLeftOrLightDialog$lambda$3(ScreenSettingActivity this$0, List light, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(light, "$light");
        XLog.i(Integer.valueOf(i));
        DeviceSetting deviceSetting = null;
        if (i == 0) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setLeftOrRight(true);
        } else if (i == 1) {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setLeftOrRight(false);
        }
        ActivityScreenSettingBinding activityScreenSettingBinding = this$0.binding;
        if (activityScreenSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenSettingBinding = null;
        }
        activityScreenSettingBinding.f.setRightText((String) light.get(i));
        LongSitViewModel longSitViewModel = this$0.getLongSitViewModel();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting4;
        }
        longSitViewModel.saveScreenLightSetting(deviceAddressNoClear, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLightDialog$lambda$4(ScreenSettingActivity this$0, List light, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(light, "$light");
        XLog.i(Integer.valueOf(i));
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setLightLevel(Integer.parseInt((String) light.get(i)));
        ActivityScreenSettingBinding activityScreenSettingBinding = this$0.binding;
        if (activityScreenSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenSettingBinding = null;
        }
        activityScreenSettingBinding.d.setRightText((String) light.get(i));
        LongSitViewModel longSitViewModel = this$0.getLongSitViewModel();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        longSitViewModel.saveScreenLightSetting(deviceAddressNoClear, deviceSetting2);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityScreenSettingBinding activityScreenSettingBindingInflate = ActivityScreenSettingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityScreenSettingBindingInflate, "inflate(...)");
        this.binding = activityScreenSettingBindingInflate;
        if (activityScreenSettingBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenSettingBindingInflate = null;
        }
        ConstraintLayout root = activityScreenSettingBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        if (messageEvent instanceof RingWearDataEvent) {
            DeviceSetting deviceSetting = this.deviceSetting;
            DeviceSetting deviceSetting2 = null;
            if (deviceSetting == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting = null;
            }
            deviceSetting.setLeftOrRight(((RingWearDataEvent) messageEvent).getLeft());
            LongSitViewModel longSitViewModel = getLongSitViewModel();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting3 = this.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting2 = deviceSetting3;
            }
            longSitViewModel.saveLongSitSetting(deviceAddressNoClear, deviceSetting2);
            getLongSitViewModel().getLongSitSetting(companion.getInstance().getDeviceAddressNoClear());
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getLongSitViewModel().getLongSitSetting(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        final ActivityScreenSettingBinding activityScreenSettingBinding = this.binding;
        if (activityScreenSettingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityScreenSettingBinding = null;
        }
        activityScreenSettingBinding.g.h.setText(getString(R.string.ring_text_mine_184));
        activityScreenSettingBinding.c.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.c6.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                ScreenSettingActivity.setupViews$lambda$1$lambda$0(this.a, activityScreenSettingBinding, compoundButton, z);
            }
        });
        activityScreenSettingBinding.f.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.screen.ScreenSettingActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                DeviceSetting deviceSetting = this.a.deviceSetting;
                if (deviceSetting == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting = null;
                }
                if (deviceSetting.getLeftOrRight()) {
                    this.a.showLeftOrLightDialog(0);
                } else {
                    this.a.showLeftOrLightDialog(1);
                }
            }
        });
        activityScreenSettingBinding.e.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.screen.ScreenSettingActivity$setupViews$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                ScreenSettingActivity screenSettingActivity = this.a;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(screenSettingActivity, (Class<?>) ScreenLightActivity.class);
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
                screenSettingActivity.startActivity(intent);
            }
        });
        activityScreenSettingBinding.d.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.screen.ScreenSettingActivity$setupViews$1$4
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                ScreenSettingActivity screenSettingActivity = this.a;
                DeviceSetting deviceSetting = screenSettingActivity.deviceSetting;
                DeviceSetting deviceSetting2 = null;
                if (deviceSetting == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting = null;
                }
                int lightLevel = deviceSetting.getLightLevel();
                DeviceSetting deviceSetting3 = this.a.deviceSetting;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting2 = deviceSetting3;
                }
                screenSettingActivity.showLightDialog(lightLevel, deviceSetting2.getMaxLightLevel());
            }
        });
        LiveData<DeviceSetting> uiStatue = getLongSitViewModel().getUiStatue();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.screen.ScreenSettingActivity.setupViews.2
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
                ScreenSettingActivity screenSettingActivity = ScreenSettingActivity.this;
                Intrinsics.checkNotNull(deviceSetting);
                screenSettingActivity.deviceSetting = deviceSetting;
                ActivityScreenSettingBinding activityScreenSettingBinding2 = ScreenSettingActivity.this.binding;
                DeviceSetting deviceSetting2 = null;
                if (activityScreenSettingBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityScreenSettingBinding2 = null;
                }
                ScreenSettingActivity screenSettingActivity2 = ScreenSettingActivity.this;
                QSettingItemWithClickSystem qSettingItemWithClickSystem = activityScreenSettingBinding2.c;
                DeviceSetting deviceSetting3 = screenSettingActivity2.deviceSetting;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting3 = null;
                }
                qSettingItemWithClickSystem.setChecked(deviceSetting3.getScreenSetting());
                DeviceSetting deviceSetting4 = screenSettingActivity2.deviceSetting;
                if (deviceSetting4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting4 = null;
                }
                if (deviceSetting4.getScreenSetting()) {
                    ViewKt.visible(activityScreenSettingBinding2.f);
                    ViewKt.visible(activityScreenSettingBinding2.e);
                    ViewKt.visible(activityScreenSettingBinding2.d);
                    activityScreenSettingBinding2.c.setUnderLineVisible(true);
                } else {
                    ViewKt.gone(activityScreenSettingBinding2.f);
                    ViewKt.gone(activityScreenSettingBinding2.e);
                    ViewKt.gone(activityScreenSettingBinding2.d);
                    activityScreenSettingBinding2.c.setUnderLineVisible(false);
                }
                DeviceSetting deviceSetting5 = screenSettingActivity2.deviceSetting;
                if (deviceSetting5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting5 = null;
                }
                screenSettingActivity2.left = deviceSetting5.getLeftOrRight();
                DeviceSetting deviceSetting6 = screenSettingActivity2.deviceSetting;
                if (deviceSetting6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting6 = null;
                }
                if (deviceSetting6.getLeftOrRight()) {
                    activityScreenSettingBinding2.f.setRightText(screenSettingActivity2.getString(R.string.ring_text_mine_191));
                } else {
                    activityScreenSettingBinding2.f.setRightText(screenSettingActivity2.getString(R.string.ring_text_mine_192));
                }
                DeviceSetting deviceSetting7 = screenSettingActivity2.deviceSetting;
                if (deviceSetting7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting7 = null;
                }
                if (deviceSetting7.getLightAllDay()) {
                    activityScreenSettingBinding2.e.setRightText(screenSettingActivity2.getString(R.string.ring_text_mine_188));
                } else {
                    DeviceSetting deviceSetting8 = screenSettingActivity2.deviceSetting;
                    if (deviceSetting8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting8 = null;
                    }
                    String strDayMinToStr = DateUtil.dayMinToStr(deviceSetting8.getLightStart());
                    DeviceSetting deviceSetting9 = screenSettingActivity2.deviceSetting;
                    if (deviceSetting9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting9 = null;
                    }
                    activityScreenSettingBinding2.e.setRightText(strDayMinToStr + "~" + DateUtil.dayMinToStr(deviceSetting9.getLightEnd()));
                }
                QSettingItemWithClickSystem qSettingItemWithClickSystem2 = activityScreenSettingBinding2.d;
                DeviceSetting deviceSetting10 = screenSettingActivity2.deviceSetting;
                if (deviceSetting10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting2 = deviceSetting10;
                }
                qSettingItemWithClickSystem2.setRightText(String.valueOf(deviceSetting2.getLightLevel()));
            }
        };
        uiStatue.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c6.g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ScreenSettingActivity.setupViews$lambda$2(function1, obj);
            }
        });
    }

    public final void showLeftOrLightDialog(int curr) {
        final ArrayList arrayList = new ArrayList();
        String string = getString(R.string.ring_text_mine_191);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        arrayList.add(string);
        String string2 = getString(R.string.ring_text_mine_192);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        arrayList.add(string2);
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, arrayList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.ring_text_mine_185));
        bottomWheelViewDialogCreate.setUnitText("");
        bottomWheelViewDialogCreate.setCyclic(false);
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.c6.e
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i) {
                ScreenSettingActivity.showLeftOrLightDialog$lambda$3(this.a, arrayList, i);
            }
        });
        bottomWheelViewDialogCreate.setCurrItem(curr);
        bottomWheelViewDialogCreate.show();
    }

    public final void showLightDialog(int curr, int maxCurr) {
        final ArrayList arrayList = new ArrayList();
        int i = 1;
        if (1 <= maxCurr) {
            while (true) {
                arrayList.add(String.valueOf(i));
                if (i == maxCurr) {
                    break;
                } else {
                    i++;
                }
            }
        }
        BottomWheelViewDialog bottomWheelViewDialogCreate = new BottomWheelViewDialog.Builder(getActivity()).create();
        bottomWheelViewDialogCreate.initData(this, arrayList);
        bottomWheelViewDialogCreate.setDialogTitle(getString(R.string.ring_text_mine_190));
        bottomWheelViewDialogCreate.setUnitText("");
        bottomWheelViewDialogCreate.setListener(new BottomWheelViewDialog.SaveClickListener() { // from class: com.realsil.sdk.bbpro.c6.h
            @Override // com.qcwireless.smart.base.dialog.BottomWheelViewDialog.SaveClickListener
            public final void itemClick(int i2) {
                ScreenSettingActivity.showLightDialog$lambda$4(this.a, arrayList, i2);
            }
        });
        bottomWheelViewDialogCreate.setCurrItemText(String.valueOf(curr));
        bottomWheelViewDialogCreate.show();
    }
}
