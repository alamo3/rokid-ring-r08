package com.qcwireless.smart.ui.base.watch;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.req.BindAncsReq;
import com.oudmon.ble.base.communication.req.BloodOxygenSettingReq;
import com.oudmon.ble.base.communication.req.BpSettingReq;
import com.oudmon.ble.base.communication.req.DegreeSwitchReq;
import com.oudmon.ble.base.communication.req.DeviceSupportReq;
import com.oudmon.ble.base.communication.req.DndReq;
import com.oudmon.ble.base.communication.req.HeartRateSettingReq;
import com.oudmon.ble.base.communication.req.HrvSettingReq;
import com.oudmon.ble.base.communication.req.PalmScreenReq;
import com.oudmon.ble.base.communication.req.PressureSettingReq;
import com.oudmon.ble.base.communication.req.SetMessagePushReq;
import com.oudmon.ble.base.communication.req.SetTimeReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.req.SugarLipidsSettingReq;
import com.oudmon.ble.base.communication.req.TargetSettingReq;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.oudmon.ble.base.communication.rsp.BloodOxygenSettingRsp;
import com.oudmon.ble.base.communication.rsp.BloodSugarLipidsSettingRsp;
import com.oudmon.ble.base.communication.rsp.BpSettingRsp;
import com.oudmon.ble.base.communication.rsp.DegreeSwitchRsp;
import com.oudmon.ble.base.communication.rsp.DeviceSupportFunctionRsp;
import com.oudmon.ble.base.communication.rsp.DndRsp;
import com.oudmon.ble.base.communication.rsp.HRVSettingRsp;
import com.oudmon.ble.base.communication.rsp.HeartRateSettingRsp;
import com.oudmon.ble.base.communication.rsp.PalmScreenRsp;
import com.oudmon.ble.base.communication.rsp.PressureSettingRsp;
import com.oudmon.ble.base.communication.rsp.ReadMessagePushRsp;
import com.oudmon.ble.base.communication.rsp.SetTimeRsp;
import com.oudmon.ble.base.communication.rsp.TargetSettingRsp;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.oudmon.ble.base.communication.rsp.TouchControlResp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.BatteryLowEvent;
import com.qcwireless.smart.base.event.BluetoothInitDeviceEvent;
import com.qcwireless.smart.base.event.BluetoothSyncEvent;
import com.qcwireless.smart.base.event.DataSyncEvent;
import com.qcwireless.smart.base.event.DeviceFunctionEvent;
import com.qcwireless.smart.base.event.DeviceNotifyTypeEvent;
import com.qcwireless.smart.base.event.MuslimWorshipSupportEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionList;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.watch.DeviceCmdInit;
import com.qcwireless.smart.ui.friends.event.SupportNeedPushCidEvent;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\r\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0003J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0003J\u0017\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/qcwireless/smart/ui/base/watch/DeviceCmdInit;", "", "<init>", "()V", "", "syncDeviceSetting", "initDeviceSetting", "init", "", "address", "Landroid/bluetooth/BluetoothDevice;", "getMacSystemBond", "(Ljava/lang/String;)Landroid/bluetooth/BluetoothDevice;", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "saveDeviceSetting", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "getDeviceSetting", "()Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "a", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "Lcom/oudmon/ble/base/communication/rsp/TouchControlResp;", "b", "Lcom/oudmon/ble/base/communication/ICommandResponse;", "touchOrGesture", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceCmdInit {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<DeviceCmdInit>() { // from class: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DeviceCmdInit invoke() {
            return new DeviceCmdInit();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public DeviceSetting deviceSetting;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ICommandResponse touchOrGesture = new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.c
        @Override // com.oudmon.ble.base.communication.ICommandResponse
        public final void onDataResponse(BaseRspCmd baseRspCmd) {
            DeviceCmdInit.touchOrGesture$lambda$15(this.a, (TouchControlResp) baseRspCmd);
        }
    };

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/watch/DeviceCmdInit$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/watch/DeviceCmdInit;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/watch/DeviceCmdInit;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceCmdInit getGetInstance() {
            return (DeviceCmdInit) DeviceCmdInit.d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$initDeviceSetting$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.watch.DeviceCmdInit$initDeviceSetting$1", f = "DeviceCmdInit.kt", i = {}, l = {97, 98}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceCmdInit.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceSetting(deviceAddressNoClear, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final DeviceCmdInit deviceCmdInit = DeviceCmdInit.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.base.watch.DeviceCmdInit.initDeviceSetting.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        deviceCmdInit.deviceSetting = deviceSetting;
                        deviceCmdInit.init();
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$0(SetTimeRsp setTimeRsp) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new DeviceCmdInit$init$1$1(setTimeRsp, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(DeviceCmdInit this$0, DeviceSupportFunctionRsp deviceSupportFunctionRsp) {
        DeviceFunctionSupport deviceFunctionSupport;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(deviceSupportFunctionRsp));
        DeviceFunctionSupport deviceFunctionSupport2 = new DeviceFunctionSupport(deviceSupportFunctionRsp.c, deviceSupportFunctionRsp.d, deviceSupportFunctionRsp.e, deviceSupportFunctionRsp.f, deviceSupportFunctionRsp.g, deviceSupportFunctionRsp.h, deviceSupportFunctionRsp.i, deviceSupportFunctionRsp.j, deviceSupportFunctionRsp.k, deviceSupportFunctionRsp.l, deviceSupportFunctionRsp.m, deviceSupportFunctionRsp.n, deviceSupportFunctionRsp.w, deviceSupportFunctionRsp.x, deviceSupportFunctionRsp.y, deviceSupportFunctionRsp.z, deviceSupportFunctionRsp.A, deviceSupportFunctionRsp.P, deviceSupportFunctionRsp.R, deviceSupportFunctionRsp.S, deviceSupportFunctionRsp.T);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setSupportLoverSpace(deviceSupportFunctionRsp.M);
        companion.getInstance().setSupportFriends(deviceSupportFunctionRsp.N);
        companion.getInstance().setRingTouchOnly(deviceSupportFunctionRsp.C);
        if (deviceSupportFunctionRsp.C) {
            deviceFunctionSupport = deviceFunctionSupport2;
            DeviceFunctionSupport deviceFunctionSupport3 = new DeviceFunctionSupport(deviceSupportFunctionRsp.c, deviceSupportFunctionRsp.v, deviceSupportFunctionRsp.e, deviceSupportFunctionRsp.f, deviceSupportFunctionRsp.g, deviceSupportFunctionRsp.o, deviceSupportFunctionRsp.p, deviceSupportFunctionRsp.q, deviceSupportFunctionRsp.r, deviceSupportFunctionRsp.s, deviceSupportFunctionRsp.t, deviceSupportFunctionRsp.u, deviceSupportFunctionRsp.w, deviceSupportFunctionRsp.x, deviceSupportFunctionRsp.y, deviceSupportFunctionRsp.z, deviceSupportFunctionRsp.A, deviceSupportFunctionRsp.P, deviceSupportFunctionRsp.R, deviceSupportFunctionRsp.S, deviceSupportFunctionRsp.T);
            companion.getInstance().setTpSleep(deviceSupportFunctionRsp.D);
            companion.getInstance().setDeviceSupportListTouchOnly(MoshiUtilsKt.toJson(deviceFunctionSupport3));
            companion.getInstance().save();
        } else {
            deviceFunctionSupport = deviceFunctionSupport2;
        }
        companion.getInstance().setSupportAiAnalyze(deviceSupportFunctionRsp.I);
        companion.getInstance().setSupportAlarm(deviceSupportFunctionRsp.K);
        companion.getInstance().setSupportNewPraise(deviceSupportFunctionRsp.J);
        companion.getInstance().setSupportDoNotDisturb(deviceSupportFunctionRsp.L);
        companion.getInstance().setDeviceNotScreen(deviceSupportFunctionRsp.H);
        companion.getInstance().setBindBand(deviceSupportFunctionRsp.H);
        companion.getInstance().setSupportRt11(deviceSupportFunctionRsp.E);
        companion.getInstance().setRingLightDND(deviceSupportFunctionRsp.B);
        companion.getInstance().setNoSingleTemperature(deviceSupportFunctionRsp.z);
        companion.getInstance().setSupportSkinTemperature(deviceSupportFunctionRsp.y);
        companion.getInstance().setRescueServices(deviceSupportFunctionRsp.F);
        companion.getInstance().setSupportWorship(deviceSupportFunctionRsp.G);
        companion.getInstance().setSupportEcg(deviceSupportFunctionRsp.U);
        companion.getInstance().save();
        XLog.tag("deviceNoScreen").i("deviceNoScreen:" + deviceSupportFunctionRsp.H);
        if (companion.getInstance().getSupportLoverSpace() || companion.getInstance().getSupportFriends()) {
            XLog.tag("qcPushCid").i("设备支持推送：lover:" + companion.getInstance().getSupportLoverSpace() + ",friends:" + companion.getInstance().getSupportFriends());
            EventBus.getDefault().postSticky(new SupportNeedPushCidEvent());
        } else {
            XLog.tag("qcPushCid").i("设备不支持推送");
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new DeviceCmdInit$init$2$1(deviceSupportFunctionRsp, null), 3, null);
        companion.getInstance().setDeviceFunctionList(MoshiUtilsKt.toJson(new DeviceFunctionList(deviceSupportFunctionRsp.n)));
        companion.getInstance().setDeviceSupportMuslim(deviceSupportFunctionRsp.d);
        companion.getInstance().setDeviceSupportList(MoshiUtilsKt.toJson(deviceFunctionSupport));
        companion.getInstance().save();
        if (deviceSupportFunctionRsp.f) {
            ThreadExtKt.ktxRunOnUi(this$0, new Function1<DeviceCmdInit, Unit>() { // from class: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$init$2$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DeviceCmdInit deviceCmdInit) {
                    invoke2(deviceCmdInit);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DeviceCmdInit ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    if (ktxRunOnUi.getMacSystemBond(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear()) == null) {
                        GlobalKt.showToast$default(GlobalKt.getString(R.string.ring_text_mine_33), 0, 1, null);
                    }
                }
            });
            BleOperateManager.getInstance().bleCreateBond();
        }
        EventBus.getDefault().post(new DeviceFunctionEvent(0));
        if (deviceSupportFunctionRsp.G) {
            EventBus.getDefault().post(new MuslimWorshipSupportEvent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$2(ReadMessagePushRsp readMessagePushRsp) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setMessagePushSupport(readMessagePushRsp.getDeviceSupport1());
        companion.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$3(BatteryRsp batteryRsp) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
        companion.getInstance().save();
        EventBus.getDefault().post(new BatteryLowEvent());
    }

    private final void syncDeviceSetting() {
        CommandHandle.getInstance().executeReqCmd(HeartRateSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$4(this.a, (HeartRateSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(HrvSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.i
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$5(this.a, (HRVSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.j
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$6(this.a, (TimeFormatRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(DndReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.k
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$7(this.a, (DndRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadInstance(false), this.touchOrGesture);
        CommandHandle.getInstance().executeReqCmd(PressureSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.l
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$8(this.a, (PressureSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(TouchControlReq.getReadInstance(true), this.touchOrGesture);
        CommandHandle.getInstance().executeReqCmd(BloodOxygenSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.m
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$9(this.a, (BloodOxygenSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(BpSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.n
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$10(this.a, (BpSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(PalmScreenReq.getRingReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.o
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$11(this.a, (PalmScreenRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(DegreeSwitchReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.p
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$12(this.a, (DegreeSwitchRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(SugarLipidsSettingReq.getReadInstance((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.b
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$13(this.a, (BloodSugarLipidsSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(TargetSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.h
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.syncDeviceSetting$lambda$14(this.a, (TargetSettingRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$10(DeviceCmdInit this$0, BpSettingRsp bpSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setBpSwitch(bpSettingRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$11(DeviceCmdInit this$0, PalmScreenRsp palmScreenRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(palmScreenRsp));
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setScreenSetting(palmScreenRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setLeftOrRight(palmScreenRsp.isLeft());
        if (palmScreenRsp.getScreenLight() == 0) {
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting4 = null;
            }
            deviceSetting4.setLightLevel(1);
        } else {
            DeviceSetting deviceSetting5 = this$0.deviceSetting;
            if (deviceSetting5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting5 = null;
            }
            deviceSetting5.setLightLevel(palmScreenRsp.getScreenLight());
        }
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting6 = null;
        }
        deviceSetting6.setMaxLightLevel(palmScreenRsp.getMaxLight());
        DeviceSetting deviceSetting7 = this$0.deviceSetting;
        if (deviceSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting7 = null;
        }
        deviceSetting7.setLightStart(palmScreenRsp.getStart());
        DeviceSetting deviceSetting8 = this$0.deviceSetting;
        if (deviceSetting8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting8 = null;
        }
        deviceSetting8.setLightEnd(palmScreenRsp.getEnd());
        DeviceSetting deviceSetting9 = this$0.deviceSetting;
        if (deviceSetting9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting9 = null;
        }
        deviceSetting9.setLightAllDay(palmScreenRsp.isDnd());
        DeviceSetting deviceSetting10 = this$0.deviceSetting;
        if (deviceSetting10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting10;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$12(DeviceCmdInit this$0, DegreeSwitchRsp degreeSwitchRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(degreeSwitchRsp));
        DeviceSetting deviceSetting = null;
        if (degreeSwitchRsp.isCelsius()) {
            UserConfig.INSTANCE.getInstance().setTemperature(false);
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setWeatherFormat(0);
        } else {
            UserConfig.INSTANCE.getInstance().setTemperature(true);
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setWeatherFormat(1);
        }
        UserConfig.INSTANCE.getInstance().save();
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting4;
        }
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$13(DeviceCmdInit this$0, BloodSugarLipidsSettingRsp bloodSugarLipidsSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (bloodSugarLipidsSettingRsp.getType() == 3) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setTempDetection(bloodSugarLipidsSettingRsp.isEnable());
        }
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting3;
        }
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$14(DeviceCmdInit this$0, final TargetSettingRsp targetSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(targetSettingRsp));
        if (targetSettingRsp.getAction() == 1) {
            ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<DeviceCmdInit, Unit>() { // from class: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$syncDeviceSetting$11$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DeviceCmdInit deviceCmdInit) {
                    invoke2(deviceCmdInit);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DeviceCmdInit ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    if (targetSettingRsp.getStep() > 0) {
                        UserProfileRepository.Companion companion = UserProfileRepository.INSTANCE;
                        TargetEntity targetEntityQueryTarget = companion.getGetInstance().queryTarget();
                        if (targetEntityQueryTarget == null) {
                            targetEntityQueryTarget = new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), targetSettingRsp.getStep(), targetSettingRsp.getCalorie() / 1000.0f, targetSettingRsp.getDistance() / 1000.0f, 3.0f, 8.0f, 1320, 540, 660);
                        } else {
                            targetEntityQueryTarget.setGoalSteps(targetSettingRsp.getStep());
                            targetEntityQueryTarget.setGoalDistance(targetSettingRsp.getDistance() / 1000.0f);
                            targetEntityQueryTarget.setGoalCalorie(targetSettingRsp.getCalorie() / 1000.0f);
                        }
                        companion.getGetInstance().insertTarget(targetEntityQueryTarget);
                        EventBus.getDefault().post(new DeviceNotifyTypeEvent(16));
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$4(DeviceCmdInit this$0, HeartRateSettingRsp heartRateSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setHrDetection(heartRateSettingRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setHrInterval(heartRateSettingRsp.getHeartInterval());
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSetting4.setHrStart(heartRateSettingRsp.getStartInterval());
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        deviceSetting5.setHrTooLow(heartRateSettingRsp.getTooLowReminder());
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting6 = null;
        }
        deviceSetting6.setHrTooHigh(heartRateSettingRsp.getTooHighReminder());
        XLog.tag("HeartTest").i("isEnable:" + heartRateSettingRsp.isEnable());
        XLog.tag("HeartTest").i("heartInterval:" + heartRateSettingRsp.getHeartInterval());
        if (heartRateSettingRsp.getHeartInterval() > 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setHeartRateInterval(true);
            companion.getInstance().save();
        } else {
            UserConfig.Companion companion2 = UserConfig.INSTANCE;
            companion2.getInstance().setHeartRateInterval(false);
            companion2.getInstance().save();
        }
        DeviceSetting deviceSetting7 = this$0.deviceSetting;
        if (deviceSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting7;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$5(DeviceCmdInit this$0, HRVSettingRsp hRVSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setHrvEnable(hRVSettingRsp.isEnable());
        XLog.i("hrv->开关" + hRVSettingRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$6(DeviceCmdInit this$0, TimeFormatRsp timeFormatRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = null;
        if (timeFormatRsp.is24()) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setTimeFormat(0);
        } else {
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setTimeFormat(1);
        }
        if (timeFormatRsp.isMetric()) {
            UserConfig.INSTANCE.getInstance().setMetric(true);
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting4 = null;
            }
            deviceSetting4.setMetricUnit(0);
        } else {
            UserConfig.INSTANCE.getInstance().setMetric(false);
            DeviceSetting deviceSetting5 = this$0.deviceSetting;
            if (deviceSetting5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting5 = null;
            }
            deviceSetting5.setMetricUnit(1);
        }
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting6 = null;
        }
        deviceSetting6.setWarmingHeart(timeFormatRsp.l);
        DeviceSetting deviceSetting7 = this$0.deviceSetting;
        if (deviceSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting7 = null;
        }
        deviceSetting7.setOpen(timeFormatRsp.m);
        UserConfig.INSTANCE.getInstance().save();
        DeviceSetting deviceSetting8 = this$0.deviceSetting;
        if (deviceSetting8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting8;
        }
        this$0.saveDeviceSetting(deviceSetting);
        XLog.i(new Gson().toJson(timeFormatRsp));
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<DeviceCmdInit, Unit>() { // from class: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$syncDeviceSetting$3$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$syncDeviceSetting$3$1$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/base/watch/DeviceCmdInit;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
            public static final class AnonymousClass1 extends Lambda implements Function1<DeviceCmdInit, Unit> {
                final /* synthetic */ int $age;
                final /* synthetic */ UserEntity $userEntity;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(UserEntity userEntity, int i) {
                    super(1);
                    this.$userEntity = userEntity;
                    this.$age = i;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final void invoke$lambda$0(TimeFormatRsp timeFormatRsp) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DeviceCmdInit deviceCmdInit) {
                    invoke2(deviceCmdInit);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull DeviceCmdInit ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    CommandHandle commandHandle = CommandHandle.getInstance();
                    DeviceSetting deviceSetting = ktxRunOnUi.deviceSetting;
                    DeviceSetting deviceSetting2 = null;
                    if (deviceSetting == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting = null;
                    }
                    boolean z = deviceSetting.getTimeFormat() == 0;
                    DeviceSetting deviceSetting3 = ktxRunOnUi.deviceSetting;
                    if (deviceSetting3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting3 = null;
                    }
                    int metricUnit = deviceSetting3.getMetricUnit();
                    int gender = this.$userEntity.getGender() - 1;
                    int i = this.$age;
                    int height = (int) this.$userEntity.getHeight();
                    int weight = (int) this.$userEntity.getWeight();
                    DeviceSetting deviceSetting4 = ktxRunOnUi.deviceSetting;
                    if (deviceSetting4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                        deviceSetting4 = null;
                    }
                    int warmingHeart = deviceSetting4.getWarmingHeart();
                    DeviceSetting deviceSetting5 = ktxRunOnUi.deviceSetting;
                    if (deviceSetting5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                    } else {
                        deviceSetting2 = deviceSetting5;
                    }
                    commandHandle.executeReqCmd(TimeFormatReq.getWriteInstance(z, metricUnit, gender, i, height, weight, 120, 90, warmingHeart, deviceSetting2.getOpen()), 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0075: INVOKE 
                          (r1v1 'commandHandle' com.oudmon.ble.base.communication.CommandHandle)
                          (wrap:com.oudmon.ble.base.communication.req.TimeFormatReq:0x006c: INVOKE 
                          (r7v1 'z' boolean)
                          (r8v0 'metricUnit' int)
                          (r9v0 'gender' int)
                          (r10v0 'i' int)
                          (r11v0 'height' int)
                          (r12v0 'weight' int)
                          (120 int)
                          (90 int)
                          (r15v0 'warmingHeart' int)
                          (wrap:int:0x0064: INVOKE (r4v2 'deviceSetting2' com.qcwireless.smart.ui.base.bean.device.DeviceSetting) VIRTUAL call: com.qcwireless.smart.ui.base.bean.device.DeviceSetting.getOpen():int A[MD:():int (m), WRAPPED])
                         STATIC call: com.oudmon.ble.base.communication.req.TimeFormatReq.getWriteInstance(boolean, int, int, int, int, int, int, int, int, int):com.oudmon.ble.base.communication.req.TimeFormatReq A[MD:(boolean, int, int, int, int, int, int, int, int, int):com.oudmon.ble.base.communication.req.TimeFormatReq (m), WRAPPED] (LINE:11))
                          (wrap:com.oudmon.ble.base.communication.ICommandResponse:0x0072: CONSTRUCTOR  A[MD:():void (m), WRAPPED] call: com.qcwireless.smart.ui.base.watch.a.<init>():void type: CONSTRUCTOR)
                         VIRTUAL call: com.oudmon.ble.base.communication.CommandHandle.executeReqCmd(com.oudmon.ble.base.communication.req.BaseReqCmd, com.oudmon.ble.base.communication.ICommandResponse):void A[MD:(com.oudmon.ble.base.communication.req.BaseReqCmd, com.oudmon.ble.base.communication.ICommandResponse):void (m)] (LINE:12) in method: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$syncDeviceSetting$3$1.1.invoke(com.qcwireless.smart.ui.base.watch.DeviceCmdInit):void, file: classes4.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                        	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:312)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:301)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:845)
                        	at jadx.core.codegen.InsnGen.staticField(InsnGen.java:225)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:492)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:303)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                        	at java.base/java.util.ArrayList.forEach(Unknown Source)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:299)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:288)
                        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:272)
                        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:159)
                        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:103)
                        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                        	at jadx.core.ProcessClass.process(ProcessClass.java:88)
                        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:126)
                        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:405)
                        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:393)
                        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:343)
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.qcwireless.smart.ui.base.watch.a, state: NOT_LOADED
                        	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                        	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                        	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                        	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                        	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                        	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1143)
                        	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:910)
                        	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                        	... 86 more
                        */
                    /*
                        this = this;
                        r0 = r17
                        java.lang.String r1 = "$this$ktxRunOnUi"
                        r2 = r18
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                        com.oudmon.ble.base.communication.CommandHandle r1 = com.oudmon.ble.base.communication.CommandHandle.getInstance()
                        com.qcwireless.smart.ui.base.bean.device.DeviceSetting r3 = com.qcwireless.smart.ui.base.watch.DeviceCmdInit.access$getDeviceSetting$p(r18)
                        r4 = 0
                        java.lang.String r5 = "deviceSetting"
                        if (r3 != 0) goto L1a
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r3 = r4
                    L1a:
                        int r3 = r3.getTimeFormat()
                        r6 = 1
                        if (r3 != 0) goto L23
                        r7 = r6
                        goto L25
                    L23:
                        r3 = 0
                        r7 = r3
                    L25:
                        com.qcwireless.smart.ui.base.bean.device.DeviceSetting r3 = com.qcwireless.smart.ui.base.watch.DeviceCmdInit.access$getDeviceSetting$p(r18)
                        if (r3 != 0) goto L2f
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r3 = r4
                    L2f:
                        int r8 = r3.getMetricUnit()
                        com.qcwireless.smart.ui.base.repository.entity.UserEntity r3 = r0.$userEntity
                        int r3 = r3.getGender()
                        int r9 = r3 + (-1)
                        int r10 = r0.$age
                        com.qcwireless.smart.ui.base.repository.entity.UserEntity r3 = r0.$userEntity
                        float r3 = r3.getHeight()
                        int r11 = (int) r3
                        com.qcwireless.smart.ui.base.repository.entity.UserEntity r3 = r0.$userEntity
                        float r3 = r3.getWeight()
                        int r12 = (int) r3
                        com.qcwireless.smart.ui.base.bean.device.DeviceSetting r3 = com.qcwireless.smart.ui.base.watch.DeviceCmdInit.access$getDeviceSetting$p(r18)
                        if (r3 != 0) goto L55
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        r3 = r4
                    L55:
                        int r15 = r3.getWarmingHeart()
                        com.qcwireless.smart.ui.base.bean.device.DeviceSetting r2 = com.qcwireless.smart.ui.base.watch.DeviceCmdInit.access$getDeviceSetting$p(r18)
                        if (r2 != 0) goto L63
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
                        goto L64
                    L63:
                        r4 = r2
                    L64:
                        int r16 = r4.getOpen()
                        r13 = 120(0x78, float:1.68E-43)
                        r14 = 90
                        com.oudmon.ble.base.communication.req.TimeFormatReq r2 = com.oudmon.ble.base.communication.req.TimeFormatReq.getWriteInstance(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
                        com.qcwireless.smart.ui.base.watch.a r3 = new com.qcwireless.smart.ui.base.watch.a
                        r3.<init>()
                        r1.executeReqCmd(r2, r3)
                        com.qcwireless.smart.ui.base.repository.entity.UserEntity r1 = r0.$userEntity
                        java.lang.String r1 = r1.getNickName()
                        com.elvishew.xlog.XLog.i(r1)
                        com.oudmon.ble.base.communication.LargeDataHandler r1 = com.oudmon.ble.base.communication.LargeDataHandler.getInstance()
                        com.qcwireless.smart.ui.base.repository.entity.UserEntity r2 = r0.$userEntity
                        java.lang.String r2 = r2.getNickName()
                        r1.setDeviceNickName(r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.watch.DeviceCmdInit$syncDeviceSetting$3$1.AnonymousClass1.invoke2(com.qcwireless.smart.ui.base.watch.DeviceCmdInit):void");
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceCmdInit deviceCmdInit) {
                invoke2(deviceCmdInit);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceCmdInit ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserEntity userEntityQueryUserByUid = UserProfileRepository.INSTANCE.getGetInstance().queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
                if (userEntityQueryUserByUid != null) {
                    ThreadExtKt.ktxRunOnUi(ktxRunOnBgSingle, new AnonymousClass1(userEntityQueryUserByUid, DateUtil.getAgeByBirthday(DateUtil.String2Date("yyyy-MM-dd", userEntityQueryUserByUid.getBirthday() + "-01"))));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$7(DeviceCmdInit this$0, DndRsp dndRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(dndRsp);
        if (dndRsp == null || dndRsp.getDndEntity() == null) {
            return;
        }
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setDisturbSwitch(dndRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting3 = null;
        }
        deviceSetting3.setDisturbStart((dndRsp.getDndEntity().getStartHour() * 60) + dndRsp.getDndEntity().getStartMinute());
        DeviceSetting deviceSetting4 = this$0.deviceSetting;
        if (deviceSetting4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting4 = null;
        }
        deviceSetting4.setDisturbEnd((dndRsp.getDndEntity().getEndHour() * 60) + dndRsp.getDndEntity().getEndMinute());
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting5 = null;
        }
        deviceSetting5.setDisturbManualSwitch(dndRsp.isManualDND());
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setManualDND(dndRsp.isManualDND());
        companion.getInstance().save();
        DeviceSetting deviceSetting6 = this$0.deviceSetting;
        if (deviceSetting6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting6 = null;
        }
        this$0.saveDeviceSetting(deviceSetting6);
        DeviceSetting deviceSetting7 = this$0.deviceSetting;
        if (deviceSetting7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting7;
        }
        XLog.i(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$8(DeviceCmdInit this$0, PressureSettingRsp pressureSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setPressureDetection(pressureSettingRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSetting$lambda$9(DeviceCmdInit this$0, BloodOxygenSettingRsp bloodOxygenSettingRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DeviceSetting deviceSetting = this$0.deviceSetting;
        DeviceSetting deviceSetting2 = null;
        if (deviceSetting == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
            deviceSetting = null;
        }
        deviceSetting.setBo2Detection(bloodOxygenSettingRsp.isEnable());
        DeviceSetting deviceSetting3 = this$0.deviceSetting;
        if (deviceSetting3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting2 = deviceSetting3;
        }
        this$0.saveDeviceSetting(deviceSetting2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void touchOrGesture$lambda$15(DeviceCmdInit this$0, TouchControlResp touchControlResp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(new Gson().toJson(touchControlResp));
        DeviceSetting deviceSetting = null;
        if (touchControlResp.isTouch()) {
            DeviceSetting deviceSetting2 = this$0.deviceSetting;
            if (deviceSetting2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting2 = null;
            }
            deviceSetting2.setTouchSwitch(touchControlResp.getAppType() != 0);
            DeviceSetting deviceSetting3 = this$0.deviceSetting;
            if (deviceSetting3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting3 = null;
            }
            deviceSetting3.setTouchSleep(touchControlResp.isTouchSleep());
            QJavaApplication.getInstance().setTouchSleepTime(touchControlResp.getSleepTime());
            EventBus.getDefault().post(new DeviceFunctionEvent(1));
        } else {
            DeviceSetting deviceSetting4 = this$0.deviceSetting;
            if (deviceSetting4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
                deviceSetting4 = null;
            }
            deviceSetting4.setGestureSwitch(touchControlResp.getAppType() != 0);
        }
        if (touchControlResp.getAppType() == 10) {
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(true);
        } else {
            UserConfig.INSTANCE.getInstance().setLoverRemindOpen(false);
        }
        UserConfig.INSTANCE.getInstance().save();
        DeviceSetting deviceSetting5 = this$0.deviceSetting;
        if (deviceSetting5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        } else {
            deviceSetting = deviceSetting5;
        }
        this$0.saveDeviceSetting(deviceSetting);
    }

    @NotNull
    public final DeviceSetting getDeviceSetting() {
        DeviceSetting deviceSetting = this.deviceSetting;
        if (deviceSetting != null) {
            return deviceSetting;
        }
        Intrinsics.throwUninitializedPropertyAccessException("deviceSetting");
        return null;
    }

    @Nullable
    public final BluetoothDevice getMacSystemBond(@NotNull String address) {
        Intrinsics.checkNotNullParameter(address, "address");
        try {
            Set<BluetoothDevice> bondedDevices = BluetoothAdapter.getDefaultAdapter().getBondedDevices();
            if (bondedDevices.size() > 0) {
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    if (bluetoothDevice != null && bluetoothDevice.getName() != null && bluetoothDevice.getAddress() != null && !TextUtils.isEmpty(address) && StringsKt.equals(address, bluetoothDevice.getAddress(), true)) {
                        return bluetoothDevice;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void init() {
        FileHandle.getInstance().clearCallback();
        EventBus.getDefault().post(new DataSyncEvent(true));
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setSupportRem(false);
        companion.getInstance().save();
        CommandHandle.getInstance().executeReqCmd(new SetTimeReq(1), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.d
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.init$lambda$0((SetTimeRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmdNoCallback(new BindAncsReq());
        CommandHandle.getInstance().executeReqCmd(DeviceSupportReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.e
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.init$lambda$1(this.a, (DeviceSupportFunctionRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(new SetMessagePushReq(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.f
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.init$lambda$2((ReadMessagePushRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.b5.g
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceCmdInit.init$lambda$3((BatteryRsp) baseRspCmd);
            }
        });
        syncDeviceSetting();
        XLog.i("--------------BluetoothSyncEvent");
        EventBus.getDefault().post(new BluetoothSyncEvent());
        EventBus.getDefault().post(new BluetoothInitDeviceEvent());
    }

    public final void initDeviceSetting() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void saveDeviceSetting(@NotNull DeviceSetting deviceSetting) {
        Intrinsics.checkNotNullParameter(deviceSetting, "deviceSetting");
        DeviceSettingRepository.INSTANCE.getGetInstance().saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(deviceSetting)));
    }
}
