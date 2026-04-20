package com.qcwireless.smart.ui.home.muslim;

import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomTimeDialog;
import com.qcwireless.smart.base.dialog.bean.WeekRepeat;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityRemindMuslimBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.view.ConstraintRadioGroup;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.device.week.adapter.ModeAdapter;
import com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/MuslimRemindActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "modifyWeek", "", "repeat", "weekInit", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "", "title", "time", "type", "showTimeDialog", "(Ljava/lang/String;II)V", "Lcom/qcwireless/smart/databinding/ActivityRemindMuslimBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityRemindMuslimBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "b", "Lkotlin/Lazy;", "getLongSitViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/vm/MuslimViewModel;", "longSitViewModel", "Lcom/qcwireless/smart/ui/device/week/adapter/ModeAdapter;", "c", "Lcom/qcwireless/smart/ui/device/week/adapter/ModeAdapter;", "adapter", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMuslimRemindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MuslimRemindActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimRemindActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,336:1\n54#2,3:337\n*S KotlinDebug\n*F\n+ 1 MuslimRemindActivity.kt\ncom/qcwireless/smart/ui/home/muslim/MuslimRemindActivity\n*L\n32#1:337,3\n*E\n"})
public final class MuslimRemindActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityRemindMuslimBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy longSitViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ModeAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    public MuslimRemindActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.longSitViewModel = LazyKt.lazy(new Function0<MuslimViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity$special$$inlined$viewModel$default$1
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

    /* JADX INFO: Access modifiers changed from: private */
    public final MuslimViewModel getLongSitViewModel() {
        return (MuslimViewModel) this.longSitViewModel.getValue();
    }

    private final void modifyWeek() {
        int i;
        List<WeekRepeat> weekList = getLongSitViewModel().getWeekList();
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
        deviceSetting.setPrayWeek(b);
        XLog.i(Integer.valueOf(b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(ActivityRemindMuslimBinding this_run, MuslimRemindActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            ViewKt.visible(this_run.e);
        } else {
            ViewKt.gone(this_run.e);
        }
        DeviceSetting deviceSetting = this$0.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setPrayRemindSwitch(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$5(MuslimRemindActivity this$0, WeekDayAdapter.Operation operation, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getLongSitViewModel().getWeekList().get(i).setCheck(!this$0.getLongSitViewModel().getWeekList().get(i).isCheck());
        ModeAdapter modeAdapter = this$0.adapter;
        if (modeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter = null;
        }
        modeAdapter.notifyDataSetChanged();
        this$0.modifyWeek();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDialog$lambda$7(int i, MuslimRemindActivity this$0, int i2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (i == 1) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setPrayStart(i2);
        } else {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setPrayEnd(i2);
        }
        MuslimViewModel longSitViewModel = this$0.getLongSitViewModel();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting4;
        }
        longSitViewModel.saveMuslimRemindNoCmd(deviceAddressNoClear, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void weekInit(int repeat) {
        MuslimViewModel longSitViewModel = getLongSitViewModel();
        longSitViewModel.getWeekList().clear();
        if ((repeat & 1) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_208), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_208), false));
        }
        if ((repeat & 2) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_202), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_202), false));
        }
        if ((repeat & 4) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_203), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_203), false));
        }
        if ((repeat & 8) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_204), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_204), false));
        }
        if ((repeat & 16) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_205), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_205), false));
        }
        if ((repeat & 32) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_206), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_206), false));
        }
        if ((repeat & 64) != 0) {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_207), true));
        } else {
            longSitViewModel.getWeekList().add(new WeekRepeat(GlobalKt.getString(R.string.qc_text_207), false));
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
        ActivityRemindMuslimBinding activityRemindMuslimBindingInflate = ActivityRemindMuslimBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityRemindMuslimBindingInflate, "inflate(...)");
        this.binding = activityRemindMuslimBindingInflate;
        if (activityRemindMuslimBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRemindMuslimBindingInflate = null;
        }
        ConstraintLayout root = activityRemindMuslimBindingInflate.getRoot();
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
        this.adapter = new ModeAdapter(this, getLongSitViewModel().getWeekList());
        MuslimViewModel longSitViewModel = getLongSitViewModel();
        longSitViewModel.getMuslimRemindSetting(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        LiveData<DeviceSetting> uiStatue = longSitViewModel.getUiStatue();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity$setupViews$1$1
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
                MuslimRemindActivity muslimRemindActivity = this.this$0;
                Intrinsics.checkNotNull(deviceSetting);
                muslimRemindActivity.deviceSetting = deviceSetting;
                ActivityRemindMuslimBinding activityRemindMuslimBinding = this.this$0.binding;
                if (activityRemindMuslimBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityRemindMuslimBinding = null;
                }
                MuslimRemindActivity muslimRemindActivity2 = this.this$0;
                if (deviceSetting.getPrayRemindSwitch()) {
                    ViewKt.visible(activityRemindMuslimBinding.e);
                } else {
                    ViewKt.gone(activityRemindMuslimBinding.e);
                }
                activityRemindMuslimBinding.i.setChecked(deviceSetting.getPrayRemindSwitch());
                activityRemindMuslimBinding.h.setRightText(DateUtil.dayMinToStr(deviceSetting.getPrayStart()));
                activityRemindMuslimBinding.g.setRightText(DateUtil.dayMinToStr(deviceSetting.getPrayEnd()));
                int prayDuring = deviceSetting.getPrayDuring();
                if (prayDuring == 60) {
                    activityRemindMuslimBinding.j.setChecked(true);
                } else if (prayDuring == 120) {
                    activityRemindMuslimBinding.k.setChecked(true);
                } else if (prayDuring == 180) {
                    activityRemindMuslimBinding.l.setChecked(true);
                }
                int prayWeek = deviceSetting.getPrayWeek();
                XLog.i(Integer.valueOf(prayWeek));
                muslimRemindActivity2.weekInit(prayWeek);
            }
        };
        uiStatue.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.s6.b1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MuslimRemindActivity.setupViews$lambda$1$lambda$0(function1, obj);
            }
        });
        ModeAdapter modeAdapter = this.adapter;
        ActivityRemindMuslimBinding activityRemindMuslimBinding = null;
        if (modeAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter = null;
        }
        modeAdapter.setSelectMode(WeekDayAdapter.SelectMode.MULTI_SELECT);
        final ActivityRemindMuslimBinding activityRemindMuslimBinding2 = this.binding;
        if (activityRemindMuslimBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityRemindMuslimBinding2 = null;
        }
        activityRemindMuslimBinding2.p.h.setText(getString(R.string.qc_muslim_3));
        activityRemindMuslimBinding2.p.g.setText(getString(R.string.qc_text_79));
        ViewKt.visible(activityRemindMuslimBinding2.p.g);
        activityRemindMuslimBinding2.q.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityRemindMuslimBinding2.q;
        ModeAdapter modeAdapter2 = this.adapter;
        if (modeAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter2 = null;
        }
        recyclerView.setAdapter(modeAdapter2);
        activityRemindMuslimBinding2.q.setNestedScrollingEnabled(false);
        activityRemindMuslimBinding2.i.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.s6.c1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                MuslimRemindActivity.setupViews$lambda$3$lambda$2(activityRemindMuslimBinding2, this, compoundButton, z);
            }
        });
        activityRemindMuslimBinding2.h.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity$setupViews$2$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                MuslimRemindActivity muslimRemindActivity = this.a;
                String string = muslimRemindActivity.getString(R.string.qc_text_39);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DeviceSetting deviceSetting = this.a.deviceSetting;
                if (deviceSetting == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting = null;
                }
                muslimRemindActivity.showTimeDialog(string, deviceSetting.getPrayStart(), 1);
            }
        });
        activityRemindMuslimBinding2.g.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity$setupViews$2$3
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                MuslimRemindActivity muslimRemindActivity = this.a;
                String string = muslimRemindActivity.getString(R.string.qc_text_40);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DeviceSetting deviceSetting = this.a.deviceSetting;
                if (deviceSetting == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting = null;
                }
                muslimRemindActivity.showTimeDialog(string, deviceSetting.getPrayEnd(), 2);
            }
        });
        activityRemindMuslimBinding2.f.setCheckedChangeListener(new ConstraintRadioGroup.OnCheckedChangeListener() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity$setupViews$2$4
            @Override // com.qcwireless.smart.ui.base.view.ConstraintRadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(@NotNull ConstraintRadioGroup group, @NotNull CompoundButton checkedButton) {
                Intrinsics.checkNotNullParameter(group, "group");
                Intrinsics.checkNotNullParameter(checkedButton, "checkedButton");
                int id = checkedButton.getId();
                DeviceSetting deviceSetting = null;
                if (id == R.id.rb_text1) {
                    DeviceSetting deviceSetting2 = this.a.deviceSetting;
                    if (deviceSetting2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    } else {
                        deviceSetting = deviceSetting2;
                    }
                    deviceSetting.setPrayDuring(60);
                    return;
                }
                if (id == R.id.rb_text2) {
                    DeviceSetting deviceSetting3 = this.a.deviceSetting;
                    if (deviceSetting3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    } else {
                        deviceSetting = deviceSetting3;
                    }
                    deviceSetting.setPrayDuring(120);
                    return;
                }
                if (id == R.id.rb_text3) {
                    DeviceSetting deviceSetting4 = this.a.deviceSetting;
                    if (deviceSetting4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    } else {
                        deviceSetting = deviceSetting4;
                    }
                    deviceSetting.setPrayDuring(180);
                }
            }
        });
        ModeAdapter modeAdapter3 = this.adapter;
        if (modeAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            modeAdapter3 = null;
        }
        modeAdapter3.setOnItemMultiSelectListener(new WeekDayAdapter.OnItemMultiSelectListener() { // from class: com.realsil.sdk.bbpro.s6.d1
            @Override // com.qcwireless.smart.ui.device.week.adapter.WeekDayAdapter.OnItemMultiSelectListener
            public final void onSelected(WeekDayAdapter.Operation operation, int i, boolean z) {
                MuslimRemindActivity.setupViews$lambda$5(this.a, operation, i, z);
            }
        });
        ActivityRemindMuslimBinding activityRemindMuslimBinding3 = this.binding;
        if (activityRemindMuslimBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityRemindMuslimBinding = activityRemindMuslimBinding3;
        }
        GlobalKt.setOnClickListener(new View[]{activityRemindMuslimBinding.p.g}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity.setupViews.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
            
                if (r7.getPrayWeek() == 128) goto L25;
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(@org.jetbrains.annotations.NotNull android.view.View r7) {
                /*
                    Method dump skipped, instruction units count: 217
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.muslim.MuslimRemindActivity.AnonymousClass4.invoke2(android.view.View):void");
            }
        });
    }

    public final void showTimeDialog(@NotNull String title, int time, final int type) {
        Intrinsics.checkNotNullParameter(title, "title");
        BottomTimeDialog.Builder builder = new BottomTimeDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_time_selector);
        BottomTimeDialog bottomTimeDialogCreate = builder.create();
        bottomTimeDialogCreate.setListener(new BottomTimeDialog.TimeListener() { // from class: com.realsil.sdk.bbpro.s6.e1
            @Override // com.qcwireless.smart.base.dialog.BottomTimeDialog.TimeListener
            public final void min(int i) {
                MuslimRemindActivity.showTimeDialog$lambda$7(type, this, i);
            }
        });
        bottomTimeDialogCreate.initData(this);
        bottomTimeDialogCreate.setTitle(title);
        bottomTimeDialogCreate.setCurrTime(time / 60, time % 60);
        bottomTimeDialogCreate.show();
    }
}
