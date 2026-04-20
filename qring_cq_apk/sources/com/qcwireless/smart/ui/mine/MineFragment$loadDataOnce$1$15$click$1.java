package com.qcwireless.smart.ui.mine;

import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.bean.response.device.FirmwareOtaResp;
import com.qcwireless.smart.ui.base.repository.device.OTARepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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
@DebugMetadata(c = "com.qcwireless.smart.ui.mine.MineFragment$loadDataOnce$1$15$click$1", f = "MineFragment.kt", i = {0}, l = {359, 362}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240"}, s = {"L$1"})
public final class MineFragment$loadDataOnce$1$15$click$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MineFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MineFragment$loadDataOnce$1$15$click$1(MineFragment mineFragment, Continuation<? super MineFragment$loadDataOnce$1$15$click$1> continuation) {
        super(2, continuation);
        this.this$0 = mineFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MineFragment$loadDataOnce$1$15$click$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        final OTARepository getInstance;
        final MineFragment mineFragment;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            getInstance = OTARepository.INSTANCE.getGetInstance();
            MineFragment mineFragment2 = this.this$0;
            UserConfig.Companion companion = UserConfig.INSTANCE;
            String hwVersion = companion.getInstance().getHwVersion();
            String fmVersion = companion.getInstance().getFmVersion();
            this.L$0 = mineFragment2;
            this.L$1 = getInstance;
            this.label = 1;
            Object objCheckOtaFromServer = getInstance.checkOtaFromServer(hwVersion, fmVersion, this);
            if (objCheckOtaFromServer == coroutine_suspended) {
                return coroutine_suspended;
            }
            mineFragment = mineFragment2;
            obj = objCheckOtaFromServer;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.a;
            }
            getInstance = (OTARepository) this.L$1;
            mineFragment = (MineFragment) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.mine.MineFragment$loadDataOnce$1$15$click$1$1$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                return emit((NetState<FirmwareOtaResp>) obj2, (Continuation<? super Unit>) continuation);
            }

            @Nullable
            public final Object emit(@NotNull NetState<FirmwareOtaResp> netState, @NotNull Continuation<? super Unit> continuation) {
                if (netState.getRetCode() == 60001) {
                    OTARepository oTARepository = getInstance;
                    final MineFragment mineFragment3 = mineFragment;
                    ThreadExtKt.ktxRunOnUi(oTARepository, new Function1<OTARepository, Unit>() { // from class: com.qcwireless.smart.ui.mine.MineFragment$loadDataOnce$1$15$click$1$1$1.1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(OTARepository oTARepository2) {
                            invoke2(oTARepository2);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull OTARepository ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            String string = mineFragment3.getString(R.string.qc_text_6666042);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            GlobalKt.showToast$default(string, 0, 1, null);
                        }
                    });
                } else if (netState.getRetCode() == 0) {
                    String battery = UserConfig.INSTANCE.getInstance().getBattery();
                    Integer numBoxInt = battery != null ? Boxing.boxInt(Integer.parseInt(battery)) : null;
                    Intrinsics.checkNotNull(numBoxInt);
                    if (numBoxInt.intValue() < 10) {
                        OTARepository oTARepository2 = getInstance;
                        final MineFragment mineFragment4 = mineFragment;
                        ThreadExtKt.ktxRunOnUi(oTARepository2, new Function1<OTARepository, Unit>() { // from class: com.qcwireless.smart.ui.mine.MineFragment$loadDataOnce$1$15$click$1$1$1.2
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(OTARepository oTARepository3) {
                                invoke2(oTARepository3);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull OTARepository ktxRunOnUi) {
                                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                                String string = mineFragment4.getString(R.string.qc_text_292);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                GlobalKt.showToast$default(string, 0, 1, null);
                            }
                        });
                        return Unit.a;
                    }
                    OTARepository oTARepository3 = getInstance;
                    final MineFragment mineFragment5 = mineFragment;
                    ThreadExtKt.ktxRunOnUi(oTARepository3, new Function1<OTARepository, Unit>() { // from class: com.qcwireless.smart.ui.mine.MineFragment$loadDataOnce$1$15$click$1$1$1.3
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(OTARepository oTARepository4) {
                            invoke2(oTARepository4);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull OTARepository ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            mineFragment5.showDfuDialog();
                        }
                    });
                }
                return Unit.a;
            }
        };
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.a;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MineFragment$loadDataOnce$1$15$click$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}
