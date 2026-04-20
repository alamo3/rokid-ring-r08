package com.qcwireless.smart.ui.home.healthy;

import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1", f = "HealthyFragment.kt", i = {0}, l = {2717, 2720}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
public final class HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HealthyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1(HealthyFragment healthyFragment, Continuation<? super HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1> continuation) {
        super(2, continuation);
        this.this$0 = healthyFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1 healthyFragment$MyDeviceNotifyListener$onDataResponse$1$1 = new HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1(this.this$0, continuation);
        healthyFragment$MyDeviceNotifyListener$onDataResponse$1$1.L$0 = obj;
        return healthyFragment$MyDeviceNotifyListener$onDataResponse$1$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        final CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            this.L$0 = coroutineScope;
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
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        final HealthyFragment healthyFragment = this.this$0;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                if (deviceSetting != null && deviceSetting.getBatteryWarming() && !UserConfig.INSTANCE.getInstance().getBatteryLow()) {
                    CoroutineScope coroutineScope2 = coroutineScope;
                    final HealthyFragment healthyFragment2 = healthyFragment;
                    ThreadExtKt.ktxRunOnUi(coroutineScope2, new Function1<CoroutineScope, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment.MyDeviceNotifyListener.onDataResponse.1.1.1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope3) {
                            invoke2(coroutineScope3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            if (BleOperateManager.getInstance().isConnected()) {
                                healthyFragment2.showRingBatteryLowDialog();
                            }
                        }
                    });
                }
                return Unit.a;
            }
        };
        this.L$0 = null;
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((HealthyFragment$MyDeviceNotifyListener$onDataResponse$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
