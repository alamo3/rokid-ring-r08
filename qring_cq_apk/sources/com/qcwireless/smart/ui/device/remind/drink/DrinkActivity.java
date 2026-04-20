package com.qcwireless.smart.ui.device.remind.drink;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomTimeDialog;
import com.qcwireless.smart.base.dialog.bean.WeekRepeat;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityDrinkBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.bean.device.DrinkBean;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClick;
import com.qcwireless.smart.ui.base.view.QSwitchView;
import com.qcwireless.smart.ui.device.remind.drink.DrinkActivity;
import com.qcwireless.smart.ui.device.week.adapter.ModeAdapter;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/device/remind/drink/DrinkActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClick;", "clickWith", "", "drinkIndex", "", "drinkClickListener", "(Lcom/qcwireless/smart/ui/base/view/QSettingItemWithClick;I)V", "modifyWeek", "repeat", "weekInit", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "", "title", "time", "index", "showTimeDialog", "(Ljava/lang/String;II)V", "Lcom/qcwireless/smart/databinding/ActivityDrinkBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityDrinkBinding;", "binding", "Lcom/qcwireless/smart/ui/device/remind/drink/DrinkViewModel;", "b", "Lkotlin/Lazy;", "getDrinkViewModel", "()Lcom/qcwireless/smart/ui/device/remind/drink/DrinkViewModel;", "drinkViewModel", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "c", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "Lcom/qcwireless/smart/ui/device/week/adapter/ModeAdapter;", "d", "Lcom/qcwireless/smart/ui/device/week/adapter/ModeAdapter;", "adapter", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDrinkActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrinkActivity.kt\ncom/qcwireless/smart/ui/device/remind/drink/DrinkActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,406:1\n54#2,3:407\n*S KotlinDebug\n*F\n+ 1 DrinkActivity.kt\ncom/qcwireless/smart/ui/device/remind/drink/DrinkActivity\n*L\n37#1:407,3\n*E\n"})
public final class DrinkActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityDrinkBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy drinkViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ModeAdapter adapter;

    public DrinkActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.drinkViewModel = LazyKt.lazy(new Function0<DrinkViewModel>() { // from class: com.qcwireless.smart.ui.device.remind.drink.DrinkActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.remind.drink.DrinkViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DrinkViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DrinkViewModel.class), qualifier, b);
            }
        });
    }

    private final void drinkClickListener(QSettingItemWithClick clickWith, final int drinkIndex) {
        clickWith.setmOnLSettingItemWithClick(new QSettingItemWithClick.OnLSettingItemWithClick() { // from class: com.qcwireless.smart.ui.device.remind.drink.DrinkActivity$drinkClickListener$1$1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClick.OnLSettingItemWithClick
            public void click(int id, boolean isChecked) {
                DeviceSetting deviceSetting = null;
                switch (drinkIndex) {
                    case 0:
                        DrinkActivity drinkActivity = this;
                        String string = drinkActivity.getString(R.string.qc_text_63);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        DeviceSetting deviceSetting2 = this.deviceSetting;
                        if (deviceSetting2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting2;
                        }
                        drinkActivity.showTimeDialog(string, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 1:
                        DrinkActivity drinkActivity2 = this;
                        String string2 = drinkActivity2.getString(R.string.qc_text_64);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        DeviceSetting deviceSetting3 = this.deviceSetting;
                        if (deviceSetting3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting3;
                        }
                        drinkActivity2.showTimeDialog(string2, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 2:
                        DrinkActivity drinkActivity3 = this;
                        String string3 = drinkActivity3.getString(R.string.qc_text_65);
                        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                        DeviceSetting deviceSetting4 = this.deviceSetting;
                        if (deviceSetting4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting4;
                        }
                        drinkActivity3.showTimeDialog(string3, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 3:
                        DrinkActivity drinkActivity4 = this;
                        String string4 = drinkActivity4.getString(R.string.qc_text_66);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        DeviceSetting deviceSetting5 = this.deviceSetting;
                        if (deviceSetting5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting5;
                        }
                        drinkActivity4.showTimeDialog(string4, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 4:
                        DrinkActivity drinkActivity5 = this;
                        String string5 = drinkActivity5.getString(R.string.qc_text_67);
                        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                        DeviceSetting deviceSetting6 = this.deviceSetting;
                        if (deviceSetting6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting6;
                        }
                        drinkActivity5.showTimeDialog(string5, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 5:
                        DrinkActivity drinkActivity6 = this;
                        String string6 = drinkActivity6.getString(R.string.qc_text_68);
                        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                        DeviceSetting deviceSetting7 = this.deviceSetting;
                        if (deviceSetting7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting7;
                        }
                        drinkActivity6.showTimeDialog(string6, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 6:
                        DrinkActivity drinkActivity7 = this;
                        String string7 = drinkActivity7.getString(R.string.qc_text_69);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        DeviceSetting deviceSetting8 = this.deviceSetting;
                        if (deviceSetting8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting8;
                        }
                        drinkActivity7.showTimeDialog(string7, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                    case 7:
                        DrinkActivity drinkActivity8 = this;
                        String string8 = drinkActivity8.getString(R.string.qc_text_70);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        DeviceSetting deviceSetting9 = this.deviceSetting;
                        if (deviceSetting9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        } else {
                            deviceSetting = deviceSetting9;
                        }
                        drinkActivity8.showTimeDialog(string8, deviceSetting.getDrinkArray()[drinkIndex].getTime(), drinkIndex);
                        break;
                }
            }
        });
        clickWith.setQSettingItemCheckListener(new QSwitchView.OnSwitchStateChangeListener() { // from class: com.realsil.sdk.bbpro.a6.b
            @Override // com.qcwireless.smart.ui.base.view.QSwitchView.OnSwitchStateChangeListener
            public final void onSwitchStateChange(boolean z) {
                DrinkActivity.drinkClickListener$lambda$6$lambda$5(this.a, drinkIndex, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void drinkClickListener$lambda$6$lambda$5(DrinkActivity this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.getDrinkArray()[i].setSwitch(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DrinkViewModel getDrinkViewModel() {
        return (DrinkViewModel) this.drinkViewModel.getValue();
    }

    private final void modifyWeek() {
        int i;
        List<WeekRepeat> weekList = getDrinkViewModel().getWeekList();
        int size = weekList.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            switch (i2) {
                case 0:
                    if (weekList.get(0).isCheck()) {
                        i = b | 1;
                        b = (byte) i;
                    }
                    break;
                case 1:
                    if (weekList.get(1).isCheck()) {
                        i = b | 2;
                        b = (byte) i;
                    }
                    break;
                case 2:
                    if (weekList.get(2).isCheck()) {
                        i = b | 4;
                        b = (byte) i;
                    }
                    break;
                case 3:
                    if (weekList.get(3).isCheck()) {
                        i = b | 8;
                        b = (byte) i;
                    }
                    break;
                case 4:
                    if (weekList.get(4).isCheck()) {
                        i = b | 16;
                        b = (byte) i;
                    }
                    break;
                case 5:
                    if (weekList.get(5).isCheck()) {
                        i = b | 32;
                        b = (byte) i;
                    }
                    break;
                case 6:
                    if (weekList.get(6).isCheck()) {
                        i = b | 64;
                        b = (byte) i;
                    }
                    break;
            }
        }
        DeviceSetting deviceSetting = this.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setDrinkWeek(b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(DrinkActivity this$0, ActivityDrinkBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setDrinkSwitch(z);
        if (z) {
            ViewKt.visible(this_run.k);
            return;
        }
        ViewKt.gone(this_run.k);
        for (int i = 0; i < 8; i++) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.getDrinkArray()[i].setSwitch(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$4(DrinkActivity this$0, WeekDayAdapter.Operation operation, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getDrinkViewModel().getWeekList().get(i).setCheck(!this$0.getDrinkViewModel().getWeekList().get(i).isCheck());
        ModeAdapter modeAdapter = this$0.adapter;
        if (modeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter = null;
        }
        modeAdapter.notifyDataSetChanged();
        this$0.modifyWeek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDialog$lambda$7(DrinkActivity this$0, int i, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.getDrinkArray()[i].setTime(i2);
        DrinkViewModel drinkViewModel = this$0.getDrinkViewModel();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        drinkViewModel.saveDrinkSettingNotExecCmd(deviceAddressNoClear, deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void weekInit(int repeat) {
        DrinkViewModel drinkViewModel = getDrinkViewModel();
        drinkViewModel.getWeekList().clear();
        if ((repeat & 1) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_208), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_208), false));
        }
        if ((repeat & 2) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_202), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_202), false));
        }
        if ((repeat & 4) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_203), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_203), false));
        }
        if ((repeat & 8) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_204), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_204), false));
        }
        if ((repeat & 16) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_205), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_205), false));
        }
        if ((repeat & 32) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_206), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_206), false));
        }
        if ((repeat & 64) != 0) {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_207), true));
        } else {
            drinkViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_207), false));
        }
        ModeAdapter modeAdapter = this.adapter;
        if (modeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter = null;
        }
        modeAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityDrinkBinding activityDrinkBindingInflate = ActivityDrinkBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityDrinkBindingInflate, "inflate(...)");
        this.binding = activityDrinkBindingInflate;
        if (activityDrinkBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDrinkBindingInflate = null;
        }
        ConstraintLayout root = activityDrinkBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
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

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ModeAdapter modeAdapter = new ModeAdapter(this, getDrinkViewModel().getWeekList());
        this.adapter = modeAdapter;
        modeAdapter.setSelectMode(WeekDayAdapter.SelectMode.MULTI_SELECT);
        getDrinkViewModel().getDrinkSetting(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        final ActivityDrinkBinding activityDrinkBinding = this.binding;
        ActivityDrinkBinding activityDrinkBinding2 = null;
        if (activityDrinkBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityDrinkBinding = null;
        }
        activityDrinkBinding.q.h.setText(getString(R.string.qc_text_51));
        ViewKt.visible(activityDrinkBinding.q.g);
        activityDrinkBinding.q.g.setText(getString(R.string.qc_text_79));
        activityDrinkBinding.m.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.a6.c
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                DrinkActivity.setupViews$lambda$1$lambda$0(this.a, activityDrinkBinding, compoundButton, z);
            }
        });
        QSettingItemWithClick drink0 = activityDrinkBinding.b;
        Intrinsics.checkNotNullExpressionValue(drink0, "drink0");
        drinkClickListener(drink0, 0);
        QSettingItemWithClick drink1 = activityDrinkBinding.c;
        Intrinsics.checkNotNullExpressionValue(drink1, "drink1");
        drinkClickListener(drink1, 1);
        QSettingItemWithClick drink2 = activityDrinkBinding.d;
        Intrinsics.checkNotNullExpressionValue(drink2, "drink2");
        drinkClickListener(drink2, 2);
        QSettingItemWithClick drink3 = activityDrinkBinding.e;
        Intrinsics.checkNotNullExpressionValue(drink3, "drink3");
        drinkClickListener(drink3, 3);
        QSettingItemWithClick drink4 = activityDrinkBinding.f;
        Intrinsics.checkNotNullExpressionValue(drink4, "drink4");
        drinkClickListener(drink4, 4);
        QSettingItemWithClick drink5 = activityDrinkBinding.g;
        Intrinsics.checkNotNullExpressionValue(drink5, "drink5");
        drinkClickListener(drink5, 5);
        QSettingItemWithClick drink6 = activityDrinkBinding.h;
        Intrinsics.checkNotNullExpressionValue(drink6, "drink6");
        drinkClickListener(drink6, 6);
        QSettingItemWithClick drink7 = activityDrinkBinding.i;
        Intrinsics.checkNotNullExpressionValue(drink7, "drink7");
        drinkClickListener(drink7, 7);
        activityDrinkBinding.r.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityDrinkBinding.r;
        ModeAdapter modeAdapter2 = this.adapter;
        if (modeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter2 = null;
        }
        recyclerView.setAdapter(modeAdapter2);
        LiveData<DeviceSetting> uiStatue = getDrinkViewModel().getUiStatue();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.setupViews.2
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
                DrinkActivity drinkActivity = DrinkActivity.this;
                Intrinsics.checkNotNull(deviceSetting);
                drinkActivity.deviceSetting = deviceSetting;
                ActivityDrinkBinding activityDrinkBinding3 = DrinkActivity.this.binding;
                if (activityDrinkBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityDrinkBinding3 = null;
                }
                DrinkActivity drinkActivity2 = DrinkActivity.this;
                activityDrinkBinding3.m.setChecked(deviceSetting.getDrinkSwitch());
                DrinkBean[] drinkArray = deviceSetting.getDrinkArray();
                int length = drinkArray.length;
                for (int i = 0; i < length; i++) {
                    DrinkBean drinkBean = drinkArray[i];
                    switch (i) {
                        case 0:
                            activityDrinkBinding3.b.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.b.setChecked(drinkBean.getSwitch());
                            break;
                        case 1:
                            activityDrinkBinding3.c.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.c.setChecked(drinkBean.getSwitch());
                            break;
                        case 2:
                            activityDrinkBinding3.d.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.d.setChecked(drinkBean.getSwitch());
                            break;
                        case 3:
                            activityDrinkBinding3.e.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.e.setChecked(drinkBean.getSwitch());
                            break;
                        case 4:
                            activityDrinkBinding3.f.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.f.setChecked(drinkBean.getSwitch());
                            break;
                        case 5:
                            activityDrinkBinding3.g.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.g.setChecked(drinkBean.getSwitch());
                            break;
                        case 6:
                            activityDrinkBinding3.h.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.h.setChecked(drinkBean.getSwitch());
                            break;
                        case 7:
                            activityDrinkBinding3.i.setLeftText(DateUtil.dayMinToStr(drinkBean.getTime()));
                            activityDrinkBinding3.i.setChecked(drinkBean.getSwitch());
                            break;
                    }
                }
                drinkActivity2.weekInit(deviceSetting.getDrinkWeek());
            }
        };
        uiStatue.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.a6.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DrinkActivity.setupViews$lambda$2(function1, obj);
            }
        });
        ModeAdapter modeAdapter3 = this.adapter;
        if (modeAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter3 = null;
        }
        modeAdapter3.setOnItemMultiSelectListener(new WeekDayAdapter.OnItemMultiSelectListener() { // from class: com.realsil.sdk.bbpro.a6.e
            @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter.OnItemMultiSelectListener
            public final void onSelected(WeekDayAdapter.Operation operation, int i, boolean z) {
                DrinkActivity.setupViews$lambda$4(this.a, operation, i, z);
            }
        });
        ActivityDrinkBinding activityDrinkBinding3 = this.binding;
        if (activityDrinkBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityDrinkBinding2 = activityDrinkBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityDrinkBinding2.q.g}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
            
                if (r5.getDrinkWeek() == 128) goto L22;
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(@org.jetbrains.annotations.NotNull android.view.View r5) {
                /*
                    r4 = this;
                    java.lang.String r0 = "$this$setOnClickListener"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r0 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    com.qcwireless.smart.databinding.ActivityDrinkBinding r0 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.access$getBinding$p(r0)
                    r1 = 0
                    if (r0 != 0) goto L14
                    java.lang.String r0 = "binding"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r0 = r1
                L14:
                    com.qcwireless.smart.databinding.LayoutTitleBarBinding r0 = r0.q
                    android.widget.TextView r0 = r0.g
                    boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
                    if (r5 == 0) goto L90
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    com.qcwireless.smart.ui.base.bean.device.DeviceSetting r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.access$getDeviceSetting$p(r5)
                    java.lang.String r0 = "deviceSetting"
                    if (r5 != 0) goto L2c
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r5 = r1
                L2c:
                    boolean r5 = r5.getDrinkSwitch()
                    if (r5 == 0) goto L6b
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    com.qcwireless.smart.ui.base.bean.device.DeviceSetting r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.access$getDeviceSetting$p(r5)
                    if (r5 != 0) goto L3e
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r5 = r1
                L3e:
                    int r5 = r5.getDrinkWeek()
                    if (r5 == 0) goto L58
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    com.qcwireless.smart.ui.base.bean.device.DeviceSetting r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.access$getDeviceSetting$p(r5)
                    if (r5 != 0) goto L50
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    r5 = r1
                L50:
                    int r5 = r5.getDrinkWeek()
                    r2 = 128(0x80, float:1.8E-43)
                    if (r5 != r2) goto L6b
                L58:
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    int r0 = com.qcwireless.smart.R.string.qc_text_282
                    java.lang.String r5 = r5.getString(r0)
                    java.lang.String r0 = "getString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
                    r0 = 0
                    r2 = 1
                    com.qcwireless.smart.base.view.GlobalKt.showToast$default(r5, r0, r2, r1)
                    return
                L6b:
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    com.qcwireless.smart.ui.device.remind.drink.DrinkViewModel r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.access$getDrinkViewModel(r5)
                    com.qcwireless.smart.base.pref.UserConfig$Companion r2 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                    com.qcwireless.smart.base.pref.UserConfig r2 = r2.getInstance()
                    java.lang.String r2 = r2.getDeviceAddressNoClear()
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r3 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    com.qcwireless.smart.ui.base.bean.device.DeviceSetting r3 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.access$getDeviceSetting$p(r3)
                    if (r3 != 0) goto L87
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    goto L88
                L87:
                    r1 = r3
                L88:
                    r5.saveDrinkSetting(r2, r1)
                    com.qcwireless.smart.ui.device.remind.drink.DrinkActivity r5 = com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.this
                    r5.finish()
                L90:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.remind.drink.DrinkActivity.AnonymousClass4.invoke2(android.view.View):void");
            }
        });
    }

    public final void showTimeDialog(@NotNull String title, int time, final int index) {
        Intrinsics.checkNotNullParameter(title, "title");
        BottomTimeDialog.Builder builder = new BottomTimeDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_time_selector);
        BottomTimeDialog bottomTimeDialogCreate = builder.create();
        bottomTimeDialogCreate.setListener(new BottomTimeDialog.TimeListener() { // from class: com.realsil.sdk.bbpro.a6.a
            @Override // com.qcwireless.smart.base.dialog.BottomTimeDialog.TimeListener
            public final void min(int i) {
                DrinkActivity.showTimeDialog$lambda$7(this.a, index, i);
            }
        });
        bottomTimeDialogCreate.initData(this);
        bottomTimeDialogCreate.setTitle(title);
        bottomTimeDialogCreate.setCurrTime(time / 60, time % 60);
        bottomTimeDialogCreate.show();
    }
}
