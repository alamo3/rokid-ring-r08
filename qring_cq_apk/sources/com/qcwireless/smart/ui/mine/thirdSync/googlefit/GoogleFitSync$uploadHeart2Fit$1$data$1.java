package com.qcwireless.smart.ui.mine.thirdSync.googlefit;

import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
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
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/base/view/QHeartLineChartView$HeartDataBean;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync$uploadHeart2Fit$1$data$1", f = "GoogleFitSync.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class GoogleFitSync$uploadHeart2Fit$1$data$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends QHeartLineChartView.HeartDataBean>>, Object> {
    final /* synthetic */ DateUtil $date;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleFitSync$uploadHeart2Fit$1$data$1(DateUtil dateUtil, Continuation<? super GoogleFitSync$uploadHeart2Fit$1$data$1> continuation) {
        super(2, continuation);
        this.$date = dateUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GoogleFitSync$uploadHeart2Fit$1$data$1(this.$date, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return HeartRateDetailRepository.INSTANCE.getGetInstance().queryHeartDetail(this.$date);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super List<? extends QHeartLineChartView.HeartDataBean>> continuation) {
        return ((GoogleFitSync$uploadHeart2Fit$1$data$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
