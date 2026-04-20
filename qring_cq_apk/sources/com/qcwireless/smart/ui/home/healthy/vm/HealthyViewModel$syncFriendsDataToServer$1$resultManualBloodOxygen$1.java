package com.qcwireless.smart.ui.home.healthy.vm;

import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenManualEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncFriendsDataToServer$1$resultManualBloodOxygen$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class HealthyViewModel$syncFriendsDataToServer$1$resultManualBloodOxygen$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends BloodOxygenManualEntity>>, Object> {
    final /* synthetic */ String $endDateStr;
    final /* synthetic */ String $startDateStr;
    int label;
    final /* synthetic */ HealthyViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HealthyViewModel$syncFriendsDataToServer$1$resultManualBloodOxygen$1(HealthyViewModel healthyViewModel, String str, String str2, Continuation<? super HealthyViewModel$syncFriendsDataToServer$1$resultManualBloodOxygen$1> continuation) {
        super(2, continuation);
        this.this$0 = healthyViewModel;
        this.$startDateStr = str;
        this.$endDateStr = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HealthyViewModel$syncFriendsDataToServer$1$resultManualBloodOxygen$1(this.this$0, this.$startDateStr, this.$endDateStr, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends BloodOxygenManualEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<BloodOxygenManualEntity>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        BloodOxygenRepository bloodOxygenRepository = this.this$0.bloodOxygenRepository;
        String startDateStr = this.$startDateStr;
        Intrinsics.checkNotNullExpressionValue(startDateStr, "$startDateStr");
        String endDateStr = this.$endDateStr;
        Intrinsics.checkNotNullExpressionValue(endDateStr, "$endDateStr");
        return bloodOxygenRepository.queryManualByDateRange(startDateStr, endDateStr);
    }

    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<BloodOxygenManualEntity>> continuation) {
        return ((HealthyViewModel$syncFriendsDataToServer$1$resultManualBloodOxygen$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
