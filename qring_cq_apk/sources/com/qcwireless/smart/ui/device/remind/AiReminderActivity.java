package com.qcwireless.smart.ui.device.remind;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.entity.AlarmEntity;
import com.oudmon.ble.base.communication.req.SetAlarmReq;
import com.oudmon.ble.base.util.ThreadUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomRemindDialog;
import com.qcwireless.smart.base.event.BluetoothEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityAiReminderBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.AlarmBean;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.recycleview.SwipeItemLayout;
import com.qcwireless.smart.ui.device.remind.AiReminderActivity;
import com.qcwireless.smart.ui.device.remind.adapter.AlarmListAdapter;
import com.qcwireless.smart.ui.device.remind.drink.DrinkActivity;
import com.qcwireless.smart.ui.device.remind.longsit.LongSitActivity;
import com.squareup.moshi.JsonAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JG\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/device/remind/AiReminderActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "position", "", "title", "h", "m", "week", "alarmIndex", "", "addFlag", "", "showTimeDialog", "(ILjava/lang/String;IIIIZ)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityAiReminderBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityAiReminderBinding;", "binding", "Lcom/qcwireless/smart/ui/device/remind/AiReminderViewModel;", "b", "Lkotlin/Lazy;", "getAiReminderViewModel", "()Lcom/qcwireless/smart/ui/device/remind/AiReminderViewModel;", "aiReminderViewModel", "Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter;", "c", "Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter;", "adapter", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "d", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "settingDevice", "MyAdapterListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAiReminderActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AiReminderActivity.kt\ncom/qcwireless/smart/ui/device/remind/AiReminderActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,320:1\n54#2,3:321\n99#3:324\n33#4:325\n85#4:326\n262#5,2:327\n262#5,2:329\n*S KotlinDebug\n*F\n+ 1 AiReminderActivity.kt\ncom/qcwireless/smart/ui/device/remind/AiReminderActivity\n*L\n49#1:321,3\n67#1:324\n67#1:325\n67#1:326\n68#1:327,2\n69#1:329,2\n*E\n"})
public final class AiReminderActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityAiReminderBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy aiReminderViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public AlarmListAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DeviceSetting settingDevice;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/device/remind/AiReminderActivity$MyAdapterListener;", "Lcom/qcwireless/smart/ui/device/remind/adapter/AlarmListAdapter$InitListener;", "(Lcom/qcwireless/smart/ui/device/remind/AiReminderActivity;)V", "onCheckChange", "", "position", "", "checked", "", "onDeleteItem", "onItemClickListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyAdapterListener implements AlarmListAdapter.InitListener {
        public MyAdapterListener() {
        }

