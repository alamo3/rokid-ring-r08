package com.qcwireless.smart.ui.base.repository.healthy;

import com.elvishew.xlog.XLog;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.communication.ILargeDataResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.bean.response.healthy.Spo2DownResp;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.ManualBloodOxygenDao;
import com.qcwireless.smart.ui.base.repository.dao.QcBloodOxygenDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartView;
import com.qcwireless.smart.ui.home.bloodoxgen.bean.BloodOxyDetailBean;
import com.squareup.moshi.JsonAdapter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 R2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u0003J\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00142\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b \u0010!J)\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0\"2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u001e2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b&\u0010!J\u000f\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b*\u0010+J#\u00100\u001a\u00020\u000f2\u0006\u0010,\u001a\u00020\u00042\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040302H\u0086@ø\u0001\u0000¢\u0006\u0004\b4\u00105J#\u00109\u001a\u00020\u000f2\u0006\u00107\u001a\u0002062\u0006\u00108\u001a\u000206H\u0086@ø\u0001\u0000¢\u0006\u0004\b9\u0010:J)\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0;2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b<\u0010=J%\u0010B\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u0004¢\u0006\u0004\bB\u0010CJ%\u0010F\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010\u001e2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b¢\u0006\u0004\bF\u0010GJ%\u0010H\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u0004¢\u0006\u0004\bH\u0010CJ%\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001e2\u0006\u0010D\u001a\u00020\b2\u0006\u0010E\u001a\u00020\b¢\u0006\u0004\bI\u0010GR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010P\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006T"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "", "<init>", "()V", "", "year", "month", "day", "", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "manualTime", "bloodOxygen", "", "saveManualBloodOxygen", "(II)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenManualEntity;", "queryManualBloodOxygen", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "queryManualBloodOxygenAll", "deleteData", "mac", "Lcom/qcwireless/smart/ui/base/view/QBloodOxygenLineChartHomeView$DataBean;", "queryLastBloodOxygen", "(Ljava/lang/String;)Ljava/util/List;", "", "Lcom/qcwireless/smart/ui/base/view/QBloodOxygenLineChartView$DataBean;", "queryBloodOxygenByDate", "(Ljava/lang/String;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "", "queryBloodOxygenByDateResultMap", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/home/bloodoxgen/bean/BloodOxyDetailBean;", "queryBloodOxygenByDateDetail", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenEntity;", "queryLastBloodOxygenDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenEntity;", "queryLastManualBloodOxygenDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/BloodOxygenManualEntity;", "offset", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "Lcom/oudmon/ble/base/communication/rsp/ReadBlePressureRsp;", "result", "syncAutoBloodOxygen", "(ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateBloodOxygenDetailToServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "uid", "lastSyncId", "downBoFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "calendarBloodOxygen", "(II)Ljava/util/Map;", "dateStr", "", "isUpload", "uploadServerUnixTime", "updateUploadStatus", "(Ljava/lang/String;ZI)I", "startDate", "endDate", "queryByDateRange", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "updateManualUploadStatus", "queryManualByDateRange", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodOxygenDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodOxygenDao;", "bloodOxygenDao", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodOxygenDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/ManualBloodOxygenDao;", "bloodOxygenManualDao", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodOxygenRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,401:1\n99#2:402\n99#2:405\n99#2:408\n99#2:411\n99#2:414\n99#2:417\n99#2:420\n99#2:423\n33#3:403\n85#3:404\n33#3:406\n85#3:407\n33#3:409\n85#3:410\n33#3:412\n85#3:413\n33#3:415\n85#3:416\n33#3:418\n85#3:419\n33#3:421\n85#3:422\n33#3:424\n85#3:425\n1019#4,2:426\n*S KotlinDebug\n*F\n+ 1 BloodOxygenRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository\n*L\n97#1:402\n98#1:405\n143#1:408\n144#1:411\n161#1:414\n162#1:417\n179#1:420\n180#1:423\n97#1:403\n97#1:404\n98#1:406\n98#1:407\n143#1:409\n143#1:410\n144#1:412\n144#1:413\n161#1:415\n161#1:416\n162#1:418\n162#1:419\n179#1:421\n179#1:422\n180#1:424\n180#1:425\n190#1:426,2\n*E\n"})
public final class BloodOxygenRepository {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<BloodOxygenRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BloodOxygenRepository invoke() {
            return new BloodOxygenRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcBloodOxygenDao bloodOxygenDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ManualBloodOxygenDao bloodOxygenManualDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BloodOxygenRepository getGetInstance() {
            return (BloodOxygenRepository) BloodOxygenRepository.d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/Spo2DownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2", f = "BloodOxygenRepository.kt", i = {0, 1}, l = {294, 294, 296}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends Spo2DownResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/Spo2DownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$1", f = "BloodOxygenRepository.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends Spo2DownResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<Spo2DownResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<Spo2DownResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends Spo2DownResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<Spo2DownResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<Spo2DownResp>>> flowCollector = this.$$this$flow;
                    NetState<List<Spo2DownResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<Spo2DownResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$2", f = "BloodOxygenRepository.kt", i = {}, l = {297}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00752 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<Spo2DownResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00752(FlowCollector<? super NetState<List<Spo2DownResp>>> flowCollector, Continuation<? super C00752> continuation) {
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
                    FlowCollector<NetState<List<Spo2DownResp>>> flowCollector = this.$$this$flow;
                    NetState<List<Spo2DownResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00752 c00752 = new C00752(this.$$this$flow, continuation);
                c00752.I$0 = i;
                return c00752.invokeSuspend(Unit.a);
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends Spo2DownResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<Spo2DownResp>>>) flowCollector, continuation);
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
                com.qcwireless.smart.ui.base.bean.request.healthy.Spo2DownRequest r1 = new com.qcwireless.smart.ui.base.bean.request.healthy.Spo2DownRequest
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
                java.lang.Object r1 = r6.downBo2(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<Spo2DownResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/Spo2DownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$3", f = "BloodOxygenRepository.kt", i = {}, l = {300}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends Spo2DownResp>>>, Continuation<? super Unit>, Object> {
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends Spo2DownResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<Spo2DownResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<Spo2DownResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/Spo2DownResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$downBoFromServer$4", f = "BloodOxygenRepository.kt", i = {}, l = {303}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends Spo2DownResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends Spo2DownResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<Spo2DownResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<Spo2DownResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$2", f = "BloodOxygenRepository.kt", i = {0, 1}, l = {279, 279, 281}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nBloodOxygenRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodOxygenRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository$updateBloodOxygenDetailToServer$2\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,401:1\n99#2:402\n99#2:405\n33#3:403\n85#3:404\n33#3:406\n85#3:407\n*S KotlinDebug\n*F\n+ 1 BloodOxygenRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository$updateBloodOxygenDetailToServer$2\n*L\n271#1:402\n272#1:405\n271#1:403\n271#1:404\n272#1:406\n272#1:407\n*E\n"})
    public static final class C05302 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$2$1", f = "BloodOxygenRepository.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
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

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$2$2", f = "BloodOxygenRepository.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00762 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00762(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00762> continuation) {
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
                C00762 c00762 = new C00762(this.$$this$flow, continuation);
                c00762.I$0 = i;
                return c00762.invokeSuspend(Unit.a);
            }
        }

