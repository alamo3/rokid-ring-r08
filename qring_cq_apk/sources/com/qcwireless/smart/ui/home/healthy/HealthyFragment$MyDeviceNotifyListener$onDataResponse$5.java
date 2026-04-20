package com.qcwireless.smart.ui.home.healthy;

import com.qcwireless.smart.base.event.RingWearDataEvent;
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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$5", f = "HealthyFragment.kt", i = {}, l = {2862, 2865}, m = "invokeSuspend", n = {}, s = {})
public final class HealthyFragment$MyDeviceNotifyListener$onDataResponse$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $wear;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthyFragment$MyDeviceNotifyListener$onDataResponse$5(int i, Continuation<? super HealthyFragment$MyDeviceNotifyListener$onDataResponse$5> continuation) {
        super(2, continuation);
        this.$wear = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HealthyFragment$MyDeviceNotifyListener$onDataResponse$5(this.$wear, continuation);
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
        final int i2 = this.$wear;
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.HealthyFragment$MyDeviceNotifyListener$onDataResponse$5.1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                if (deviceSetting != null) {
                    deviceSetting.setLeftOrRight(i2 == 1);
                    DeviceSettingRepository.INSTANCE.getGetInstance().saveDeviceSetting(deviceSetting);
                    EventBus.getDefault().post(new RingWearDataEvent(i2 == 1));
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
        return ((HealthyFragment$MyDeviceNotifyListener$onDataResponse$5) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
