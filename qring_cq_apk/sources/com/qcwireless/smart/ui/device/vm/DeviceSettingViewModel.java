package com.qcwireless.smart.ui.device.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.req.BloodOxygenSettingReq;
import com.oudmon.ble.base.communication.req.BpSettingReq;
import com.oudmon.ble.base.communication.req.DegreeSwitchReq;
import com.oudmon.ble.base.communication.req.DndReq;
import com.oudmon.ble.base.communication.req.FindDeviceReq;
import com.oudmon.ble.base.communication.req.HeartRateSettingReq;
import com.oudmon.ble.base.communication.req.PalmScreenReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BatteryRsp;
import com.oudmon.ble.base.communication.rsp.BloodOxygenSettingRsp;
import com.oudmon.ble.base.communication.rsp.BpSettingRsp;
import com.oudmon.ble.base.communication.rsp.DegreeSwitchRsp;
import com.oudmon.ble.base.communication.rsp.DndRsp;
import com.oudmon.ble.base.communication.rsp.HeartRateSettingRsp;
import com.oudmon.ble.base.communication.rsp.PalmScreenRsp;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\nJ\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0018\u0010\nJ\u0015\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\nJ\r\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\nJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\nJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\nJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\u001bJ\u0015\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\nJ\u0015\u0010 \u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R(\u00100\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00104\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010+\u001a\u0004\b2\u0010-\"\u0004\b3\u0010/R(\u00108\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b6\u0010-\"\u0004\b7\u0010/R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\u0006098F¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/qcwireless/smart/ui/device/vm/DeviceSettingViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "", "startSyncDeviceSettings", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "", "type", "startSyncDeviceSettingByType", "(ILcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "", "mac", "setting", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initData", "(Ljava/lang/String;)V", "it", "initDialogData", "execGesture", "execBO2", "findWatch", "()V", "execWeather", "execUnit", "execBpCmd", "syncDeviceSettings", "syncDeviceSettingsFromDevice", "(I)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Landroidx/lifecycle/MutableLiveData;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "", "Lcom/qcwireless/smart/base/dialog/bean/ListDataBean;", "c", "Ljava/util/List;", "getUnitList", "()Ljava/util/List;", "setUnitList", "(Ljava/util/List;)V", "unitList", "d", "getWeatherUnitList", "setWeatherUnitList", "weatherUnitList", "e", "getTimeList", "setTimeList", "timeList", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DeviceSettingViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public List unitList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public List weatherUnitList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public List timeList;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$execGesture$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$execGesture$2", f = "DeviceSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeviceSetting $setting;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DeviceSetting deviceSetting, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$setting = deviceSetting;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceSettingViewModel.this.new AnonymousClass2(this.$setting, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceSettingViewModel.this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(this.$setting)));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$execUnit$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/device/vm/DeviceSettingViewModel;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function1<DeviceSettingViewModel, Unit> {
        final /* synthetic */ DeviceSetting $setting;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DeviceSetting deviceSetting) {
            super(1);
            this.$setting = deviceSetting;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(TimeFormatRsp timeFormatRsp) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingViewModel deviceSettingViewModel) {
            invoke2(deviceSettingViewModel);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull DeviceSettingViewModel ktxRunOnBgSingle) {
            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
            UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            UserEntity userEntityQueryUserByUid = getInstance.queryUserByUid(companion.getInstance().getUid());
            if (userEntityQueryUserByUid == null) {
                userEntityQueryUserByUid = UserEntity.INSTANCE.getDefaultUserEntity();
            }
            CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(this.$setting.getTimeFormat() == 0, this.$setting.getMetricUnit(), userEntityQueryUserByUid.getGender() - 1, userEntityQueryUserByUid.getAge(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), 120, 90, this.$setting.getWarmingHeart(), this.$setting.getOpen()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.device.vm.a
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    DeviceSettingViewModel.AnonymousClass1.invoke$lambda$0((TimeFormatRsp) baseRspCmd);
                }
            });
            ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(companion.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(this.$setting)));
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$initData$1", f = "DeviceSettingViewModel.kt", i = {}, l = {62, 62}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07421(String str, Continuation<? super C07421> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceSettingViewModel.this.new C07421(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingViewModel.this.getUnitList().clear();
                DeviceSettingViewModel.this.getWeatherUnitList().clear();
                DeviceSettingViewModel.this.getTimeList().clear();
                DeviceSettingRepository deviceSettingRepository = DeviceSettingViewModel.this.deviceSettingRepository;
                String str = this.$mac;
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(str, this);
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
            final DeviceSettingViewModel deviceSettingViewModel = DeviceSettingViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    deviceSettingViewModel._uiState.postValue(deviceSetting);
                    if (deviceSetting != null) {
                        deviceSettingViewModel.initDialogData(deviceSetting);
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
            return ((C07421) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$syncDeviceSettings$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$syncDeviceSettings$2", f = "DeviceSettingViewModel.kt", i = {}, l = {227, 228}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07432 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C07432(Continuation<? super C07432> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceSettingViewModel.this.new C07432(continuation);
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
            final DeviceSettingViewModel deviceSettingViewModel = DeviceSettingViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel.syncDeviceSettings.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        deviceSettingViewModel.startSyncDeviceSettings(deviceSetting);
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
            return ((C07432) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$syncDeviceSettingsFromDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel$syncDeviceSettingsFromDevice$1", f = "DeviceSettingViewModel.kt", i = {}, l = {354, 355}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07441(int i, Continuation<? super C07441> continuation) {
            super(2, continuation);
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DeviceSettingViewModel.this.new C07441(this.$type, continuation);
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
            final DeviceSettingViewModel deviceSettingViewModel = DeviceSettingViewModel.this;
            final int i2 = this.$type;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.vm.DeviceSettingViewModel.syncDeviceSettingsFromDevice.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        deviceSettingViewModel.startSyncDeviceSettingByType(i2, deviceSetting);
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
            return ((C07441) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public DeviceSettingViewModel(@NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.deviceSettingRepository = deviceSettingRepository;
        this._uiState = new MutableLiveData();
        this.unitList = new ArrayList();
        this.weatherUnitList = new ArrayList();
        this.timeList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execBO2$lambda$1(BloodOxygenSettingRsp bloodOxygenSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execBpCmd$lambda$3(BpSettingRsp bpSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execGesture$lambda$0(PalmScreenRsp palmScreenRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execWeather$lambda$2(DegreeSwitchRsp degreeSwitchRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSyncDeviceSettingByType(int type, final DeviceSetting deviceSetting) {
        if (type == 9) {
            CommandHandle.getInstance().executeReqCmd(DndReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.g
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    DeviceSettingViewModel.startSyncDeviceSettingByType$lambda$12(deviceSetting, this, (DndRsp) baseRspCmd);
                }
            });
        } else {
            if (type != 11) {
                return;
            }
            CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.h
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    DeviceSettingViewModel.startSyncDeviceSettingByType$lambda$13(deviceSetting, this, (TimeFormatRsp) baseRspCmd);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettingByType$lambda$12(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, DndRsp dndRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(dndRsp);
        if (dndRsp == null || dndRsp.getDndEntity() == null) {
            return;
        }
        deviceSetting.setDisturbSwitch(dndRsp.isEnable());
        deviceSetting.setDisturbStart((dndRsp.getDndEntity().getStartHour() * 60) + dndRsp.getDndEntity().getStartMinute());
        deviceSetting.setDisturbEnd((dndRsp.getDndEntity().getEndHour() * 60) + dndRsp.getDndEntity().getEndMinute());
        deviceSetting.setDisturbManualSwitch(dndRsp.isManualDND());
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setManualDND(dndRsp.isManualDND());
        companion.getInstance().save();
        this$0.saveDeviceSetting(deviceSetting);
        this$0._uiState.postValue(deviceSetting);
        XLog.i(deviceSetting);
        EventBus.getDefault().post(new ManualRefreshEvent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettingByType$lambda$13(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, TimeFormatRsp timeFormatRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (timeFormatRsp.is24()) {
            deviceSetting.setTimeFormat(0);
        } else {
            deviceSetting.setTimeFormat(1);
        }
        if (timeFormatRsp.isMetric()) {
            UserConfig.INSTANCE.getInstance().setMetric(true);
            deviceSetting.setMetricUnit(0);
        } else {
            UserConfig.INSTANCE.getInstance().setMetric(false);
            deviceSetting.setMetricUnit(1);
        }
        UserConfig.INSTANCE.getInstance().save();
        this$0.saveDeviceSetting(deviceSetting);
        this$0._uiState.postValue(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startSyncDeviceSettings(final DeviceSetting deviceSetting) {
        CommandHandle.getInstance().executeReqCmd(HeartRateSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.l
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$5(deviceSetting, this, (HeartRateSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(BloodOxygenSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.m
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$6(deviceSetting, this, (BloodOxygenSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(BpSettingReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.n
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$7(deviceSetting, this, (BpSettingRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(PalmScreenReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.b
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$8(deviceSetting, this, (PalmScreenRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(DegreeSwitchReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.c
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$9(deviceSetting, this, (DegreeSwitchRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.d
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$10(deviceSetting, this, (TimeFormatRsp) baseRspCmd);
            }
        });
        CommandHandle.getInstance().executeReqCmd(DndReq.getReadInstance(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.e
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.startSyncDeviceSettings$lambda$11(deviceSetting, this, (DndRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$10(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, TimeFormatRsp timeFormatRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (timeFormatRsp.is24()) {
            deviceSetting.setTimeFormat(0);
        } else {
            deviceSetting.setTimeFormat(1);
        }
        if (timeFormatRsp.isMetric()) {
            UserConfig.INSTANCE.getInstance().setMetric(true);
            deviceSetting.setMetricUnit(0);
        } else {
            UserConfig.INSTANCE.getInstance().setMetric(false);
            deviceSetting.setMetricUnit(1);
        }
        UserConfig.INSTANCE.getInstance().save();
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$11(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, DndRsp dndRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(dndRsp);
        if (dndRsp == null || dndRsp.getDndEntity() == null) {
            return;
        }
        deviceSetting.setDisturbSwitch(dndRsp.isEnable());
        deviceSetting.setDisturbStart((dndRsp.getDndEntity().getStartHour() * 60) + dndRsp.getDndEntity().getStartMinute());
        deviceSetting.setDisturbEnd((dndRsp.getDndEntity().getEndHour() * 60) + dndRsp.getDndEntity().getEndMinute());
        deviceSetting.setDisturbManualSwitch(dndRsp.isManualDND());
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setManualDND(dndRsp.isManualDND());
        companion.getInstance().save();
        this$0.saveDeviceSetting(deviceSetting);
        this$0._uiState.postValue(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$5(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, HeartRateSettingRsp heartRateSettingRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.tag("HeartTest").i("heartInterval1" + heartRateSettingRsp.getHeartInterval());
        XLog.tag("HeartTest").i("isEnable1" + heartRateSettingRsp.isEnable());
        deviceSetting.setHrDetection(heartRateSettingRsp.isEnable());
        deviceSetting.setHrInterval(heartRateSettingRsp.getHeartInterval());
        deviceSetting.setHrStart(heartRateSettingRsp.getStartInterval());
        deviceSetting.setHrTooLow(heartRateSettingRsp.getTooLowReminder());
        deviceSetting.setHrTooHigh(heartRateSettingRsp.getTooHighReminder());
        XLog.i(Integer.valueOf(heartRateSettingRsp.getHeartInterval()));
        if (heartRateSettingRsp.getHeartInterval() > 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setHeartRateInterval(true);
            companion.getInstance().save();
        } else {
            UserConfig.Companion companion2 = UserConfig.INSTANCE;
            companion2.getInstance().setHeartRateInterval(false);
            companion2.getInstance().save();
        }
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$6(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, BloodOxygenSettingRsp bloodOxygenSettingRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        deviceSetting.setBo2Detection(bloodOxygenSettingRsp.isEnable());
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$7(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, BpSettingRsp bpSettingRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        deviceSetting.setBpSwitch(bpSettingRsp.isEnable());
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$8(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, PalmScreenRsp palmScreenRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        deviceSetting.setWristSense(palmScreenRsp.isEnable());
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startSyncDeviceSettings$lambda$9(DeviceSetting deviceSetting, DeviceSettingViewModel this$0, DegreeSwitchRsp degreeSwitchRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i(Boolean.valueOf(degreeSwitchRsp.isCelsius()));
        if (degreeSwitchRsp.isCelsius()) {
            deviceSetting.setWeatherFormat(0);
            UserConfig.INSTANCE.getInstance().setTemperature(false);
        } else {
            deviceSetting.setWeatherFormat(1);
            UserConfig.INSTANCE.getInstance().setTemperature(true);
        }
        UserConfig.INSTANCE.getInstance().save();
        this$0.saveDeviceSetting(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSettings$lambda$4(BatteryRsp batteryRsp) {
        XLog.i(Integer.valueOf(batteryRsp.getBatteryValue()));
        UserConfig.Companion companion = UserConfig.INSTANCE;
        companion.getInstance().setBattery(String.valueOf(batteryRsp.getBatteryValue()));
        companion.getInstance().save();
    }

    public final void execBO2(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(BloodOxygenSettingReq.getWriteInstance(setting.getBo2Detection()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.execBO2$lambda$1((BloodOxygenSettingRsp) baseRspCmd);
            }
        });
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void execBpCmd(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        StartEndTimeEntity startEndTimeEntity = new StartEndTimeEntity(0, 0, 23, 59);
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
        CommandHandle.getInstance().executeReqCmd(BpSettingReq.getWriteInstance(setting.getBpSwitch(), startEndTimeEntity, 60), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.i
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.execBpCmd$lambda$3((BpSettingRsp) baseRspCmd);
            }
        });
    }

    public final void execGesture(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(PalmScreenReq.getWriteInstance(setting.getWristSense(), true), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.j
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.execGesture$lambda$0((PalmScreenRsp) baseRspCmd);
            }
        });
        launchOnUI(new AnonymousClass2(setting, null));
    }

    public final void execUnit(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new AnonymousClass1(setting));
    }

    public final void execWeather(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(DegreeSwitchReq.getWriteInstance(true, setting.getWeatherFormat() == 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.k
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.execWeather$lambda$2((DegreeSwitchRsp) baseRspCmd);
            }
        });
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void findWatch() {
        CommandHandle.getInstance().executeReqCmdNoCallback(new FindDeviceReq());
    }

    @NotNull
    public final List<ListDataBean> getTimeList() {
        return this.timeList;
    }

    @NotNull
    public final LiveData<DeviceSetting> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final List<ListDataBean> getUnitList() {
        return this.unitList;
    }

    @NotNull
    public final List<ListDataBean> getWeatherUnitList() {
        return this.weatherUnitList;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C07421(mac, null), 3, null);
    }

    public final void initDialogData(@NotNull DeviceSetting it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.unitList.clear();
        this.weatherUnitList.clear();
        this.timeList.clear();
        if (it.getMetricUnit() == 0) {
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_35), true));
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_36), false));
        } else {
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_35), false));
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_36), true));
        }
        if (it.getWeatherFormat() == 0) {
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_27), true));
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_28), false));
        } else {
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_27), false));
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_28), true));
        }
        if (it.getTimeFormat() == 0) {
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_26), true));
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_25), false));
        } else {
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_26), false));
            this.timeList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_25), true));
        }
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void setTimeList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.timeList = list;
    }

    public final void setUnitList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.unitList = list;
    }

    public final void setWeatherUnitList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.weatherUnitList = list;
    }

    public final void syncDeviceSettings() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getHwVersion().length() == 0) {
            CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadHwRequest());
        }
        if (companion.getInstance().getFmVersion().length() == 0) {
            CommandHandle.getInstance().execReadCmd(CommandHandle.getInstance().getReadFmRequest());
        }
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 3), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.e6.f
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DeviceSettingViewModel.syncDeviceSettings$lambda$4((BatteryRsp) baseRspCmd);
            }
        });
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C07432(null), 3, null);
    }

    public final void syncDeviceSettingsFromDevice(int type) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C07441(type, null), 3, null);
    }

    public final void saveDeviceSetting(@NotNull DeviceSetting deviceSetting) {
        Intrinsics.checkNotNullParameter(deviceSetting, "deviceSetting");
        DeviceSettingRepository.INSTANCE.getGetInstance().saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(deviceSetting)));
    }
}
