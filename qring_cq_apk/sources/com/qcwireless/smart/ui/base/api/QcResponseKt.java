package com.qcwireless.smart.ui.base.api;

import com.qcwireless.smart.base.pref.UserConfig;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a^\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u000121\b\u0002\u0010\u0004\u001a+\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\u0002\b\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u0085\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\r\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00012+\b\u0002\u0010\u000e\u001a%\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000f¢\u0006\u0002\b\n2+\b\u0002\u0010\u0004\u001a%\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u000f¢\u0006\u0002\b\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u001a^\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u000121\b\u0002\u0010\u000e\u001a+\b\u0001\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0005¢\u0006\u0002\b\nH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"error", "Lcom/qcwireless/smart/ui/base/api/QcResponse;", "T", "", "errorBlock", "Lkotlin/Function3;", "Lkotlinx/coroutines/CoroutineScope;", "", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lcom/qcwireless/smart/ui/base/api/QcResponse;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeResponse", "Lcom/qcwireless/smart/ui/base/api/Result;", "successBlock", "Lkotlin/Function2;", "(Lcom/qcwireless/smart/ui/base/api/QcResponse;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "success", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class QcResponseKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.api.QcResponseKt$error$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/api/QcResponse;", "T", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.api.QcResponseKt$error$2", f = "QcResponse.kt", i = {}, l = {VendorConstants.Operation.SET_LOW_LATENCY_LEVEL}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QcResponse<? extends T>>, Object> {
        final /* synthetic */ Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> $errorBlock;
        final /* synthetic */ QcResponse<T> $this_error;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(QcResponse<? extends T> qcResponse, Function3<? super CoroutineScope, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$this_error = qcResponse;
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
                if (this.$this_error.getRetCode() == 401) {
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    companion.getInstance().setUserToken("15ef6eb5403406c1da0dc4a4defa2ea1");
                    companion.getInstance().save();
                }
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
            return this.$this_error;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super QcResponse<? extends T>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.api.QcResponseKt$executeResponse$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/api/Result;", "T", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.api.QcResponseKt$executeResponse$2", f = "QcResponse.kt", i = {}, l = {19, VendorConstants.Operation.SET_CONFIGURATION}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nQcResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QcResponse.kt\ncom/qcwireless/smart/ui/base/api/QcResponseKt$executeResponse$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,49:1\n1#2:50\n*E\n"})
    public static final class C04682<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends T>>, Object> {
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $errorBlock;
        final /* synthetic */ Function2<CoroutineScope, Continuation<? super Unit>, Object> $successBlock;
        final /* synthetic */ QcResponse<T> $this_executeResponse;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04682(QcResponse<? extends T> qcResponse, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function22, Continuation<? super C04682> continuation) {
            super(2, continuation);
            this.$this_executeResponse = qcResponse;
            this.$errorBlock = function2;
            this.$successBlock = function22;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04682 c04682 = new C04682(this.$this_executeResponse, this.$errorBlock, this.$successBlock, continuation);
            c04682.L$0 = obj;
            return c04682;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) throws java.lang.Throwable {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r5)
                goto L74
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L1a:
                kotlin.ResultKt.throwOnFailure(r5)
                goto L3a
            L1e:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                com.qcwireless.smart.ui.base.api.QcResponse<T> r1 = r4.$this_executeResponse
                int r1 = r1.getRetCode()
                if (r1 == 0) goto L67
                kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$errorBlock
                if (r1 == 0) goto L3a
                r4.label = r3
                java.lang.Object r5 = r1.invoke(r5, r4)
                if (r5 != r0) goto L3a
                return r0
            L3a:
                com.qcwireless.smart.ui.base.api.QcResponse<T> r5 = r4.$this_executeResponse
                int r5 = r5.getRetCode()
                r0 = 401(0x191, float:5.62E-43)
                if (r5 != r0) goto L56
                com.qcwireless.smart.base.pref.UserConfig$Companion r5 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                com.qcwireless.smart.base.pref.UserConfig r0 = r5.getInstance()
                java.lang.String r1 = "15ef6eb5403406c1da0dc4a4defa2ea1"
                r0.setUserToken(r1)
                com.qcwireless.smart.base.pref.UserConfig r5 = r5.getInstance()
                r5.save()
            L56:
                com.qcwireless.smart.ui.base.api.Result$Error r5 = new com.qcwireless.smart.ui.base.api.Result$Error
                java.io.IOException r0 = new java.io.IOException
                com.qcwireless.smart.ui.base.api.QcResponse<T> r1 = r4.$this_executeResponse
                java.lang.String r1 = r1.getMessage()
                r0.<init>(r1)
                r5.<init>(r0)
                goto L7f
            L67:
                kotlin.jvm.functions.Function2<kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$successBlock
                if (r1 == 0) goto L74
                r4.label = r2
                java.lang.Object r5 = r1.invoke(r5, r4)
                if (r5 != r0) goto L74
                return r0
            L74:
                com.qcwireless.smart.ui.base.api.Result$Success r5 = new com.qcwireless.smart.ui.base.api.Result$Success
                com.qcwireless.smart.ui.base.api.QcResponse<T> r0 = r4.$this_executeResponse
                java.lang.Object r0 = r0.getData()
                r5.<init>(r0)
            L7f:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.api.QcResponseKt.C04682.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Result<? extends T>> continuation) {
            return ((C04682) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.api.QcResponseKt$success$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003*\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "Lcom/qcwireless/smart/ui/base/api/QcResponse;", "T", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.api.QcResponseKt$success$2", f = "QcResponse.kt", i = {}, l = {34}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04692<T> extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super QcResponse<? extends T>>, Object> {
        final /* synthetic */ Function3<CoroutineScope, T, Continuation<? super Unit>, Object> $successBlock;
        final /* synthetic */ QcResponse<T> $this_success;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C04692(QcResponse<? extends T> qcResponse, Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super C04692> continuation) {
            super(2, continuation);
            this.$this_success = qcResponse;
            this.$successBlock = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04692 c04692 = new C04692(this.$this_success, this.$successBlock, continuation);
            c04692.L$0 = obj;
            return c04692;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to com.qcwireless.smart.ui.base.api.QcResponseKt$success$2<T> for r4v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r5)
                goto L39
            Lf:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r0)
                throw r5
            L17:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.L$0
                kotlinx.coroutines.CoroutineScope r5 = (kotlinx.coroutines.CoroutineScope) r5
                com.qcwireless.smart.ui.base.api.QcResponse<T> r1 = r4.$this_success
                int r1 = r1.getRetCode()
                if (r1 != 0) goto L39
                kotlin.jvm.functions.Function3<kotlinx.coroutines.CoroutineScope, T, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.$successBlock
                if (r1 == 0) goto L39
                com.qcwireless.smart.ui.base.api.QcResponse<T> r3 = r4.$this_success
                java.lang.Object r3 = r3.getData()
                r4.label = r2
                java.lang.Object r5 = r1.invoke(r5, r3, r4)
                if (r5 != r0) goto L39
                return r0
            L39:
                com.qcwireless.smart.ui.base.api.QcResponse<T> r5 = r4.$this_success
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.api.QcResponseKt.C04692.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super QcResponse<? extends T>> continuation) {
            return ((C04692) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    @Nullable
    public static final <T> Object error(@NotNull QcResponse<? extends T> qcResponse, @Nullable Function3<? super CoroutineScope, ? super Integer, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super QcResponse<? extends T>> continuation) {
        return CoroutineScopeKt.coroutineScope(new AnonymousClass2(qcResponse, function3, null), continuation);
    }

    public static /* synthetic */ Object error$default(QcResponse qcResponse, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function3 = null;
        }
        return error(qcResponse, function3, continuation);
    }

    @Nullable
    public static final <T> Object executeResponse(@NotNull QcResponse<? extends T> qcResponse, @Nullable Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function2, @Nullable Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> function22, @NotNull Continuation<? super Result<? extends T>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C04682(qcResponse, function22, function2, null), continuation);
    }

    public static /* synthetic */ Object executeResponse$default(QcResponse qcResponse, Function2 function2, Function2 function22, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function2 = null;
        }
        if ((i & 2) != 0) {
            function22 = null;
        }
        return executeResponse(qcResponse, function2, function22, continuation);
    }

    @Nullable
    public static final <T> Object success(@NotNull QcResponse<? extends T> qcResponse, @Nullable Function3<? super CoroutineScope, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, @NotNull Continuation<? super QcResponse<? extends T>> continuation) {
        return CoroutineScopeKt.coroutineScope(new C04692(qcResponse, function3, null), continuation);
    }

    public static /* synthetic */ Object success$default(QcResponse qcResponse, Function3 function3, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            function3 = null;
        }
        return success(qcResponse, function3, continuation);
    }
}
