package com.qcwireless.smart.ui.base.repository.healthy;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.bigData.bean.IntervalHeartRateEntity;
import com.oudmon.ble.base.communication.bigData.bean.ManualHeartRate;
import com.oudmon.ble.base.communication.bigData.resp.IIntervalHeartRateCallback;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse;
import com.oudmon.ble.base.communication.req.ReadHeartRateReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.ReadHeartRateRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.response.healthy.HeartRateResp;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.QcAppManualHeartDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcHeartRateDetailDao;
import com.qcwireless.smart.ui.base.repository.dao.QcManualHeartDao;
import com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity;
import com.qcwireless.smart.ui.base.repository.entity.HeartRateDetail;
import com.qcwireless.smart.ui.base.repository.entity.ManualHeartEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
import com.squareup.moshi.JsonAdapter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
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
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 |2\u00020\u0001:\u0001}B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ-\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J/\u0010 \u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010!J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\b\u0012\u0004\u0012\u00020(0$2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b)\u0010'J\u001b\u0010*\u001a\b\u0012\u0004\u0012\u00020(0$2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b*\u0010'J5\u0010,\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\b2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\b¢\u0006\u0004\b,\u0010-J\u001d\u00101\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u001a2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00103J\u001d\u00106\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u001a¢\u0006\u0004\b6\u00107J\u000f\u00109\u001a\u0004\u0018\u000108¢\u0006\u0004\b9\u0010:J)\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000e0\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b<\u0010=J)\u0010>\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0086@ø\u0001\u0000¢\u0006\u0004\b>\u0010=J\u000f\u0010@\u001a\u0004\u0018\u00010?¢\u0006\u0004\b@\u0010AJ\u0013\u0010B\u001a\b\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\bB\u0010CJ\u001f\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0E0DH\u0086@ø\u0001\u0000¢\u0006\u0004\bF\u0010GJ#\u0010J\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ\u001b\u0010M\u001a\b\u0012\u0004\u0012\u0002080L2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bM\u0010'J\r\u0010N\u001a\u00020\u000b¢\u0006\u0004\bN\u0010\u0003J\u0017\u0010O\u001a\u0004\u0018\u0001082\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\bO\u0010PJ\u000f\u0010O\u001a\u0004\u0018\u000108¢\u0006\u0004\bO\u0010:J\u001b\u0010Q\u001a\b\u0012\u0004\u0012\u00020%0L2\u0006\u0010#\u001a\u00020\u0004¢\u0006\u0004\bQ\u0010RJ)\u0010T\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001f0S2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001a¢\u0006\u0004\bT\u0010UJ%\u0010Z\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u001a¢\u0006\u0004\bZ\u0010[J%\u0010^\u001a\n\u0012\u0004\u0012\u00020?\u0018\u00010$2\u0006\u0010\\\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u0004¢\u0006\u0004\b^\u0010_J%\u0010`\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u001a¢\u0006\u0004\b`\u0010[J%\u0010b\u001a\n\u0012\u0004\u0012\u00020a\u0018\u00010$2\u0006\u0010\\\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u0004¢\u0006\u0004\bb\u0010_J%\u0010c\u001a\u00020\u001a2\u0006\u0010V\u001a\u00020\u00042\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u001a¢\u0006\u0004\bc\u0010[J%\u0010d\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010$2\u0006\u0010\\\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u0004¢\u0006\u0004\bd\u0010_R\u0014\u0010h\u001a\u00020e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010l\u001a\u00020i8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u0014\u0010p\u001a\u00020m8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\"\u0010t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u001a0q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0016\u0010w\u001a\u00020W8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010{\u001a\u00020x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\by\u0010z\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006~"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "", "<init>", "()V", "", "key", "", "time", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "Lcom/oudmon/ble/base/communication/bigData/bean/IntervalHeartRateEntity;", "result", "", "syncHeartRateDetailNew", "(Ljava/lang/String;JLcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "Lcom/oudmon/ble/base/communication/rsp/ReadHeartRateRsp;", "syncHeartRateDetail", "heartResp", "saveHeartRateNew", "(Lcom/oudmon/ble/base/communication/bigData/bean/IntervalHeartRateEntity;)V", "saveHeartRate", "(Lcom/oudmon/ble/base/communication/rsp/ReadHeartRateRsp;)V", "saveHeartRateTodayNew", "saveHeartRateToday", "", "getTimeZone", "()F", "", "year", "month", "day", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "Lcom/qcwireless/smart/ui/base/view/QHeartLineChartView$HeartDataBean;", "queryHeartDetail", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/home/heart/bean/HeartRateDetailBean;", "queryAppHeartRateByDateDetailResp", "queryHeartRateByDateDetailResp", "internalResult", "syncTodayHeartRate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "offset", "Lcom/oudmon/ble/base/communication/bigData/resp/ILargeDataManualHeartRateResponse;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "syncManualHeartRate", "(ILcom/oudmon/ble/base/communication/bigData/resp/ILargeDataManualHeartRateResponse;)V", "(Lcom/oudmon/ble/base/communication/bigData/resp/ILargeDataManualHeartRateResponse;)V", "dataTime", "value", "saveManualHeartRate", "(JI)V", "Lcom/qcwireless/smart/ui/base/repository/entity/AppHeartEntity;", "queryLastAppHeartManual", "()Lcom/qcwireless/smart/ui/base/repository/entity/AppHeartEntity;", "deviceAddress", "syncHistoryHeartDetail", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncHistoryHeartDetailNew", "Lcom/qcwireless/smart/ui/base/repository/entity/HeartRateDetail;", "queryLastData", "()Lcom/qcwireless/smart/ui/base/repository/entity/HeartRateDetail;", "queryLastHeartDetail", "()Ljava/util/List;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateHeartRateDetailToServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uid", "lastSyncId", "downHeartRateDetailFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "queryManualAppHeart", "deleteData", "queryAppHeartLast", "(Lcom/oudmon/qc_utils/date/DateUtil;)Lcom/qcwireless/smart/ui/base/repository/entity/AppHeartEntity;", "queryHeartRateDetailByDate", "(Ljava/lang/String;)Ljava/util/List;", "", "calendarHeartDetail", "(II)Ljava/util/Map;", "dateStr", "", "isUpload", "uploadServerUnixTime", "updateUploadStatus", "(Ljava/lang/String;ZI)I", "startDate", "endDate", "queryByDateRange", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "updateManualUploadStatus", "Lcom/qcwireless/smart/ui/base/repository/entity/ManualHeartEntity;", "queryManualByDateRange", "updateAppManualUploadStatus", "queryAppManualByDateRange", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHeartRateDetailDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcHeartRateDetailDao;", "heartRateDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcManualHeartDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcManualHeartDao;", "manualHeartRateDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualHeartDao;", "c", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualHeartDao;", "appManualHeartRateDao", "Ljava/util/concurrent/ConcurrentHashMap;", "d", "Ljava/util/concurrent/ConcurrentHashMap;", "historyDate", "e", "Z", "syncHeartLock", "Landroid/os/Handler;", "f", "Landroid/os/Handler;", "handler", "g", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartRateDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartRateDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,997:1\n99#2:998\n99#2:1005\n99#2:1011\n99#2:1014\n99#2:1017\n33#3:999\n85#3:1000\n33#3:1006\n85#3:1007\n33#3:1012\n85#3:1013\n33#3:1015\n85#3:1016\n33#3:1018\n85#3:1019\n1010#4,2:1001\n1863#4,2:1003\n1019#4,2:1008\n1010#4,2:1020\n13#5:1010\n*S KotlinDebug\n*F\n+ 1 HeartRateDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository\n*L\n115#1:998\n155#1:1005\n215#1:1011\n701#1:1014\n739#1:1017\n115#1:999\n115#1:1000\n155#1:1006\n155#1:1007\n215#1:1012\n215#1:1013\n701#1:1015\n701#1:1016\n739#1:1018\n739#1:1019\n132#1:1001,2\n142#1:1003,2\n195#1:1008,2\n762#1:1020,2\n205#1:1010\n*E\n"})
public final class HeartRateDetailRepository {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy h = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<HeartRateDetailRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final HeartRateDetailRepository invoke() {
            return new HeartRateDetailRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcHeartRateDetailDao heartRateDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcManualHeartDao manualHeartRateDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final QcAppManualHeartDao appManualHeartRateDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public ConcurrentHashMap historyDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean syncHeartLock;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Handler handler;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final HeartRateDetailRepository getGetInstance() {
            return (HeartRateDetailRepository) HeartRateDetailRepository.h.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/HeartRateResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2", f = "HeartRateDetailRepository.kt", i = {0, 1}, l = {807, 807, 809}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends HeartRateResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/HeartRateResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$1", f = "HeartRateDetailRepository.kt", i = {}, l = {808}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends HeartRateResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<HeartRateResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<HeartRateResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends HeartRateResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<HeartRateResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<HeartRateResp>>> flowCollector = this.$$this$flow;
                    NetState<List<HeartRateResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<HeartRateResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$2", f = "HeartRateDetailRepository.kt", i = {}, l = {810}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00812 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<HeartRateResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00812(FlowCollector<? super NetState<List<HeartRateResp>>> flowCollector, Continuation<? super C00812> continuation) {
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
                    FlowCollector<NetState<List<HeartRateResp>>> flowCollector = this.$$this$flow;
                    NetState<List<HeartRateResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00812 c00812 = new C00812(this.$$this$flow, continuation);
                c00812.I$0 = i;
                return c00812.invokeSuspend(Unit.a);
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends HeartRateResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<HeartRateResp>>>) flowCollector, continuation);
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
                java.lang.Object r1 = r6.downHeartRateDetail(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<HeartRateResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/HeartRateResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$3", f = "HeartRateDetailRepository.kt", i = {}, l = {813}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends HeartRateResp>>>, Continuation<? super Unit>, Object> {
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends HeartRateResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<HeartRateResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<HeartRateResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/HeartRateResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$downHeartRateDetailFromServer$4", f = "HeartRateDetailRepository.kt", i = {}, l = {816}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends HeartRateResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends HeartRateResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<HeartRateResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<HeartRateResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetail$2", f = "HeartRateDetailRepository.kt", i = {}, l = {420}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05572 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05572(String str, Continuation<? super C05572> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05572 c05572 = HeartRateDetailRepository.this.new C05572(this.$deviceAddress, continuation);
            c05572.L$0 = obj;
            return c05572;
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
                dateUtil.setHour(0);
                dateUtil.setMinute(0);
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp() + ((long) ((int) (HeartRateDetailRepository.this.getTimeZone() * 3600))), true);
                for (int i2 = 1; i2 < 7; i2++) {
                    dateUtil2.addDay(-1);
                    ConcurrentHashMap concurrentHashMap = HeartRateDetailRepository.this.historyDate;
                    String y_m_d = dateUtil2.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt((int) dateUtil2.getUnixTimestamp()));
                }
                List<HeartRateDetail> listQueryDaysSyncDate = HeartRateDetailRepository.this.heartRateDao.queryDaysSyncDate(this.$deviceAddress);
                if (listQueryDaysSyncDate != null) {
                    for (HeartRateDetail heartRateDetail : listQueryDaysSyncDate) {
                        if (new DateUtil(heartRateDetail.getLastSyncTime(), true).isToday()) {
                            HeartRateDetailRepository.this.historyDate.remove(heartRateDetail.getDateStr());
                        }
                    }
                }
                XLog.i("-sync heart date");
                XLog.i(HeartRateDetailRepository.this.historyDate);
                ConcurrentHashMap concurrentHashMap2 = HeartRateDetailRepository.this.historyDate;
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
            return ((C05572) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetail$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetail$3", f = "HeartRateDetailRepository.kt", i = {}, l = {428}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05583 extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05583(Continuation<? super C05583> continuation) {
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
                    ConcurrentHashMap concurrentHashMap = HeartRateDetailRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt((int) dateUtil.getUnixTimestamp()));
                }
                ConcurrentHashMap concurrentHashMap2 = HeartRateDetailRepository.this.historyDate;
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
            C05583 c05583 = HeartRateDetailRepository.this.new C05583(continuation);
            c05583.L$0 = flowCollector;
            c05583.L$1 = th;
            return c05583.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetailNew$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetailNew$2", f = "HeartRateDetailRepository.kt", i = {}, l = {469}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05602 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05602(String str, Continuation<? super C05602> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05602 c05602 = HeartRateDetailRepository.this.new C05602(this.$deviceAddress, continuation);
            c05602.L$0 = obj;
            return c05602;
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
                dateUtil.setHour(0);
                dateUtil.setMinute(0);
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp() + ((long) ((int) (HeartRateDetailRepository.this.getTimeZone() * 3600))), true);
                for (int i2 = 1; i2 < 7; i2++) {
                    dateUtil2.addDay(-1);
                    ConcurrentHashMap concurrentHashMap = HeartRateDetailRepository.this.historyDate;
                    String y_m_d = dateUtil2.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt((int) dateUtil2.getUnixTimestamp()));
                }
                List<HeartRateDetail> listQueryDaysSyncDate = HeartRateDetailRepository.this.heartRateDao.queryDaysSyncDate(this.$deviceAddress);
                if (listQueryDaysSyncDate != null) {
                    for (HeartRateDetail heartRateDetail : listQueryDaysSyncDate) {
                        if (new DateUtil(heartRateDetail.getLastSyncTime(), true).isToday()) {
                            HeartRateDetailRepository.this.historyDate.remove(heartRateDetail.getDateStr());
                        }
                    }
                }
                ConcurrentHashMap concurrentHashMap2 = HeartRateDetailRepository.this.historyDate;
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
            return ((C05602) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetailNew$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncHistoryHeartDetailNew$3", f = "HeartRateDetailRepository.kt", i = {}, l = {477}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05613 extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05613(Continuation<? super C05613> continuation) {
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
                    ConcurrentHashMap concurrentHashMap = HeartRateDetailRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    concurrentHashMap.put(y_m_d, Boxing.boxInt((int) dateUtil.getUnixTimestamp()));
                }
                ConcurrentHashMap concurrentHashMap2 = HeartRateDetailRepository.this.historyDate;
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
            C05613 c05613 = HeartRateDetailRepository.this.new C05613(continuation);
            c05613.L$0 = flowCollector;
            c05613.L$1 = th;
            return c05613.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$2", f = "HeartRateDetailRepository.kt", i = {0, 0, 1}, l = {787, 787, 793}, m = "invokeSuspend", n = {"$this$flow", "notUpList", "$this$flow"}, s = {"L$0", "L$1", "L$0"})
    public static final class C05642 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$2$1", f = "HeartRateDetailRepository.kt", i = {}, l = {788}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            final /* synthetic */ List<HeartRateDetail> $notUpList;
            int label;
            final /* synthetic */ HeartRateDetailRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<Integer>> flowCollector, List<HeartRateDetail> list, HeartRateDetailRepository heartRateDetailRepository, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
                this.$notUpList = list;
                this.this$0 = heartRateDetailRepository;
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
                for (HeartRateDetail heartRateDetail : this.$notUpList) {
                    heartRateDetail.setSync(true);
                    this.this$0.heartRateDao.insert(heartRateDetail);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.$notUpList, this.this$0, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$2$2", f = "HeartRateDetailRepository.kt", i = {}, l = {794}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00822 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00822(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00822> continuation) {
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
                C00822 c00822 = new C00822(this.$$this$flow, continuation);
                c00822.I$0 = i;
                return c00822.invokeSuspend(Unit.a);
            }
        }

        public C05642(Continuation<? super C05642> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05642 c05642 = HeartRateDetailRepository.this.new C05642(continuation);
            c05642.L$0 = obj;
            return c05642;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00ed A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.C05642.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05642) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$3", f = "HeartRateDetailRepository.kt", i = {}, l = {798}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05653 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05653(Continuation<? super C05653> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05653 c05653 = new C05653(continuation);
            c05653.L$0 = obj;
            return c05653;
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
            return ((C05653) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$updateHeartRateDetailToServer$4", f = "HeartRateDetailRepository.kt", i = {}, l = {801}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05664 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05664(Continuation<? super C05664> continuation) {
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
            C05664 c05664 = new C05664(continuation);
            c05664.L$0 = flowCollector;
            c05664.L$1 = th;
            return c05664.invokeSuspend(Unit.a);
        }
    }

    public HeartRateDetailRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.heartRateDao = companion.getDatabase(companion2.getCONTEXT()).qcHeartRateDao();
        this.manualHeartRateDao = companion.getDatabase(companion2.getCONTEXT()).qcManualHeartDao();
        this.appManualHeartRateDao = companion.getDatabase(companion2.getCONTEXT()).qcAppManualHeartDao();
        this.historyDate = new ConcurrentHashMap();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
            }
        };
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
    public final float getTimeZone() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3600000.0f;
    }

    private final void saveHeartRate(final ReadHeartRateRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.saveHeartRate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v1, types: [byte] */
            /* JADX WARN: Type inference failed for: r10v3, types: [int] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil(heartResp.getmUtcTime(), true);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                byte[] bArr = heartResp.getmHeartRateArray();
                int length = bArr.length;
                for (int i = 0; i < length; i++) {
                    sb.append(i);
                    sb.append(",");
                    int iByteToInt = bArr[i];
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
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                int range = heartResp.getRange();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                HeartRateDetail heartRateDetail = new HeartRateDetail(deviceAddressNoClear, y_m_d, range, string, string2, dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 768, null);
                if (dateUtil.getZeroTime() <= 0 || sb2.length() <= 0 || sb.length() <= 0) {
                    return;
                }
                ktxRunOnBgSingle.heartRateDao.insert(heartRateDetail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveHeartRateNew(final IntervalHeartRateEntity heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.saveHeartRateNew.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil();
                dateUtil.addDay(-heartResp.getDayIndex());
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                List<Integer> array = heartResp.getArray();
                int size = array.size();
                for (int i = 0; i < size; i++) {
                    sb.append(i);
                    sb.append(",");
                    sb2.append(array.get(i).intValue());
                    sb2.append(",");
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                    sb2.deleteCharAt(sb2.length() - 1);
                }
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil2.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                int interval = heartResp.getInterval();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                HeartRateDetail heartRateDetail = new HeartRateDetail(deviceAddressNoClear, y_m_d, interval, string, string2, dateUtil2.getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 768, null);
                if (dateUtil2.getZeroTime() <= 0 || sb2.length() <= 0 || sb.length() <= 0) {
                    return;
                }
                ktxRunOnBgSingle.heartRateDao.insert(heartRateDetail);
            }
        });
    }

    private final void saveHeartRateToday(final ReadHeartRateRsp heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.saveHeartRateToday.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v2, types: [byte] */
            /* JADX WARN: Type inference failed for: r10v4, types: [int] */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil(heartResp.getmUtcTime(), true);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                byte[] bArr = heartResp.getmHeartRateArray();
                int length = bArr.length;
                for (int i = 0; i < length; i++) {
                    sb.append(i);
                    sb.append(",");
                    int iByteToInt = bArr[i];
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
                HeartRateDetail heartRateDetail = new HeartRateDetail(deviceAddressNoClear, y_m_d, range, string, string2, dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 768, null);
                if (dateUtil.getZeroTime() > 0 && sb2.length() > 0 && sb.length() > 0) {
                    ktxRunOnBgSingle.heartRateDao.insert(heartRateDetail);
                    return;
                }
                QcHeartRateDetailDao qcHeartRateDetailDao = ktxRunOnBgSingle.heartRateDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                qcHeartRateDetailDao.delete(new HeartRateDetail(deviceAddressNoClear2, y_m_d2, heartResp.getRange(), "", "", new DateUtil().getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 768, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveHeartRateTodayNew(final IntervalHeartRateEntity heartResp) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.saveHeartRateTodayNew.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                DateUtil dateUtil = new DateUtil(new DateUtil().getUnixTimestamp(), true);
                StringBuilder sb = new StringBuilder();
                StringBuilder sb2 = new StringBuilder();
                List<Integer> array = heartResp.getArray();
                int size = array.size();
                for (int i = 0; i < size; i++) {
                    sb.append(i);
                    sb.append(",");
                    sb2.append(array.get(i).intValue());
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
                int interval = heartResp.getInterval();
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String string2 = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                HeartRateDetail heartRateDetail = new HeartRateDetail(deviceAddressNoClear, y_m_d, interval, string, string2, dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 768, null);
                if (dateUtil.getZeroTime() > 0 && sb2.length() > 0 && sb.length() > 0) {
                    ktxRunOnBgSingle.heartRateDao.insert(heartRateDetail);
                    return;
                }
                QcHeartRateDetailDao qcHeartRateDetailDao = ktxRunOnBgSingle.heartRateDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                qcHeartRateDetailDao.delete(new HeartRateDetail(deviceAddressNoClear2, y_m_d2, heartResp.getInterval(), "", "", new DateUtil().getZeroTime(), false, new DateUtil().getUnixTimestamp(), false, 0, 768, null));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHeartRateDetail(final String key, long time, final BaseDeviceResult<ReadHeartRateRsp> result) {
        this.historyDate.remove(key);
        CommandHandle.getInstance().executeReqCmd(new ReadHeartRateReq(time), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.g
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HeartRateDetailRepository.syncHeartRateDetail$lambda$6(this.a, key, result, (ReadHeartRateRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncHeartRateDetail$lambda$6(HeartRateDetailRepository this$0, String key, BaseDeviceResult result, ReadHeartRateRsp readHeartRateRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (readHeartRateRsp.getStatus() != 0) {
            XLog.i("同步心率发生错误重试");
            Intrinsics.checkNotNull(readHeartRateRsp);
            result.result(-1, readHeartRateRsp);
            return;
        }
        int i = readHeartRateRsp.getmUtcTime();
        this$0.historyDate.remove(new DateUtil(i, true).getY_M_D());
        if (i == 0) {
            this$0.historyDate.remove(key);
        }
        Intrinsics.checkNotNull(readHeartRateRsp);
        this$0.saveHeartRate(readHeartRateRsp);
        if (this$0.historyDate.isEmpty()) {
            this$0.syncHeartLock = false;
            result.result(0, readHeartRateRsp);
            return;
        }
        this$0.syncHeartLock = true;
        Iterator it = this$0.historyDate.entrySet().iterator();
        if (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry entry = (Map.Entry) next;
            XLog.i("----正常回调" + key);
            Object key2 = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
            this$0.syncHeartRateDetail((String) key2, (long) ((Number) entry.getValue()).intValue(), result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHeartRateDetailNew(final String key, long time, final BaseDeviceResult<IntervalHeartRateEntity> result) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(time * ((long) 1000));
        long jDaysBetween = DateUtil.daysBetween(java.util.Calendar.getInstance(), calendar);
        this.historyDate.remove(key);
        LargeDataHandler.getInstance().syncIntervalHeartRateWithCallback((int) jDaysBetween, new IIntervalHeartRateCallback() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.syncHeartRateDetailNew.1
            @Override // com.oudmon.ble.base.communication.bigData.resp.IIntervalHeartRateCallback
            public void readIntervalHeartRate(@Nullable IntervalHeartRateEntity data) {
                if (data != null) {
                    DateUtil dateUtil = new DateUtil();
                    dateUtil.addDay(data.getDayIndex());
                    HeartRateDetailRepository.this.historyDate.remove(new DateUtil(dateUtil.getUnixTimestamp(), true).getY_M_D());
                    HeartRateDetailRepository.this.saveHeartRateNew(data);
                    if (HeartRateDetailRepository.this.historyDate.isEmpty()) {
                        HeartRateDetailRepository.this.syncHeartLock = false;
                        result.result(0, data);
                        return;
                    }
                    HeartRateDetailRepository.this.syncHeartLock = true;
                    Iterator it = HeartRateDetailRepository.this.historyDate.entrySet().iterator();
                    if (it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        XLog.i("----正常回调" + key);
                        HeartRateDetailRepository heartRateDetailRepository = HeartRateDetailRepository.this;
                        Object key2 = ((Map.Entry) next).getKey();
                        Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                        heartRateDetailRepository.syncHeartRateDetailNew((String) key2, ((Number) r5.getValue()).intValue(), result);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncManualHeartRate$lambda$5(ILargeDataManualHeartRateResponse listener, HeartRateDetailRepository this$0, final ManualHeartRate manualHeartRate) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        listener.manualHeart(manualHeartRate);
        final DateUtil dateUtil = new DateUtil();
        dateUtil.addDay(-manualHeartRate.getIndex());
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncManualHeartRate$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<ManualHeartRate.DetailBean> data = manualHeartRate.getData();
                Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                ktxRunOnBgSingle.manualHeartRateDao.insert(new ManualHeartEntity(deviceAddressNoClear, y_m_d, MoshiUtilsKt.toJson(data), false, 0, 24, null));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void syncTodayHeartRate$default(HeartRateDetailRepository heartRateDetailRepository, DateUtil dateUtil, BaseDeviceResult baseDeviceResult, BaseDeviceResult baseDeviceResult2, int i, Object obj) {
        if ((i & 4) != 0) {
            baseDeviceResult2 = null;
        }
        heartRateDetailRepository.syncTodayHeartRate(dateUtil, baseDeviceResult, baseDeviceResult2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayHeartRate$lambda$4(HeartRateDetailRepository this$0, BaseDeviceResult result, ReadHeartRateRsp readHeartRateRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (readHeartRateRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(readHeartRateRsp);
            result.result(-1, readHeartRateRsp);
            return;
        }
        this$0.syncHeartLock = false;
        Intrinsics.checkNotNull(readHeartRateRsp);
        this$0.saveHeartRateToday(readHeartRateRsp);
        if (readHeartRateRsp.isEndFlag()) {
            result.result(0, readHeartRateRsp);
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarHeartDetail(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcHeartRateDetailDao qcHeartRateDetailDao = this.heartRateDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            HeartRateDetail heartRateDetailQueryHeartByDate = qcHeartRateDetailDao.queryHeartByDate(deviceAddressNoClear, y_m_d);
            if (heartRateDetailQueryHeartByDate != null && heartRateDetailQueryHeartByDate.getValue().length() > 0) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                QcHeartRateDetailDao qcHeartRateDetailDao = ktxRunOnBgSingleAnother.heartRateDao;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                HeartRateDetail heartRateDetailQueryHeartByDate = qcHeartRateDetailDao.queryHeartByDate(deviceAddressNoClear, y_m_d);
                if (heartRateDetailQueryHeartByDate != null) {
                    ktxRunOnBgSingleAnother.heartRateDao.delete(heartRateDetailQueryHeartByDate);
                }
                QcAppManualHeartDao qcAppManualHeartDao = ktxRunOnBgSingleAnother.appManualHeartRateDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                List<AppHeartEntity> listQueryByDate = qcAppManualHeartDao.queryByDate(deviceAddressNoClear2, y_m_d2);
                if (listQueryByDate.isEmpty()) {
                    return;
                }
                QcAppManualHeartDao qcAppManualHeartDao2 = ktxRunOnBgSingleAnother.appManualHeartRateDao;
                Intrinsics.checkNotNull(listQueryByDate, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.base.repository.entity.AppHeartEntity>");
                qcAppManualHeartDao2.deleteList(TypeIntrinsics.asMutableList(listQueryByDate));
            }
        });
    }

    @Nullable
    public final Object downHeartRateDetailFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.downHeartRateDetailFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<HeartRateResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<HeartRateResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<HeartRateResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (HeartRateResp heartRateResp : listIsSuccess) {
                            String deviceId = heartRateResp.getDeviceId();
                            Intrinsics.checkNotNull(deviceId);
                            String date = heartRateResp.getDate();
                            Intrinsics.checkNotNull(date);
                            int interval = heartRateResp.getInterval() / 60;
                            HeartRateResp.HeartDetail data = heartRateResp.getData();
                            Intrinsics.checkNotNull(data);
                            String strIntListToString = StringUtilsKt.intListToString(data.getIndexs());
                            HeartRateResp.HeartDetail data2 = heartRateResp.getData();
                            Intrinsics.checkNotNull(data2);
                            String strIntListToString2 = StringUtilsKt.intListToString(data2.getValues());
                            String date2 = heartRateResp.getDate();
                            Intrinsics.checkNotNull(date2);
                            HeartRateDetail heartRateDetail = new HeartRateDetail(deviceId, date, interval, strIntListToString, strIntListToString2, new DateUtil(DateUtil.dateY_M_D2Stamp(date2), false).getZeroTime(), true, 0L, false, 0, 768, null);
                            if (heartRateDetail.getValue().length() > 0 && heartRateDetail.getIndex_str().length() > 0) {
                                try {
                                    HeartRateDetailRepository.this.heartRateDao.insert(heartRateDetail);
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

    @Nullable
    public final AppHeartEntity queryAppHeartLast(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        QcAppManualHeartDao qcAppManualHeartDao = this.appManualHeartRateDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return qcAppManualHeartDao.queryLastData(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<HeartRateDetailBean> queryAppHeartRateByDateDetailResp(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcAppManualHeartDao qcAppManualHeartDao = this.appManualHeartRateDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        Iterator<T> it = qcAppManualHeartDao.queryByDate(deviceAddressNoClear, y_m_d).iterator();
        while (it.hasNext()) {
            arrayList.add(new HeartRateDetailBean(r1.getTimestamp(), ((AppHeartEntity) it.next()).getHeart()));
        }
        return arrayList;
    }

    @Nullable
    public final List<AppHeartEntity> queryAppManualByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.appManualHeartRateDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    @Nullable
    public final List<HeartRateDetail> queryByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.heartRateDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    @NotNull
    public final List<QHeartLineChartView.HeartDataBean> queryHeartDetail(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        QcManualHeartDao qcManualHeartDao = this.manualHeartRateDao;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        ManualHeartEntity manualHeartEntityQueryByDate = qcManualHeartDao.queryByDate(deviceAddressNoClear, y_m_d);
        QcHeartRateDetailDao qcHeartRateDetailDao = this.heartRateDao;
        String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
        String y_m_d2 = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
        HeartRateDetail heartRateDetailQueryHeartByDate = qcHeartRateDetailDao.queryHeartByDate(deviceAddressNoClear2, y_m_d2);
        if (heartRateDetailQueryHeartByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(heartRateDetailQueryHeartByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(heartRateDetailQueryHeartByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    QHeartLineChartView.HeartDataBean heartDataBean = new QHeartLineChartView.HeartDataBean(i2 * heartRateDetailQueryHeartByDate.getIntervar(), iArrStringToIntArray2[i], false, heartRateDetailQueryHeartByDate.getIntervar());
                    linkedHashMap.put(Integer.valueOf(heartDataBean.getMin()), heartDataBean);
                }
            }
        }
        if (manualHeartEntityQueryByDate != null) {
            String content = manualHeartEntityQueryByDate.getContent();
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<? extends ManualHeartRate.DetailBean>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryHeartDetail$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            List<ManualHeartRate.DetailBean> list = (List) jsonAdapterAdapter.fromJson(content);
            if (list != null) {
                for (ManualHeartRate.DetailBean detailBean : list) {
                    if (detailBean.getV() != 0) {
                        QHeartLineChartView.HeartDataBean heartDataBean2 = new QHeartLineChartView.HeartDataBean(detailBean.getM(), detailBean.getV(), false, 0);
                        linkedHashMap.put(Integer.valueOf(heartDataBean2.getMin()), heartDataBean2);
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryHeartDetail$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((QHeartLineChartView.HeartDataBean) t).getMin()), Integer.valueOf(((QHeartLineChartView.HeartDataBean) t2).getMin()));
                }
            });
        }
        return arrayList;
    }

    @NotNull
    public final List<HeartRateDetailBean> queryHeartRateByDateDetailResp(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcManualHeartDao qcManualHeartDao = this.manualHeartRateDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        ManualHeartEntity manualHeartEntityQueryByDate = qcManualHeartDao.queryByDate(deviceAddressNoClear, y_m_d);
        if (manualHeartEntityQueryByDate != null) {
            String content = manualHeartEntityQueryByDate.getContent();
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<? extends ManualHeartRate.DetailBean>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryHeartRateByDateDetailResp$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            List<ManualHeartRate.DetailBean> list = (List) jsonAdapterAdapter.fromJson(content);
            if (list != null) {
                int i = 0;
                for (ManualHeartRate.DetailBean detailBean : list) {
                    int i2 = i + 1;
                    if (detailBean.getV() != 0) {
                        if (i < 1 || ((ManualHeartRate.DetailBean) list.get(i - 1)).getM() != ((ManualHeartRate.DetailBean) list.get(i)).getM()) {
                            arrayList.add(new HeartRateDetailBean(date.getZeroTime() + ((long) (detailBean.getM() * 60)), detailBean.getV()));
                        } else {
                            arrayList.add(new HeartRateDetailBean(date.getZeroTime() + ((long) (detailBean.getM() * 60)) + ((long) i), detailBean.getV()));
                        }
                    }
                    i = i2;
                }
            }
        }
        QcHeartRateDetailDao qcHeartRateDetailDao = this.heartRateDao;
        String deviceAddressNoClear2 = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d2 = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
        HeartRateDetail heartRateDetailQueryHeartByDate = qcHeartRateDetailDao.queryHeartByDate(deviceAddressNoClear2, y_m_d2);
        if (heartRateDetailQueryHeartByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(heartRateDetailQueryHeartByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(heartRateDetailQueryHeartByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = iArrStringToIntArray[i3];
                if (iArrStringToIntArray2[i3] != 0) {
                    arrayList.add(new HeartRateDetailBean(date.getZeroTime() + ((long) (i4 * heartRateDetailQueryHeartByDate.getIntervar() * 60)), iArrStringToIntArray2[i3]));
                }
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryHeartRateByDateDetailResp$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Long.valueOf(((HeartRateDetailBean) t2).getTimestamp()), Long.valueOf(((HeartRateDetailBean) t).getTimestamp()));
                }
            });
        }
        return arrayList;
    }

    @NotNull
    public final List<QHeartLineChartView.HeartDataBean> queryHeartRateDetailByDate(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        HeartRateDetail heartRateDetailQueryHeartByDate = this.heartRateDao.queryHeartByDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
        ArrayList arrayList = new ArrayList();
        if (heartRateDetailQueryHeartByDate != null) {
            int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(heartRateDetailQueryHeartByDate.getIndex_str());
            int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(heartRateDetailQueryHeartByDate.getValue());
            int length = iArrStringToIntArray.length;
            for (int i = 0; i < length; i++) {
                int i2 = iArrStringToIntArray[i];
                if (iArrStringToIntArray2[i] != 0) {
                    arrayList.add(new QHeartLineChartView.HeartDataBean(i2 * heartRateDetailQueryHeartByDate.getIntervar(), iArrStringToIntArray2[i], false, heartRateDetailQueryHeartByDate.getIntervar()));
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final AppHeartEntity queryLastAppHeartManual() {
        return this.appManualHeartRateDao.queryDataDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @Nullable
    public final HeartRateDetail queryLastData() {
        return this.heartRateDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<QHeartLineChartView.HeartDataBean> queryLastHeartDetail() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        QcHeartRateDetailDao qcHeartRateDetailDao = this.heartRateDao;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        HeartRateDetail heartRateDetailQueryLastSyncDate = qcHeartRateDetailDao.queryLastSyncDate(companion.getInstance().getDeviceAddressNoClear());
        XLog.tag("HeartRateTest").d("queryLastHeartDetail->HeartDetail detail:" + heartRateDetailQueryLastSyncDate);
        ManualHeartEntity manualHeartEntityQueryDataDate = this.manualHeartRateDao.queryDataDate(companion.getInstance().getDeviceAddressNoClear());
        XLog.tag("HeartRateTest").d("queryLastHeartDetail->HeartDetail manual:" + manualHeartEntityQueryDataDate);
        long zeroTime = (manualHeartEntityQueryDataDate == null || manualHeartEntityQueryDataDate.getContent().length() <= 2) ? 0L : DateUtil.parse(manualHeartEntityQueryDataDate.getDateStr(), DateUtil.DateFormater.dFyyyyMMdd).getZeroTime();
        long zeroTime2 = heartRateDetailQueryLastSyncDate != null ? new DateUtil(heartRateDetailQueryLastSyncDate.getUnixTime(), true).getZeroTime() : 0L;
        if (zeroTime2 == zeroTime) {
            if (heartRateDetailQueryLastSyncDate != null) {
                int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(heartRateDetailQueryLastSyncDate.getIndex_str());
                int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(heartRateDetailQueryLastSyncDate.getValue());
                int length = iArrStringToIntArray.length;
                for (int i = 0; i < length; i++) {
                    int i2 = iArrStringToIntArray[i];
                    if (iArrStringToIntArray2[i] != 0) {
                        QHeartLineChartView.HeartDataBean heartDataBean = new QHeartLineChartView.HeartDataBean(i2 * heartRateDetailQueryLastSyncDate.getIntervar(), iArrStringToIntArray2[i], false, heartRateDetailQueryLastSyncDate.getIntervar());
                        heartDataBean.setUnixTime(heartRateDetailQueryLastSyncDate.getUnixTime());
                        linkedHashMap.put(Integer.valueOf(heartDataBean.getMin()), heartDataBean);
                    }
                }
            }
            if (manualHeartEntityQueryDataDate != null) {
                String content = manualHeartEntityQueryDataDate.getContent();
                JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<? extends ManualHeartRate.DetailBean>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryLastHeartDetail$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                List<ManualHeartRate.DetailBean> list = (List) jsonAdapterAdapter.fromJson(content);
                if (list != null) {
                    for (ManualHeartRate.DetailBean detailBean : list) {
                        if (detailBean.getV() != 0) {
                            QHeartLineChartView.HeartDataBean heartDataBean2 = new QHeartLineChartView.HeartDataBean(detailBean.getM(), detailBean.getV(), false, 0);
                            heartDataBean2.setUnixTime(DateUtil.parse(manualHeartEntityQueryDataDate.getDateStr(), DateUtil.DateFormater.dFyyyyMMdd).getUnixTimestamp());
                            linkedHashMap.put(Integer.valueOf(heartDataBean2.getMin()), heartDataBean2);
                        }
                    }
                }
            }
        } else if (zeroTime2 > zeroTime) {
            if (heartRateDetailQueryLastSyncDate != null) {
                int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(heartRateDetailQueryLastSyncDate.getIndex_str());
                int[] iArrStringToIntArray4 = StringUtilsKt.stringToIntArray(heartRateDetailQueryLastSyncDate.getValue());
                int length2 = iArrStringToIntArray3.length;
                for (int i3 = 0; i3 < length2; i3++) {
                    int i4 = iArrStringToIntArray3[i3];
                    if (iArrStringToIntArray4[i3] != 0) {
                        QHeartLineChartView.HeartDataBean heartDataBean3 = new QHeartLineChartView.HeartDataBean(i4 * heartRateDetailQueryLastSyncDate.getIntervar(), iArrStringToIntArray4[i3], false, heartRateDetailQueryLastSyncDate.getIntervar());
                        heartDataBean3.setUnixTime(heartRateDetailQueryLastSyncDate.getUnixTime());
                        linkedHashMap.put(Integer.valueOf(heartDataBean3.getMin()), heartDataBean3);
                    }
                }
            }
        } else if (manualHeartEntityQueryDataDate != null) {
            String content2 = manualHeartEntityQueryDataDate.getContent();
            JsonAdapter jsonAdapterAdapter2 = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<? extends ManualHeartRate.DetailBean>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryLastHeartDetail$$inlined$fromJson$2
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
            List<ManualHeartRate.DetailBean> list2 = (List) jsonAdapterAdapter2.fromJson(content2);
            if (list2 != null) {
                int i5 = 0;
                for (ManualHeartRate.DetailBean detailBean2 : list2) {
                    int i6 = i5 + 1;
                    if (detailBean2.getV() != 0 && (i5 < 1 || ((ManualHeartRate.DetailBean) list2.get(i5 - 1)).getM() != ((ManualHeartRate.DetailBean) list2.get(i5)).getM())) {
                        QHeartLineChartView.HeartDataBean heartDataBean4 = new QHeartLineChartView.HeartDataBean(detailBean2.getM(), detailBean2.getV(), false, 0);
                        heartDataBean4.setUnixTime(DateUtil.parse(manualHeartEntityQueryDataDate.getDateStr(), DateUtil.DateFormater.dFyyyyMMdd).getUnixTimestamp());
                        linkedHashMap.put(Integer.valueOf(heartDataBean4.getMin()), heartDataBean4);
                    }
                    i5 = i6;
                }
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.values());
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$queryLastHeartDetail$$inlined$sortBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((QHeartLineChartView.HeartDataBean) t).getMin()), Integer.valueOf(((QHeartLineChartView.HeartDataBean) t2).getMin()));
                }
            });
        }
        return arrayList;
    }

    @NotNull
    public final List<AppHeartEntity> queryManualAppHeart(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        QcAppManualHeartDao qcAppManualHeartDao = this.appManualHeartRateDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return qcAppManualHeartDao.queryDataLimit(deviceAddressNoClear, y_m_d);
    }

    @Nullable
    public final List<ManualHeartEntity> queryManualByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.manualHeartRateDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    public final void saveManualHeartRate(final long dataTime, final int value) {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<HeartRateDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.saveManualHeartRate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartRateDetailRepository heartRateDetailRepository) {
                invoke2(heartRateDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartRateDetailRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                DateUtil dateUtil = new DateUtil(dataTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingleAnother.appManualHeartRateDao.insert(new AppHeartEntity(deviceAddressNoClear, y_m_d, (int) dataTime, value, false, 0, 48, null));
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    @Nullable
    public final Object syncHistoryHeartDetail(@NotNull String str, @NotNull final BaseDeviceResult<ReadHeartRateRsp> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect;
        return (BleOperateManager.getInstance().isConnected() && this.historyDate.isEmpty() && (objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new C05572(str, null)), Dispatchers.getIO()), new C05583(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.syncHistoryHeartDetail.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                Iterator it = HeartRateDetailRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    HeartRateDetailRepository heartRateDetailRepository = HeartRateDetailRepository.this;
                    Object key = ((Map.Entry) next).getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    heartRateDetailRepository.syncHeartRateDetail((String) key, ((Number) r4.getValue()).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new ReadHeartRateRsp());
                }
                return Unit.a;
            }
        }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCollect : Unit.a;
    }

    @Nullable
    public final Object syncHistoryHeartDetailNew(@NotNull String str, @NotNull final BaseDeviceResult<IntervalHeartRateEntity> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect;
        return (BleOperateManager.getInstance().isConnected() && this.historyDate.isEmpty() && (objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new C05602(str, null)), Dispatchers.getIO()), new C05613(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.syncHistoryHeartDetailNew.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                Iterator it = HeartRateDetailRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    HeartRateDetailRepository heartRateDetailRepository = HeartRateDetailRepository.this;
                    Object key = ((Map.Entry) next).getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    heartRateDetailRepository.syncHeartRateDetailNew((String) key, ((Number) r4.getValue()).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new IntervalHeartRateEntity());
                }
                return Unit.a;
            }
        }, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objCollect : Unit.a;
    }

    public final void syncManualHeartRate(int offset, @NotNull final ILargeDataManualHeartRateResponse listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LargeDataHandler.getInstance().syncManualHeartRateList(offset, new ILargeDataManualHeartRateResponse() { // from class: com.realsil.sdk.bbpro.x4.h
            @Override // com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse
            public final void manualHeart(ManualHeartRate manualHeartRate) {
                HeartRateDetailRepository.syncManualHeartRate$lambda$5(listener, this, manualHeartRate);
            }
        });
    }

    public final void syncTodayHeartRate(@NotNull DateUtil date, @NotNull final BaseDeviceResult<ReadHeartRateRsp> result, @Nullable final BaseDeviceResult<ReadHeartRateRsp> internalResult) {
        DeviceFunctionSupport deviceFunctionSupport;
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(result, "result");
        this.handler.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncTodayHeartRate$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.syncHeartLock = false;
            }
        }, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
        if (this.syncHeartLock) {
            return;
        }
        this.syncHeartLock = true;
        String deviceSupportList = UserConfig.INSTANCE.getInstance().getDeviceSupportList();
        if (deviceSupportList.length() > 0) {
            JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository$syncTodayHeartRate$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            deviceFunctionSupport = (DeviceFunctionSupport) jsonAdapterAdapter.fromJson(deviceSupportList);
        } else {
            deviceFunctionSupport = null;
        }
        if (deviceFunctionSupport == null) {
            deviceFunctionSupport = new DeviceFunctionSupport(false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, false, 2097151, null);
        }
        if (deviceFunctionSupport.getSupportRealTimeHr()) {
            LargeDataHandler.getInstance().syncIntervalHeartRateWithCallback(0, new IIntervalHeartRateCallback() { // from class: com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository.syncTodayHeartRate.2
                @Override // com.oudmon.ble.base.communication.bigData.resp.IIntervalHeartRateCallback
                public void readIntervalHeartRate(@Nullable IntervalHeartRateEntity data) {
                    if (data != null && data.getArray() != null) {
                        Iterator<Integer> it = data.getArray().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Integer next = it.next();
                            Intrinsics.checkNotNull(next);
                            if (next.intValue() > 0) {
                                HeartRateDetailRepository.this.saveHeartRateTodayNew(data);
                                break;
                            }
                        }
                    }
                    BaseDeviceResult baseDeviceResult = internalResult;
                    if (baseDeviceResult != null) {
                        baseDeviceResult.result(0, new ReadHeartRateRsp());
                    }
                }
            });
            return;
        }
        CommandHandle.getInstance().executeReqCmd(new ReadHeartRateReq(date.getUnixTimestamp() + ((long) ((int) (getTimeZone() * 3600)))), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.i
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HeartRateDetailRepository.syncTodayHeartRate$lambda$4(this.a, result, (ReadHeartRateRsp) baseRspCmd);
            }
        });
    }

    public final int updateAppManualUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.appManualHeartRateDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }

    @Nullable
    public final Object updateHeartRateDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05642(null)), new C05653(null)), Dispatchers.getIO()), new C05664(null));
    }

    public final int updateManualUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.manualHeartRateDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }

    public final int updateUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.heartRateDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }

    public final void syncManualHeartRate(@NotNull ILargeDataManualHeartRateResponse listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        DateUtil dateUtil = new DateUtil();
        dateUtil.addDay(-1);
        QcManualHeartDao qcManualHeartDao = this.manualHeartRateDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = dateUtil.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        if (qcManualHeartDao.queryByDate(deviceAddressNoClear, y_m_d) == null) {
            syncManualHeartRate(255, listener);
        } else {
            syncManualHeartRate(0, listener);
        }
    }

    @Nullable
    public final AppHeartEntity queryAppHeartLast() {
        return this.appManualHeartRateDao.queryDataDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }
}
