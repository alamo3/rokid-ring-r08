package com.qcwireless.smart.ui.base.repository.mine;

import com.qcwireless.smart.ui.base.api.BaseRepository;
import com.qcwireless.smart.ui.base.bean.response.mine.UserLoginResp;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J5\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\fJ5\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/mine/RegisterRepository;", "Lcom/qcwireless/smart/ui/base/api/BaseRepository;", "()V", "register", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;", "account", "", "passWord", "type", "", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerChina", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RegisterRepository extends BaseRepository {

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2", f = "RegisterRepository.kt", i = {1, 2}, l = {24, 28, 28, VendorConstants.Operation.GET_INFO_REQ}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<UserLoginResp>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $account;
        final /* synthetic */ String $passWord;
        final /* synthetic */ int $type;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "userLoginResp", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$1", f = "RegisterRepository.kt", i = {}, l = {VendorConstants.Operation.SET_MMI}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, UserLoginResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<UserLoginResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<UserLoginResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    UserLoginResp userLoginResp = (UserLoginResp) this.L$0;
                    FlowCollector<NetState<UserLoginResp>> flowCollector = this.$$this$flow;
                    NetState<UserLoginResp> netState = new NetState<>(false, userLoginResp, 0, false, 12, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull UserLoginResp userLoginResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = userLoginResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$2", f = "RegisterRepository.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01012 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<UserLoginResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01012(FlowCollector<? super NetState<UserLoginResp>> flowCollector, Continuation<? super C01012> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<UserLoginResp>> flowCollector = this.$$this$flow;
                    NetState<UserLoginResp> netState = new NetState<>(false, null, i2, true, 3, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01012 c01012 = new C01012(this.$$this$flow, continuation);
                c01012.I$0 = i;
                return c01012.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, int i, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$account = str;
            this.$passWord = str2;
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$account, this.$passWord, this.$type, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0083 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
            /*
                r14 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L3a
                if (r1 == r5) goto L35
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L99
            L1a:
                r15 = move-exception
                goto L96
            L1d:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L25:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L84
            L2d:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L72
            L35:
                kotlin.ResultKt.throwOnFailure(r15)
                goto Lb2
            L3a:
                kotlin.ResultKt.throwOnFailure(r15)
                java.lang.Object r15 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r15 = (kotlinx.coroutines.flow.FlowCollector) r15
                java.lang.String r1 = r14.$account
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 != 0) goto L9c
                java.lang.String r1 = r14.$passWord
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 == 0) goto L52
                goto L9c
            L52:
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L1a
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r7, r5, r6)     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.bean.request.user.LoginRequest r5 = new com.qcwireless.smart.ui.base.bean.request.user.LoginRequest     // Catch: java.lang.Exception -> L1a
                java.lang.String r7 = r14.$account     // Catch: java.lang.Exception -> L1a
                java.lang.String r8 = r14.$passWord     // Catch: java.lang.Exception -> L1a
                int r9 = r14.$type     // Catch: java.lang.Exception -> L1a
                r5.<init>(r7, r8, r9)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r15     // Catch: java.lang.Exception -> L1a
                r14.label = r4     // Catch: java.lang.Exception -> L1a
                java.lang.Object r1 = r1.register(r5, r14)     // Catch: java.lang.Exception -> L1a
                if (r1 != r0) goto L6f
                return r0
            L6f:
                r13 = r1
                r1 = r15
                r15 = r13
            L72:
                com.qcwireless.smart.ui.base.api.QcResponse r15 = (com.qcwireless.smart.ui.base.api.QcResponse) r15     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$1 r4 = new com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$1     // Catch: java.lang.Exception -> L1a
                r4.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r1     // Catch: java.lang.Exception -> L1a
                r14.label = r3     // Catch: java.lang.Exception -> L1a
                java.lang.Object r15 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r15, r4, r14)     // Catch: java.lang.Exception -> L1a
                if (r15 != r0) goto L84
                return r0
            L84:
                com.qcwireless.smart.ui.base.api.QcResponse r15 = (com.qcwireless.smart.ui.base.api.QcResponse) r15     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$2 r3 = new com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$2$2     // Catch: java.lang.Exception -> L1a
                r3.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r6     // Catch: java.lang.Exception -> L1a
                r14.label = r2     // Catch: java.lang.Exception -> L1a
                java.lang.Object r15 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r15, r3, r14)     // Catch: java.lang.Exception -> L1a
                if (r15 != r0) goto L99
                return r0
            L96:
                r15.printStackTrace()
            L99:
                kotlin.Unit r15 = kotlin.Unit.a
                return r15
            L9c:
                com.qcwireless.smart.ui.base.repository.mine.NetState r1 = new com.qcwireless.smart.ui.base.repository.mine.NetState
                r11 = 3
                r12 = 0
                r7 = 0
                r8 = 0
                r9 = -10001(0xffffffffffffd8ef, float:NaN)
                r10 = 0
                r6 = r1
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r14.label = r5
                java.lang.Object r15 = r15.emit(r1, r14)
                if (r15 != r0) goto Lb2
                return r0
            Lb2:
                kotlin.Unit r15 = kotlin.Unit.a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<UserLoginResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$3", f = "RegisterRepository.kt", i = {}, l = {37}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<UserLoginResp>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(true, null, -10002, false, 10, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<UserLoginResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$register$4", f = "RegisterRepository.kt", i = {}, l = {39}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<UserLoginResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, true, 3, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<UserLoginResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2", f = "RegisterRepository.kt", i = {1, 2}, l = {45, 49, 49, 51}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C06162 extends SuspendLambda implements Function2<FlowCollector<? super NetState<UserLoginResp>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $account;
        final /* synthetic */ String $passWord;
        final /* synthetic */ int $type;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "userLoginResp", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$1", f = "RegisterRepository.kt", i = {}, l = {50}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, UserLoginResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<UserLoginResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<UserLoginResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    UserLoginResp userLoginResp = (UserLoginResp) this.L$0;
                    FlowCollector<NetState<UserLoginResp>> flowCollector = this.$$this$flow;
                    NetState<UserLoginResp> netState = new NetState<>(false, userLoginResp, 0, false, 12, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Override // kotlin.jvm.functions.Function3
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull UserLoginResp userLoginResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = userLoginResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$2", f = "RegisterRepository.kt", i = {}, l = {52}, m = "invokeSuspend", n = {}, s = {})
        public static final class C01022 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<UserLoginResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01022(FlowCollector<? super NetState<UserLoginResp>> flowCollector, Continuation<? super C01022> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Integer num, Continuation<? super Unit> continuation) {
                return invoke(coroutineScope, num.intValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i2 = this.I$0;
                    FlowCollector<NetState<UserLoginResp>> flowCollector = this.$$this$flow;
                    NetState<UserLoginResp> netState = new NetState<>(false, null, i2, true, 3, null);
                    this.label = 1;
                    if (flowCollector.emit(netState, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                C01022 c01022 = new C01022(this.$$this$flow, continuation);
                c01022.I$0 = i;
                return c01022.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06162(String str, String str2, int i, Continuation<? super C06162> continuation) {
            super(2, continuation);
            this.$account = str;
            this.$passWord = str2;
            this.$type = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06162 c06162 = new C06162(this.$account, this.$passWord, this.$type, continuation);
            c06162.L$0 = obj;
            return c06162;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x0082 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
            /*
                r14 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r14.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L3a
                if (r1 == r5) goto L35
                if (r1 == r4) goto L2d
                if (r1 == r3) goto L25
                if (r1 != r2) goto L1d
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L98
            L1a:
                r15 = move-exception
                goto L95
            L1d:
                java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r15.<init>(r0)
                throw r15
            L25:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L83
            L2d:
                java.lang.Object r1 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r15)     // Catch: java.lang.Exception -> L1a
                goto L71
            L35:
                kotlin.ResultKt.throwOnFailure(r15)
                goto Lb1
            L3a:
                kotlin.ResultKt.throwOnFailure(r15)
                java.lang.Object r15 = r14.L$0
                kotlinx.coroutines.flow.FlowCollector r15 = (kotlinx.coroutines.flow.FlowCollector) r15
                java.lang.String r1 = r14.$account
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 != 0) goto L9b
                java.lang.String r1 = r14.$passWord
                boolean r1 = kotlin.text.StringsKt.isBlank(r1)
                if (r1 == 0) goto L52
                goto L9b
            L52:
                com.qcwireless.smart.ui.base.api.QcRetrofitChinaClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitChinaClient.b     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.api.QcService r1 = r1.getService()     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.bean.request.user.LoginRequest r5 = new com.qcwireless.smart.ui.base.bean.request.user.LoginRequest     // Catch: java.lang.Exception -> L1a
                java.lang.String r7 = r14.$account     // Catch: java.lang.Exception -> L1a
                java.lang.String r8 = r14.$passWord     // Catch: java.lang.Exception -> L1a
                int r9 = r14.$type     // Catch: java.lang.Exception -> L1a
                r5.<init>(r7, r8, r9)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r15     // Catch: java.lang.Exception -> L1a
                r14.label = r4     // Catch: java.lang.Exception -> L1a
                java.lang.Object r1 = r1.register(r5, r14)     // Catch: java.lang.Exception -> L1a
                if (r1 != r0) goto L6e
                return r0
            L6e:
                r13 = r1
                r1 = r15
                r15 = r13
            L71:
                com.qcwireless.smart.ui.base.api.QcResponse r15 = (com.qcwireless.smart.ui.base.api.QcResponse) r15     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$1 r4 = new com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$1     // Catch: java.lang.Exception -> L1a
                r4.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r1     // Catch: java.lang.Exception -> L1a
                r14.label = r3     // Catch: java.lang.Exception -> L1a
                java.lang.Object r15 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r15, r4, r14)     // Catch: java.lang.Exception -> L1a
                if (r15 != r0) goto L83
                return r0
            L83:
                com.qcwireless.smart.ui.base.api.QcResponse r15 = (com.qcwireless.smart.ui.base.api.QcResponse) r15     // Catch: java.lang.Exception -> L1a
                com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$2 r3 = new com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$2$2     // Catch: java.lang.Exception -> L1a
                r3.<init>(r1, r6)     // Catch: java.lang.Exception -> L1a
                r14.L$0 = r6     // Catch: java.lang.Exception -> L1a
                r14.label = r2     // Catch: java.lang.Exception -> L1a
                java.lang.Object r15 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r15, r3, r14)     // Catch: java.lang.Exception -> L1a
                if (r15 != r0) goto L98
                return r0
            L95:
                r15.printStackTrace()
            L98:
                kotlin.Unit r15 = kotlin.Unit.a
                return r15
            L9b:
                com.qcwireless.smart.ui.base.repository.mine.NetState r1 = new com.qcwireless.smart.ui.base.repository.mine.NetState
                r11 = 3
                r12 = 0
                r7 = 0
                r8 = 0
                r9 = -10001(0xffffffffffffd8ef, float:NaN)
                r10 = 0
                r6 = r1
                r6.<init>(r7, r8, r9, r10, r11, r12)
                r14.label = r5
                java.lang.Object r15 = r15.emit(r1, r14)
                if (r15 != r0) goto Lb1
                return r0
            Lb1:
                kotlin.Unit r15 = kotlin.Unit.a
                return r15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository.C06162.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<UserLoginResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06162) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$3", f = "RegisterRepository.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06173 extends SuspendLambda implements Function2<FlowCollector<? super NetState<UserLoginResp>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06173(Continuation<? super C06173> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06173 c06173 = new C06173(continuation);
            c06173.L$0 = obj;
            return c06173;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(true, null, -10002, false, 10, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<UserLoginResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06173) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/mine/UserLoginResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.mine.RegisterRepository$registerChina$4", f = "RegisterRepository.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06184 extends SuspendLambda implements Function3<FlowCollector<? super NetState<UserLoginResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06184(Continuation<? super C06184> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                NetState netState = new NetState(false, null, -11111, true, 3, null);
                this.label = 1;
                if (flowCollector.emit(netState, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function3
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<UserLoginResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C06184 c06184 = new C06184(continuation);
            c06184.L$0 = flowCollector;
            return c06184.invokeSuspend(Unit.a);
        }
    }

    @Nullable
    public final Object register(@NotNull String str, @NotNull String str2, int i, @NotNull Continuation<? super Flow<NetState<UserLoginResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(str, str2, i, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null));
    }

    @Nullable
    public final Object registerChina(@NotNull String str, @NotNull String str2, int i, @NotNull Continuation<? super Flow<NetState<UserLoginResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06162(str, str2, i, null)), new C06173(null)), Dispatchers.getIO()), new C06184(null));
    }
}
