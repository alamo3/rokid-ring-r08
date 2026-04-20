package com.qcwireless.smart.ui.device.vm;

import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.device.vm.DeviceViewModel$deleteDevice$1$oldDevice$1", f = "DeviceViewModel.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
public final class DeviceViewModel$deleteDevice$1$oldDevice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QcDeviceEntity>, Object> {
    final /* synthetic */ String $deviceAddress;
    int label;
    final /* synthetic */ DeviceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceViewModel$deleteDevice$1$oldDevice$1(DeviceViewModel deviceViewModel, String str, Continuation<? super DeviceViewModel$deleteDevice$1$oldDevice$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceViewModel;
        this.$deviceAddress = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceViewModel$deleteDevice$1$oldDevice$1(this.this$0, this.$deviceAddress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceSettingRepository deviceSettingRepository = this.this$0.deviceSettingRepository;
            String str = this.$deviceAddress;
            this.label = 1;
            obj = deviceSettingRepository.getDeviceByAddress(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super QcDeviceEntity> continuation) {
        return ((DeviceViewModel$deleteDevice$1$oldDevice$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
