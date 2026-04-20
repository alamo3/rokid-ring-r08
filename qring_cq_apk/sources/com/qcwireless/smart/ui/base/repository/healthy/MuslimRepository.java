package com.qcwireless.smart.ui.base.repository.healthy;

import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcMuslimDetailDao;
import com.qcwireless.smart.ui.base.repository.dao.QcMuslimTotalDao;
import com.qcwireless.smart.ui.base.repository.entity.MuslimDetail;
import com.qcwireless.smart.ui.base.repository.entity.MuslimTotal;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.QMuslimBarChart;
import com.qcwireless.smart.ui.base.view.QMuslimHomeBarChart;
import com.qcwireless.smart.ui.base.view.QMuslimMonthHistoryBarChart;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ/\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\"J\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001f2\u0006\u0010#\u001a\u00020\u001c¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\r¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J)\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\t2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u001f¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0006¢\u0006\u0004\b2\u0010\u0003J\u001f\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00103\u001a\u00020\t2\u0006\u00104\u001a\u00020\t¢\u0006\u0004\b5\u00106J)\u00108\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0016072\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b¢\u0006\u0004\b8\u00109R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\"\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "", "<init>", "()V", "Lcom/oudmon/ble/base/communication/rsp/MuslimRsp;", "heartResp", "", "saveMuslimToday", "(Lcom/oudmon/ble/base/communication/rsp/MuslimRsp;)V", "", "key", "", "offset", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "result", "syncPressureDetail", "(Ljava/lang/String;ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "saveMuslim", "year", "month", "day", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "Lcom/qcwireless/smart/ui/base/repository/entity/MuslimDetail;", "queryLastPressureDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/MuslimDetail;", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "end", "", "Lcom/qcwireless/smart/ui/base/view/QMuslimMonthHistoryBarChart$MuslimDataBean;", "queryMonthHistoryPressureByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "date", "Lcom/qcwireless/smart/ui/base/view/QMuslimBarChart$MuslimDataBean;", "queryPressureByDateDetailResp", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "syncTodayMuslim", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "total", "saveMuslimTotal", "(I)V", "deviceAddress", "syncHistoryMuslimDetail", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/qcwireless/smart/ui/base/view/QMuslimHomeBarChart$DataBean;", "queryLastPressure", "()Ljava/util/List;", "deleteData", "mac", "dateStr", "queryPressureByDate", "(Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/MuslimDetail;", "", "calendarPressure", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimTotalDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimTotalDao;", "qcMuslimTotalDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimDetailDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcMuslimDetailDao;", "qcMuslimDetailDao", "Ljava/util/concurrent/ConcurrentHashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "historyDate", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MuslimRepository {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<MuslimRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final MuslimRepository invoke() {
            return new MuslimRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcMuslimTotalDao qcMuslimTotalDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcMuslimDetailDao qcMuslimDetailDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ConcurrentHashMap historyDate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MuslimRepository getGetInstance() {
            return (MuslimRepository) MuslimRepository.e.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository$syncHistoryMuslimDetail$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository$syncHistoryMuslimDetail$2", f = "MuslimRepository.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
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
            AnonymousClass2 anonymousClass2 = MuslimRepository.this.new AnonymousClass2(this.$deviceAddress, continuation);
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
                    ConcurrentHashMap concurrentHashMap = MuslimRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                List<MuslimDetail> listQueryDaysSyncDate = MuslimRepository.this.qcMuslimDetailDao.queryDaysSyncDate(this.$deviceAddress);
                if (listQueryDaysSyncDate != null) {
                    for (MuslimDetail muslimDetail : listQueryDaysSyncDate) {
                        if (new DateUtil(muslimDetail.getLastSyncTime(), true).isToday()) {
                            MuslimRepository.this.historyDate.remove(muslimDetail.getDateStr());
                        }
                    }
                }
                XLog.i("-sync muslim date");
                XLog.i(MuslimRepository.this.historyDate);
                ConcurrentHashMap concurrentHashMap2 = MuslimRepository.this.historyDate;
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository$syncHistoryMuslimDetail$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository$syncHistoryMuslimDetail$3", f = "MuslimRepository.kt", i = {}, l = {236}, m = "invokeSuspend", n = {}, s = {})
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
                    ConcurrentHashMap concurrentHashMap = MuslimRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                ConcurrentHashMap concurrentHashMap2 = MuslimRepository.this.historyDate;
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
            AnonymousClass3 anonymousClass3 = MuslimRepository.this.new AnonymousClass3(continuation);
            anonymousClass3.L$0 = flowCollector;
            anonymousClass3.L$1 = th;
            return anonymousClass3.invokeSuspend(Unit.a);
        }
    }

    public MuslimRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.qcMuslimTotalDao = companion.getDatabase(companion2.getCONTEXT()).qcMuslimTotalDao();
        this.qcMuslimDetailDao = companion.getDatabase(companion2.getCONTEXT()).qcMuslimDetailDao();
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

    private final void saveMuslim(final MuslimRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MuslimRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository.saveMuslim.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MuslimRepository muslimRepository) {
                invoke2(muslimRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MuslimRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil today = heartResp.getToday();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                byte[] pressureArray = heartResp.getPressureArray();
                int length = pressureArray.length;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if (i2 % 2 == 0) {
                        sb.append(i2 / 2);
                        sb.append(",");
                        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(pressureArray, i2, i2 + 2));
                        i += iBytesToInt;
                        sb2.append(iBytesToInt);
                        sb2.append(",");
                    }
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = today.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                int range = heartResp.getRange();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                MuslimDetail muslimDetail = new MuslimDetail(deviceAddressNoClear, y_m_d, range, string, string2, today.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = today.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                ktxRunOnBgSingle.qcMuslimTotalDao.insert(new MuslimTotal(deviceAddressNoClear2, y_m_d2, i, (int) today.getZeroTime()));
                if (today.getZeroTime() > 0) {
                    ktxRunOnBgSingle.qcMuslimDetailDao.insert(muslimDetail);
                }
            }
        });
    }

    private final void saveMuslimToday(final MuslimRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MuslimRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository.saveMuslimToday.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MuslimRepository muslimRepository) {
                invoke2(muslimRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MuslimRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil();
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                if (heartResp.getPressureArray() == null) {
                    return;
                }
                byte[] pressureArray = heartResp.getPressureArray();
                XLog.i(new Gson().toJson(pressureArray));
                int length = pressureArray.length;
                int i = 0;
                for (int i2 = 0; i2 < length; i2++) {
                    if (i2 % 2 == 0) {
                        sb.append(i2 / 2);
                        sb.append(",");
                        int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(pressureArray, i2, i2 + 2));
                        i += iBytesToInt;
                        sb2.append(iBytesToInt);
                        sb2.append(",");
                    }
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
                MuslimDetail muslimDetail = new MuslimDetail(deviceAddressNoClear, y_m_d, range, string, string2, dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                MuslimTotal muslimTotal = new MuslimTotal(deviceAddressNoClear2, y_m_d2, i, (int) dateUtil.getZeroTime());
                XLog.i(new Gson().toJson(muslimTotal));
                ktxRunOnBgSingle.qcMuslimTotalDao.insert(muslimTotal);
                if (dateUtil.getZeroTime() > 0) {
                    ktxRunOnBgSingle.qcMuslimDetailDao.insert(muslimDetail);
                    return;
                }
                QcMuslimDetailDao qcMuslimDetailDao = ktxRunOnBgSingle.qcMuslimDetailDao;
                String deviceAddressNoClear3 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d3 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
                qcMuslimDetailDao.delete(new MuslimDetail(deviceAddressNoClear3, y_m_d3, heartResp.getRange(), "", "", new DateUtil().getZeroTime(), false, new DateUtil().getUnixTimestamp()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncPressureDetail(final String key, int offset, final BaseDeviceResult<MuslimRsp> result) {
        this.historyDate.remove(key);
        CommandHandle.getInstance().executeReqCmd(new MuslimReq((byte) offset), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.j
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimRepository.syncPressureDetail$lambda$1(this.a, key, result, (MuslimRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncPressureDetail$lambda$1(MuslimRepository this$0, String key, BaseDeviceResult result, MuslimRsp muslimRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (muslimRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(muslimRsp);
            result.result(-1, muslimRsp);
            return;
        }
        DateUtil dateUtil = new DateUtil();
        dateUtil.addDay(-muslimRsp.getOffset());
        this$0.historyDate.remove(dateUtil.getY_M_D());
        if (dateUtil.isToday()) {
            this$0.historyDate.remove(key);
        }
        if (muslimRsp.getOffset() > 0) {
            Intrinsics.checkNotNull(muslimRsp);
            this$0.saveMuslim(muslimRsp);
        }
        if (this$0.historyDate.isEmpty()) {
            Intrinsics.checkNotNull(muslimRsp);
            result.result(0, muslimRsp);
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
    public static final void syncTodayMuslim$lambda$0(MuslimRepository this$0, BaseDeviceResult result, MuslimRsp muslimRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (muslimRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(muslimRsp);
            result.result(-1, muslimRsp);
            return;
        }
        Intrinsics.checkNotNull(muslimRsp);
        this$0.saveMuslimToday(muslimRsp);
        if (muslimRsp.isEndFlag()) {
            result.result(0, muslimRsp);
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarPressure(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcMuslimDetailDao qcMuslimDetailDao = this.qcMuslimDetailDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            MuslimDetail muslimDetailQueryPressureByDate = qcMuslimDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d);
            if (muslimDetailQueryPressureByDate != null && !Intrinsics.areEqual(muslimDetailQueryPressureByDate.getCounts(), "0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0,0")) {
                XLog.i(Integer.valueOf(dateUtil.getMonth()));
                XLog.i(Integer.valueOf(dateUtil.getDay()));
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<MuslimRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MuslimRepository muslimRepository) {
                invoke2(muslimRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MuslimRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                QcMuslimDetailDao qcMuslimDetailDao = ktxRunOnBgSingleAnother.qcMuslimDetailDao;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                MuslimDetail muslimDetailQueryByDate = qcMuslimDetailDao.queryByDate(deviceAddressNoClear, y_m_d);
                QcMuslimTotalDao qcMuslimTotalDao = ktxRunOnBgSingleAnother.qcMuslimTotalDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                MuslimTotal muslimTotalQueryTotalStepByAddressAndDate = qcMuslimTotalDao.queryTotalStepByAddressAndDate(deviceAddressNoClear2, y_m_d2);
                if (muslimDetailQueryByDate != null) {
                    ktxRunOnBgSingleAnother.qcMuslimDetailDao.delete(muslimDetailQueryByDate);
                }
                if (muslimTotalQueryTotalStepByAddressAndDate != null) {
                    ktxRunOnBgSingleAnother.qcMuslimTotalDao.delete(muslimTotalQueryTotalStepByAddressAndDate);
                }
            }
        });
    }

    @NotNull
    public final List<QMuslimHomeBarChart.DataBean> queryLastPressure() {
        ArrayList arrayList = new ArrayList();
        MuslimDetail muslimDetailQueryLastSyncDate = this.qcMuslimDetailDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "");
        if (muslimDetailQueryLastSyncDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(muslimDetailQueryLastSyncDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(muslimDetailQueryLastSyncDate.getCounts());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    arrayList.add(new QMuslimHomeBarChart.DataBean(muslimDetailQueryLastSyncDate.getIntervar() * i2 * 60, iArrStringToIntArray2[i], ((int) muslimDetailQueryLastSyncDate.getUnixTime()) + (i2 * muslimDetailQueryLastSyncDate.getIntervar() * 60)));
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final MuslimDetail queryLastPressureDate() {
        return this.qcMuslimDetailDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "");
    }

    @NotNull
    public final List<QMuslimMonthHistoryBarChart.MuslimDataBean> queryMonthHistoryPressureByDate(@NotNull DateUtil start, @NotNull DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        dateUtil.setHour(0);
        dateUtil.setMinute(0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<MuslimDetail> listQueryByAddressAndDate = this.qcMuslimDetailDao.queryByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), String.valueOf(start.getZeroTime()), String.valueOf(end.getUnixTimestamp()));
        int daysOfMonth = DateUtil.getDaysOfMonth(start.toDate());
        if (1 <= daysOfMonth) {
            int i = 1;
            while (true) {
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                linkedHashMap.put(y_m_d, new QMuslimMonthHistoryBarChart.MuslimDataBean(dateUtil.getUnixTimestamp(), 0));
                dateUtil.addDay(1);
                if (i == daysOfMonth) {
                    break;
                }
                i++;
            }
        }
        for (MuslimDetail muslimDetail : listQueryByAddressAndDate) {
            String dateStr = muslimDetail.getDateStr();
            QMuslimMonthHistoryBarChart.MuslimDataBean muslimDataBean = (QMuslimMonthHistoryBarChart.MuslimDataBean) linkedHashMap.get(dateStr);
            int i2 = 0;
            for (int i3 : StringUtilsKt.stringToIntArray(muslimDetail.getCounts())) {
                if (i3 != 0) {
                    i2 += i3;
                }
            }
            if (muslimDataBean != null) {
                muslimDataBean.setNumber(i2);
            }
            if (muslimDataBean != null) {
                linkedHashMap.put(dateStr, muslimDataBean);
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    @Nullable
    public final MuslimDetail queryPressureByDate(@NotNull String mac, @NotNull String dateStr) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.qcMuslimDetailDao.queryPressureByDate(mac, dateStr);
    }

    @NotNull
    public final List<QMuslimBarChart.MuslimDataBean> queryPressureByDateDetailResp(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcMuslimDetailDao qcMuslimDetailDao = this.qcMuslimDetailDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        MuslimDetail muslimDetailQueryPressureByDate = qcMuslimDetailDao.queryPressureByDate(deviceAddressNoClear, y_m_d);
        if (muslimDetailQueryPressureByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(muslimDetailQueryPressureByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(muslimDetailQueryPressureByDate.getCounts());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    arrayList.add(new QMuslimBarChart.MuslimDataBean(i2 * muslimDetailQueryPressureByDate.getIntervar() * 60, iArrStringToIntArray2[i]));
                }
            }
        }
        return arrayList;
    }

    public final void saveMuslimTotal(int total) {
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.qcMuslimTotalDao.insert(new MuslimTotal(deviceAddressNoClear, y_m_d, total, (int) new DateUtil().getZeroTime()));
    }

    @Nullable
    public final Object syncHistoryMuslimDetail(@NotNull String str, @NotNull final BaseDeviceResult<MuslimRsp> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect;
        return (BleOperateManager.getInstance().isConnected() && (objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new AnonymousClass2(str, null)), Dispatchers.getIO()), new AnonymousClass3(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository.syncHistoryMuslimDetail.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                Iterator it = MuslimRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry entry = (Map.Entry) next;
                    MuslimRepository muslimRepository = MuslimRepository.this;
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    muslimRepository.syncPressureDetail((String) key, ((Number) value).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new MuslimRsp());
                }
                return Unit.a;
            }
        }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCollect : Unit.a;
    }

    public final void syncTodayMuslim(@NotNull final BaseDeviceResult<MuslimRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandHandle.getInstance().executeReqCmd(new MuslimReq((byte) 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.k
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                MuslimRepository.syncTodayMuslim$lambda$0(this.a, result, (MuslimRsp) baseRspCmd);
            }
        });
    }
}
