package com.qcwireless.smart.ui.device.connect;

import com.baidu.location.BDLocation;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.device.connect.DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1", f = "DeviceBindViewModel.kt", i = {}, l = {BDLocation.TypeServerDecryptError}, m = "invokeSuspend", n = {}, s = {})
public final class DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    final /* synthetic */ String $appName;
    int label;
    final /* synthetic */ DeviceBindViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1(DeviceBindViewModel deviceBindViewModel, String str, Continuation<? super DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1> continuation) {
        super(2, continuation);
        this.this$0 = deviceBindViewModel;
        this.$appName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1(this.this$0, this.$appName, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DeviceBindViewModel deviceBindViewModel = this.this$0;
            String str = this.$appName;
            this.label = 1;
            obj = deviceBindViewModel.getScanConfigFromServer(str, this);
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
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
        return ((DeviceBindViewModel$getCombinedDeviceScanConfig$1$appNameDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
