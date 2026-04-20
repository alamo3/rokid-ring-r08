package com.qcwireless.smart.ui.device.more;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.baidu.location.BDLocation;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.req.BloodOxygenSettingReq;
import com.oudmon.ble.base.communication.req.BpSettingReq;
import com.oudmon.ble.base.communication.req.HeartRateSettingReq;
import com.oudmon.ble.base.communication.req.HrvSettingReq;
import com.oudmon.ble.base.communication.req.PressureSettingReq;
import com.oudmon.ble.base.communication.req.SugarLipidsSettingReq;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BloodOxygenSettingRsp;
import com.oudmon.ble.base.communication.rsp.BloodSugarLipidsSettingRsp;
import com.oudmon.ble.base.communication.rsp.BpSettingRsp;
import com.oudmon.ble.base.communication.rsp.HRVSettingRsp;
import com.oudmon.ble.base.communication.rsp.HeartRateSettingRsp;
import com.oudmon.ble.base.communication.rsp.PressureSettingRsp;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.BottomDeviceHeartRemindValueDialog;
import com.qcwireless.smart.base.dialog.HeartWarningDialog;
import com.qcwireless.smart.base.dialog.MuslimNotificationDialog;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityHelper;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityHealthyCheckBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.view.QSettingItem;
import com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem;
import com.qcwireless.smart.ui.device.more.HealthyCheckActivity;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0010\u0010\u0003J\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0003J\r\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0003J\u001d\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\bH\u0014¢\u0006\u0004\b\u001c\u0010\u0003R\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100¨\u00062"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/HealthyCheckActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "supportRealTimeHrRemind", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "", "showTooHighLow", "(ZLcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "readFromDevice", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "showHeartWarmingDialog", "setHeartWaringValue", "", "content", "title", "showCmdRemindDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "tooHigh", "showHeartRemindValueInterval", "(Z)V", "showHeartInterval", "onResume", "Lcom/qcwireless/smart/databinding/ActivityHealthyCheckBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityHealthyCheckBinding;", "binding", "Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel;", "b", "Lkotlin/Lazy;", "getMoreSettingVm", "()Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel;", "moreSettingVm", "c", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "", "d", "I", "heartWarming", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "e", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceFunctionSupport;", "support", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthyCheckActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyCheckActivity.kt\ncom/qcwireless/smart/ui/device/more/HealthyCheckActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,684:1\n54#2,3:685\n262#3,2:688\n*S KotlinDebug\n*F\n+ 1 HealthyCheckActivity.kt\ncom/qcwireless/smart/ui/device/more/HealthyCheckActivity\n*L\n49#1:685,3\n390#1:688,2\n*E\n"})
public final class HealthyCheckActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityHealthyCheckBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy moreSettingVm;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int heartWarming;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DeviceFunctionSupport support;

    public HealthyCheckActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.moreSettingVm = LazyKt.lazy(new Function0<MoreSettingViewModel>() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.device.more.MoreSettingViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MoreSettingViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MoreSettingViewModel.class), qualifier, b);
            }
        });
        this.heartWarming = BDLocation.TypeCoarseLocation;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MoreSettingViewModel getMoreSettingVm() {
        return (MoreSettingViewModel) this.moreSettingVm.getValue();
    }

    private final void readFromDevice() {
        CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.r
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.readFromDevice$lambda$26(this.a, (TimeFormatRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readFromDevice$lambda$26(HealthyCheckActivity this$0, final TimeFormatRsp timeFormatRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(timeFormatRsp);
        this$0.heartWarming = timeFormatRsp.l;
        if (timeFormatRsp.m > 0) {
            ThreadExtKt.ktxRunOnUi(this$0, new Function1<HealthyCheckActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$readFromDevice$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HealthyCheckActivity healthyCheckActivity) {
                    invoke2(healthyCheckActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull HealthyCheckActivity ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    boolean z = timeFormatRsp.m == 1;
                    ActivityHealthyCheckBinding activityHealthyCheckBinding = ktxRunOnUi.binding;
                    ActivityHealthyCheckBinding activityHealthyCheckBinding2 = null;
                    if (activityHealthyCheckBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding = null;
                    }
                    ViewKt.visible(activityHealthyCheckBinding.b);
                    ActivityHealthyCheckBinding activityHealthyCheckBinding3 = ktxRunOnUi.binding;
                    if (activityHealthyCheckBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding3 = null;
                    }
                    activityHealthyCheckBinding3.b.setChecked(z);
                    if (z) {
                        ActivityHealthyCheckBinding activityHealthyCheckBinding4 = ktxRunOnUi.binding;
                        if (activityHealthyCheckBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHealthyCheckBinding4 = null;
                        }
                        ViewKt.visible(activityHealthyCheckBinding4.c);
                    } else {
                        ActivityHealthyCheckBinding activityHealthyCheckBinding5 = ktxRunOnUi.binding;
                        if (activityHealthyCheckBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityHealthyCheckBinding5 = null;
                        }
                        ViewKt.gone(activityHealthyCheckBinding5.c);
                    }
                    ActivityHealthyCheckBinding activityHealthyCheckBinding6 = ktxRunOnUi.binding;
                    if (activityHealthyCheckBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHealthyCheckBinding2 = activityHealthyCheckBinding6;
                    }
                    activityHealthyCheckBinding2.c.setRightText(timeFormatRsp.l + "bpm");
                }
            });
        } else {
            ThreadExtKt.ktxRunOnUi(this$0, new Function1<HealthyCheckActivity, Unit>() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$readFromDevice$1$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(HealthyCheckActivity healthyCheckActivity) {
                    invoke2(healthyCheckActivity);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull HealthyCheckActivity ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    ActivityHealthyCheckBinding activityHealthyCheckBinding = ktxRunOnUi.binding;
                    ActivityHealthyCheckBinding activityHealthyCheckBinding2 = null;
                    if (activityHealthyCheckBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding = null;
                    }
                    ViewKt.gone(activityHealthyCheckBinding.b);
                    ActivityHealthyCheckBinding activityHealthyCheckBinding3 = ktxRunOnUi.binding;
                    if (activityHealthyCheckBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityHealthyCheckBinding2 = activityHealthyCheckBinding3;
                    }
                    ViewKt.gone(activityHealthyCheckBinding2.c);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$10(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
            if (activityHealthyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding = null;
            }
            QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.e;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemWithClickSystem.setChecked(deviceSetting2.getBpSwitch());
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setBpSwitch(z);
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting4);
        StartEndTimeEntity startEndTimeEntity = new StartEndTimeEntity(0, 0, 23, 59);
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        commandHandle.executeReqCmd(BpSettingReq.getWriteInstance(deviceSetting.getBpSwitch(), startEndTimeEntity, 60), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.t
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$10$lambda$9((BpSettingRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$10$lambda$9(BpSettingRsp bpSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$13(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.d("binding.qcSettingHeartNot->isPressed:" + compoundButton.isPressed() + "isCheck:" + z);
        if (compoundButton.isPressed()) {
            DeviceSetting deviceSetting = null;
            if (!BleOperateManager.getInstance().isConnected()) {
                ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
                if (activityHealthyCheckBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding = null;
                }
                QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.g;
                DeviceSetting deviceSetting2 = this$0.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting2 = null;
                }
                qSettingItemWithClickSystem.setChecked(deviceSetting2.getHrDetection());
                String string = this$0.getString(R.string.qc_text_75);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return;
            }
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setHrDetection(z);
            DeviceFunctionSupport deviceFunctionSupport = this$0.support;
            boolean supportRealTimeHr = deviceFunctionSupport != null ? deviceFunctionSupport.getSupportRealTimeHr() : false;
            if (z && supportRealTimeHr) {
                ActivityHealthyCheckBinding activityHealthyCheckBinding2 = this$0.binding;
                if (activityHealthyCheckBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding2 = null;
                }
                activityHealthyCheckBinding2.j.setChecked(false);
            }
            CommandHandle commandHandle = CommandHandle.getInstance();
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting4 = null;
            }
            int hrInterval = deviceSetting4.getHrInterval();
            DeviceSetting deviceSetting5 = this$0.deviceSetting;
            if (deviceSetting5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting5 = null;
            }
            int hrStart = deviceSetting5.getHrStart();
            DeviceSetting deviceSetting6 = this$0.deviceSetting;
            if (deviceSetting6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting6 = null;
            }
            int hrTooLow = deviceSetting6.getHrTooLow();
            DeviceSetting deviceSetting7 = this$0.deviceSetting;
            if (deviceSetting7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting7 = null;
            }
            commandHandle.executeReqCmd(HeartRateSettingReq.getWriteInstance(z, hrInterval, hrStart, hrTooLow, deviceSetting7.getHrTooHigh()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.c
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    HealthyCheckActivity.setupViews$lambda$19$lambda$13$lambda$12((HeartRateSettingRsp) baseRspCmd);
                }
            });
            DeviceSetting deviceSetting8 = this$0.deviceSetting;
            if (deviceSetting8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting8 = null;
            }
            deviceSetting8.setHrDetection(z);
            MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting9 = this$0.deviceSetting;
            if (deviceSetting9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting9;
            }
            moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$13$lambda$12(HeartRateSettingRsp heartRateSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$15(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.d("binding.qcSettingRealTimeHeart->isPressed:" + compoundButton.isPressed() + "isCheck:" + z);
        if (compoundButton.isPressed()) {
            DeviceSetting deviceSetting = null;
            if (BleOperateManager.getInstance().isConnected()) {
                if (z) {
                    String string = this$0.getString(R.string.qc_muslim_59);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String string2 = this$0.getString(R.string.qc_muslim_58);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    this$0.showCmdRemindDialog(string, string2);
                }
                CommandHandle commandHandle = CommandHandle.getInstance();
                DeviceSetting deviceSetting2 = this$0.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting2 = null;
                }
                int hrStart = deviceSetting2.getHrStart();
                DeviceSetting deviceSetting3 = this$0.deviceSetting;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting3 = null;
                }
                int hrTooLow = deviceSetting3.getHrTooLow();
                DeviceSetting deviceSetting4 = this$0.deviceSetting;
                if (deviceSetting4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting4 = null;
                }
                commandHandle.executeReqCmd(HeartRateSettingReq.getWriteInstance(z, 1, hrStart, hrTooLow, deviceSetting4.getHrTooHigh()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.a
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        HealthyCheckActivity.setupViews$lambda$19$lambda$15$lambda$14((HeartRateSettingRsp) baseRspCmd);
                    }
                });
                DeviceSetting deviceSetting5 = this$0.deviceSetting;
                if (deviceSetting5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting5 = null;
                }
                deviceSetting5.setHrDetection(z);
                DeviceSetting deviceSetting6 = this$0.deviceSetting;
                if (deviceSetting6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting6 = null;
                }
                deviceSetting6.setHrInterval(1);
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getHeartRateInterval()) {
                    ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
                    if (activityHealthyCheckBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding = null;
                    }
                    ViewKt.visible(activityHealthyCheckBinding.f);
                    ActivityHealthyCheckBinding activityHealthyCheckBinding2 = this$0.binding;
                    if (activityHealthyCheckBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding2 = null;
                    }
                    activityHealthyCheckBinding2.f.setRightText(this$0.getString(R.string.qc_text_21));
                    ActivityHealthyCheckBinding activityHealthyCheckBinding3 = this$0.binding;
                    if (activityHealthyCheckBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding3 = null;
                    }
                    ViewKt.gone(activityHealthyCheckBinding3.g);
                } else {
                    ActivityHealthyCheckBinding activityHealthyCheckBinding4 = this$0.binding;
                    if (activityHealthyCheckBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding4 = null;
                    }
                    ViewKt.visible(activityHealthyCheckBinding4.g);
                    ActivityHealthyCheckBinding activityHealthyCheckBinding5 = this$0.binding;
                    if (activityHealthyCheckBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding5 = null;
                    }
                    activityHealthyCheckBinding5.g.setChecked(false);
                    ActivityHealthyCheckBinding activityHealthyCheckBinding6 = this$0.binding;
                    if (activityHealthyCheckBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding6 = null;
                    }
                    ViewKt.gone(activityHealthyCheckBinding6.f);
                }
                MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                DeviceSetting deviceSetting7 = this$0.deviceSetting;
                if (deviceSetting7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting7 = null;
                }
                moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting7);
            } else {
                ActivityHealthyCheckBinding activityHealthyCheckBinding7 = this$0.binding;
                if (activityHealthyCheckBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding7 = null;
                }
                QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding7.j;
                DeviceSetting deviceSetting8 = this$0.deviceSetting;
                if (deviceSetting8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting8 = null;
                }
                qSettingItemWithClickSystem.setChecked(deviceSetting8.getHrDetection());
                String string3 = this$0.getString(R.string.qc_text_75);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                GlobalKt.showToast$default(string3, 0, 1, null);
            }
            DeviceFunctionSupport deviceFunctionSupport = this$0.support;
            boolean supportRealTimeHrRemind = deviceFunctionSupport != null ? deviceFunctionSupport.getSupportRealTimeHrRemind() : false;
            DeviceSetting deviceSetting9 = this$0.deviceSetting;
            if (deviceSetting9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting9;
            }
            this$0.showTooHighLow(supportRealTimeHrRemind, deviceSetting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$15$lambda$14(HeartRateSettingRsp heartRateSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$17(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
            if (activityHealthyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding = null;
            }
            QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.i;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemWithClickSystem.setChecked(deviceSetting2.getPressureDetection());
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setPressureDetection(z);
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting4);
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        commandHandle.executeReqCmd(PressureSettingReq.getWriteInstance(deviceSetting.getPressureDetection()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.b
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$17$lambda$16((PressureSettingRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$17$lambda$16(PressureSettingRsp pressureSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$18(HealthyCheckActivity this$0, ActivityHealthyCheckBinding this_run, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        if (compoundButton.isPressed()) {
            DeviceSetting deviceSetting = null;
            if (!BleOperateManager.getInstance().isConnected()) {
                ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
                if (activityHealthyCheckBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding = null;
                }
                QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.b;
                DeviceSetting deviceSetting2 = this$0.deviceSetting;
                if (deviceSetting2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    deviceSetting2 = null;
                }
                qSettingItemWithClickSystem.setChecked(deviceSetting2.getOpen() == 1);
                String string = this$0.getString(R.string.qc_text_75);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                GlobalKt.showToast$default(string, 0, 1, null);
                return;
            }
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setOpen(z ? 1 : 2);
            QSettingItem qcMoreHeartWarmingUp = this_run.c;
            Intrinsics.checkNotNullExpressionValue(qcMoreHeartWarmingUp, "qcMoreHeartWarmingUp");
            qcMoreHeartWarmingUp.setVisibility(z ? 0 : 8);
            MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting4;
            }
            moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting);
            this$0.setHeartWaringValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$2(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (BleOperateManager.getInstance().isConnected()) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setHrDetection(z);
            MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            } else {
                deviceSetting = deviceSetting3;
            }
            moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting);
            return;
        }
        ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
        if (activityHealthyCheckBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding = null;
        }
        QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.f;
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        qSettingItemWithClickSystem.setChecked(deviceSetting4.getHrDetection());
        String string = this$0.getString(R.string.qc_text_75);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$4(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
            if (activityHealthyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding = null;
            }
            QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.k;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemWithClickSystem.setChecked(deviceSetting2.getTempDetection());
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setTempDetection(z);
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting4);
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        commandHandle.executeReqCmd(SugarLipidsSettingReq.getWriteInstance((byte) 3, deviceSetting.getTempDetection(), 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.s
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$4$lambda$3((BloodSugarLipidsSettingRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$4$lambda$3(BloodSugarLipidsSettingRsp bloodSugarLipidsSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$6(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
            if (activityHealthyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding = null;
            }
            QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.d;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemWithClickSystem.setChecked(deviceSetting2.getBo2Detection());
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setBo2Detection(z);
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting4);
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        commandHandle.executeReqCmd(BloodOxygenSettingReq.getWriteInstance(deviceSetting.getBo2Detection()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.x
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$6$lambda$5((BloodOxygenSettingRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$6$lambda$5(BloodOxygenSettingRsp bloodOxygenSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$8(HealthyCheckActivity this$0, CompoundButton compoundButton, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (!BleOperateManager.getInstance().isConnected()) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
            if (activityHealthyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding = null;
            }
            QSettingItemWithClickSystem qSettingItemWithClickSystem = activityHealthyCheckBinding.h;
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            qSettingItemWithClickSystem.setChecked(deviceSetting2.getHrvEnable());
            String string = this$0.getString(R.string.qc_text_75);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
            return;
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setHrvEnable(z);
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting4);
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        commandHandle.executeReqCmd(new HrvSettingReq(deviceSetting.getHrvEnable()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.l
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$8$lambda$7((HRVSettingRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$19$lambda$8$lambda$7(HRVSettingRsp hRVSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCmdRemindDialog$lambda$20(FragmentActivity activity, MuslimNotificationDialog dialog) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(dialog, "$dialog");
        if (activity.isFinishing() || activity.getSupportFragmentManager().isStateSaved()) {
            return;
        }
        dialog.show(activity.getSupportFragmentManager(), "cmd_remind_notification");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHeartInterval$lambda$25(HealthyCheckActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        XLog.i(Integer.valueOf(Integer.parseInt(str)));
        int i = Integer.parseInt(str);
        if (i <= 20) {
            String string = this$0.getString(R.string.qc_muslim_59);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = this$0.getString(R.string.qc_muslim_58);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this$0.showCmdRemindDialog(string, string2);
        }
        DeviceFunctionSupport deviceFunctionSupport = this$0.support;
        boolean supportRealTimeHr = deviceFunctionSupport != null ? deviceFunctionSupport.getSupportRealTimeHr() : false;
        boolean z = i != 99;
        DeviceSetting deviceSetting = null;
        if (z) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setHrDetection(true);
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setHrInterval(i);
            ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
            if (activityHealthyCheckBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding = null;
            }
            activityHealthyCheckBinding.f.setRightText(str + this$0.getString(R.string.qc_text_8087));
            if (supportRealTimeHr) {
                ActivityHealthyCheckBinding activityHealthyCheckBinding2 = this$0.binding;
                if (activityHealthyCheckBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding2 = null;
                }
                activityHealthyCheckBinding2.j.setChecked(false);
            }
        } else {
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting4 = null;
            }
            deviceSetting4.setHrDetection(false);
            ActivityHealthyCheckBinding activityHealthyCheckBinding3 = this$0.binding;
            if (activityHealthyCheckBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding3 = null;
            }
            activityHealthyCheckBinding3.f.setRightText(this$0.getString(R.string.qc_text_21));
            i = 5;
        }
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        int hrStart = deviceSetting5.getHrStart();
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting6 = null;
        }
        int hrTooLow = deviceSetting6.getHrTooLow();
        DeviceSetting deviceSetting7 = this$0.deviceSetting;
        if (deviceSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting7 = null;
        }
        commandHandle.executeReqCmd(HeartRateSettingReq.getWriteInstance(z, i, hrStart, hrTooLow, deviceSetting7.getHrTooHigh()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.u
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.showHeartInterval$lambda$25$lambda$24((HeartRateSettingRsp) baseRspCmd);
            }
        });
        DeviceSetting deviceSetting8 = this$0.deviceSetting;
        if (deviceSetting8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting8 = null;
        }
        deviceSetting8.setHrDetection(z);
        DeviceSetting deviceSetting9 = this$0.deviceSetting;
        if (deviceSetting9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting9 = null;
        }
        deviceSetting9.setHrInterval(i);
        DeviceFunctionSupport deviceFunctionSupport2 = this$0.support;
        boolean supportRealTimeHrRemind = deviceFunctionSupport2 != null ? deviceFunctionSupport2.getSupportRealTimeHrRemind() : false;
        DeviceSetting deviceSetting10 = this$0.deviceSetting;
        if (deviceSetting10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting10 = null;
        }
        this$0.showTooHighLow(supportRealTimeHrRemind, deviceSetting10);
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting11 = this$0.deviceSetting;
        if (deviceSetting11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting11;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHeartInterval$lambda$25$lambda$24(HeartRateSettingRsp heartRateSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHeartRemindValueInterval$lambda$22(boolean z, HealthyCheckActivity this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        XLog.i(Integer.valueOf(Integer.parseInt(str)));
        int i = Integer.parseInt(str);
        DeviceSetting deviceSetting = null;
        if (z) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setHrTooHigh(i);
            if (i == 0) {
                ActivityHealthyCheckBinding activityHealthyCheckBinding = this$0.binding;
                if (activityHealthyCheckBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding = null;
                }
                activityHealthyCheckBinding.l.setRightText(this$0.getString(R.string.qc_text_21));
            } else {
                ActivityHealthyCheckBinding activityHealthyCheckBinding2 = this$0.binding;
                if (activityHealthyCheckBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding2 = null;
                }
                activityHealthyCheckBinding2.l.setRightText(i + this$0.getString(R.string.qc_text_89));
            }
        } else {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setHrTooLow(i);
            if (i == 0) {
                ActivityHealthyCheckBinding activityHealthyCheckBinding3 = this$0.binding;
                if (activityHealthyCheckBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding3 = null;
                }
                activityHealthyCheckBinding3.m.setRightText(this$0.getString(R.string.qc_text_21));
            } else {
                ActivityHealthyCheckBinding activityHealthyCheckBinding4 = this$0.binding;
                if (activityHealthyCheckBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityHealthyCheckBinding4 = null;
                }
                activityHealthyCheckBinding4.m.setRightText(i + this$0.getString(R.string.qc_text_89));
            }
        }
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSetting4.setHrDetection(true);
        CommandHandle commandHandle = CommandHandle.getInstance();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        int hrInterval = deviceSetting5.getHrInterval();
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting6 = null;
        }
        int hrStart = deviceSetting6.getHrStart();
        DeviceSetting deviceSetting7 = this$0.deviceSetting;
        if (deviceSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting7 = null;
        }
        int hrTooLow = deviceSetting7.getHrTooLow();
        DeviceSetting deviceSetting8 = this$0.deviceSetting;
        if (deviceSetting8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting8 = null;
        }
        commandHandle.executeReqCmd(HeartRateSettingReq.getWriteInstance(true, hrInterval, hrStart, hrTooLow, deviceSetting8.getHrTooHigh()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.r5.w
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HealthyCheckActivity.showHeartRemindValueInterval$lambda$22$lambda$21((HeartRateSettingRsp) baseRspCmd);
            }
        });
        MoreSettingViewModel moreSettingVm = this$0.getMoreSettingVm();
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        DeviceSetting deviceSetting9 = this$0.deviceSetting;
        if (deviceSetting9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting9;
        }
        moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHeartRemindValueInterval$lambda$22$lambda$21(HeartRateSettingRsp heartRateSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTooHighLow(boolean supportRealTimeHrRemind, DeviceSetting setting) {
        ActivityHealthyCheckBinding activityHealthyCheckBinding = null;
        if (!supportRealTimeHrRemind) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding2 = this.binding;
            if (activityHealthyCheckBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding2 = null;
            }
            ViewKt.gone(activityHealthyCheckBinding2.m);
            ActivityHealthyCheckBinding activityHealthyCheckBinding3 = this.binding;
            if (activityHealthyCheckBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHealthyCheckBinding = activityHealthyCheckBinding3;
            }
            ViewKt.gone(activityHealthyCheckBinding.l);
            return;
        }
        ActivityHealthyCheckBinding activityHealthyCheckBinding4 = this.binding;
        if (activityHealthyCheckBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding4 = null;
        }
        ViewKt.visible(activityHealthyCheckBinding4.m);
        ActivityHealthyCheckBinding activityHealthyCheckBinding5 = this.binding;
        if (activityHealthyCheckBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding5 = null;
        }
        ViewKt.visible(activityHealthyCheckBinding5.l);
        if (setting.getHrTooLow() == 0) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding6 = this.binding;
            if (activityHealthyCheckBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding6 = null;
            }
            activityHealthyCheckBinding6.m.setRightText(getString(R.string.qc_text_21));
        } else {
            ActivityHealthyCheckBinding activityHealthyCheckBinding7 = this.binding;
            if (activityHealthyCheckBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityHealthyCheckBinding7 = null;
            }
            activityHealthyCheckBinding7.m.setRightText(setting.getHrTooLow() + getString(R.string.qc_text_89));
        }
        if (setting.getHrTooHigh() == 0) {
            ActivityHealthyCheckBinding activityHealthyCheckBinding8 = this.binding;
            if (activityHealthyCheckBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityHealthyCheckBinding = activityHealthyCheckBinding8;
            }
            activityHealthyCheckBinding.l.setRightText(getString(R.string.qc_text_21));
            return;
        }
        ActivityHealthyCheckBinding activityHealthyCheckBinding9 = this.binding;
        if (activityHealthyCheckBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHealthyCheckBinding = activityHealthyCheckBinding9;
        }
        activityHealthyCheckBinding.l.setRightText(setting.getHrTooHigh() + getString(R.string.qc_text_89));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityHealthyCheckBinding activityHealthyCheckBindingInflate = ActivityHealthyCheckBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityHealthyCheckBindingInflate, "inflate(...)");
        this.binding = activityHealthyCheckBindingInflate;
        if (activityHealthyCheckBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBindingInflate = null;
        }
        ConstraintLayout root = activityHealthyCheckBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        readFromDevice();
    }

    public final void setHeartWaringValue() {
        MoreSettingViewModel moreSettingVm = getMoreSettingVm();
        DeviceSetting deviceSetting = this.deviceSetting;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        moreSettingVm.queryUserAndSaveToCmd(deviceSetting, this.heartWarming);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        MutableLiveData<Boolean> saveHeartWaringLD = getMoreSettingVm().getSaveHeartWaringLD();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity.setupViews.1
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
                HealthyCheckActivity.this.dismissLoadingDialog();
            }
        };
        saveHeartWaringLD.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r5.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyCheckActivity.setupViews$lambda$0(function1, obj);
            }
        });
        getMoreSettingVm().initData(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        LiveData<DeviceSetting> uiDeviceState = getMoreSettingVm().getUiDeviceState();
        final Function1<DeviceSetting, Unit> function12 = new Function1<DeviceSetting, Unit>() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity.setupViews.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSetting deviceSetting) {
                invoke2(deviceSetting);
                return Unit.a;
            }

            /* JADX WARN: Removed duplicated region for block: B:121:0x030f  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x0249  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(com.qcwireless.smart.ui.base.bean.device.DeviceSetting r35) {
                /*
                    Method dump skipped, instruction units count: 979
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.more.HealthyCheckActivity.AnonymousClass2.invoke2(com.qcwireless.smart.ui.base.bean.device.DeviceSetting):void");
            }
        };
        uiDeviceState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.r5.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                HealthyCheckActivity.setupViews$lambda$1(function12, obj);
            }
        });
        final ActivityHealthyCheckBinding activityHealthyCheckBinding = this.binding;
        ActivityHealthyCheckBinding activityHealthyCheckBinding2 = null;
        if (activityHealthyCheckBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding = null;
        }
        activityHealthyCheckBinding.n.h.setText(getString(R.string.qc_text_6666014));
        activityHealthyCheckBinding.f.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$setupViews$3$1
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                this.a.showHeartInterval();
            }
        });
        activityHealthyCheckBinding.f.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$2(this.a, compoundButton, z);
            }
        });
        activityHealthyCheckBinding.k.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$4(this.a, compoundButton, z);
            }
        });
        ActivityHealthyCheckBinding activityHealthyCheckBinding3 = this.binding;
        if (activityHealthyCheckBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding3 = null;
        }
        activityHealthyCheckBinding3.d.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$6(this.a, compoundButton, z);
            }
        });
        ActivityHealthyCheckBinding activityHealthyCheckBinding4 = this.binding;
        if (activityHealthyCheckBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding4 = null;
        }
        activityHealthyCheckBinding4.h.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.j
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$8(this.a, compoundButton, z);
            }
        });
        ActivityHealthyCheckBinding activityHealthyCheckBinding5 = this.binding;
        if (activityHealthyCheckBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding5 = null;
        }
        activityHealthyCheckBinding5.e.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.k
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$10(this.a, compoundButton, z);
            }
        });
        ActivityHealthyCheckBinding activityHealthyCheckBinding6 = this.binding;
        if (activityHealthyCheckBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding6 = null;
        }
        activityHealthyCheckBinding6.g.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.m
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$13(this.a, compoundButton, z);
            }
        });
        ActivityHealthyCheckBinding activityHealthyCheckBinding7 = this.binding;
        if (activityHealthyCheckBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityHealthyCheckBinding7 = null;
        }
        activityHealthyCheckBinding7.j.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.n
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$15(this.a, compoundButton, z);
            }
        });
        ActivityHealthyCheckBinding activityHealthyCheckBinding8 = this.binding;
        if (activityHealthyCheckBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityHealthyCheckBinding2 = activityHealthyCheckBinding8;
        }
        activityHealthyCheckBinding2.i.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.o
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$17(this.a, compoundButton, z);
            }
        });
        activityHealthyCheckBinding.c.setmOnLSettingItemClick(new QSettingItem.OnLSettingItemClick() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$setupViews$3$10
            @Override // com.qcwireless.smart.ui.base.view.QSettingItem.OnLSettingItemClick
            public void click(int id, boolean isChecked) {
                this.a.showHeartWarmingDialog();
            }
        });
        activityHealthyCheckBinding.b.setQSettingItemCheckListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.realsil.sdk.bbpro.r5.e
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                HealthyCheckActivity.setupViews$lambda$19$lambda$18(this.a, activityHealthyCheckBinding, compoundButton, z);
            }
        });
        activityHealthyCheckBinding.m.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$setupViews$3$12
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                this.a.showHeartRemindValueInterval(false);
            }
        });
        activityHealthyCheckBinding.l.setmOnLSettingItemWithClick(new QSettingItemWithClickSystem.OnLSettingItemWithClickSystem() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity$setupViews$3$13
            @Override // com.qcwireless.smart.ui.base.view.QSettingItemWithClickSystem.OnLSettingItemWithClickSystem
            public void click(int id, boolean isChecked) {
                this.a.showHeartRemindValueInterval(true);
            }
        });
    }

    public final void showCmdRemindDialog(@NotNull String content, @NotNull String title) {
        View decorView;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(title, "title");
        MuslimNotificationDialog.Builder builder = new MuslimNotificationDialog.Builder();
        String string = getString(R.string.qc_muslim_13);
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
                decorView.post(new Runnable() { // from class: com.realsil.sdk.bbpro.r5.q
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyCheckActivity.showCmdRemindDialog$lambda$20(fragmentActivity, muslimNotificationDialogBuild);
                    }
                });
            }
        } else {
            muslimNotificationDialogBuild.show(fragmentActivity.getSupportFragmentManager(), "cmd_remind_notification");
        }
        muslimNotificationDialogBuild.setOnConfirmListener(new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity.showCmdRemindDialog.2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showHeartInterval() {
        /*
            r5 = this;
            com.qcwireless.smart.base.dialog.BottomDeviceHeartDialog$Builder r0 = new com.qcwireless.smart.base.dialog.BottomDeviceHeartDialog$Builder
            android.app.Activity r1 = r5.getActivity()
            r0.<init>(r1)
            int r1 = com.qcwireless.smart.R.layout.layout_dialog_heart_interval
            r0.setContentView(r1)
            com.qcwireless.smart.base.dialog.BottomDeviceHeartDialog r0 = r0.create()
            com.realsil.sdk.bbpro.r5.v r1 = new com.realsil.sdk.bbpro.r5.v
            r1.<init>()
            r0.setListener(r1)
            com.qcwireless.smart.ui.base.bean.device.DeviceSetting r1 = r5.deviceSetting
            r2 = 0
            java.lang.String r3 = "deviceSetting"
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L25:
            int r1 = r1.getHrStart()
            r0.setMinStart(r1)
            r0.initData(r5)
            com.qcwireless.smart.ui.base.bean.device.DeviceSetting r1 = r5.deviceSetting
            if (r1 != 0) goto L37
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L37:
            int r1 = r1.getHrInterval()
            r4 = 99
            if (r1 == r4) goto L8d
            com.qcwireless.smart.ui.base.bean.device.DeviceSetting r1 = r5.deviceSetting
            if (r1 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L47:
            boolean r1 = r1.getHrDetection()
            if (r1 != 0) goto L4e
            goto L8d
        L4e:
            com.qcwireless.smart.ui.base.bean.device.DeviceSetting r1 = r5.deviceSetting
            if (r1 != 0) goto L56
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = r2
        L56:
            int r1 = r1.getHrInterval()
            r4 = 1
            if (r1 != r4) goto L67
            int r1 = com.qcwireless.smart.R.string.qc_text_6666063
            java.lang.String r1 = r5.getString(r1)
            r0.setCurrItemText(r1)
            goto L96
        L67:
            com.qcwireless.smart.ui.base.bean.device.DeviceSetting r1 = r5.deviceSetting
            if (r1 != 0) goto L6f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L70
        L6f:
            r2 = r1
        L70:
            int r1 = r2.getHrInterval()
            int r2 = com.qcwireless.smart.R.string.qc_text_8087
            java.lang.String r2 = r5.getString(r2)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            r0.setCurrItemText(r1)
            goto L96
        L8d:
            int r1 = com.qcwireless.smart.R.string.qc_text_6666063
            java.lang.String r1 = r5.getString(r1)
            r0.setCurrItemText(r1)
        L96:
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.device.more.HealthyCheckActivity.showHeartInterval():void");
    }

    public final void showHeartRemindValueInterval(final boolean tooHigh) {
        BottomDeviceHeartRemindValueDialog.Builder builder = new BottomDeviceHeartRemindValueDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_heart_interval);
        builder.setTooHigh(tooHigh);
        BottomDeviceHeartRemindValueDialog bottomDeviceHeartRemindValueDialogCreate = builder.create();
        bottomDeviceHeartRemindValueDialogCreate.setListener(new BottomDeviceHeartRemindValueDialog.SelectSecondListener() { // from class: com.realsil.sdk.bbpro.r5.p
            @Override // com.qcwireless.smart.base.dialog.BottomDeviceHeartRemindValueDialog.SelectSecondListener
            public final void showSecond(String str) {
                HealthyCheckActivity.showHeartRemindValueInterval$lambda$22(tooHigh, this, str);
            }
        });
        bottomDeviceHeartRemindValueDialogCreate.initData(this);
        DeviceSetting deviceSetting = null;
        if (tooHigh) {
            DeviceSetting deviceSetting2 = this.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            if (deviceSetting2.getHrTooHigh() == 0) {
                bottomDeviceHeartRemindValueDialogCreate.setCurrItemText(getString(R.string.qc_text_6666063));
            } else {
                DeviceSetting deviceSetting3 = this.deviceSetting;
                if (deviceSetting3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting = deviceSetting3;
                }
                bottomDeviceHeartRemindValueDialogCreate.setCurrItemText(deviceSetting.getHrTooHigh() + getString(R.string.qc_text_89));
            }
        } else {
            DeviceSetting deviceSetting4 = this.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting4 = null;
            }
            if (deviceSetting4.getHrTooLow() == 0) {
                bottomDeviceHeartRemindValueDialogCreate.setCurrItemText(getString(R.string.qc_text_6666063));
            } else {
                DeviceSetting deviceSetting5 = this.deviceSetting;
                if (deviceSetting5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                } else {
                    deviceSetting = deviceSetting5;
                }
                bottomDeviceHeartRemindValueDialogCreate.setCurrItemText(deviceSetting.getHrTooLow() + getString(R.string.qc_text_89));
            }
        }
        bottomDeviceHeartRemindValueDialogCreate.show();
    }

    public final void showHeartWarmingDialog() {
        ArrayList arrayList = new ArrayList();
        int i = 60;
        for (int i2 = 60; i2 < 201; i2++) {
            if (this.heartWarming == i2) {
                i = i2 - 60;
            }
            arrayList.add(Integer.valueOf(i2));
        }
        HeartWarningDialog.Builder builder = new HeartWarningDialog.Builder(getActivity());
        builder.setContentView(R.layout.layout_dialog_heart_warning);
        HeartWarningDialog heartWarningDialogCreate = builder.create();
        heartWarningDialogCreate.setListener(new HeartWarningDialog.SelectTimeListener() { // from class: com.qcwireless.smart.ui.device.more.HealthyCheckActivity.showHeartWarmingDialog.1
            @Override // com.qcwireless.smart.base.dialog.HeartWarningDialog.SelectTimeListener
            @SuppressLint({"SetTextI18n"})
            public void onSelect(@Nullable Integer value, int index) {
                DeviceSetting deviceSetting = null;
                if (!BleOperateManager.getInstance().isConnected()) {
                    String string = HealthyCheckActivity.this.getString(R.string.qc_text_75);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                    return;
                }
                if (value != null) {
                    HealthyCheckActivity.this.heartWarming = value.intValue();
                    ActivityHealthyCheckBinding activityHealthyCheckBinding = HealthyCheckActivity.this.binding;
                    if (activityHealthyCheckBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityHealthyCheckBinding = null;
                    }
                    activityHealthyCheckBinding.c.setRightText(value + HealthyCheckActivity.this.getString(R.string.qc_text_89));
                    DeviceSetting deviceSetting2 = HealthyCheckActivity.this.deviceSetting;
                    if (deviceSetting2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting2 = null;
                    }
                    deviceSetting2.setWarmingHeart(HealthyCheckActivity.this.heartWarming);
                    MoreSettingViewModel moreSettingVm = HealthyCheckActivity.this.getMoreSettingVm();
                    String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                    DeviceSetting deviceSetting3 = HealthyCheckActivity.this.deviceSetting;
                    if (deviceSetting3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    } else {
                        deviceSetting = deviceSetting3;
                    }
                    moreSettingVm.saveReminder(deviceAddressNoClear, deviceSetting);
                    HealthyCheckActivity.this.setHeartWaringValue();
                }
            }
        });
        heartWarningDialogCreate.initData(this, arrayList);
        heartWarningDialogCreate.setCurr(i);
        heartWarningDialogCreate.show();
    }
}
