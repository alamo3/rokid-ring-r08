package com.qcwireless.smart.ui.base.repository.healthy;

import android.util.SparseArray;
import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.BleStepDetails;
import com.oudmon.ble.base.communication.req.ReadDetailSportDataReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.ReadDetailSportDataRsp;
import com.oudmon.ble.base.communication.rsp.TodaySportDataRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.bean.response.healthy.StepDetailResp;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcStepDetailDao;
import com.qcwireless.smart.ui.base.repository.dao.QcStepTotalDao;
import com.qcwireless.smart.ui.base.repository.entity.StepDetail;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.StepDataBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 e2\u00020\u0001:\u0001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JG\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\nH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J/\u0010-\u001a\u00020,2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u000eH\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u0004\u0018\u00010%2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b/\u0010'J\u0019\u00100\u001a\b\u0012\u0004\u0012\u00020%0\u001cH\u0086@ø\u0001\u0000¢\u0006\u0004\b0\u00101J%\u00105\u001a\u00020\u00102\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u001a2\u0006\u00104\u001a\u00020\u0010¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b7\u00108J\u0015\u0010:\u001a\u00020\u00062\u0006\u00109\u001a\u00020\n¢\u0006\u0004\b:\u0010\rJ\u001b\u0010<\u001a\b\u0012\u0004\u0012\u00020;0\u001c2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b<\u0010=J\u001b\u0010>\u001a\b\u0012\u0004\u0012\u00020;0\u001c2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b>\u0010=J\u001b\u0010@\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020?0\u0012¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u00062\u0006\u0010B\u001a\u00020%¢\u0006\u0004\bC\u0010DJ1\u0010F\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ#\u0010H\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0004\bH\u0010IJ\u001f\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100K0JH\u0086@ø\u0001\u0000¢\u0006\u0004\bL\u00101J#\u0010P\u001a\u00020\u00062\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020MH\u0086@ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ)\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020,0R2\u0006\u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u0010¢\u0006\u0004\bS\u0010TJ%\u0010W\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u001c2\u0006\u0010U\u001a\u00020\u000e2\u0006\u0010V\u001a\u00020\u000e¢\u0006\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\"\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00100a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006g"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "", "<init>", "()V", "Lcom/oudmon/ble/base/communication/rsp/ReadDetailSportDataRsp;", "resultEntity", "", "parseTodayStepDetail", "(Lcom/oudmon/ble/base/communication/rsp/ReadDetailSportDataRsp;)V", "parseStepDetail", "Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;", "stepDetail", "calcStepTotal", "(Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;)V", "", "key", "", "dayIndex", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "result", "syncDeviceStepDetail", "(Ljava/lang/String;ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "deviceName", "deviceId", "date", "interval", "", "isSync", "", "Lcom/oudmon/ble/base/communication/entity/BleStepDetails;", "newStepDetailList", "toStepDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZLjava/util/List;)Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;", "oldEntity", "newEntity", "merge", "(Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;)Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;", "Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "queryStepTotalCount", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "year", "month", "day", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "queryStepTotal", "queryAllStep", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dateStr", "isUpload", "uploadServerUnixTime", "updateUploadStatus", "(Ljava/lang/String;ZI)I", "queryStepDetailError", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/StepDetail;", "detail", "deleteStepDetailError", "Lcom/qcwireless/smart/ui/base/view/StepDataBean;", "queryStepDetailFifteenMinutes", "(Ljava/lang/String;)Ljava/util/List;", "queryStepDetail", "Lcom/oudmon/ble/base/communication/rsp/TodaySportDataRsp;", "syncTodayStep", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "stepTotal", "saveTotalDate", "(Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;)V", "deviceAddress", "syncHistoryStepDetail", "(Ljava/lang/String;Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncTodayStepDetail", "(ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateStepDetailToServer", "", "uid", "lastSyncId", "downStepDetailFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "calendarStepDetail", "(II)Ljava/util/Map;", "startDate", "endDate", "queryByDateRange", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepDetailDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepDetailDao;", "stepDetailDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcStepTotalDao;", "stepTotalDao", "Ljava/util/concurrent/ConcurrentHashMap;", "c", "Ljava/util/concurrent/ConcurrentHashMap;", "historyDate", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StepDetailRepository {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<StepDetailRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final StepDetailRepository invoke() {
            return new StepDetailRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcStepDetailDao stepDetailDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcStepTotalDao stepTotalDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ConcurrentHashMap historyDate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StepDetailRepository getGetInstance() {
            return (StepDetailRepository) StepDetailRepository.e.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/StepDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2", f = "StepDetailRepository.kt", i = {0, 1}, l = {559, 559, 561}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends StepDetailResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/StepDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$1", f = "StepDetailRepository.kt", i = {}, l = {560}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends StepDetailResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<StepDetailResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<StepDetailResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends StepDetailResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<StepDetailResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<StepDetailResp>>> flowCollector = this.$$this$flow;
                    NetState<List<StepDetailResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<StepDetailResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$2", f = "StepDetailRepository.kt", i = {}, l = {562}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00902 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<StepDetailResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00902(FlowCollector<? super NetState<List<StepDetailResp>>> flowCollector, Continuation<? super C00902> continuation) {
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
                    FlowCollector<NetState<List<StepDetailResp>>> flowCollector = this.$$this$flow;
                    NetState<List<StepDetailResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00902 c00902 = new C00902(this.$$this$flow, continuation);
                c00902.I$0 = i;
                return c00902.invokeSuspend(Unit.a);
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends StepDetailResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<StepDetailResp>>>) flowCollector, continuation);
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
                java.lang.Object r1 = r6.downStepDetail(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<StepDetailResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/StepDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$3", f = "StepDetailRepository.kt", i = {}, l = {565}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends StepDetailResp>>>, Continuation<? super Unit>, Object> {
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends StepDetailResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<StepDetailResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<StepDetailResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/StepDetailResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$downStepDetailFromServer$4", f = "StepDetailRepository.kt", i = {}, l = {568}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends StepDetailResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends StepDetailResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<StepDetailResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<StepDetailResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$queryStepDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$queryStepDetail$1", f = "StepDetailRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ StepDetail $stepDetail;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05951(StepDetail stepDetail, Continuation<? super C05951> continuation) {
            super(2, continuation);
            this.$stepDetail = stepDetail;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return StepDetailRepository.this.new C05951(this.$stepDetail, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StepDetailRepository.this.calcStepTotal(this.$stepDetail);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C05951) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$syncHistoryStepDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$syncHistoryStepDetail$2", f = "StepDetailRepository.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05972 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05972(String str, Continuation<? super C05972> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05972 c05972 = StepDetailRepository.this.new C05972(this.$deviceAddress, continuation);
            c05972.L$0 = obj;
            return c05972;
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
                    ConcurrentHashMap concurrentHashMap = StepDetailRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                List<StepDetail> listQueryLastSyncDate = StepDetailRepository.this.stepDetailDao.queryLastSyncDate(this.$deviceAddress);
                if (listQueryLastSyncDate != null) {
                    for (StepDetail stepDetail : listQueryLastSyncDate) {
                        if (new DateUtil(stepDetail.getLastSyncTime(), true).isToday()) {
                            StepDetailRepository.this.historyDate.remove(stepDetail.getDateStr());
                            XLog.i("exists data remove date:" + stepDetail.getDateStr());
                        }
                    }
                }
                XLog.i("sync history step detail");
                XLog.i(StepDetailRepository.this.historyDate);
                ConcurrentHashMap concurrentHashMap2 = StepDetailRepository.this.historyDate;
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
            return ((C05972) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$syncHistoryStepDetail$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$syncHistoryStepDetail$3", f = "StepDetailRepository.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05983 extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05983(Continuation<? super C05983> continuation) {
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
                    ConcurrentHashMap concurrentHashMap = StepDetailRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt(i2));
                }
                ConcurrentHashMap concurrentHashMap2 = StepDetailRepository.this.historyDate;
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
            C05983 c05983 = StepDetailRepository.this.new C05983(continuation);
            c05983.L$0 = flowCollector;
            c05983.L$1 = th;
            return c05983.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$2", f = "StepDetailRepository.kt", i = {0, 0, 1, 1, 2, 2}, l = {539, 539, 545}, m = "invokeSuspend", n = {"$this$flow", "notUpList", "$this$flow", "notUpList", "$this$flow", "notUpList"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nStepDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository$updateStepDetailToServer$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,665:1\n1485#2:666\n1510#2,3:667\n1513#2,3:677\n381#3,7:670\n*S KotlinDebug\n*F\n+ 1 StepDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository$updateStepDetailToServer$2\n*L\n519#1:666\n519#1:667,3\n519#1:677,3\n519#1:670,7\n*E\n"})
    public static final class C06002 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$2$1", f = "StepDetailRepository.kt", i = {}, l = {540}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            final /* synthetic */ List<StepDetail> $notUpList;
            int label;
            final /* synthetic */ StepDetailRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<Integer>> flowCollector, List<StepDetail> list, StepDetailRepository stepDetailRepository, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
                this.$notUpList = list;
                this.this$0 = stepDetailRepository;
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
                for (StepDetail stepDetail : this.$notUpList) {
                    stepDetail.setSync(true);
                    this.this$0.stepDetailDao.insert(stepDetail);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.$notUpList, this.this$0, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$2$2", f = "StepDetailRepository.kt", i = {}, l = {546}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00922 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00922(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00922> continuation) {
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
                C00922 c00922 = new C00922(this.$$this$flow, continuation);
                c00922.I$0 = i;
                return c00922.invokeSuspend(Unit.a);
            }
        }

        public C06002(Continuation<? super C06002> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06002 c06002 = StepDetailRepository.this.new C06002(continuation);
            c06002.L$0 = obj;
            return c06002;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00a7  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0168 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x017e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x017f  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x017c -> B:24:0x00a1). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 386
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.C06002.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06002) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$3", f = "StepDetailRepository.kt", i = {}, l = {550}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06013 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06013(Continuation<? super C06013> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06013 c06013 = new C06013(continuation);
            c06013.L$0 = obj;
            return c06013;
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
            return ((C06013) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$updateStepDetailToServer$4", f = "StepDetailRepository.kt", i = {}, l = {553}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06024 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C06024(Continuation<? super C06024> continuation) {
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
            C06024 c06024 = new C06024(continuation);
            c06024.L$0 = flowCollector;
            c06024.L$1 = th;
            return c06024.invokeSuspend(Unit.a);
        }
    }

    public StepDetailRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.stepDetailDao = companion.getDatabase(companion2.getCONTEXT()).qcStepDetailDao();
        this.stepTotalDao = companion.getDatabase(companion2.getCONTEXT()).qcStepTotalDao();
        this.historyDate = new ConcurrentHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calcStepTotal(StepDetail stepDetail) {
        int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(stepDetail.getIndex_str());
        int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(stepDetail.getCounts());
        int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(stepDetail.getMiles());
        int[] iArrStringToIntArray4 = StringUtilsKt.stringToIntArray(stepDetail.getCalories());
        int length = iArrStringToIntArray.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArrStringToIntArray[i4];
            i += iArrStringToIntArray2[i4];
            i2 += iArrStringToIntArray3[i4];
            i3 += iArrStringToIntArray4[i4];
        }
        DateUtil dateUtil = new DateUtil(DateUtil.String2Date("yyyy-MM-dd", stepDetail.getDateStr()));
        StepTotal stepTotal = new StepTotal(stepDetail.getDeviceAddress(), stepDetail.getDateStr(), i, i2, i3, (int) dateUtil.getZeroTime(), false, 0, 192, null);
        if (stepTotal.getStep() > 0 || stepTotal.getCarolie() > 0) {
            QcStepTotalDao qcStepTotalDao = this.stepTotalDao;
            String deviceAddress = stepDetail.getDeviceAddress();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            StepTotal stepTotalQueryTotalStepByAddressAndDate = qcStepTotalDao.queryTotalStepByAddressAndDate(deviceAddress, y_m_d);
            if (stepTotalQueryTotalStepByAddressAndDate == null) {
                this.stepTotalDao.insert(stepTotal);
            } else if (stepTotalQueryTotalStepByAddressAndDate.getCarolie() < stepTotal.getCarolie() || stepTotalQueryTotalStepByAddressAndDate.getStep() < stepTotal.getStep() || stepTotalQueryTotalStepByAddressAndDate.getDistance() < stepTotal.getDistance()) {
                this.stepTotalDao.insert(stepTotal);
            }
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
    public final StepDetail merge(StepDetail oldEntity, StepDetail newEntity) {
        SparseArray sparseArray = new SparseArray();
        int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(oldEntity.getIndex_str());
        int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(oldEntity.getCounts());
        int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(oldEntity.getMiles());
        int[] iArrStringToIntArray4 = StringUtilsKt.stringToIntArray(oldEntity.getCalories());
        int length = iArrStringToIntArray.length;
        for (int i = 0; i < length; i++) {
            sparseArray.put(iArrStringToIntArray[i], new Integer[]{Integer.valueOf(iArrStringToIntArray2[i]), Integer.valueOf(iArrStringToIntArray3[i]), Integer.valueOf(iArrStringToIntArray4[i])});
        }
        SparseArray sparseArray2 = new SparseArray();
        int[] iArrStringToIntArray5 = StringUtilsKt.stringToIntArray(newEntity.getIndex_str());
        int[] iArrStringToIntArray6 = StringUtilsKt.stringToIntArray(newEntity.getCounts());
        int[] iArrStringToIntArray7 = StringUtilsKt.stringToIntArray(newEntity.getMiles());
        int[] iArrStringToIntArray8 = StringUtilsKt.stringToIntArray(newEntity.getCalories());
        int length2 = iArrStringToIntArray5.length;
        for (int i2 = 0; i2 < length2; i2++) {
            sparseArray2.put(iArrStringToIntArray5[i2], new Integer[]{Integer.valueOf(iArrStringToIntArray6[i2]), Integer.valueOf(iArrStringToIntArray7[i2]), Integer.valueOf(iArrStringToIntArray8[i2])});
        }
        SparseArray sparseArray3 = new SparseArray();
        int size = sparseArray.size();
        for (int i3 = 0; i3 < size; i3++) {
            sparseArray3.put(sparseArray.keyAt(i3), sparseArray.valueAt(i3));
        }
        int size2 = sparseArray2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            sparseArray3.put(sparseArray2.keyAt(i4), sparseArray2.valueAt(i4));
        }
        oldEntity.setTotalActiveTime(oldEntity.getIntervar() * sparseArray3.size());
        int size3 = sparseArray3.size();
        int[] iArr = new int[size3];
        int size4 = sparseArray3.size();
        for (int i5 = 0; i5 < size4; i5++) {
            iArr[i5] = sparseArray3.keyAt(i5);
        }
        Arrays.sort(iArr);
        oldEntity.setIndex_str(StringUtilsKt.intArrayToString(iArr));
        int[] iArr2 = new int[sparseArray3.size()];
        int[] iArr3 = new int[sparseArray3.size()];
        int[] iArr4 = new int[sparseArray3.size()];
        for (int i6 = 0; i6 < size3; i6++) {
            iArr2[i6] = ((Integer[]) sparseArray3.get(iArr[i6]))[0].intValue();
            iArr3[i6] = ((Integer[]) sparseArray3.get(iArr[i6]))[1].intValue();
            iArr4[i6] = ((Integer[]) sparseArray3.get(iArr[i6]))[2].intValue();
        }
        oldEntity.setCounts(StringUtilsKt.intArrayToString(iArr2));
        oldEntity.setMiles(StringUtilsKt.intArrayToString(iArr3));
        oldEntity.setCalories(StringUtilsKt.intArrayToString(iArr4));
        oldEntity.setSync(false);
        return oldEntity;
    }

    private final void parseStepDetail(final ReadDetailSportDataRsp resultEntity) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<StepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.parseStepDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StepDetailRepository stepDetailRepository) {
                invoke2(stepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull StepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList<BleStepDetails> bleStepDetailses = resultEntity.getBleStepDetailses();
                Intrinsics.checkNotNullExpressionValue(bleStepDetailses, "getBleStepDetailses(...)");
                if (bleStepDetailses.size() > 0) {
                    DateUtil dateUtil = new DateUtil(bleStepDetailses.get(0).getYear(), bleStepDetailses.get(0).getMonth(), bleStepDetailses.get(0).getDay());
                    QcStepDetailDao qcStepDetailDao = ktxRunOnBgSingle.stepDetailDao;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    StepDetail stepDetailQueryByDate = qcStepDetailDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                    String deviceNameNoClear = companion.getInstance().getDeviceNameNoClear();
                    String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                    String y_m_d2 = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                    StepDetail stepDetail = ktxRunOnBgSingle.toStepDetail(deviceNameNoClear, deviceAddressNoClear, y_m_d2, 900, false, bleStepDetailses);
                    if (!DateUtil.isSameDay(dateUtil.toDate(), new Date())) {
                        ktxRunOnBgSingle.stepDetailDao.insert(stepDetail);
                        ktxRunOnBgSingle.calcStepTotal(stepDetail);
                    } else {
                        if (stepDetailQueryByDate != null) {
                            stepDetail = ktxRunOnBgSingle.merge(stepDetailQueryByDate, stepDetail);
                        }
                        ktxRunOnBgSingle.stepDetailDao.insert(stepDetail);
                        ktxRunOnBgSingle.calcStepTotal(stepDetail);
                    }
                }
            }
        });
    }

    private final void parseTodayStepDetail(final ReadDetailSportDataRsp resultEntity) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<StepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.parseTodayStepDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StepDetailRepository stepDetailRepository) {
                invoke2(stepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull StepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList<BleStepDetails> bleStepDetailses = resultEntity.getBleStepDetailses();
                Intrinsics.checkNotNullExpressionValue(bleStepDetailses, "getBleStepDetailses(...)");
                if (bleStepDetailses.size() <= 0) {
                    ThreadExtKt.ktxRunOnBgSingle(ktxRunOnBgSingle, new Function1<StepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.parseTodayStepDetail.1.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(StepDetailRepository stepDetailRepository) {
                            invoke2(stepDetailRepository);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull StepDetailRepository ktxRunOnBgSingle2) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle2, "$this$ktxRunOnBgSingle");
                            QcStepDetailDao qcStepDetailDao = ktxRunOnBgSingle2.stepDetailDao;
                            String y_m_d = new DateUtil().getY_M_D();
                            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                            StepDetail stepDetailQueryByDate = qcStepDetailDao.queryByDate(y_m_d, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                            if (stepDetailQueryByDate != null) {
                                ktxRunOnBgSingle2.stepDetailDao.delete(stepDetailQueryByDate);
                            }
                            String y_m_d2 = new DateUtil().getY_M_D();
                            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                            StepTotal stepTotalQueryStepTotal = ktxRunOnBgSingle2.queryStepTotal(y_m_d2);
                            if (stepTotalQueryStepTotal == null || stepTotalQueryStepTotal.getStep() != 0) {
                                return;
                            }
                            ktxRunOnBgSingle2.stepTotalDao.delete(stepTotalQueryStepTotal);
                        }
                    });
                    return;
                }
                DateUtil dateUtil = new DateUtil(bleStepDetailses.get(0).getYear(), bleStepDetailses.get(0).getMonth(), bleStepDetailses.get(0).getDay());
                QcStepDetailDao qcStepDetailDao = ktxRunOnBgSingle.stepDetailDao;
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                UserConfig.Companion companion = UserConfig.INSTANCE;
                qcStepDetailDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                String deviceNameNoClear = companion.getInstance().getDeviceNameNoClear();
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                ktxRunOnBgSingle.stepDetailDao.insert(ktxRunOnBgSingle.toStepDetail(deviceNameNoClear, deviceAddressNoClear, y_m_d2, 900, false, bleStepDetailses));
            }
        });
    }

    private final StepTotal queryStepTotalCount(String date) {
        return this.stepTotalDao.queryTotalStepByAddressAndDateCount(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncDeviceStepDetail(final String key, int dayIndex, final BaseDeviceResult<ReadDetailSportDataRsp> result) {
        CommandHandle.getInstance().executeReqCmd(new ReadDetailSportDataReq(dayIndex, 0, 95), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.s
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                StepDetailRepository.syncDeviceStepDetail$lambda$2(this.a, key, result, (ReadDetailSportDataRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceStepDetail$lambda$2(StepDetailRepository this$0, String key, BaseDeviceResult result, ReadDetailSportDataRsp readDetailSportDataRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (readDetailSportDataRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(readDetailSportDataRsp);
            result.result(-1, readDetailSportDataRsp);
            return;
        }
        ArrayList<BleStepDetails> bleStepDetailses = readDetailSportDataRsp.getBleStepDetailses();
        Intrinsics.checkNotNull(bleStepDetailses);
        if (bleStepDetailses.isEmpty()) {
            this$0.historyDate.remove(key);
        } else {
            this$0.historyDate.remove(new DateUtil(bleStepDetailses.get(0).getYear(), bleStepDetailses.get(0).getMonth(), bleStepDetailses.get(0).getDay()).getY_M_D());
        }
        Intrinsics.checkNotNull(readDetailSportDataRsp);
        this$0.parseStepDetail(readDetailSportDataRsp);
        if (this$0.historyDate.isEmpty()) {
            result.result(0, readDetailSportDataRsp);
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
            this$0.syncDeviceStepDetail((String) key2, ((Number) value).intValue(), result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayStep$lambda$0(StepDetailRepository this$0, final BaseDeviceResult result, final TodaySportDataRsp todaySportDataRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (todaySportDataRsp.getStatus() == 0) {
            final DateUtil dateUtil = new DateUtil(todaySportDataRsp.getSportTotal().getYear(), todaySportDataRsp.getSportTotal().getMonth(), todaySportDataRsp.getSportTotal().getDay());
            ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<StepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository$syncTodayStep$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(StepDetailRepository stepDetailRepository) {
                    invoke2(stepDetailRepository);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull StepDetailRepository ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    QcStepTotalDao qcStepTotalDao = ktxRunOnBgSingle.stepTotalDao;
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    if (qcStepTotalDao.queryTotalStepByAddressAndDate(deviceAddressNoClear, y_m_d) != null) {
                        QcStepTotalDao qcStepTotalDao2 = ktxRunOnBgSingle.stepTotalDao;
                        String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                        String y_m_d2 = dateUtil.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                        qcStepTotalDao2.insert(new StepTotal(deviceAddressNoClear2, y_m_d2, todaySportDataRsp.getSportTotal().getTotalSteps(), todaySportDataRsp.getSportTotal().getWalkDistance(), todaySportDataRsp.getSportTotal().getCalorie(), (int) dateUtil.getUnixTimestamp(), false, 0, 192, null));
                    } else {
                        QcStepTotalDao qcStepTotalDao3 = ktxRunOnBgSingle.stepTotalDao;
                        String deviceAddressNoClear3 = companion.getInstance().getDeviceAddressNoClear();
                        String y_m_d3 = dateUtil.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
                        qcStepTotalDao3.insert(new StepTotal(deviceAddressNoClear3, y_m_d3, todaySportDataRsp.getSportTotal().getTotalSteps(), todaySportDataRsp.getSportTotal().getWalkDistance(), todaySportDataRsp.getSportTotal().getCalorie(), (int) dateUtil.getUnixTimestamp(), false, 0, 192, null));
                    }
                    BaseDeviceResult<TodaySportDataRsp> baseDeviceResult = result;
                    TodaySportDataRsp it = todaySportDataRsp;
                    Intrinsics.checkNotNullExpressionValue(it, "$it");
                    baseDeviceResult.result(0, it);
                }
            });
        } else {
            Intrinsics.checkNotNull(todaySportDataRsp);
            result.result(-1, todaySportDataRsp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayStepDetail$lambda$1(StepDetailRepository this$0, BaseDeviceResult result, ReadDetailSportDataRsp readDetailSportDataRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (readDetailSportDataRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(readDetailSportDataRsp);
            result.result(-1, readDetailSportDataRsp);
        } else {
            Intrinsics.checkNotNull(readDetailSportDataRsp);
            this$0.parseTodayStepDetail(readDetailSportDataRsp);
            result.result(0, readDetailSportDataRsp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final StepDetail toStepDetail(String deviceName, String deviceId, String date, int interval, boolean isSync, List<? extends BleStepDetails> newStepDetailList) {
        SparseArray sparseArray = new SparseArray();
        if (newStepDetailList != null) {
            for (BleStepDetails bleStepDetails : newStepDetailList) {
                sparseArray.put(bleStepDetails.getTimeIndex(), new Integer[]{Integer.valueOf(bleStepDetails.getWalkSteps()), Integer.valueOf(bleStepDetails.getDistance()), Integer.valueOf(bleStepDetails.getCalorie())});
            }
        }
        int size = interval * sparseArray.size();
        int size2 = sparseArray.size();
        int[] iArr = new int[size2];
        int size3 = sparseArray.size();
        for (int i = 0; i < size3; i++) {
            iArr[i] = sparseArray.keyAt(i);
        }
        Arrays.sort(iArr);
        String strIntArrayToString = StringUtilsKt.intArrayToString(iArr);
        int[] iArr2 = new int[sparseArray.size()];
        int[] iArr3 = new int[sparseArray.size()];
        int[] iArr4 = new int[sparseArray.size()];
        for (int i2 = 0; i2 < size2; i2++) {
            iArr2[i2] = ((Integer[]) sparseArray.get(iArr[i2]))[0].intValue();
            iArr3[i2] = ((Integer[]) sparseArray.get(iArr[i2]))[1].intValue();
            iArr4[i2] = ((Integer[]) sparseArray.get(iArr[i2]))[2].intValue();
        }
        return new StepDetail(deviceId, date, interval, size, strIntArrayToString, StringUtilsKt.intArrayToString(iArr2), StringUtilsKt.intArrayToString(iArr3), StringUtilsKt.intArrayToString(iArr4), isSync, new DateUtil().getUnixTimestamp());
    }

    @NotNull
    public final Map<String, Calendar> calendarStepDetail(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
        if (targetEntityQueryTarget == null) {
            targetEntityQueryTarget = new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), 10000, 200.0f, 5.0f, 1.5f, 8.0f, 1320, 540, 660);
        }
        for (int i = 1; i < 32; i++) {
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            StepTotal stepTotalQueryStepTotalCount = queryStepTotalCount(y_m_d);
            if (stepTotalQueryStepTotalCount != null) {
                String str = stepTotalQueryStepTotalCount.getCarolie() + "," + (((int) targetEntityQueryTarget.getGoalCalorie()) * 1000) + "," + stepTotalQueryStepTotalCount.getDistance() + "," + (((int) targetEntityQueryTarget.getGoalDistance()) * 1000) + "," + stepTotalQueryStepTotalCount.getStep() + "," + targetEntityQueryTarget.getGoalSteps();
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), str).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), str));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteStepDetailError(@NotNull StepDetail detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.stepDetailDao.delete(detail);
    }

    @Nullable
    public final Object downStepDetailFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.downStepDetailFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<StepDetailResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<StepDetailResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<StepDetailResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (StepDetailResp stepDetailResp : listIsSuccess) {
                            String deviceId = stepDetailResp.getDeviceId();
                            Intrinsics.checkNotNull(deviceId);
                            String dateStr = stepDetailResp.getDateStr();
                            Intrinsics.checkNotNull(dateStr);
                            StepDetail stepDetail = new StepDetail(deviceId, dateStr, stepDetailResp.getInterval(), stepDetailResp.getTotalActiveTime(), StringUtilsKt.intListToString(stepDetailResp.getIndexs()), StringUtilsKt.intListToString(stepDetailResp.getCounts()), StringUtilsKt.intListToString(stepDetailResp.getMiles()), StringUtilsKt.intListToString(stepDetailResp.getCalories()), true, new DateUtil().getUnixTimestamp());
                            StepDetailRepository.this.stepDetailDao.insert(stepDetail);
                            StepDetailRepository.this.calcStepTotal(stepDetail);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
                return Unit.a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    @Nullable
    public final Object queryAllStep(@NotNull Continuation<? super List<StepTotal>> continuation) {
        return this.stepTotalDao.queryAllStep(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), continuation);
    }

    @Nullable
    public final List<StepTotal> queryByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.stepTotalDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    @NotNull
    public final List<StepDataBean> queryStepDetail(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        StepDetail stepDetailQueryByDate = this.stepDetailDao.queryByDate(date, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        if (stepDetailQueryByDate != null) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C05951(stepDetailQueryByDate, null), 3, null);
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getCounts());
            int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getMiles());
            int[] iArrStringToIntArray4 = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getCalories());
            int length = iArrStringToIntArray.length;
            for (int i2 = 0; i2 < length; i2++) {
                int i3 = (iArrStringToIntArray[i2] * 15) / 60;
                StepDataBean stepDataBean = (StepDataBean) linkedHashMap.get(String.valueOf(i3));
                if (stepDataBean != null) {
                    stepDataBean.setSteps(stepDataBean.getSteps() + iArrStringToIntArray2[i2]);
                    stepDataBean.setDistance(stepDataBean.getDistance() + iArrStringToIntArray3[i2]);
                    stepDataBean.setCalorie(stepDataBean.getCalorie() + iArrStringToIntArray4[i2]);
                    linkedHashMap.put(String.valueOf(i3), stepDataBean);
                } else {
                    linkedHashMap.put(String.valueOf(i3), new StepDataBean(i3 * 3600, iArrStringToIntArray2[i2], iArrStringToIntArray3[i2], iArrStringToIntArray4[i2]));
                }
            }
        }
        while (true) {
            int i4 = i + 1;
            if (linkedHashMap.get(String.valueOf(i)) != null) {
                Object obj = linkedHashMap.get(String.valueOf(i));
                Intrinsics.checkNotNull(obj);
                arrayList.add(i, obj);
            } else {
                arrayList.add(i, new StepDataBean(i * 3600, 0, 0, 0));
            }
            if (i4 > 23) {
                return arrayList;
            }
            i = i4;
        }
    }

    @Nullable
    public final StepDetail queryStepDetailError(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.stepDetailDao.queryByDate(date, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<StepDataBean> queryStepDetailFifteenMinutes(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        StepDetail stepDetailQueryByDate = this.stepDetailDao.queryByDate(date, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        if (stepDetailQueryByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getCounts());
            int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(stepDetailQueryByDate.getCalories());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                arrayList.add(new StepDataBean(iArrStringToIntArray[i] * 900, iArrStringToIntArray2[i], 0, iArrStringToIntArray3[i]));
            }
        }
        return arrayList;
    }

    @Nullable
    public final StepTotal queryStepTotal(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        return this.stepTotalDao.queryTotalStepByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
    }

    public final void saveTotalDate(@NotNull final StepTotal stepTotal) {
        Intrinsics.checkNotNullParameter(stepTotal, "stepTotal");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<StepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.saveTotalDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StepDetailRepository stepDetailRepository) {
                invoke2(stepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull StepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.stepTotalDao.insert(stepTotal);
            }
        });
    }

    @Nullable
    public final Object syncHistoryStepDetail(@NotNull String str, @NotNull String str2, @NotNull final BaseDeviceResult<ReadDetailSportDataRsp> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect;
        return (BleOperateManager.getInstance().isConnected() && (objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new C05972(str2, null)), Dispatchers.getIO()), new C05983(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository.syncHistoryStepDetail.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                Iterator it = StepDetailRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    Map.Entry entry = (Map.Entry) next;
                    StepDetailRepository stepDetailRepository = StepDetailRepository.this;
                    Object key = entry.getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    Object value = entry.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                    stepDetailRepository.syncDeviceStepDetail((String) key, ((Number) value).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new ReadDetailSportDataRsp());
                }
                return Unit.a;
            }
        }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCollect : Unit.a;
    }

    public final void syncTodayStep(@NotNull final BaseDeviceResult<TodaySportDataRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 72), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.u
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                StepDetailRepository.syncTodayStep$lambda$0(this.a, result, (TodaySportDataRsp) baseRspCmd);
            }
        });
    }

    public final void syncTodayStepDetail(int dayIndex, @NotNull final BaseDeviceResult<ReadDetailSportDataRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        CommandHandle.getInstance().executeReqCmd(new ReadDetailSportDataReq(dayIndex, 0, 95), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.t
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                StepDetailRepository.syncTodayStepDetail$lambda$1(this.a, result, (ReadDetailSportDataRsp) baseRspCmd);
            }
        });
    }

    @Nullable
    public final Object updateStepDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06002(null)), new C06013(null)), Dispatchers.getIO()), new C06024(null));
    }

    public final int updateUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.stepTotalDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }
}
