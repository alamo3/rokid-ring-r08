package com.qcwireless.smart.ui.base.repository.healthy;

import com.baidu.location.LocationConst;
import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.bean.request.app.AiChatBean;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcDeviceSettingDao;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.home.healthy.bean.DFUInformationBean;
import com.qcwireless.smart.ui.home.healthy.bean.WatchFaceVersionBean;
import com.realsil.sdk.bbpro.vendor.VendorConstants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 #2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\tJ\u001b\u0010\u0014\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J5\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001a0\u00062\u0006\u0010\u0016\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u001a0\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "", "<init>", "()V", "", "mac", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/home/healthy/bean/DFUInformationBean;", "getFirmwareInfo", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;", "deviceSettingEntity", "", "saveDfuInformation", "(Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;)V", "Lcom/qcwireless/smart/ui/home/healthy/bean/WatchFaceVersionBean;", "watchFaceBean", "saveWatchFaceVersion", "(Lcom/qcwireless/smart/ui/home/healthy/bean/WatchFaceVersionBean;)V", "getLocalWatchFaceVersion", "saveDeviceSetting", "(Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "", "Lcom/qcwireless/smart/ui/base/bean/request/app/AiChatBean;", "messages", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "aiChatGPT", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTokenNotLogin", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "qcDeviceSettingDao", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthyRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,131:1\n49#2:132\n51#2:136\n49#2:137\n51#2:141\n46#3:133\n51#3:135\n46#3:138\n51#3:140\n105#4:134\n105#4:139\n*S KotlinDebug\n*F\n+ 1 HealthyRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository\n*L\n37#1:132\n37#1:136\n73#1:137\n73#1:141\n37#1:133\n37#1:135\n73#1:138\n73#1:140\n37#1:134\n73#1:139\n*E\n"})
public final class HealthyRepository {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<HealthyRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HealthyRepository invoke() {
            return new HealthyRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcDeviceSettingDao qcDeviceSettingDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcDeviceSettingDao();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HealthyRepository getGetInstance() {
            return (HealthyRepository) HealthyRepository.c.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/request/app/AiChatBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2", f = "HealthyRepository.kt", i = {0, 1, 2, 3}, l = {94, 94, 96, 100}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "e"}, s = {"L$0", "L$0", "L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<AiChatBean>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<AiChatBean> $messages;
        final /* synthetic */ String $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "tokenResp", "Lcom/qcwireless/smart/ui/base/bean/request/app/AiChatBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$1", f = "HealthyRepository.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, AiChatBean, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<AiChatBean>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<AiChatBean>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    AiChatBean aiChatBean = (AiChatBean) this.L$0;
                    FlowCollector<NetState<AiChatBean>> flowCollector = this.$$this$flow;
                    NetState<AiChatBean> netState = new NetState<>(false, aiChatBean, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull AiChatBean aiChatBean, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = aiChatBean;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$2", f = "HealthyRepository.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00792 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<AiChatBean>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00792(FlowCollector<? super NetState<AiChatBean>> flowCollector, Continuation<? super C00792> continuation) {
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
                    FlowCollector<NetState<AiChatBean>> flowCollector = this.$$this$flow;
                    NetState<AiChatBean> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00792 c00792 = new C00792(this.$$this$flow, continuation);
                c00792.I$0 = i;
                return c00792.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, List<AiChatBean> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uid = str;
            this.$messages = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$uid, this.$messages, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[RETURN] */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.flow.FlowCollector] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        jadx.core.utils.exceptions.JadxRuntimeException: Not class type: int
        	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:59)
        	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:32)
        	at jadx.core.dex.nodes.RootNode.resolveClass(RootNode.java:508)
        	at jadx.core.dex.nodes.utils.TypeUtils.getClassTypeVars(TypeUtils.java:53)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:175)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) throws java.lang.Throwable {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.label
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 0
                r6 = 1
                if (r1 == 0) goto L41
                if (r1 == r6) goto L39
                if (r1 == r4) goto L31
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r0 = r11.L$0
                java.lang.Exception r0 = (java.lang.Exception) r0
                kotlin.ResultKt.throwOnFailure(r12)
                goto L9d
            L1e:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L26:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L2f
                goto La0
            L2f:
                r12 = move-exception
                goto L83
            L31:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L2f
                goto L71
            L39:
                java.lang.Object r1 = r11.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r12)     // Catch: java.lang.Exception -> L2f
                goto L5f
            L41:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.L$0
                r1 = r12
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r12 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L2f
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r12 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r12, r7, r6, r5)     // Catch: java.lang.Exception -> L2f
                java.lang.String r7 = r11.$uid     // Catch: java.lang.Exception -> L2f
                java.util.List<com.qcwireless.smart.ui.base.bean.request.app.AiChatBean> r8 = r11.$messages     // Catch: java.lang.Exception -> L2f
                r11.L$0 = r1     // Catch: java.lang.Exception -> L2f
                r11.label = r6     // Catch: java.lang.Exception -> L2f
                java.lang.Object r12 = r12.aiChatGPT(r7, r8, r11)     // Catch: java.lang.Exception -> L2f
                if (r12 != r0) goto L5f
                return r0
            L5f:
                com.qcwireless.smart.ui.base.api.QcResponse r12 = (com.qcwireless.smart.ui.base.api.QcResponse) r12     // Catch: java.lang.Exception -> L2f
                com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$1 r6 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$1     // Catch: java.lang.Exception -> L2f
                r6.<init>(r1, r5)     // Catch: java.lang.Exception -> L2f
                r11.L$0 = r1     // Catch: java.lang.Exception -> L2f
                r11.label = r4     // Catch: java.lang.Exception -> L2f
                java.lang.Object r12 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r12, r6, r11)     // Catch: java.lang.Exception -> L2f
                if (r12 != r0) goto L71
                return r0
            L71:
                com.qcwireless.smart.ui.base.api.QcResponse r12 = (com.qcwireless.smart.ui.base.api.QcResponse) r12     // Catch: java.lang.Exception -> L2f
                com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$2 r4 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$2$2     // Catch: java.lang.Exception -> L2f
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L2f
                r11.L$0 = r1     // Catch: java.lang.Exception -> L2f
                r11.label = r3     // Catch: java.lang.Exception -> L2f
                java.lang.Object r12 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r12, r4, r11)     // Catch: java.lang.Exception -> L2f
                if (r12 != r0) goto La0
                return r0
            L83:
                com.qcwireless.smart.ui.base.repository.mine.NetState r10 = new com.qcwireless.smart.ui.base.repository.mine.NetState
                r8 = 11
                r9 = 0
                r4 = 0
                r5 = 0
                r6 = -11111(0xffffffffffffd499, float:NaN)
                r7 = 0
                r3 = r10
                r3.<init>(r4, r5, r6, r7, r8, r9)
                r11.L$0 = r12
                r11.label = r2
                java.lang.Object r1 = r1.emit(r10, r11)
                if (r1 != r0) goto L9c
                return r0
            L9c:
                r0 = r12
            L9d:
                r0.printStackTrace()
            La0:
                kotlin.Unit r12 = kotlin.Unit.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<AiChatBean>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/request/app/AiChatBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$3", f = "HealthyRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<AiChatBean>>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<AiChatBean>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/request/app/AiChatBean;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$aiChatGPT$4", f = "HealthyRepository.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<AiChatBean>>, Throwable, Continuation<? super Unit>, Object> {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<AiChatBean>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$2", f = "HealthyRepository.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05412 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05412(String str, Continuation<? super C05412> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05412 c05412 = HealthyRepository.this.new C05412(this.$mac, continuation);
            c05412.L$0 = obj;
            return c05412;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = HealthyRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DFUInfo");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05412) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/DFUInformationBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$4", f = "HealthyRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05424 extends SuspendLambda implements Function2<FlowCollector<? super DFUInformationBean>, Continuation<? super Unit>, Object> {
        int label;

        public C05424(Continuation<? super C05424> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05424(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DFUInformationBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05424) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/DFUInformationBean;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$5", f = "HealthyRepository.kt", i = {}, l = {VendorConstants.Operation.SET_APT_NR_ON_OFF}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass5 extends SuspendLambda implements Function3<FlowCollector<? super DFUInformationBean>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(String str, Continuation<? super AnonymousClass5> continuation) {
            super(3, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                ((Throwable) this.L$1).printStackTrace();
                XLog.i(Unit.a);
                final HealthyRepository healthyRepository = HealthyRepository.this;
                final String str = this.$mac;
                ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super DFUInformationBean>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.getFirmwareInfo.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super DFUInformationBean> flowCollector2) {
                        invoke2(flowCollector2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FlowCollector<? super DFUInformationBean> ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        healthyRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.DFUInfo", MoshiUtilsKt.toJson(new DFUInformationBean())));
                    }
                });
                DFUInformationBean dFUInformationBean = new DFUInformationBean();
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(dFUInformationBean, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DFUInformationBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass5 anonymousClass5 = HealthyRepository.this.new AnonymousClass5(this.$mac, continuation);
            anonymousClass5.L$0 = flowCollector;
            anonymousClass5.L$1 = th;
            return anonymousClass5.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$2", f = "HealthyRepository.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05432 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05432(String str, Continuation<? super C05432> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05432 c05432 = HealthyRepository.this.new C05432(this.$mac, continuation);
            c05432.L$0 = obj;
            return c05432;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = HealthyRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.WatchFaceMarketVersion");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05432) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/WatchFaceVersionBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$4", f = "HealthyRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05444 extends SuspendLambda implements Function2<FlowCollector<? super WatchFaceVersionBean>, Continuation<? super Unit>, Object> {
        int label;

        public C05444(Continuation<? super C05444> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05444(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceVersionBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05444) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/WatchFaceVersionBean;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$5", f = "HealthyRepository.kt", i = {}, l = {82}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05455 extends SuspendLambda implements Function3<FlowCollector<? super WatchFaceVersionBean>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05455(String str, Continuation<? super C05455> continuation) {
            super(3, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                final HealthyRepository healthyRepository = HealthyRepository.this;
                final String str = this.$mac;
                ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super WatchFaceVersionBean>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.getLocalWatchFaceVersion.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super WatchFaceVersionBean> flowCollector2) {
                        invoke2(flowCollector2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FlowCollector<? super WatchFaceVersionBean> ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        healthyRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.WatchFaceMarketVersion", MoshiUtilsKt.toJson(new WatchFaceVersionBean(UserConfig.INSTANCE.getInstance().getHwVersion(), "0"))));
                    }
                });
                WatchFaceVersionBean watchFaceVersionBean = new WatchFaceVersionBean(UserConfig.INSTANCE.getInstance().getHwVersion(), "0");
                this.label = 1;
                if (flowCollector.emit(watchFaceVersionBean, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super WatchFaceVersionBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05455 c05455 = HealthyRepository.this.new C05455(this.$mac, continuation);
            c05455.L$0 = flowCollector;
            return c05455.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2", f = "HealthyRepository.kt", i = {0, 1}, l = {111, 111, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C05462 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "tokenResp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$1", f = "HealthyRepository.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$2", f = "HealthyRepository.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00802 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00802(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C00802> continuation) {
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
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00802 c00802 = new C00802(this.$$this$flow, continuation);
                c00802.I$0 = i;
                return c00802.invokeSuspend(Unit.a);
            }
        }

        public C05462(Continuation<? super C05462> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05462 c05462 = new C05462(continuation);
            c05462.L$0 = obj;
            return c05462;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L75
            L16:
                r9 = move-exception
                goto L72
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L60
            L28:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L4e
            L30:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = "qcwx_android"
                r8.L$0 = r9     // Catch: java.lang.Exception -> L16
                r8.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.getToken(r6, r8)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L4b
                return r0
            L4b:
                r7 = r1
                r1 = r9
                r9 = r7
            L4e:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r1     // Catch: java.lang.Exception -> L16
                r8.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r9, r4, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L60
                return r0
            L60:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r5     // Catch: java.lang.Exception -> L16
                r8.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r9, r3, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L75
                return r0
            L72:
                r9.printStackTrace()
            L75:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.C05462.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05462) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$3", f = "HealthyRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05473 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C05473(Continuation<? super C05473> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05473(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05473) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getTokenNotLogin$4", f = "HealthyRepository.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05484 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05484(Continuation<? super C05484> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05484 c05484 = new C05484(continuation);
            c05484.L$0 = flowCollector;
            return c05484.invokeSuspend(Unit.a);
        }
    }

    @Nullable
    public final Object aiChatGPT(@NotNull String str, @NotNull List<AiChatBean> list, @NotNull Continuation<? super Flow<NetState<AiChatBean>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(str, list, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null));
    }

    @Nullable
    public final Object getFirmwareInfo(@NotNull String str, @NotNull Continuation<? super Flow<DFUInformationBean>> continuation) {
        final Flow flow = FlowKt.flow(new C05412(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<DFUInformationBean>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 HealthyRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n38#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 HealthyRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository\n*L\n38#1:52\n38#1:53\n38#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1$2", f = "HealthyRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$lambda$0$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$lambda$0$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getFirmwareInfo$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DFUInformationBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05424(null)), Dispatchers.getIO()), new AnonymousClass5(str, null));
    }

    @Nullable
    public final Object getLocalWatchFaceVersion(@NotNull String str, @NotNull Continuation<? super Flow<WatchFaceVersionBean>> continuation) {
        final Flow flow = FlowKt.flow(new C05432(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<WatchFaceVersionBean>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 HealthyRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n74#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 HealthyRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository\n*L\n74#1:52\n74#1:53\n74#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1$2", f = "HealthyRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$lambda$1$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$lambda$1$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository$getLocalWatchFaceVersion$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super WatchFaceVersionBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05444(null)), Dispatchers.getIO()), new C05455(str, null));
    }

    @Nullable
    public final Object getTokenNotLogin(@NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05462(null)), new C05473(null)), Dispatchers.getIO()), new C05484(null));
    }

    @Nullable
    public final Object saveDeviceSetting(@NotNull final DeviceSettingEntity deviceSettingEntity, @NotNull Continuation<? super Unit> continuation) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.saveDeviceSetting.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyRepository healthyRepository) {
                invoke2(healthyRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(deviceSettingEntity);
            }
        });
        return Unit.a;
    }

    public final void saveDfuInformation(@NotNull final DeviceSettingEntity deviceSettingEntity) {
        Intrinsics.checkNotNullParameter(deviceSettingEntity, "deviceSettingEntity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.saveDfuInformation.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyRepository healthyRepository) {
                invoke2(healthyRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(deviceSettingEntity);
            }
        });
    }

    public final void saveWatchFaceVersion(@NotNull final WatchFaceVersionBean watchFaceBean) {
        Intrinsics.checkNotNullParameter(watchFaceBean, "watchFaceBean");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository.saveWatchFaceVersion.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyRepository healthyRepository) {
                invoke2(healthyRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchFaceMarketVersion", MoshiUtilsKt.toJson(watchFaceBean)));
            }
        });
    }
}