        public C05302(Continuation<? super C05302> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05302 c05302 = BloodOxygenRepository.this.new C05302(continuation);
            c05302.L$0 = obj;
            return c05302;
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x012a A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 320
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository.C05302.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05302) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$3", f = "BloodOxygenRepository.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05313 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05313(Continuation<? super C05313> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05313 c05313 = new C05313(continuation);
            c05313.L$0 = obj;
            return c05313;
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
            return ((C05313) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$updateBloodOxygenDetailToServer$4", f = "BloodOxygenRepository.kt", i = {}, l = {289}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05324 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05324(Continuation<? super C05324> continuation) {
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
            C05324 c05324 = new C05324(continuation);
            c05324.L$0 = flowCollector;
            c05324.L$1 = th;
            return c05324.invokeSuspend(Unit.a);
        }
    }

    public BloodOxygenRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.bloodOxygenDao = companion.getDatabase(companion2.getCONTEXT()).qcBloodOxygenDao();
        this.bloodOxygenManualDao = companion.getDatabase(companion2.getCONTEXT()).manualBloodOxygenDao();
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
    public static final void syncAutoBloodOxygen$lambda$1(BloodOxygenRepository this$0, BaseDeviceResult result, int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (i == 42) {
            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 4)) / 49;
            int i2 = 0;
            while (i2 < iBytesToInt) {
                int i3 = (i2 * 49) + 6;
                i2++;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, (i2 * 49) + 6);
                final DateUtil dateUtil = new DateUtil();
                final ArrayList arrayList = new ArrayList();
                final ArrayList arrayList2 = new ArrayList();
                int length = bArrCopyOfRange.length;
                for (int i4 = 0; i4 < length; i4++) {
                    if (i4 == 0) {
                        dateUtil.addDay(-bArrCopyOfRange[0]);
                    } else if (i4 % 2 == 0) {
                        arrayList2.add(Integer.valueOf(bArrCopyOfRange[i4]));
                    } else {
                        arrayList.add(Integer.valueOf(bArrCopyOfRange[i4]));
                    }
                }
                ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodOxygenRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$syncAutoBloodOxygen$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenRepository bloodOxygenRepository) {
                        invoke2(bloodOxygenRepository);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodOxygenRepository ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        String y_m_d = dateUtil.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        BloodOxygenEntity bloodOxygenEntity = new BloodOxygenEntity(deviceAddressNoClear, y_m_d, MoshiUtilsKt.toJson(arrayList2), MoshiUtilsKt.toJson(arrayList), dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 384, null);
                        XLog.tag("OXYTest").d("syncAutoBloodOxygen->bloodOxygenDao.insert:" + bloodOxygenEntity);
                        ktxRunOnBgSingle.bloodOxygenDao.insert(bloodOxygenEntity);
                    }
                });
            }
            if (iBytesToInt == 0) {
                ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodOxygenRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$syncAutoBloodOxygen$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenRepository bloodOxygenRepository) {
                        invoke2(bloodOxygenRepository);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodOxygenRepository ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        QcBloodOxygenDao qcBloodOxygenDao = ktxRunOnBgSingle.bloodOxygenDao;
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        String y_m_d = new DateUtil().getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        BloodOxygenEntity bloodOxygenEntityQueryBloodOxygenByDate = qcBloodOxygenDao.queryBloodOxygenByDate(deviceAddressNoClear, y_m_d);
                        if (bloodOxygenEntityQueryBloodOxygenByDate != null) {
                            ktxRunOnBgSingle.bloodOxygenDao.delete(bloodOxygenEntityQueryBloodOxygenByDate);
                        }
                    }
                });
            }
            result.result(0, new ReadBlePressureRsp());
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarBloodOxygen(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcBloodOxygenDao qcBloodOxygenDao = this.bloodOxygenDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            if (qcBloodOxygenDao.queryBloodOxygenByDate(deviceAddressNoClear, y_m_d) != null) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<BloodOxygenRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenRepository bloodOxygenRepository) {
                invoke2(bloodOxygenRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ManualBloodOxygenDao manualBloodOxygenDao = ktxRunOnBgSingleAnother.bloodOxygenManualDao;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<BloodOxygenManualEntity> listQueryDataAll = manualBloodOxygenDao.queryDataAll(deviceAddressNoClear, y_m_d);
                if (listQueryDataAll != null) {
                    ktxRunOnBgSingleAnother.bloodOxygenManualDao.deleteList(listQueryDataAll);
                }
            }
        });
    }

    @Nullable
    public final Object downBoFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository.downBoFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<Spo2DownResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<Spo2DownResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<Spo2DownResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (Spo2DownResp spo2DownResp : listIsSuccess) {
                            BloodOxygenEntity bloodOxygenEntity = new BloodOxygenEntity(spo2DownResp.getDeviceAddress(), spo2DownResp.getDateStr(), MoshiUtilsKt.toJson(spo2DownResp.getMinValue()), MoshiUtilsKt.toJson(spo2DownResp.getMaxValue()), DateUtil.parse(spo2DownResp.getDateStr(), DateUtil.DateFormater.dFyyyyMMdd).getZeroTime(), true, new DateUtil().getUnixTimestamp(), false, 0, 384, null);
                            if (bloodOxygenEntity.getDeviceAddress().length() > 0 && !spo2DownResp.getMinValue().isEmpty()) {
                                try {
                                    BloodOxygenRepository.this.bloodOxygenDao.insert(bloodOxygenEntity);
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    return Unit.a;
                                }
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

    @NotNull
    public final List<QBloodOxygenLineChartView.DataBean> queryBloodOxygenByDate(@NotNull String mac, @NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcBloodOxygenDao qcBloodOxygenDao = this.bloodOxygenDao;
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        BloodOxygenEntity bloodOxygenEntityQueryBloodOxygenByDate = qcBloodOxygenDao.queryBloodOxygenByDate(mac, y_m_d);
        if (bloodOxygenEntityQueryBloodOxygenByDate != null) {
            String maxArray = bloodOxygenEntityQueryBloodOxygenByDate.getMaxArray();
            MoshiUtils moshiUtils = MoshiUtils.a;
            JsonAdapter jsonAdapterAdapter = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDate$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            List list = (List) jsonAdapterAdapter.fromJson(maxArray);
            String minArray = bloodOxygenEntityQueryBloodOxygenByDate.getMinArray();
            JsonAdapter jsonAdapterAdapter2 = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDate$$inlined$fromJson$2
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
            List list2 = (List) jsonAdapterAdapter2.fromJson(minArray);
            if (list != null) {
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Intrinsics.checkNotNull(list2);
                    arrayList.add(new QBloodOxygenLineChartView.DataBean(i * 3600, ((Number) list2.get(i)).intValue(), iIntValue));
                    i++;
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<BloodOxyDetailBean> queryBloodOxygenByDateDetail(@NotNull String mac, @NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcBloodOxygenDao qcBloodOxygenDao = this.bloodOxygenDao;
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        BloodOxygenEntity bloodOxygenEntityQueryBloodOxygenByDate = qcBloodOxygenDao.queryBloodOxygenByDate(mac, y_m_d);
        if (bloodOxygenEntityQueryBloodOxygenByDate != null) {
            String maxArray = bloodOxygenEntityQueryBloodOxygenByDate.getMaxArray();
            MoshiUtils moshiUtils = MoshiUtils.a;
            JsonAdapter jsonAdapterAdapter = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDateDetail$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            List list = (List) jsonAdapterAdapter.fromJson(maxArray);
            String minArray = bloodOxygenEntityQueryBloodOxygenByDate.getMinArray();
            JsonAdapter jsonAdapterAdapter2 = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDateDetail$$inlined$fromJson$2
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
            List list2 = (List) jsonAdapterAdapter2.fromJson(minArray);
            if (list != null) {
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int i2 = i + 1;
                    int iIntValue = ((Number) it.next()).intValue();
                    if (iIntValue > 0) {
                        Intrinsics.checkNotNull(list2);
                        arrayList.add(new BloodOxyDetailBean(i * 3600, ((Number) list2.get(i)).intValue(), iIntValue));
                    }
                    i = i2;
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDateDetail$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((BloodOxyDetailBean) t2).getSeconds()), Integer.valueOf(((BloodOxyDetailBean) t).getSeconds()));
                }
            });
        }
        return arrayList;
    }

    @NotNull
    public final Map<Integer, QBloodOxygenLineChartView.DataBean> queryBloodOxygenByDateResultMap(@NotNull String mac, @NotNull String date) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(date, "date");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        BloodOxygenEntity bloodOxygenEntityQueryBloodOxygenByDate = this.bloodOxygenDao.queryBloodOxygenByDate(mac, date);
        if (bloodOxygenEntityQueryBloodOxygenByDate != null) {
            String maxArray = bloodOxygenEntityQueryBloodOxygenByDate.getMaxArray();
            MoshiUtils moshiUtils = MoshiUtils.a;
            JsonAdapter jsonAdapterAdapter = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDateResultMap$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            List list = (List) jsonAdapterAdapter.fromJson(maxArray);
            String minArray = bloodOxygenEntityQueryBloodOxygenByDate.getMinArray();
            JsonAdapter jsonAdapterAdapter2 = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryBloodOxygenByDateResultMap$$inlined$fromJson$2
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
            List list2 = (List) jsonAdapterAdapter2.fromJson(minArray);
            if (list != null) {
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    int i2 = i * 3600;
                    Integer numValueOf = Integer.valueOf(i2);
                    Intrinsics.checkNotNull(list2);
                    linkedHashMap.put(numValueOf, new QBloodOxygenLineChartView.DataBean(i2, ((Number) list2.get(i)).intValue(), iIntValue));
                    i++;
                }
            }
        }
        return linkedHashMap;
    }

    @Nullable
    public final List<BloodOxygenEntity> queryByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.bloodOxygenDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    @NotNull
    public final List<QBloodOxygenLineChartHomeView.DataBean> queryLastBloodOxygen(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        ArrayList arrayList = new ArrayList();
        BloodOxygenEntity bloodOxygenEntityQueryBloodOxygenByDateDesc = this.bloodOxygenDao.queryBloodOxygenByDateDesc(mac);
        if (bloodOxygenEntityQueryBloodOxygenByDateDesc != null) {
            String maxArray = bloodOxygenEntityQueryBloodOxygenByDateDesc.getMaxArray();
            MoshiUtils moshiUtils = MoshiUtils.a;
            JsonAdapter jsonAdapterAdapter = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryLastBloodOxygen$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            List list = (List) jsonAdapterAdapter.fromJson(maxArray);
            String minArray = bloodOxygenEntityQueryBloodOxygenByDateDesc.getMinArray();
            JsonAdapter jsonAdapterAdapter2 = moshiUtils.getMoshiBuild().adapter(new TypeToken<List<? extends Integer>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository$queryLastBloodOxygen$$inlined$fromJson$2
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
            List list2 = (List) jsonAdapterAdapter2.fromJson(minArray);
            if (list != null) {
                Iterator it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    Intrinsics.checkNotNull(list2);
                    arrayList.add(new QBloodOxygenLineChartHomeView.DataBean(i * 3600, ((Number) list2.get(i)).intValue(), iIntValue, (int) bloodOxygenEntityQueryBloodOxygenByDateDesc.getUnixTime()));
                    i++;
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final BloodOxygenEntity queryLastBloodOxygenDate() {
        return this.bloodOxygenDao.queryBloodOxygenByDateDesc(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @Nullable
    public final BloodOxygenManualEntity queryLastManualBloodOxygenDate() {
        return this.bloodOxygenManualDao.queryDataLimitLast(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<BloodOxygenManualEntity> queryManualBloodOxygen(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ManualBloodOxygenDao manualBloodOxygenDao = this.bloodOxygenManualDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return manualBloodOxygenDao.queryDataLimit(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<BloodOxygenManualEntity> queryManualBloodOxygenAll(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ManualBloodOxygenDao manualBloodOxygenDao = this.bloodOxygenManualDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return manualBloodOxygenDao.queryDataAll(deviceAddressNoClear, y_m_d);
    }

    @Nullable
    public final List<BloodOxygenManualEntity> queryManualByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.bloodOxygenManualDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    public final void saveManualBloodOxygen(final int manualTime, final int bloodOxygen) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository.saveManualBloodOxygen.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenRepository bloodOxygenRepository) {
                invoke2(bloodOxygenRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil(manualTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingle.bloodOxygenManualDao.insert(new BloodOxygenManualEntity(deviceAddressNoClear, y_m_d, bloodOxygen, manualTime, false, 0, 48, null));
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    public final void syncAutoBloodOxygen(int offset, @NotNull final BaseDeviceResult<ReadBlePressureRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        XLog.tag("OXYTest").d("syncAutoBloodOxygen");
        LargeDataHandler.getInstance().syncBloodOxygen(offset, new ILargeDataResponse() { // from class: com.realsil.sdk.bbpro.x4.a
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public final void parseData(int i, byte[] bArr) {
                BloodOxygenRepository.syncAutoBloodOxygen$lambda$1(this.a, result, i, bArr);
            }
        });
    }

    @Nullable
    public final Object updateBloodOxygenDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05302(null)), new C05313(null)), Dispatchers.getIO()), new C05324(null));
    }

    public final int updateManualUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.bloodOxygenManualDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }

    public final int updateUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.bloodOxygenDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }
}
