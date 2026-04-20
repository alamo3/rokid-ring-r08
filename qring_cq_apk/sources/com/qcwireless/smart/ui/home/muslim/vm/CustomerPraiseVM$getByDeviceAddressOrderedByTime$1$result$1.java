package com.qcwireless.smart.ui.home.muslim.vm;

import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.entity.CustomerPraiseEntity;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/base/repository/entity/CustomerPraiseEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1", f = "CustomerPraiseVM.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
public final class CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends CustomerPraiseEntity>>, Object> {
    int label;
    final /* synthetic */ CustomerPraiseVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1(CustomerPraiseVM customerPraiseVM, Continuation<? super CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = customerPraiseVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends CustomerPraiseEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<CustomerPraiseEntity>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MuslimV2Repository repository = this.this$0.getRepository();
            String deviceAddress = UserConfig.INSTANCE.getInstance().getDeviceAddress();
            this.label = 1;
            obj = repository.getByDeviceAddressOrderedByTime(deviceAddress, this);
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

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<CustomerPraiseEntity>> continuation) {
        return ((CustomerPraiseVM$getByDeviceAddressOrderedByTime$1$result$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
