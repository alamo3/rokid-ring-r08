package com.qcwireless.smart.ui.base.api;

import com.qcwireless.smart.base.pref.UserConfig;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aH\u0010\u0000\u001a\u00020\u0001*\u00020\u000121\b\u0002\u0010\u0002\u001a+\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003¢\u0006\u0002\b\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\n\u001aH\u0010\u000b\u001a\u00020\u0001*\u00020\u000121\b\u0002\u0010\f\u001a+\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b\u0018\u00010\u0003¢\u0006\u0002\b\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"error", "Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;", "errorBlock", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "successBlock", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class QcNoDataResponseKt {

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.api.QcNoDataResponseKt$error$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.api.QcNoDataResponseKt$error$2", f = "QcNoDataResponse.kt", i = {}, l = {23}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QcNoDataResponse>, Object> {
        final /* synthetic */ Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> $errorBlock;
        final /* synthetic */ QcNoDataResponse $this_error;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(QcNoDataResponse qcNoDataResponse, Function3<? super CoroutineScope, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_error = qcNoDataResponse;
            this.$errorBlock = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_error, this.$errorBlock, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> function3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (this.$this_error.getRetCode() != 0 && (function3 = this.$errorBlock) != null) {
                    Integer numBoxInt = Boxing.boxInt(this.$this_error.getRetCode());
                    this.label = 1;
                    if (function3.invoke(coroutineScope, numBoxInt, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.$this_error.getRetCode() == 401) {
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setUserToken("15ef6eb5403406c1da0dc4a4defa2ea1");
                companion.getInstance().save();
            }
            return this.$this_error;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super QcNoDataResponse> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.api.QcNoDataResponseKt$success$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/api/QcNoDataResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.api.QcNoDataResponseKt$success$2", f = "QcNoDataResponse.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QcNoDataResponse>, Object> {
        final /* synthetic */ Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> $successBlock;
        final /* synthetic */ QcNoDataResponse $this_success;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04672(QcNoDataResponse qcNoDataResponse, Function3<? super CoroutineScope, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super C04672> continuation) {
            super(2, continuation);
            this.$this_success = qcNoDataResponse;
            this.$successBlock = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04672 c04672 = new C04672(this.$this_success, this.$successBlock, continuation);
            c04672.L$0 = obj;
            return c04672;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> function3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                if (this.$this_success.getRetCode() == 0 && (function3 = this.$successBlock) != null) {
                    Integer numBoxInt = Boxing.boxInt(this.$this_success.getRetCode());
                    this.label = 1;
                    if (function3.invoke(coroutineScope, numBoxInt, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return this.$this_success;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super QcNoDataResponse> continuation) {
            return ((C04672) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    @Nullable
    public static final Object error(@NotNull QcNoDataResponse qcNoDataResponse, @Nullable Function3<? super CoroutineScope, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super QcNoDataResponse> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(qcNoDataResponse, function3, null), continuation);
    }

    public static /* synthetic */ Object error$default(QcNoDataResponse qcNoDataResponse, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function3 = null;
        }
        return error(qcNoDataResponse, function3, continuation);
    }

    @Nullable
    public static final Object success(@NotNull QcNoDataResponse qcNoDataResponse, @Nullable Function3<? super CoroutineScope, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super QcNoDataResponse> continuation) {
        return CoroutineScopeKt.coroutineScope(new C04672(qcNoDataResponse, function3, null), continuation);
    }

    public static /* synthetic */ Object success$default(QcNoDataResponse qcNoDataResponse, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function3 = null;
        }
        return success(qcNoDataResponse, function3, continuation);
    }
}
