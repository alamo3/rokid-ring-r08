package com.qcwireless.smart.ui.base.repository.healthy;

import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.communication.sport.SportLocation;
import com.oudmon.ble.base.communication.sport.SportPlusEntity;
import com.oudmon.ble.base.communication.sport.SportPlusHandle;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.ui.base.bean.response.healthy.SportDetailResp;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcSportPlusDetailDao;
import com.qcwireless.smart.ui.base.repository.entity.SportPlusDetail;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.home.sport.bean.HeartDetail;
import com.qcwireless.smart.ui.home.sport.bean.HomeSportDetail;
import com.qcwireless.smart.ui.home.sport.bean.SportDetail;
import com.realsil.sdk.bbpro.equalizer.AudioEq;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040(0'H\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\u00020\u00112\u0006\u0010+\u001a\u00020 2\u0006\u0010,\u001a\u00020 H\u0086@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J)\u00100\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0/2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104\u0082\u0002\u0004\n\u0002\b\u0019¨\u00068"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "", "<init>", "()V", "", "year", "month", "day", "", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "", "Lcom/oudmon/ble/base/communication/sport/SportPlusEntity;", "result", "", "syncTodaySportPlus", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "end", "Lcom/qcwireless/smart/ui/home/sport/bean/SportDetail;", "querySportPlus", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "querySportByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "queryLastSportDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "type", "", "startTime", "queryByTypeAndStartTime", "(IJ)Lcom/qcwireless/smart/ui/base/repository/entity/SportPlusDetail;", "Lcom/qcwireless/smart/ui/home/sport/bean/HomeSportDetail;", "queryLastSportPlus", "()Lcom/qcwireless/smart/ui/home/sport/bean/HomeSportDetail;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateSportDetailToServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "lastSyncId", "downSportDetailFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "calendarSport", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSportPlusDetailDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSportPlusDetailDao;", "sportPlusDao", "b", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SportPlusRepository {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy c = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<SportPlusRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SportPlusRepository invoke() {
            return new SportPlusRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcSportPlusDetailDao sportPlusDao = QcDatabase.INSTANCE.getDatabase(QCApplication.INSTANCE.getCONTEXT()).qcSportPlusDao();

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SportPlusRepository getGetInstance() {
            return (SportPlusRepository) SportPlusRepository.c.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SportDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2", f = "SportPlusRepository.kt", i = {0, 1}, l = {223, 223, 225}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends SportDetailResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SportDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$1", f = "SportPlusRepository.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends SportDetailResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<SportDetailResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<SportDetailResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends SportDetailResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<SportDetailResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<SportDetailResp>>> flowCollector = this.$$this$flow;
                    NetState<List<SportDetailResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<SportDetailResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$2", f = "SportPlusRepository.kt", i = {}, l = {226}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00882 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<SportDetailResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00882(FlowCollector<? super NetState<List<SportDetailResp>>> flowCollector, Continuation<? super C00882> continuation) {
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
                    FlowCollector<NetState<List<SportDetailResp>>> flowCollector = this.$$this$flow;
                    NetState<List<SportDetailResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00882 c00882 = new C00882(this.$$this$flow, continuation);
                c00882.I$0 = i;
                return c00882.invokeSuspend(Unit.a);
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SportDetailResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SportDetailResp>>>) flowCollector, continuation);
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
                com.qcwireless.smart.ui.base.bean.request.healthy.HealthyDataDownRequest r1 = new com.qcwireless.smart.ui.base.bean.request.healthy.HealthyDataDownRequest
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
                java.lang.Object r1 = r6.downSportDetail(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SportDetailResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SportDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$3", f = "SportPlusRepository.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends SportDetailResp>>>, Continuation<? super Unit>, Object> {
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SportDetailResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SportDetailResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SportDetailResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SportDetailResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$downSportDetailFromServer$4", f = "SportPlusRepository.kt", i = {}, l = {232}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends SportDetailResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SportDetailResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SportDetailResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SportDetailResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$2", f = "SportPlusRepository.kt", i = {0, 0, 1}, l = {203, 203, 209}, m = "invokeSuspend", n = {"$this$flow", "notUpList", "$this$flow"}, s = {"L$0", "L$1", "L$0"})
    public static final class C05912 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$2$1", f = "SportPlusRepository.kt", i = {}, l = {AudioEq.SEND_EQ_DATA_LENGTH}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            final /* synthetic */ List<SportPlusDetail> $notUpList;
            int label;
            final /* synthetic */ SportPlusRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<Integer>> flowCollector, List<SportPlusDetail> list, SportPlusRepository sportPlusRepository, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
                this.$notUpList = list;
                this.this$0 = sportPlusRepository;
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
                for (SportPlusDetail sportPlusDetail : this.$notUpList) {
                    sportPlusDetail.setSync(true);
                    this.this$0.sportPlusDao.insert(sportPlusDetail);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.$notUpList, this.this$0, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$2$2", f = "SportPlusRepository.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00892 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00892(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00892> continuation) {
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
                C00892 c00892 = new C00892(this.$$this$flow, continuation);
                c00892.I$0 = i;
                return c00892.invokeSuspend(Unit.a);
            }
        }

        public C05912(Continuation<? super C05912> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05912 c05912 = SportPlusRepository.this.new C05912(continuation);
            c05912.L$0 = obj;
            return c05912;
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0104 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 282
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository.C05912.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05912) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$3", f = "SportPlusRepository.kt", i = {}, l = {214}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05923 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05923(Continuation<? super C05923> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05923 c05923 = new C05923(continuation);
            c05923.L$0 = obj;
            return c05923;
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
            return ((C05923) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$updateSportDetailToServer$4", f = "SportPlusRepository.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05934 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05934(Continuation<? super C05934> continuation) {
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
            C05934 c05934 = new C05934(continuation);
            c05934.L$0 = flowCollector;
            c05934.L$1 = th;
            return c05934.invokeSuspend(Unit.a);
        }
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
    public static final void syncTodaySportPlus$lambda$0(SportPlusRepository this$0, BaseDeviceResult result, int i, List list) {
        String strSubstring;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (i == 2) {
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SportPlusEntity sportPlusEntity = (SportPlusEntity) it.next();
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Shanghai"));
                List list2 = sportPlusEntity.q;
                StringsKt.clear(sb);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    sb.append(((SportLocation) it2.next()).a);
                    sb.append(",");
                }
                if (sb.length() > 0) {
                    strSubstring = sb.substring(0, sb.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = "";
                }
                String str = strSubstring;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String str2 = simpleDateFormat.format(new Date(((long) sportPlusEntity.b) * ((long) 1000)));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                final SportPlusDetail sportPlusDetail = new SportPlusDetail(deviceAddressNoClear, str2, sportPlusEntity.b, sportPlusEntity.a, sportPlusEntity.c, sportPlusEntity.d, sportPlusEntity.e, sportPlusEntity.p, str, sportPlusEntity.h, false);
                ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<SportPlusRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository$syncTodaySportPlus$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SportPlusRepository sportPlusRepository) {
                        invoke2(sportPlusRepository);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull SportPlusRepository ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        ktxRunOnBgSingle.sportPlusDao.insert(sportPlusDetail);
                    }
                });
            }
            Intrinsics.checkNotNull(list);
            result.result(0, list);
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarSport(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            List<SportPlusDetail> listQuerySportPlusByStartTime = this.sportPlusDao.querySportPlusByStartTime(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateUtil.getZeroTime(), (dateUtil.getZeroTime() + ((long) 86400)) - 1);
            if (listQuerySportPlusByStartTime != null && !listQuerySportPlusByStartTime.isEmpty()) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    @Nullable
    public final Object downSportDetailFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository.downSportDetailFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<SportDetailResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<SportDetailResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<SportDetailResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (SportDetailResp sportDetailResp : listIsSuccess) {
                            DateUtil dateUtil = new DateUtil(sportDetailResp.getStartTime(), true);
                            if (String.valueOf(sportDetailResp.getStartTime()).length() == 13) {
                                dateUtil = new DateUtil(sportDetailResp.getStartTime(), false);
                            }
                            String deviceId = sportDetailResp.getDeviceId();
                            Intrinsics.checkNotNull(deviceId);
                            String y_m_d = dateUtil.getY_M_D();
                            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                            long unixTimestamp = dateUtil.getUnixTimestamp();
                            int rawType = sportDetailResp.getRawType();
                            int duration = (int) sportDetailResp.getDuration();
                            float distance = sportDetailResp.getDistance();
                            float calorie = sportDetailResp.getCalorie();
                            int step = sportDetailResp.getStep();
                            List<Integer> heartrates = sportDetailResp.getHeartrates();
                            Intrinsics.checkNotNull(heartrates);
                            try {
                                SportPlusRepository.this.sportPlusDao.insert(new SportPlusDetail(deviceId, y_m_d, unixTimestamp, rawType, duration, distance, calorie, step, StringUtilsKt.intListToString(heartrates), sportDetailResp.getMRateAvg(), true));
                            } catch (Exception e) {
                                e = e;
                                e.printStackTrace();
                                return Unit.a;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                }
                return Unit.a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    @Nullable
    public final SportPlusDetail queryByTypeAndStartTime(int type, long startTime) {
        return this.sportPlusDao.querySportByStartTimeAndType(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), type, startTime);
    }

    @Nullable
    public final SportPlusDetail queryLastSportDate() {
        return this.sportPlusDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final HomeSportDetail queryLastSportPlus() {
        SportPlusDetail sportPlusDetailQueryByAddressOrderByStartTime = this.sportPlusDao.queryByAddressOrderByStartTime(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        if (sportPlusDetailQueryByAddressOrderByStartTime == null) {
            return new HomeSportDetail(0, 0.0f, 0.0f, "", "", 0, 0L, 0);
        }
        return new HomeSportDetail(sportPlusDetailQueryByAddressOrderByStartTime.getSportType(), sportPlusDetailQueryByAddressOrderByStartTime.getDistance(), sportPlusDetailQueryByAddressOrderByStartTime.getCalories(), QcDateUtil.INSTANCE.getGetInstance().localDateFormatSport(new DateUtil(sportPlusDetailQueryByAddressOrderByStartTime.getStartTime(), true)), sportPlusDetailQueryByAddressOrderByStartTime.getRateValue(), sportPlusDetailQueryByAddressOrderByStartTime.getDuration(), sportPlusDetailQueryByAddressOrderByStartTime.getStartTime(), sportPlusDetailQueryByAddressOrderByStartTime.getAvgRate());
    }

    @Nullable
    public final SportPlusDetail querySportByDate(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        List<SportPlusDetail> listQuerySportPlusByStartTime = this.sportPlusDao.querySportPlusByStartTime(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), start.getZeroTime(), (end.getZeroTime() + ((long) 86400)) - 1);
        if (listQuerySportPlusByStartTime.isEmpty()) {
            return null;
        }
        return listQuerySportPlusByStartTime.get(0);
    }

    @NotNull
    public final List<SportDetail> querySportPlus(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        ArrayList arrayList = new ArrayList();
        for (SportPlusDetail sportPlusDetail : this.sportPlusDao.querySportPlusByStartTime(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), start.getZeroTime(), (end.getZeroTime() + ((long) 86400)) - 1)) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(sportPlusDetail.getRateValue());
            ArrayList arrayList2 = new ArrayList();
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                arrayList2.add(new HeartDetail(sportPlusDetail.getStartTime() + ((long) (i * 60)), iArrStringToIntArray[i]));
            }
            arrayList.add(new SportDetail(sportPlusDetail.getSportType(), sportPlusDetail.getSteps(), sportPlusDetail.getStartTime(), sportPlusDetail.getDuration(), sportPlusDetail.getCalories(), sportPlusDetail.getDistance(), arrayList2));
        }
        return arrayList;
    }

    public final void syncTodaySportPlus(@NotNull final BaseDeviceResult<List<SportPlusEntity>> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        final SportPlusHandle sportPlusHandle = new SportPlusHandle();
        sportPlusHandle.init(new SportPlusHandle.IOpResult() { // from class: com.realsil.sdk.bbpro.x4.r
            @Override // com.oudmon.ble.base.communication.sport.SportPlusHandle.IOpResult
            public final void onSummary(int i, List list) {
                SportPlusRepository.syncTodaySportPlus$lambda$0(this.a, result, i, list);
            }
        });
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SportPlusRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository.syncTodaySportPlus.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SportPlusRepository sportPlusRepository) {
                invoke2(sportPlusRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SportPlusRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SportPlusDetail sportPlusDetailQueryLastSyncDate = ktxRunOnBgSingle.sportPlusDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                if (sportPlusDetailQueryLastSyncDate == null) {
                    sportPlusHandle.cmdSummary(0);
                } else {
                    sportPlusHandle.cmdSummary((int) new DateUtil(sportPlusDetailQueryLastSyncDate.getStartTime(), true).getUnixTimestamp());
                }
            }
        });
    }

    @Nullable
    public final Object updateSportDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05912(null)), new C05923(null)), Dispatchers.getIO()), new C05934(null));
    }
}
