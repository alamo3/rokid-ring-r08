package com.qcwireless.smart.ui.base.repository.healthy;

import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.BpReadConformReq;
import com.oudmon.ble.base.communication.req.ReadPressureReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BpDataRsp;
import com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.bean.response.healthy.BpDownResp;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.ManualBloodPressureDao;
import com.qcwireless.smart.ui.base.repository.dao.QcBloodPressureDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.realsil.sdk.bbpro.core.protocol.Contract;
import com.realsil.sdk.bbpro.internal.BaseConnectionManager;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0014\u0010\nJ%\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001e\u001a\u00020\u000f¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0$0#H\u0086@ø\u0001\u0000¢\u0006\u0004\b%\u0010&J#\u0010)\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u001f2\u0006\u0010+\u001a\u00020\u000f¢\u0006\u0004\b-\u0010\"J\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020,0\u001f2\u0006\u0010+\u001a\u00020\u000f¢\u0006\u0004\b.\u0010\"J%\u00103\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u000b2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u000200¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u0004\u0018\u00010,¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0004¢\u0006\u0004\b7\u0010\u0003J)\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011082\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006E"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "", "<init>", "()V", "", "syncAutoBpConfirm", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "Lcom/oudmon/ble/base/communication/rsp/ReadBlePressureRsp;", "result", "syncManualBp", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "", "year", "month", "day", "", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "syncAutoBp", "", "start", "end", "", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodPressureEntity;", "queryBpByDate", "(JJ)Ljava/util/List;", "queryLastBp", "()Lcom/qcwireless/smart/ui/base/repository/entity/BloodPressureEntity;", "mac", "", "Lcom/qcwireless/smart/ui/base/view/QBloodPressureChartHomeView$BpDataBean;", "queryLastBpValue", "(Ljava/lang/String;)Ljava/util/List;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateBpDetailToServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "lastSyncId", "downBpFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "date", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodPressureManualEntity;", "queryManualBloodPressure", "queryManualBloodPressureAll", "manualTime", "", "sbp", "dbp", "saveManualBloodPressure", "(IBB)V", "queryLastManualBloodPressureDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/BloodPressureManualEntity;", "deleteData", "", "calendarBloodPressure", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodPressureDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodPressureDao;", "bloodPressureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodPressureDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodPressureDao;", "bloodPressureManualDao", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodPressureRepository {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<BloodPressureRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BloodPressureRepository invoke() {
            return new BloodPressureRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcBloodPressureDao bloodPressureDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManualBloodPressureDao bloodPressureManualDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BloodPressureRepository getGetInstance() {
            return (BloodPressureRepository) BloodPressureRepository.d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/BpDownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2", f = "BloodPressureRepository.kt", i = {0, 1}, l = {BaseConnectionManager.STATE_DATA_PREPARED, BaseConnectionManager.STATE_DATA_PREPARED, 266}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends BpDownResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/BpDownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$1", f = "BloodPressureRepository.kt", i = {}, l = {BaseConnectionManager.STATE_DATA_SYNC_FAILED}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends BpDownResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<BpDownResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<BpDownResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends BpDownResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<BpDownResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<BpDownResp>>> flowCollector = this.$$this$flow;
                    NetState<List<BpDownResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<BpDownResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$2", f = "BloodPressureRepository.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00772 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<BpDownResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00772(FlowCollector<? super NetState<List<BpDownResp>>> flowCollector, Continuation<? super C00772> continuation) {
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
                    FlowCollector<NetState<List<BpDownResp>>> flowCollector = this.$$this$flow;
                    NetState<List<BpDownResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00772 c00772 = new C00772(this.$$this$flow, continuation);
                c00772.I$0 = i;
                return c00772.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(long j, long j2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$uid = j;
            this.$lastSyncId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$uid, this.$lastSyncId, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends BpDownResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<BpDownResp>>>) flowCollector, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0079 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) throws java.lang.Throwable {
            /*
                r13 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r13.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L2e
                if (r1 == r4) goto L26
                if (r1 == r3) goto L1e
                if (r1 != r2) goto L16
                kotlin.ResultKt.throwOnFailure(r14)
                goto L7a
            L16:
                java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r14.<init>(r0)
                throw r14
            L1e:
                java.lang.Object r1 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r14)
                goto L68
            L26:
                java.lang.Object r1 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r14)
                goto L56
            L2e:
                kotlin.ResultKt.throwOnFailure(r14)
                java.lang.Object r14 = r13.L$0
                kotlinx.coroutines.flow.FlowCollector r14 = (kotlinx.coroutines.flow.FlowCollector) r14
                com.qcwireless.smart.ui.base.bean.request.healthy.BpDownRequest r1 = new com.qcwireless.smart.ui.base.bean.request.healthy.BpDownRequest
                long r7 = r13.$uid
                long r9 = r13.$lastSyncId
                r11 = 30
                r6 = r1
                r6.<init>(r7, r9, r11)
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r6 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r6 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r6, r7, r4, r5)
                r13.L$0 = r14
                r13.label = r4
                java.lang.Object r1 = r6.downBp(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$2$2
                r3.<init>(r1, r5)
                r13.L$0 = r5
                r13.label = r2
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r14, r3, r13)
                if (r14 != r0) goto L7a
                return r0
            L7a:
                kotlin.Unit r14 = kotlin.Unit.a
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<BpDownResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/BpDownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$3", f = "BloodPressureRepository.kt", i = {}, l = {270}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends BpDownResp>>>, Continuation<? super Unit>, Object> {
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

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends BpDownResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<BpDownResp>>>) flowCollector, continuation);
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

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<BpDownResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/BpDownResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$downBpFromServer$4", f = "BloodPressureRepository.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends BpDownResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends BpDownResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<BpDownResp>>>) flowCollector, th, continuation);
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
                NetState netState = new NetState(false, null, -11111, true, 3, null);
                this.L$0 = null;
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
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<BpDownResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$2", f = "BloodPressureRepository.kt", i = {0, 1}, l = {249, 249, 251}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C05342 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$2$1", f = "BloodPressureRepository.kt", i = {}, l = {250}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    FlowCollector<NetState<Integer>> flowCollector = this.$$this$flow;
                    NetState<Integer> netState = new NetState<>(false, Boxing.boxInt(1), 0, false, 12, null);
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
                return new AnonymousClass1(this.$$this$flow, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$2$2", f = "BloodPressureRepository.kt", i = {}, l = {252}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00782 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00782(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00782> continuation) {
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
                    FlowCollector<NetState<Integer>> flowCollector = this.$$this$flow;
                    NetState<Integer> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00782 c00782 = new C00782(this.$$this$flow, continuation);
                c00782.I$0 = i;
                return c00782.invokeSuspend(Unit.a);
            }
        }

        public C05342(Continuation<? super C05342> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05342 c05342 = BloodPressureRepository.this.new C05342(continuation);
            c05342.L$0 = obj;
            return c05342;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00fa A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 272
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.C05342.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05342) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$3", f = "BloodPressureRepository.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05353 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05353(Continuation<? super C05353> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05353 c05353 = new C05353(continuation);
            c05353.L$0 = obj;
            return c05353;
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05353) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$updateBpDetailToServer$4", f = "BloodPressureRepository.kt", i = {}, l = {Contract.CMD_SET_VERSION.V1_3}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05364 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05364(Continuation<? super C05364> continuation) {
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
                ((Throwable) this.L$1).printStackTrace();
                NetState netState = new NetState(false, null, -11111, true, 3, null);
                this.L$0 = null;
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05364 c05364 = new C05364(continuation);
            c05364.L$0 = flowCollector;
            c05364.L$1 = th;
            return c05364.invokeSuspend(Unit.a);
        }
    }

    public BloodPressureRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.bloodPressureDao = companion.getDatabase(companion2.getCONTEXT()).qcBloodPressureDao();
        this.bloodPressureManualDao = companion.getDatabase(companion2.getCONTEXT()).manualBloodPressureDao();
    }

    private final Calendar getSchemeCalendar(int year, int month, int day, String text) {
        Calendar calendar = new Calendar();
        calendar.setYear(year);
        calendar.setMonth(month);
        calendar.setDay(day);
        calendar.setSchemeColor(-65536);
        calendar.setScheme(text);
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncAutoBp$lambda$0(BloodPressureRepository this$0, BaseDeviceResult result, BpDataRsp bpDataRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (bpDataRsp.getBpDataEntity() != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new BloodPressureRepository$syncAutoBp$1$1(bpDataRsp, this$0, null), 3, null);
        } else {
            this$0.syncManualBp(result);
            XLog.i("同步手动血压");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncAutoBpConfirm() {
        CommandHandle.getInstance().executeReqCmdNoCallback(new BpReadConformReq(true));
    }

    private final void syncManualBp(final BaseDeviceResult<ReadBlePressureRsp> result) {
        CommandHandle.getInstance().executeReqCmd(new ReadPressureReq(0L), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.c
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                BloodPressureRepository.syncManualBp$lambda$1(this.a, result, (ReadBlePressureRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncManualBp$lambda$1(BloodPressureRepository this$0, final BaseDeviceResult result, final ReadBlePressureRsp readBlePressureRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        XLog.i("血压数据长度:" + readBlePressureRsp.getValueList().size());
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodPressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$syncManualBp$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureRepository bloodPressureRepository) {
                invoke2(bloodPressureRepository);
                return Unit.a;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0062  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository r18) {
                /*
                    r17 = this;
                    r0 = r17
                    java.lang.String r1 = "$this$ktxRunOnBgSingle"
                    r2 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                    com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp r1 = r1
                    java.util.List r1 = r1.getValueList()
                    java.util.Iterator r1 = r1.iterator()
                    r4 = 0
                L14:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L9b
                    int r5 = r4 + 1
                    java.lang.Object r6 = r1.next()
                    com.oudmon.ble.base.communication.entity.BlePressure r6 = (com.oudmon.ble.base.communication.entity.BlePressure) r6
                    com.oudmon.qc_utils.date.DateUtil r7 = new com.oudmon.qc_utils.date.DateUtil
                    long r8 = r6.time
                    r10 = 1
                    r7.<init>(r8, r10)
                    int r14 = r6.sbp
                    com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp r8 = r1
                    java.util.List r8 = r8.getValueList()
                    int r8 = r8.size()
                    int r8 = r8 - r10
                    if (r4 >= r8) goto L62
                    com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp r8 = r1
                    java.util.List r8 = r8.getValueList()
                    java.lang.Object r4 = r8.get(r4)
                    com.oudmon.ble.base.communication.entity.BlePressure r4 = (com.oudmon.ble.base.communication.entity.BlePressure) r4
                    long r8 = r4.time
                    r4 = 60
                    long r11 = (long) r4
                    long r8 = r8 / r11
                    com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp r4 = r1
                    java.util.List r4 = r4.getValueList()
                    java.lang.Object r4 = r4.get(r5)
                    com.oudmon.ble.base.communication.entity.BlePressure r4 = (com.oudmon.ble.base.communication.entity.BlePressure) r4
                    long r3 = r4.time
                    long r3 = r3 / r11
                    int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
                    if (r3 != 0) goto L62
                    r7.setSecond(r10)
                    goto L66
                L62:
                    r3 = 0
                    r7.setSecond(r3)
                L66:
                    int r3 = r7.getYear()
                    r4 = 2024(0x7e8, float:2.836E-42)
                    if (r3 > r4) goto L6f
                    goto L98
                L6f:
                    com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity r3 = new com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity
                    com.qcwireless.smart.base.pref.UserConfig$Companion r4 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                    com.qcwireless.smart.base.pref.UserConfig r4 = r4.getInstance()
                    java.lang.String r12 = r4.getDeviceAddressNoClear()
                    java.lang.String r13 = r7.getY_M_D()
                    java.lang.String r4 = "getY_M_D(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r4)
                    int r15 = r6.dbp
                    long r6 = r7.getUnixTimestamp()
                    int r4 = (int) r6
                    r11 = r3
                    r16 = r4
                    r11.<init>(r12, r13, r14, r15, r16)
                    com.qcwireless.smart.ui.base.repository.dao.ManualBloodPressureDao r4 = com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.access$getBloodPressureManualDao$p(r18)
                    r4.insert(r3)
                L98:
                    r4 = r5
                    goto L14
                L9b:
                    com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp r1 = r1
                    int r1 = r1.getStatus()
                    if (r1 != 0) goto Lb0
                    com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult<com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp> r1 = r2
                    com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp r2 = r1
                    java.lang.String r3 = "$it"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
                    r3 = 0
                    r1.result(r3, r2)
                Lb0:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository$syncManualBp$1$1.invoke2(com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository):void");
            }
        });
    }

    @NotNull
    public final Map<String, Calendar> calendarBloodPressure(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            if (this.bloodPressureDao.queryBloodPressureByDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateUtil.getZeroTime(), dateUtil.getZeroTime() + ((long) 86399)) != null) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<BloodPressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureRepository bloodPressureRepository) {
                invoke2(bloodPressureRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodPressureRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                DateUtil dateUtil = new DateUtil();
                List<BloodPressureEntity> listQueryBpByDate = ktxRunOnBgSingleAnother.queryBpByDate(dateUtil.getZeroTime(), dateUtil.getZeroTime() + ((long) 86399));
                if (listQueryBpByDate != null && !listQueryBpByDate.isEmpty()) {
                    QcBloodPressureDao qcBloodPressureDao = ktxRunOnBgSingleAnother.bloodPressureDao;
                    Intrinsics.checkNotNull(listQueryBpByDate, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity>");
                    qcBloodPressureDao.deleteList(TypeIntrinsics.asMutableList(listQueryBpByDate));
                }
                ManualBloodPressureDao manualBloodPressureDao = ktxRunOnBgSingleAnother.bloodPressureManualDao;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<BloodPressureManualEntity> listQueryDataLimit = manualBloodPressureDao.queryDataLimit(deviceAddressNoClear, y_m_d);
                ManualBloodPressureDao manualBloodPressureDao2 = ktxRunOnBgSingleAnother.bloodPressureManualDao;
                Intrinsics.checkNotNull(listQueryDataLimit, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.base.repository.entity.BloodPressureManualEntity>");
                manualBloodPressureDao2.deleteList(TypeIntrinsics.asMutableList(listQueryDataLimit));
            }
        });
    }

    @Nullable
    public final Object downBpFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.downBpFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<BpDownResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<BpDownResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<BpDownResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (BpDownResp bpDownResp : listIsSuccess) {
                            String deviceId = bpDownResp.getDeviceId();
                            BloodPressureEntity bloodPressureEntity = deviceId != null ? new BloodPressureEntity(deviceId, bpDownResp.getTime() / ((long) 1000), bpDownResp.getSbp(), bpDownResp.getDbp(), false, new DateUtil().getUnixTimestamp()) : null;
                            if (bloodPressureEntity != null) {
                                BloodPressureRepository.this.bloodPressureDao.insert(bloodPressureEntity);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                return Unit.a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    @Nullable
    public final List<BloodPressureEntity> queryBpByDate(long start, long end) {
        return this.bloodPressureDao.queryByUnixTime(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), start, end);
    }

    @Nullable
    public final BloodPressureEntity queryLastBp() {
        return this.bloodPressureDao.queryLastBpValue(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.qcwireless.smart.ui.base.view.QBloodPressureChartHomeView.BpDataBean> queryLastBpValue(@org.jetbrains.annotations.NotNull java.lang.String r18) {
        /*
            r17 = this;
            r0 = r17
            r2 = r18
            java.lang.String r1 = "mac"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            com.qcwireless.smart.ui.base.repository.dao.QcBloodPressureDao r1 = r0.bloodPressureDao
            com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r8 = r1.queryLastBpValue(r2)
            if (r8 == 0) goto Laf
            com.oudmon.qc_utils.date.DateUtil r1 = new com.oudmon.qc_utils.date.DateUtil
            long r3 = r8.getUnixTime()
            r9 = 1
            r1.<init>(r3, r9)
            com.qcwireless.smart.ui.base.repository.dao.QcBloodPressureDao r3 = r0.bloodPressureDao
            long r4 = r1.getZeroTime()
            long r10 = r1.getZeroTime()
            r1 = 86399(0x1517f, float:1.21071E-40)
            long r12 = (long) r1
            long r10 = r10 + r12
            r1 = r3
            r2 = r18
            r3 = r4
            r5 = r10
            java.util.List r1 = r1.queryByUnixTime(r2, r3, r5)
            if (r1 == 0) goto Laf
            java.util.Iterator r2 = r1.iterator()
            r3 = 0
        L3f:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto Laf
            int r4 = r3 + 1
            java.lang.Object r5 = r2.next()
            com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r5 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r5
            java.lang.Object r6 = r1.get(r3)
            com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r6
            long r10 = r6.getUnixTime()
            r12 = 1704038400(0x65919000, double:8.419068326E-315)
            int r6 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r6 > 0) goto L5f
            goto Lad
        L5f:
            r6 = 60
            if (r3 <= 0) goto L84
            int r10 = r3 + (-1)
            java.lang.Object r10 = r1.get(r10)
            com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r10 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r10
            long r10 = r10.getUnixTime()
            long r12 = (long) r6
            long r10 = r10 / r12
            java.lang.Object r3 = r1.get(r3)
            com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r3 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r3
            long r14 = r3.getUnixTime()
            long r14 = r14 / r12
            int r3 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r3 != 0) goto L84
            com.elvishew.xlog.XLog.i(r5)
            goto Lad
        L84:
            com.oudmon.qc_utils.date.DateUtil r3 = new com.oudmon.qc_utils.date.DateUtil
            long r10 = r5.getUnixTime()
            r3.<init>(r10, r9)
            int r10 = r3.getHour()
            int r10 = r10 * r6
            int r3 = r3.getMinute()
            int r12 = r10 + r3
            com.qcwireless.smart.ui.base.view.QBloodPressureChartHomeView$BpDataBean r3 = new com.qcwireless.smart.ui.base.view.QBloodPressureChartHomeView$BpDataBean
            int r13 = r5.getSbp()
            int r14 = r5.getDbp()
            long r15 = r8.getUnixTime()
            r11 = r3
            r11.<init>(r12, r13, r14, r15)
            r7.add(r3)
        Lad:
            r3 = r4
            goto L3f
        Laf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.queryLastBpValue(java.lang.String):java.util.List");
    }

    @Nullable
    public final BloodPressureManualEntity queryLastManualBloodPressureDate() {
        return this.bloodPressureManualDao.queryDataLimitLast(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<BloodPressureManualEntity> queryManualBloodPressure(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.bloodPressureManualDao.queryDataLimit(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
    }

    @NotNull
    public final List<BloodPressureManualEntity> queryManualBloodPressureAll(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.bloodPressureManualDao.queryDataAll(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
    }

    public final void saveManualBloodPressure(final int manualTime, final byte sbp, final byte dbp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodPressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository.saveManualBloodPressure.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureRepository bloodPressureRepository) {
                invoke2(bloodPressureRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodPressureRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil(manualTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingle.bloodPressureManualDao.insert(new BloodPressureManualEntity(deviceAddressNoClear, y_m_d, sbp, dbp, manualTime));
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    public final void syncAutoBp(@NotNull final BaseDeviceResult<ReadBlePressureRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 13), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.b
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                BloodPressureRepository.syncAutoBp$lambda$0(this.a, result, (BpDataRsp) baseRspCmd);
            }
        });
    }

    @Nullable
    public final Object updateBpDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05342(null)), new C05353(null)), Dispatchers.getIO()), new C05364(null));
    }
}
