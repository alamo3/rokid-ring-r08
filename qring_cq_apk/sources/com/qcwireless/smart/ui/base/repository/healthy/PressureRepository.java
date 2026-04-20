package com.qcwireless.smart.ui.base.repository.healthy;

import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.PressureReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.PressureRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.ManualPressureDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcPressureDetailDao;
import com.qcwireless.smart.ui.base.repository.entity.PressureDetail;
import com.qcwireless.smart.ui.base.repository.entity.PressureManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.QPressureBarChart;
import com.qcwireless.smart.ui.base.view.QPressureLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QPressureMonthHistoryBarChart;
import com.qcwireless.smart.ui.base.view.QPressureWeekHistoryBarChart;
import com.realsil.sdk.bbpro.internal.BaseConnectionManager;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 P2\u00020\u0001:\u0001QB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J#\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b$\u0010\"J\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u001f2\u0006\u0010%\u001a\u00020\u001c¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b)\u0010*J)\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\u0003J\u000f\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101J\u0013\u00103\u001a\b\u0012\u0004\u0012\u0002020\u001f¢\u0006\u0004\b3\u00104J\u001b\u00106\u001a\b\u0012\u0004\u0012\u00020/052\u0006\u0010%\u001a\u00020\u001c¢\u0006\u0004\b6\u0010(J\u001b\u00107\u001a\b\u0012\u0004\u0012\u00020/052\u0006\u0010%\u001a\u00020\u001c¢\u0006\u0004\b7\u0010(J\u001f\u0010:\u001a\u0004\u0018\u00010\u00192\u0006\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020\t¢\u0006\u0004\b:\u0010;J\u001d\u0010?\u001a\u00020\u00062\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020\u000b¢\u0006\u0004\b?\u0010@J)\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160A2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\"\u0010O\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010N\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006R"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "", "<init>", "()V", "Lcom/oudmon/ble/base/communication/rsp/PressureRsp;", "heartResp", "", "savePressureToday", "(Lcom/oudmon/ble/base/communication/rsp/PressureRsp;)V", "", "key", "", "offset", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "result", "syncPressureDetail", "(Ljava/lang/String;ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "savePressure", "year", "month", "day", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "Lcom/qcwireless/smart/ui/base/repository/entity/PressureDetail;", "queryLastPressureDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/PressureDetail;", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "end", "", "Lcom/qcwireless/smart/ui/base/view/QPressureWeekHistoryBarChart$StepDataBean;", "queryWeekHistoryPressureByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/view/QPressureMonthHistoryBarChart$StepDataBean;", "queryMonthHistoryPressureByDate", "date", "Lcom/qcwireless/smart/ui/base/view/QPressureBarChart$PressureDataBean;", "queryPressureByDateDetailResp", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "syncTodayPressure", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "deviceAddress", "syncHistoryPressureDetail", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteData", "Lcom/qcwireless/smart/ui/base/repository/entity/PressureManualEntity;", "queryAppPressure", "()Lcom/qcwireless/smart/ui/base/repository/entity/PressureManualEntity;", "Lcom/qcwireless/smart/ui/base/view/QPressureLineChartHomeView$DataBean;", "queryLastPressure", "()Ljava/util/List;", "", "queryManualPressure", "queryManualPressureAll", "mac", "dateStr", "queryPressureByDate", "(Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/PressureDetail;", "", "dataTime", "value", "saveManualPressure", "(JI)V", "", "calendarPressure", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcPressureDetailDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcPressureDetailDao;", "pressureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualPressureDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualPressureDao;", "pressureManualDao", "Ljava/util/concurrent/ConcurrentHashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "historyDate", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPressureRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PressureRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/PressureRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,498:1\n1010#2,2:499\n*S KotlinDebug\n*F\n+ 1 PressureRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/PressureRepository\n*L\n418#1:499,2\n*E\n"})
public final class PressureRepository {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<PressureRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PressureRepository invoke() {
            return new PressureRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcPressureDetailDao pressureDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManualPressureDao pressureManualDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ConcurrentHashMap historyDate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PressureRepository getGetInstance() {
            return (PressureRepository) PressureRepository.e.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository$syncHistoryPressureDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.PressureRepository$syncHistoryPressureDetail$2", f = "PressureRepository.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = PressureRepository.this.new AnonymousClass2(this.$deviceAddress, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Map<String, ? extends Integer>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Map<String, Integer>>) flowCollector, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DateUtil dateUtil = new DateUtil();
                for (int i2 = 1; i2 < 7; i2++) {
                    dateUtil.addDay(-1);
                    ConcurrentHashMap concurrentHashMap = PressureRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                List<PressureDetail> listQueryDaysSyncDate = PressureRepository.this.pressureDao.queryDaysSyncDate(this.$deviceAddress);
                if (listQueryDaysSyncDate != null) {
                    for (PressureDetail pressureDetail : listQueryDaysSyncDate) {
                        if (new DateUtil(pressureDetail.getLastSyncTime(), true).isToday()) {
                            PressureRepository.this.historyDate.remove(pressureDetail.getDateStr());
                        }
                    }
                }
                XLog.i("-sync pressure date");
                XLog.i(PressureRepository.this.historyDate);
                ConcurrentHashMap concurrentHashMap2 = PressureRepository.this.historyDate;
                this.label = 1;
                if (flowCollector.emit(concurrentHashMap2, this) == coroutine_suspended) {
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
        public final Object invoke2(@NotNull FlowCollector<? super Map<String, Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository$syncHistoryPressureDetail$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.PressureRepository$syncHistoryPressureDetail$3", f = "PressureRepository.kt", i = {}, l = {BaseConnectionManager.STATE_DATA_PREPARED}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Map<String, ? extends Integer>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super Map<String, Integer>>) flowCollector, th, continuation);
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
                DateUtil dateUtil = new DateUtil();
                for (int i2 = 1; i2 < 7; i2++) {
                    dateUtil.addDay(-1);
                    ConcurrentHashMap concurrentHashMap = PressureRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                ConcurrentHashMap concurrentHashMap2 = PressureRepository.this.historyDate;
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(concurrentHashMap2, this) == coroutine_suspended) {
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
        public final Object invoke2(@NotNull FlowCollector<? super Map<String, Integer>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass3 anonymousClass3 = PressureRepository.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public PressureRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.pressureDao = companion.getDatabase(companion2.getCONTEXT()).qcPressureDao();
        this.pressureManualDao = companion.getDatabase(companion2.getCONTEXT()).manualPressureDao();
        this.historyDate = new ConcurrentHashMap();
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

    private final void savePressure(final PressureRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<PressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository.savePressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PressureRepository pressureRepository) {
                invoke2(pressureRepository);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v1, types: [byte] */
            /* JADX WARN: Type inference failed for: r9v3, types: [int] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PressureRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil today = heartResp.getToday();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                byte[] pressureArray = heartResp.getPressureArray();
                int length = pressureArray.length;
                for (int i = 0; i < length; i++) {
                    sb.append(i);
                    sb.append(",");
                    int iByteToInt = pressureArray[i];
                    if (iByteToInt < 0) {
                        iByteToInt = ByteUtil.byteToInt(iByteToInt);
                    }
                    sb2.append(iByteToInt);
                    sb2.append(",");
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = today.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                int range = heartResp.getRange();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                PressureDetail pressureDetail = new PressureDetail(deviceAddressNoClear, y_m_d, range, string, string2, today.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                if (today.getZeroTime() > 0) {
                    ktxRunOnBgSingle.pressureDao.insert(pressureDetail);
                }
            }
        });
    }

    private final void savePressureToday(final PressureRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<PressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository.savePressureToday.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PressureRepository pressureRepository) {
                invoke2(pressureRepository);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v2, types: [byte] */
            /* JADX WARN: Type inference failed for: r9v4, types: [int] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PressureRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                if (heartResp.getPressureArray() == null) {
                    return;
                }
                byte[] pressureArray = heartResp.getPressureArray();
                int length = pressureArray.length;
                for (int i = 0; i < length; i++) {
                    sb.append(i);
                    sb.append(",");
                    int iByteToInt = pressureArray[i];
                    if (iByteToInt < 0) {
                        iByteToInt = ByteUtil.byteToInt(iByteToInt);
                    }
                    sb2.append(iByteToInt);
                    sb2.append(",");
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                int range = heartResp.getRange();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                PressureDetail pressureDetail = new PressureDetail(deviceAddressNoClear, y_m_d, range, string, string2, dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                if (dateUtil.getZeroTime() > 0) {
                    ktxRunOnBgSingle.pressureDao.insert(pressureDetail);
                    return;
                }
                QcPressureDetailDao qcPressureDetailDao = ktxRunOnBgSingle.pressureDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                qcPressureDetailDao.delete(new PressureDetail(deviceAddressNoClear2, y_m_d2, heartResp.getRange(), "", "", new DateUtil().getZeroTime(), false, new DateUtil().getUnixTimestamp()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncPressureDetail(final String key, int offset, final BaseDeviceResult<PressureRsp> result) {
        this.historyDate.remove(key);
        CommandHandle.getInstance().executeReqCmd(new PressureReq((byte) offset), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.m
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                PressureRepository.syncPressureDetail$lambda$1(this.a, key, result, (PressureRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncPressureDetail$lambda$1(PressureRepository this$0, String key, BaseDeviceResult result, PressureRsp pressureRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (pressureRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(pressureRsp);
            result.result(-1, pressureRsp);
            return;
        }
        DateUtil dateUtil = new DateUtil();
        dateUtil.addDay(-pressureRsp.getOffset());
        this$0.historyDate.remove(dateUtil.getY_M_D());
        if (dateUtil.isToday()) {
            this$0.historyDate.remove(key);
        }
        if (pressureRsp.getOffset() > 0) {
            Intrinsics.checkNotNull(pressureRsp);
            this$0.savePressure(pressureRsp);
        }
        if (this$0.historyDate.isEmpty()) {
            Intrinsics.checkNotNull(pressureRsp);
            result.result(0, pressureRsp);
            return;
        }
        Iterator it = this$0.historyDate.entrySet().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            Object key2 = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
            Object value = entry.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
            this$0.syncPressureDetail((String) key2, ((Number) value).intValue(), result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayPressure$lambda$0(PressureRepository this$0, BaseDeviceResult result, PressureRsp pressureRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (pressureRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(pressureRsp);
            result.result(-1, pressureRsp);
            return;
        }
        Intrinsics.checkNotNull(pressureRsp);
        this$0.savePressureToday(pressureRsp);
        if (pressureRsp.isEndFlag()) {
            result.result(0, pressureRsp);
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarPressure(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcPressureDetailDao qcPressureDetailDao = this.pressureDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            if (qcPressureDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d) != null) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<PressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PressureRepository pressureRepository) {
                invoke2(pressureRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PressureRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ManualPressureDao manualPressureDao = ktxRunOnBgSingleAnother.pressureManualDao;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<PressureManualEntity> listQueryDataAll = manualPressureDao.queryDataAll(deviceAddressNoClear, y_m_d);
                if (listQueryDataAll != null) {
                    ktxRunOnBgSingleAnother.pressureManualDao.deleteList(listQueryDataAll);
                }
            }
        });
    }

    @Nullable
    public final PressureManualEntity queryAppPressure() {
        return this.pressureManualDao.queryDataLimitLast(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<QPressureLineChartHomeView.DataBean> queryLastPressure() {
        new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        PressureDetail pressureDetailQueryLastSyncDate = this.pressureDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "");
        if (pressureDetailQueryLastSyncDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(pressureDetailQueryLastSyncDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(pressureDetailQueryLastSyncDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    int intervar = i2 * pressureDetailQueryLastSyncDate.getIntervar() * 60;
                    int i3 = iArrStringToIntArray2[i];
                    QPressureLineChartHomeView.DataBean dataBean = new QPressureLineChartHomeView.DataBean(intervar, i3, i3);
                    dataBean.setUnixTime((int) pressureDetailQueryLastSyncDate.getUnixTime());
                    linkedHashMap.put(Integer.valueOf(dataBean.getSeconds() / 60), dataBean);
                }
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository$queryLastPressure$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((QPressureLineChartHomeView.DataBean) t).getSeconds() / 60), Integer.valueOf(((QPressureLineChartHomeView.DataBean) t2).getSeconds() / 60));
                }
            });
        }
        return arrayList;
    }

    @Nullable
    public final PressureDetail queryLastPressureDate() {
        return this.pressureDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "");
    }

    @NotNull
    public final List<PressureManualEntity> queryManualPressure(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ManualPressureDao manualPressureDao = this.pressureManualDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return manualPressureDao.queryDataLimit(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<PressureManualEntity> queryManualPressureAll(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ManualPressureDao manualPressureDao = this.pressureManualDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return manualPressureDao.queryDataAll(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<QPressureMonthHistoryBarChart.StepDataBean> queryMonthHistoryPressureByDate(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        dateUtil.setHour(0);
        dateUtil.setMinute(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<PressureDetail> listQueryByAddressAndDate = this.pressureDao.queryByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), String.valueOf(start.getZeroTime()), String.valueOf(end.getUnixTimestamp()));
        int daysOfMonth = DateUtil.getDaysOfMonth(start.toDate());
        if (1 <= daysOfMonth) {
            int i = 1;
            while (true) {
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                linkedHashMap.put(y_m_d, new QPressureMonthHistoryBarChart.StepDataBean(dateUtil.getUnixTimestamp(), 0));
                dateUtil.addDay(1);
                if (i == daysOfMonth) {
                    break;
                }
                i++;
            }
        }
        for (PressureDetail pressureDetail : listQueryByAddressAndDate) {
            String dateStr = pressureDetail.getDateStr();
            QPressureMonthHistoryBarChart.StepDataBean stepDataBean = (QPressureMonthHistoryBarChart.StepDataBean) linkedHashMap.get(dateStr);
            int i2 = 0;
            int i3 = 0;
            for (int i4 : StringUtilsKt.stringToIntArray(pressureDetail.getValue())) {
                if (i4 != 0) {
                    i3 += i4;
                    i2++;
                }
            }
            if (i2 > 0) {
                if (stepDataBean != null) {
                    stepDataBean.setSteps(MathKt.roundToInt((i3 * 1.0f) / i2));
                }
            } else if (stepDataBean != null) {
                stepDataBean.setSteps(0);
            }
            if (stepDataBean != null) {
                linkedHashMap.put(dateStr, stepDataBean);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    @Nullable
    public final PressureDetail queryPressureByDate(@NotNull String mac, @NotNull String dateStr) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.pressureDao.queryPressureByDate(mac, dateStr);
    }

    @NotNull
    public final List<QPressureBarChart.PressureDataBean> queryPressureByDateDetailResp(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcPressureDetailDao qcPressureDetailDao = this.pressureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        PressureDetail pressureDetailQueryPressureByDate = qcPressureDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d);
        if (pressureDetailQueryPressureByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(pressureDetailQueryPressureByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(pressureDetailQueryPressureByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    arrayList.add(new QPressureBarChart.PressureDataBean(i2 * pressureDetailQueryPressureByDate.getIntervar() * 60, iArrStringToIntArray2[i]));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<QPressureWeekHistoryBarChart.StepDataBean> queryWeekHistoryPressureByDate(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        dateUtil.setHour(0);
        dateUtil.setMinute(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<PressureDetail> listQueryByAddressAndDate = this.pressureDao.queryByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), String.valueOf(start.getZeroTime()), String.valueOf(end.getUnixTimestamp()));
        for (int i = 0; i < 7; i++) {
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            linkedHashMap.put(y_m_d, new QPressureWeekHistoryBarChart.StepDataBean(dateUtil.getUnixTimestamp(), 0));
            dateUtil.addDay(1);
        }
        for (PressureDetail pressureDetail : listQueryByAddressAndDate) {
            String dateStr = pressureDetail.getDateStr();
            QPressureWeekHistoryBarChart.StepDataBean stepDataBean = (QPressureWeekHistoryBarChart.StepDataBean) linkedHashMap.get(dateStr);
            int i2 = 0;
            int i3 = 0;
            for (int i4 : StringUtilsKt.stringToIntArray(pressureDetail.getValue())) {
                if (i4 != 0) {
                    i3 += i4;
                    i2++;
                }
            }
            if (i2 > 0) {
                if (stepDataBean != null) {
                    stepDataBean.setSteps(MathKt.roundToInt((i3 * 1.0f) / i2));
                }
            } else if (stepDataBean != null) {
                stepDataBean.setSteps(0);
            }
            if (stepDataBean != null) {
                linkedHashMap.put(dateStr, stepDataBean);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    public final void saveManualPressure(final long dataTime, final int value) {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<PressureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository.saveManualPressure.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PressureRepository pressureRepository) {
                invoke2(pressureRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PressureRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                DateUtil dateUtil = new DateUtil(dataTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingleAnother.pressureManualDao.insert(new PressureManualEntity(deviceAddressNoClear, y_m_d, value, (int) dataTime));
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    @Nullable
    public final Object syncHistoryPressureDetail(@NotNull String str, @NotNull final BaseDeviceResult<PressureRsp> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect;
        return (BleOperateManager.getInstance().isConnected() && (objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(str, null)), Dispatchers.getIO()), new AnonymousClass3(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.PressureRepository.syncHistoryPressureDetail.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                Iterator it = PressureRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry entry = (Map.Entry) next;
                    PressureRepository pressureRepository = PressureRepository.this;
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    pressureRepository.syncPressureDetail((String) key, ((Number) value).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new PressureRsp());
                }
                return Unit.a;
            }
        }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCollect : Unit.a;
    }

    public final void syncTodayPressure(@NotNull final BaseDeviceResult<PressureRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandHandle.getInstance().executeReqCmd(new PressureReq((byte) 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.l
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                PressureRepository.syncTodayPressure$lambda$0(this.a, result, (PressureRsp) baseRspCmd);
            }
        });
    }
}