        @Override // com.qcwireless.smart.ui.device.remind.adapter.AlarmListAdapter.InitListener
        public void onCheckChange(int position, boolean checked) {
            AlarmBean alarmBean = AiReminderActivity.this.getAiReminderViewModel().getAlarmList().get(position);
            UserConfig.Companion companion = UserConfig.INSTANCE;
            DeviceSetting deviceSetting = null;
            if (!companion.getInstance().getNewSleepProtocol()) {
                AiReminderActivity.this.getAiReminderViewModel().getAlarmList().get(position).setSwitch(checked);
                DeviceSetting deviceSetting2 = AiReminderActivity.this.settingDevice;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                    deviceSetting2 = null;
                }
                deviceSetting2.getAlarmList().set(position, alarmBean);
                AiReminderViewModel aiReminderViewModel = AiReminderActivity.this.getAiReminderViewModel();
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                DeviceSetting deviceSetting3 = AiReminderActivity.this.settingDevice;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                    deviceSetting3 = null;
                }
                aiReminderViewModel.saveReminder(deviceAddressNoClear, deviceSetting3);
                CommandHandle.getInstance().executeReqCmd(new SetAlarmReq(new AlarmEntity(position, checked, alarmBean.getTime() / 60, alarmBean.getTime() % 60, (byte) alarmBean.getWeek())), null);
                return;
            }
            AiReminderActivity.this.getAiReminderViewModel().getAlarmList().get(position).setSwitch(checked);
            DeviceSetting deviceSetting4 = AiReminderActivity.this.settingDevice;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting4 = null;
            }
            deviceSetting4.getAlarmList().set(position, alarmBean);
            AiReminderViewModel aiReminderViewModel2 = AiReminderActivity.this.getAiReminderViewModel();
            String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting5 = AiReminderActivity.this.settingDevice;
            if (deviceSetting5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting5 = null;
            }
            aiReminderViewModel2.saveReminder(deviceAddressNoClear2, deviceSetting5);
            AiReminderViewModel aiReminderViewModel3 = AiReminderActivity.this.getAiReminderViewModel();
            DeviceSetting deviceSetting6 = AiReminderActivity.this.settingDevice;
            if (deviceSetting6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
            } else {
                deviceSetting = deviceSetting6;
            }
            aiReminderViewModel3.execAlarm(deviceSetting);
        }

        @Override // com.qcwireless.smart.ui.device.remind.adapter.AlarmListAdapter.InitListener
        public void onDeleteItem(int position) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            AlarmListAdapter alarmListAdapter = null;
            if (companion.getInstance().getNewSleepProtocol()) {
                AlarmBean alarmBean = AiReminderActivity.this.getAiReminderViewModel().getAlarmList().get(position);
                AiReminderActivity.this.getAiReminderViewModel().getAlarmList().remove(position);
                DeviceSetting deviceSetting = AiReminderActivity.this.settingDevice;
                if (deviceSetting == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                    deviceSetting = null;
                }
                deviceSetting.getAlarmList().remove(position);
                XLog.i(alarmBean);
                AiReminderViewModel aiReminderViewModel = AiReminderActivity.this.getAiReminderViewModel();
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                DeviceSetting deviceSetting2 = AiReminderActivity.this.settingDevice;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                    deviceSetting2 = null;
                }
                aiReminderViewModel.saveReminder(deviceAddressNoClear, deviceSetting2);
                AiReminderViewModel aiReminderViewModel2 = AiReminderActivity.this.getAiReminderViewModel();
                DeviceSetting deviceSetting3 = AiReminderActivity.this.settingDevice;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                    deviceSetting3 = null;
                }
                aiReminderViewModel2.execAlarm(deviceSetting3);
            } else {
                String string = AiReminderActivity.this.getString(R.string.qc_muslim_29);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
            }
            AlarmListAdapter alarmListAdapter2 = AiReminderActivity.this.adapter;
            if (alarmListAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                alarmListAdapter = alarmListAdapter2;
            }
            alarmListAdapter.notifyDataSetChanged();
        }

        @Override // com.qcwireless.smart.ui.device.remind.adapter.AlarmListAdapter.InitListener
        public void onItemClickListener(int position) {
            AlarmBean alarmBean = AiReminderActivity.this.getAiReminderViewModel().getAlarmList().get(position);
            XLog.i(alarmBean);
            AiReminderActivity.this.showTimeDialog(alarmBean.getIndex(), alarmBean.getTitle(), alarmBean.getTime() / 60, alarmBean.getTime() % 60, alarmBean.getWeek(), alarmBean.getIndex(), false);
        }
    }

    public AiReminderActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.aiReminderViewModel = LazyKt.lazy(new Function0<AiReminderViewModel>() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.remind.AiReminderViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AiReminderViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(AiReminderViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AiReminderViewModel getAiReminderViewModel() {
        return (AiReminderViewModel) this.aiReminderViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTimeDialog(final int position, String title, int h, int m, int week, final int alarmIndex, final boolean addFlag) {
        BottomRemindDialog.Builder builder = new BottomRemindDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_remind_selector);
        BottomRemindDialog bottomRemindDialogCreate = builder.create();
        bottomRemindDialogCreate.setListener(new BottomRemindDialog.RemindDialogListener() { // from class: com.realsil.sdk.bbpro.y5.a
            @Override // com.qcwireless.smart.base.dialog.BottomRemindDialog.RemindDialogListener
            public final void time(int i, int i2, String str, int i3) {
                AiReminderActivity.showTimeDialog$lambda$2(addFlag, alarmIndex, this, position, i, i2, str, i3);
            }
        });
        bottomRemindDialogCreate.initData(this, week);
        bottomRemindDialogCreate.setTitle(title);
        bottomRemindDialogCreate.setCurrTime(h, m);
        bottomRemindDialogCreate.show();
        if (UserConfig.INSTANCE.getInstance().getNewSleepProtocol()) {
            return;
        }
        bottomRemindDialogCreate.setTitleGone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showTimeDialog$lambda$2(boolean z, int i, AiReminderActivity this$0, int i2, int i3, int i4, String str, int i5) {
        AlarmListAdapter alarmListAdapter;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (z) {
            try {
                XLog.i(Integer.valueOf(i));
                for (AlarmBean alarmBean : this$0.getAiReminderViewModel().getAlarmList()) {
                    if (alarmBean.getWeek() == i5 && alarmBean.getTime() == (i3 * 60) + i4) {
                        String string = this$0.getString(R.string.qc_text_362);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        GlobalKt.showToast$default(string, 0, 1, null);
                        return;
                    }
                }
                this$0.getAiReminderViewModel().getAlarmList().add(new AlarmBean(i, 480, "", true, 0, false));
                DeviceSetting deviceSetting = this$0.settingDevice;
                if (deviceSetting == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                    deviceSetting = null;
                }
                deviceSetting.getAlarmList().add(new AlarmBean(i, 480, "", true, 0, false));
                XLog.i(Integer.valueOf(this$0.getAiReminderViewModel().getAlarmList().size()));
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (!companion.getInstance().getSupportAlarm()) {
            XLog.i(Integer.valueOf(i));
            boolean z2 = this$0.getAiReminderViewModel().getAlarmList().get(i2).getSwitch();
            AlarmBean alarmBean2 = this$0.getAiReminderViewModel().getAlarmList().get(i2);
            Intrinsics.checkNotNull(str);
            alarmBean2.setTitle(str);
            this$0.getAiReminderViewModel().getAlarmList().get(i2).setWeek(i5);
            this$0.getAiReminderViewModel().getAlarmList().get(i2).setTime((i3 * 60) + i4);
            this$0.getAiReminderViewModel().getAlarmList().get(i2).setDefault(true);
            this$0.getAiReminderViewModel().getAlarmList().get(i2).setIndex(i2);
            DeviceSetting deviceSetting2 = this$0.settingDevice;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting2 = null;
            }
            deviceSetting2.getAlarmList().set(i2, this$0.getAiReminderViewModel().getAlarmList().get(i2));
            XLog.i(this$0.getAiReminderViewModel().getAlarmList());
            SetAlarmReq setAlarmReq = new SetAlarmReq(new AlarmEntity(i2, z2 ? 1 : 0, i3, i4, (byte) i5));
            AiReminderViewModel aiReminderViewModel = this$0.getAiReminderViewModel();
            String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting3 = this$0.settingDevice;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting3 = null;
            }
            aiReminderViewModel.saveReminder(deviceAddressNoClear, deviceSetting3);
            CommandHandle.getInstance().executeReqCmdNoCallback(setAlarmReq);
        } else {
            if (i > this$0.getAiReminderViewModel().getAlarmList().size()) {
                return;
            }
            AlarmBean alarmBean3 = this$0.getAiReminderViewModel().getAlarmList().get(i);
            Intrinsics.checkNotNull(str);
            alarmBean3.setTitle(str);
            this$0.getAiReminderViewModel().getAlarmList().get(i).setWeek(i5);
            this$0.getAiReminderViewModel().getAlarmList().get(i).setTime((i3 * 60) + i4);
            this$0.getAiReminderViewModel().getAlarmList().get(i).setDefault(true);
            this$0.getAiReminderViewModel().getAlarmList().get(i).setIndex(i);
            DeviceSetting deviceSetting4 = this$0.settingDevice;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting4 = null;
            }
            deviceSetting4.getAlarmList().set(i, this$0.getAiReminderViewModel().getAlarmList().get(i));
            XLog.i(this$0.getAiReminderViewModel().getAlarmList());
            AiReminderViewModel aiReminderViewModel2 = this$0.getAiReminderViewModel();
            String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting5 = this$0.settingDevice;
            if (deviceSetting5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting5 = null;
            }
            aiReminderViewModel2.saveReminder(deviceAddressNoClear2, deviceSetting5);
            AiReminderViewModel aiReminderViewModel3 = this$0.getAiReminderViewModel();
            DeviceSetting deviceSetting6 = this$0.settingDevice;
            if (deviceSetting6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("settingDevice");
                deviceSetting6 = null;
            }
            aiReminderViewModel3.execAlarm(deviceSetting6);
        }
        AlarmListAdapter alarmListAdapter2 = this$0.adapter;
        if (alarmListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            alarmListAdapter = null;
        } else {
            alarmListAdapter = alarmListAdapter2;
        }
        alarmListAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityAiReminderBinding activityAiReminderBindingInflate = ActivityAiReminderBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityAiReminderBindingInflate, "inflate(...)");
        this.binding = activityAiReminderBindingInflate;
        if (activityAiReminderBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiReminderBindingInflate = null;
        }
        ConstraintLayout root = activityAiReminderBindingInflate.getRoot();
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

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getAiReminderViewModel().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        showLoadingDialogTimeout(5000);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String deviceSupportList = companion.getInstance().getDeviceSupportList();
        XLog.i(deviceSupportList);
        ActivityAiReminderBinding activityAiReminderBinding = null;
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity$setupViews$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            DeviceFunctionSupport deviceFunctionSupport = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
            ActivityAiReminderBinding activityAiReminderBinding2 = this.binding;
            if (activityAiReminderBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAiReminderBinding2 = null;
            }
            QSettingItem qcDrink1 = activityAiReminderBinding2.d;
            Intrinsics.checkNotNullExpressionValue(qcDrink1, "qcDrink1");
            qcDrink1.setVisibility(deviceFunctionSupport != null && deviceFunctionSupport.getSupportDrink() ? 0 : 8);
            ActivityAiReminderBinding activityAiReminderBinding3 = this.binding;
            if (activityAiReminderBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAiReminderBinding3 = null;
            }
            QSettingItem qcLongSit1 = activityAiReminderBinding3.e;
            Intrinsics.checkNotNullExpressionValue(qcLongSit1, "qcLongSit1");
            qcLongSit1.setVisibility(deviceFunctionSupport != null && deviceFunctionSupport.getSupportLongSit() ? 0 : 8);
        }
        if (companion.getInstance().getSupportAlarm()) {
            ActivityAiReminderBinding activityAiReminderBinding4 = this.binding;
            if (activityAiReminderBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAiReminderBinding4 = null;
            }
            ViewKt.visible(activityAiReminderBinding4.b);
            ActivityAiReminderBinding activityAiReminderBinding5 = this.binding;
            if (activityAiReminderBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAiReminderBinding5 = null;
            }
            ViewKt.visible(activityAiReminderBinding5.g);
        } else {
            ActivityAiReminderBinding activityAiReminderBinding6 = this.binding;
            if (activityAiReminderBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAiReminderBinding6 = null;
            }
            ViewKt.gone(activityAiReminderBinding6.b);
            ActivityAiReminderBinding activityAiReminderBinding7 = this.binding;
            if (activityAiReminderBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityAiReminderBinding7 = null;
            }
            ViewKt.gone(activityAiReminderBinding7.g);
        }
        this.adapter = new AlarmListAdapter(this, getAiReminderViewModel().getAlarmList());
        ActivityAiReminderBinding activityAiReminderBinding8 = this.binding;
        if (activityAiReminderBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityAiReminderBinding8 = null;
        }
        activityAiReminderBinding8.h.h.setText(getString(R.string.qc_text_12));
        activityAiReminderBinding8.e.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity$setupViews$1$1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                AiReminderActivity aiReminderActivity = this.a;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(aiReminderActivity, (Class<?>) LongSitActivity.class);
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
                aiReminderActivity.startActivity(intent);
            }
        });
        activityAiReminderBinding8.d.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity$setupViews$1$2
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                AiReminderActivity aiReminderActivity = this.a;
                ArrayList<Pair> arrayList = new ArrayList();
                Intent intent = new Intent(aiReminderActivity, (Class<?>) DrinkActivity.class);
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
                aiReminderActivity.startActivity(intent);
            }
        });
        activityAiReminderBinding8.f.setLayoutManager(new LinearLayoutManager(this));
        RecyclerView recyclerView = activityAiReminderBinding8.f;
        AlarmListAdapter alarmListAdapter = this.adapter;
        if (alarmListAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            alarmListAdapter = null;
        }
        recyclerView.setAdapter(alarmListAdapter);
        if (companion.getInstance().getNewSleepProtocol()) {
            activityAiReminderBinding8.f.addOnItemTouchListener(new SwipeItemLayout.OnSwipeItemTouchListener(this));
        }
        AlarmListAdapter alarmListAdapter2 = this.adapter;
        if (alarmListAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            alarmListAdapter2 = null;
        }
        alarmListAdapter2.initListener(new MyAdapterListener());
        LiveData<DeviceSetting> uiState = getAiReminderViewModel().getUiState();
        final Function1<DeviceSetting, Unit> function1 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity.setupViews.2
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
                final AiReminderActivity aiReminderActivity = AiReminderActivity.this;
                ThreadUtils.postDelay(new ThreadUtils.TimeTask() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity.setupViews.2.1
                    @Override // com.oudmon.ble.base.util.ThreadUtils.TimeTask
                    public void task() {
                        aiReminderActivity.dismissLoadingDialog();
                    }
                }, 1000L);
                AiReminderActivity aiReminderActivity2 = AiReminderActivity.this;
                Intrinsics.checkNotNull(deviceSetting);
                aiReminderActivity2.settingDevice = deviceSetting;
                AiReminderActivity.this.getAiReminderViewModel().getAlarmList().clear();
                for (AlarmBean alarmBean : deviceSetting.getAlarmList()) {
                    if (alarmBean.getDefault()) {
                        AiReminderActivity.this.getAiReminderViewModel().getAlarmList().add(alarmBean);
                    }
                }
                AlarmListAdapter alarmListAdapter3 = AiReminderActivity.this.adapter;
                ActivityAiReminderBinding activityAiReminderBinding9 = null;
                if (alarmListAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    alarmListAdapter3 = null;
                }
                alarmListAdapter3.notifyDataSetChanged();
                ActivityAiReminderBinding activityAiReminderBinding10 = AiReminderActivity.this.binding;
                if (activityAiReminderBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityAiReminderBinding9 = activityAiReminderBinding10;
                }
                AiReminderActivity aiReminderActivity3 = AiReminderActivity.this;
                if (deviceSetting.getLongSitSwitch()) {
                    activityAiReminderBinding9.e.setRightText(aiReminderActivity3.getString(R.string.qc_text_22));
                } else {
                    activityAiReminderBinding9.e.setRightText(aiReminderActivity3.getString(R.string.qc_text_21));
                }
                if (deviceSetting.getDrinkSwitch()) {
                    activityAiReminderBinding9.d.setRightText(aiReminderActivity3.getString(R.string.qc_text_22));
                } else {
                    activityAiReminderBinding9.d.setRightText(aiReminderActivity3.getString(R.string.qc_text_21));
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.y5.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiReminderActivity.setupViews$lambda$1(function1, obj);
            }
        });
        ActivityAiReminderBinding activityAiReminderBinding9 = this.binding;
        if (activityAiReminderBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityAiReminderBinding = activityAiReminderBinding9;
        }
        GlobalKt.setOnClickListener(new View[]{activityAiReminderBinding.b}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderActivity.setupViews.3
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
                ActivityAiReminderBinding activityAiReminderBinding10 = AiReminderActivity.this.binding;
                if (activityAiReminderBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityAiReminderBinding10 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, activityAiReminderBinding10.b)) {
                    if (AiReminderActivity.this.getAiReminderViewModel().getAlarmList().size() < AiReminderActivity.this.getAiReminderViewModel().getMax()) {
                        DateUtil dateUtil = new DateUtil();
                        AiReminderActivity aiReminderActivity = AiReminderActivity.this;
                        aiReminderActivity.showTimeDialog(aiReminderActivity.getAiReminderViewModel().getAlarmList().size(), "", dateUtil.getHour(), dateUtil.getMinute(), 128, AiReminderActivity.this.getAiReminderViewModel().getAlarmList().size(), true);
                    } else {
                        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                        String string = AiReminderActivity.this.getString(R.string.qc_text_81);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(AiReminderActivity.this.getAiReminderViewModel().getMax())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        GlobalKt.showToast$default(str, 0, 1, null);
                    }
                }
            }
        });
    }
}
