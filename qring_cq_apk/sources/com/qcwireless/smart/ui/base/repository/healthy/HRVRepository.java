package com.qcwireless.smart.ui.base.repository.healthy;

import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.HRVReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.HRVRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.ManualHrvDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcHrvDetailDao;
import com.qcwireless.smart.ui.base.repository.entity.HRVDetail;
import com.qcwireless.smart.ui.base.repository.entity.HRVManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.QHrvChartHomeView;
import com.qcwireless.smart.ui.base.view.QHrvLineChartView;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 I2\u00020\u0001:\u0001JB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001b\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010!J!\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001f0#2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b&\u0010'J)\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0006¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b-\u0010.J\u0013\u00101\u001a\b\u0012\u0004\u0012\u0002000/¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\b\u0012\u0004\u0012\u00020,0/2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b3\u0010!J\u001b\u00104\u001a\b\u0012\u0004\u0012\u00020,0/2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b4\u0010!J\u001d\u00108\u001a\u00020\u00062\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u000b¢\u0006\u0004\b8\u00109J)\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160:2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\"\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006K"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "", "<init>", "()V", "Lcom/oudmon/ble/base/communication/rsp/HRVRsp;", "heartResp", "", "savePressureToday", "(Lcom/oudmon/ble/base/communication/rsp/HRVRsp;)V", "", "key", "", "offset", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "result", "syncHrvDetail", "(Ljava/lang/String;ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "savePressure", "year", "month", "day", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "Lcom/qcwireless/smart/ui/base/repository/entity/HRVDetail;", "queryLastPressureDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/HRVDetail;", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "Lcom/qcwireless/smart/ui/base/view/QHrvLineChartView$HeartDataBean;", "queryHrvByDateDetailResp", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "queryHrvByDateDetailRespAsc", "", "queryHrvByDateDetailMap", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/Map;", "syncTodayHrv", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "deviceAddress", "syncHistoryHrvDetail", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteData", "Lcom/qcwireless/smart/ui/base/repository/entity/HRVManualEntity;", "queryAppPressure", "()Lcom/qcwireless/smart/ui/base/repository/entity/HRVManualEntity;", "", "Lcom/qcwireless/smart/ui/base/view/QHrvChartHomeView$BpDataBean;", "queryLastHrv", "()Ljava/util/List;", "queryManualPressure", "queryManualPressureAll", "", "dataTime", "value", "saveManualPressure", "(JI)V", "", "calendarPressure", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHrvDetailDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHrvDetailDao;", "hrvDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualHrvDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualHrvDao;", "hrvManualDao", "Ljava/util/concurrent/ConcurrentHashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "historyDate", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHRVRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HRVRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HRVRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,467:1\n1019#2,2:468\n1010#2,2:470\n*S KotlinDebug\n*F\n+ 1 HRVRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HRVRepository\n*L\n74#1:468,2\n388#1:470,2\n*E\n"})
public final class HRVRepository {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<HRVRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HRVRepository invoke() {
            return new HRVRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcHrvDetailDao hrvDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManualHrvDao hrvManualDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ConcurrentHashMap historyDate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HRVRepository getGetInstance() {
            return (HRVRepository) HRVRepository.e.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$syncHistoryHrvDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$syncHistoryHrvDetail$2", f = "HRVRepository.kt", i = {}, l = {219}, m = "invokeSuspend", n = {}, s = {})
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
            AnonymousClass2 anonymousClass2 = HRVRepository.this.new AnonymousClass2(this.$deviceAddress, continuation);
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
                    ConcurrentHashMap concurrentHashMap = HRVRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                List<HRVDetail> listQueryDaysSyncDate = HRVRepository.this.hrvDao.queryDaysSyncDate(this.$deviceAddress);
                if (listQueryDaysSyncDate != null) {
                    for (HRVDetail hRVDetail : listQueryDaysSyncDate) {
                        if (new DateUtil(hRVDetail.getLastSyncTime(), true).isToday()) {
                            HRVRepository.this.historyDate.remove(hRVDetail.getDateStr());
                        }
                    }
                }
                XLog.i("-sync hrv date");
                XLog.i(HRVRepository.this.historyDate);
                ConcurrentHashMap concurrentHashMap2 = HRVRepository.this.historyDate;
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$syncHistoryHrvDetail$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$syncHistoryHrvDetail$3", f = "HRVRepository.kt", i = {}, l = {227}, m = "invokeSuspend", n = {}, s = {})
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
                    ConcurrentHashMap concurrentHashMap = HRVRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                ConcurrentHashMap concurrentHashMap2 = HRVRepository.this.historyDate;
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
            AnonymousClass3 anonymousClass3 = HRVRepository.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public HRVRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.hrvDao = companion.getDatabase(companion2.getCONTEXT()).qcHrvDetailDao();
        this.hrvManualDao = companion.getDatabase(companion2.getCONTEXT()).manualHrvDao();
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

    private final void savePressure(final HRVRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HRVRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository.savePressure.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HRVRepository hRVRepository) {
                invoke2(hRVRepository);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v1, types: [byte] */
            /* JADX WARN: Type inference failed for: r9v3, types: [int] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HRVRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil today = heartResp.getToday();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                byte[] hrvArray = heartResp.getHrvArray();
                int length = hrvArray.length;
                for (int i = 0; i < length; i++) {
                    sb.append(i);
                    sb.append(",");
                    int iByteToInt = hrvArray[i];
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
                HRVDetail hRVDetail = new HRVDetail(deviceAddressNoClear, y_m_d, range, string, string2, today.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                if (today.getZeroTime() > 0) {
                    ktxRunOnBgSingle.hrvDao.insert(hRVDetail);
                }
            }
        });
    }

    private final void savePressureToday(final HRVRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HRVRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository.savePressureToday.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HRVRepository hRVRepository) {
                invoke2(hRVRepository);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r9v2, types: [byte] */
            /* JADX WARN: Type inference failed for: r9v4, types: [int] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HRVRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                if (heartResp.getHrvArray() == null) {
                    return;
                }
                byte[] hrvArray = heartResp.getHrvArray();
                int length = hrvArray.length;
                for (int i = 0; i < length; i++) {
                    sb.append(i);
                    sb.append(",");
                    int iByteToInt = hrvArray[i];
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
                HRVDetail hRVDetail = new HRVDetail(deviceAddressNoClear, y_m_d, range, string, string2, dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                XLog.i(hRVDetail);
                if (dateUtil.getZeroTime() > 0) {
                    ktxRunOnBgSingle.hrvDao.insert(hRVDetail);
                    return;
                }
                QcHrvDetailDao qcHrvDetailDao = ktxRunOnBgSingle.hrvDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                qcHrvDetailDao.delete(new HRVDetail(deviceAddressNoClear2, y_m_d2, heartResp.getRange(), "", "", new DateUtil().getZeroTime(), false, new DateUtil().getUnixTimestamp()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHrvDetail(final String key, int offset, final BaseDeviceResult<HRVRsp> result) {
        this.historyDate.remove(key);
        CommandHandle.getInstance().executeReqCmd(new HRVReq((byte) offset), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.e
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HRVRepository.syncHrvDetail$lambda$2(this.a, key, result, (HRVRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncHrvDetail$lambda$2(HRVRepository this$0, String key, BaseDeviceResult result, HRVRsp hRVRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (hRVRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(hRVRsp);
            result.result(-1, hRVRsp);
            return;
        }
        DateUtil dateUtil = new DateUtil();
        dateUtil.addDay(-hRVRsp.getOffset());
        this$0.historyDate.remove(dateUtil.getY_M_D());
        if (dateUtil.isToday()) {
            this$0.historyDate.remove(key);
        }
        if (hRVRsp.getOffset() > 0) {
            Intrinsics.checkNotNull(hRVRsp);
            this$0.savePressure(hRVRsp);
        }
        if (this$0.historyDate.isEmpty()) {
            Intrinsics.checkNotNull(hRVRsp);
            result.result(0, hRVRsp);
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
            this$0.syncHrvDetail((String) key2, ((Number) value).intValue(), result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayHrv$lambda$1(HRVRepository this$0, BaseDeviceResult result, HRVRsp hRVRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (hRVRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(hRVRsp);
            result.result(-1, hRVRsp);
            return;
        }
        Intrinsics.checkNotNull(hRVRsp);
        this$0.savePressureToday(hRVRsp);
        if (hRVRsp.isEndFlag()) {
            result.result(0, hRVRsp);
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarPressure(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcHrvDetailDao qcHrvDetailDao = this.hrvDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            if (qcHrvDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d) != null) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<HRVRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HRVRepository hRVRepository) {
                invoke2(hRVRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HRVRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ManualHrvDao manualHrvDao = ktxRunOnBgSingleAnother.hrvManualDao;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<HRVManualEntity> listQueryDataAll = manualHrvDao.queryDataAll(deviceAddressNoClear, y_m_d);
                if (listQueryDataAll != null) {
                    ktxRunOnBgSingleAnother.hrvManualDao.deleteList(listQueryDataAll);
                }
                QcHrvDetailDao qcHrvDetailDao = ktxRunOnBgSingleAnother.hrvDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                HRVDetail hRVDetailQueryPressureByDate = qcHrvDetailDao.queryPressureByDate(deviceAddressNoClear2, y_m_d2);
                if (hRVDetailQueryPressureByDate != null) {
                    ktxRunOnBgSingleAnother.hrvDao.delete(hRVDetailQueryPressureByDate);
                }
            }
        });
    }

    @Nullable
    public final HRVManualEntity queryAppPressure() {
        return this.hrvManualDao.queryDataLimitLast(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final Map<Integer, QHrvLineChartView.HeartDataBean> queryHrvByDateDetailMap(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        QcHrvDetailDao qcHrvDetailDao = this.hrvDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        HRVDetail hRVDetailQueryPressureByDate = qcHrvDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d);
        if (hRVDetailQueryPressureByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(hRVDetailQueryPressureByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(hRVDetailQueryPressureByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    QHrvLineChartView.HeartDataBean heartDataBean = new QHrvLineChartView.HeartDataBean(i2 * hRVDetailQueryPressureByDate.getIntervar(), iArrStringToIntArray2[i], false, hRVDetailQueryPressureByDate.getIntervar());
                    linkedHashMap.put(Integer.valueOf(heartDataBean.getMin()), heartDataBean);
                }
            }
        }
        return linkedHashMap;
    }

    @NotNull
    public final List<QHrvLineChartView.HeartDataBean> queryHrvByDateDetailResp(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcHrvDetailDao qcHrvDetailDao = this.hrvDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        HRVDetail hRVDetailQueryPressureByDate = qcHrvDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d);
        if (hRVDetailQueryPressureByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(hRVDetailQueryPressureByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(hRVDetailQueryPressureByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    arrayList.add(new QHrvLineChartView.HeartDataBean(i2 * hRVDetailQueryPressureByDate.getIntervar(), iArrStringToIntArray2[i], false, hRVDetailQueryPressureByDate.getIntervar()));
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$queryHrvByDateDetailResp$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((QHrvLineChartView.HeartDataBean) t2).getMin()), Integer.valueOf(((QHrvLineChartView.HeartDataBean) t).getMin()));
                }
            });
        }
        return arrayList;
    }

    @NotNull
    public final List<QHrvLineChartView.HeartDataBean> queryHrvByDateDetailRespAsc(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcHrvDetailDao qcHrvDetailDao = this.hrvDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        HRVDetail hRVDetailQueryPressureByDate = qcHrvDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d);
        if (hRVDetailQueryPressureByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(hRVDetailQueryPressureByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(hRVDetailQueryPressureByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    arrayList.add(new QHrvLineChartView.HeartDataBean(i2 * hRVDetailQueryPressureByDate.getIntervar(), iArrStringToIntArray2[i], false, hRVDetailQueryPressureByDate.getIntervar()));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<QHrvChartHomeView.BpDataBean> queryLastHrv() {
        new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HRVDetail hRVDetailQueryLastSyncDate = this.hrvDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "");
        if (hRVDetailQueryLastSyncDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(hRVDetailQueryLastSyncDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(hRVDetailQueryLastSyncDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    QHrvChartHomeView.BpDataBean bpDataBean = new QHrvChartHomeView.BpDataBean(hRVDetailQueryLastSyncDate.getIntervar() * i2, iArrStringToIntArray2[i]);
                    bpDataBean.setUnixTime(hRVDetailQueryLastSyncDate.getUnixTime());
                    linkedHashMap.put(Integer.valueOf(i2 * hRVDetailQueryLastSyncDate.getIntervar()), bpDataBean);
                }
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository$queryLastHrv$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((QHrvChartHomeView.BpDataBean) t).getMin()), Integer.valueOf(((QHrvChartHomeView.BpDataBean) t2).getMin()));
                }
            });
        }
        return arrayList;
    }

    @Nullable
    public final HRVDetail queryLastPressureDate() {
        return this.hrvDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "");
    }

    @NotNull
    public final List<HRVManualEntity> queryManualPressure(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ManualHrvDao manualHrvDao = this.hrvManualDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return manualHrvDao.queryDataLimit(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<HRVManualEntity> queryManualPressureAll(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ManualHrvDao manualHrvDao = this.hrvManualDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return manualHrvDao.queryDataAll(deviceAddressNoClear, y_m_d);
    }

    public final void saveManualPressure(final long dataTime, final int value) {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<HRVRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository.saveManualPressure.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HRVRepository hRVRepository) {
                invoke2(hRVRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HRVRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                DateUtil dateUtil = new DateUtil(dataTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingleAnother.hrvManualDao.insert(new HRVManualEntity(deviceAddressNoClear, y_m_d, value, (int) dataTime));
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    @Nullable
    public final Object syncHistoryHrvDetail(@NotNull String str, @NotNull final BaseDeviceResult<HRVRsp> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect;
        return (BleOperateManager.getInstance().isConnected() && (objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(str, null)), Dispatchers.getIO()), new AnonymousClass3(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HRVRepository.syncHistoryHrvDetail.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                Iterator it = HRVRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry entry = (Map.Entry) next;
                    HRVRepository hRVRepository = HRVRepository.this;
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    hRVRepository.syncHrvDetail((String) key, ((Number) value).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new HRVRsp());
                }
                return Unit.a;
            }
        }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCollect : Unit.a;
    }

    public final void syncTodayHrv(@NotNull final BaseDeviceResult<HRVRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandHandle.getInstance().executeReqCmd(new HRVReq((byte) 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.f
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HRVRepository.syncTodayHrv$lambda$1(this.a, result, (HRVRsp) baseRspCmd);
            }
        });
    }
}
