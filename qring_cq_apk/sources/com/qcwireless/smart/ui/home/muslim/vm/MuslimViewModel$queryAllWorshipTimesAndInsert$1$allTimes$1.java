package com.qcwireless.smart.ui.home.muslim.vm;

import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.home.muslim.vm.MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1", f = "MuslimViewModel.kt", i = {}, l = {GattError.GATT_SERVICE_STARTED}, m = "invokeSuspend", n = {}, s = {})
public final class MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends WorshipTimeEntity>>, Object> {
    final /* synthetic */ String $currentDay;
    int label;
    final /* synthetic */ MuslimViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1(MuslimViewModel muslimViewModel, String str, Continuation<? super MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1> continuation) {
        super(2, continuation);
        this.this$0 = muslimViewModel;
        this.$currentDay = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1(this.this$0, this.$currentDay, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends WorshipTimeEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<WorshipTimeEntity>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MuslimV2Repository muslimV2Repository = this.this$0.getMuslimV2Repository();
            String currentDay = this.$currentDay;
            Intrinsics.checkNotNullExpressionValue(currentDay, "$currentDay");
            this.label = 1;
            obj = muslimV2Repository.getWorshipTimesByDate(currentDay, this);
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
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<WorshipTimeEntity>> continuation) {
        return ((MuslimViewModel$queryAllWorshipTimesAndInsert$1$allTimes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
