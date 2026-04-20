package com.qcwireless.smart.ui.mine.thirdSync.googlefit;

import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.ui.base.repository.entity.SleepDetail;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadSleep2Fit$1$yesterday$1", f = "GoogleFitSync.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class GoogleFitSync$uploadSleep2Fit$1$yesterday$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SleepDetail>, Object> {
    final /* synthetic */ DateUtil $yesDate;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleFitSync$uploadSleep2Fit$1$yesterday$1(DateUtil dateUtil, Continuation<? super GoogleFitSync$uploadSleep2Fit$1$yesterday$1> continuation) {
        super(2, continuation);
        this.$yesDate = dateUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GoogleFitSync$uploadSleep2Fit$1$yesterday$1(this.$yesDate, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SleepDetailRepository getInstance = SleepDetailRepository.INSTANCE.getGetInstance();
        String y_m_d = this.$yesDate.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return getInstance.querySleepByDate(y_m_d);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super SleepDetail> continuation) {
        return ((GoogleFitSync$uploadSleep2Fit$1$yesterday$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
