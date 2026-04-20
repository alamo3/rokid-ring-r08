package com.qcwireless.smart.ui.base.repository.healthy;

import android.util.SparseIntArray;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.DeviceManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.ILargeDataSleepResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.entity.BleSleepDetails;
import com.oudmon.ble.base.communication.req.ReadSleepDetailsReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.ReadSleepDetailsRsp;
import com.oudmon.ble.base.communication.rsp.SleepNewProtoResp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.bean.response.healthy.SleepDetailNewProtocolResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.SleepDetailResp;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcSleepDetailDao;
import com.qcwireless.smart.ui.base.repository.dao.QcSleepLunchProtocolDao;
import com.qcwireless.smart.ui.base.repository.dao.QcSleepNewProtocolDao;
import com.qcwireless.smart.ui.base.repository.dao.QcSleepTotalDao;
import com.qcwireless.smart.ui.base.repository.entity.SleepDetail;
import com.qcwireless.smart.ui.base.repository.entity.SleepLunchProtocol;
import com.qcwireless.smart.ui.base.repository.entity.SleepNewProtocol;
import com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.util.MapUtils;
import com.qcwireless.smart.ui.base.util.StringUtilsKt;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.base.view.QHrvLineChartView;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import com.qcwireless.smart.ui.base.view.QSleepMonthBarView;
import com.qcwireless.smart.ui.base.view.QSleepWeekBarView;
import com.qcwireless.smart.ui.home.bloodoxgen.bean.BloodOxyDetailBean;
import com.qcwireless.smart.ui.home.sleep.bean.SleepLunchBean;
import com.qcwireless.smart.ui.home.sleep.bean.SleepViewBean;
import com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel;
import com.realsil.sdk.core.bluetooth.compat.BluetoothClassCompat;
import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.Types;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\u0018\u0000 \u0090\u00012\u00020\u0001:\u0002\u0091\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ-\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$J?\u0010,\u001a\u00020+2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u00042\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010\u0017H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00100\u001a\u00020+2\u0006\u0010.\u001a\u00020+2\u0006\u0010/\u001a\u00020+H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\t2\u0006\u0010\r\u001a\u000202H\u0002¢\u0006\u0004\b3\u00104J/\u0010:\u001a\u0002092\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u00042\u0006\u00108\u001a\u00020\u001bH\u0002¢\u0006\u0004\b:\u0010;J\u0015\u0010>\u001a\u00020=2\u0006\u0010<\u001a\u00020\u0014¢\u0006\u0004\b>\u0010?J\u0015\u0010A\u001a\u00020@2\u0006\u0010<\u001a\u00020\u0014¢\u0006\u0004\bA\u0010BJ1\u0010\n\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u001b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@ø\u0001\u0000¢\u0006\u0004\b\n\u0010CJ#\u0010D\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\bD\u0010\u000bJ\r\u0010E\u001a\u00020\t¢\u0006\u0004\bE\u0010\u0003J\r\u0010F\u001a\u00020@¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u0004\u0018\u00010+2\u0006\u0010H\u001a\u00020\u001b¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u0004\u0018\u00010+¢\u0006\u0004\bK\u0010LJ\u000f\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u0004\u0018\u00010\u00182\u0006\u0010H\u001a\u00020\u001b¢\u0006\u0004\bP\u0010QJ\u001b\u0010T\u001a\b\u0012\u0004\u0012\u00020S0\u00172\u0006\u0010R\u001a\u00020\u0014¢\u0006\u0004\bT\u0010UJ\u001b\u0010W\u001a\b\u0012\u0004\u0012\u00020V0\u00172\u0006\u0010R\u001a\u00020\u0014¢\u0006\u0004\bW\u0010UJ\u001d\u0010Z\u001a\u00020@2\u0006\u0010X\u001a\u00020+2\u0006\u0010Y\u001a\u00020+¢\u0006\u0004\bZ\u0010[J\u001f\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040]0\\H\u0086@ø\u0001\u0000¢\u0006\u0004\b^\u0010_J\u001f\u0010`\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040]0\\H\u0086@ø\u0001\u0000¢\u0006\u0004\b`\u0010_J#\u0010d\u001a\u00020\t2\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020aH\u0086@ø\u0001\u0000¢\u0006\u0004\bd\u0010eJ#\u0010f\u001a\u00020\t2\u0006\u0010b\u001a\u00020a2\u0006\u0010c\u001a\u00020aH\u0086@ø\u0001\u0000¢\u0006\u0004\bf\u0010eJ5\u0010k\u001a\u00020\t2\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010g\u001a\u00020\u00042\u0006\u0010h\u001a\u00020\u00042\u0006\u0010i\u001a\u00020\u00042\u0006\u0010j\u001a\u00020\u0004¢\u0006\u0004\bk\u0010lJ)\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u0002090m2\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u0004¢\u0006\u0004\bn\u0010oJ%\u0010r\u001a\n\u0012\u0004\u0012\u00020M\u0018\u00010\u00172\u0006\u0010p\u001a\u00020\u001b2\u0006\u0010q\u001a\u00020\u001b¢\u0006\u0004\br\u0010sJ%\u0010w\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010u\u001a\u00020t2\u0006\u0010v\u001a\u00020\u0004¢\u0006\u0004\bw\u0010xJ%\u0010y\u001a\u00020\u00042\u0006\u0010H\u001a\u00020\u001b2\u0006\u0010u\u001a\u00020t2\u0006\u0010v\u001a\u00020\u0004¢\u0006\u0004\by\u0010xJ%\u0010{\u001a\n\u0012\u0004\u0012\u00020z\u0018\u00010\u00172\u0006\u0010p\u001a\u00020\u001b2\u0006\u0010q\u001a\u00020\u001b¢\u0006\u0004\b{\u0010sR\u0014\u0010\u007f\u001a\u00020|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0018\u0010\u0083\u0001\u001a\u00030\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0018\u0010\u008b\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R&\u0010\u008f\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u00040\u008c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0092\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "", "<init>", "()V", "", "offset", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "Lcom/oudmon/ble/base/communication/rsp/ReadSleepDetailsRsp;", "result", "", "syncSleepDetail", "(ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "Lcom/oudmon/ble/base/communication/rsp/SleepNewProtoResp;", "sleepBean", "saveSleepNewProtocol", "(Lcom/oudmon/ble/base/communication/rsp/SleepNewProtoResp;)V", "saveSleepLunchProtocol", "deleteNewSleepData", "deleteLunchSleepData", "saveSleepToTotal", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateStart", "dateEnd", "", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepTotalHistory;", "queryWeekSleepByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "", "key", "dayIndex", "syncDeviceSleepDetail", "(Ljava/lang/String;ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "resultEntity", "parseSleepDetailToday", "(Lcom/oudmon/ble/base/communication/rsp/ReadSleepDetailsRsp;I)V", "parseSleepDetail", "(Lcom/oudmon/ble/base/communication/rsp/ReadSleepDetailsRsp;)V", "deviceName", "deviceAddress", "date", "interval", "Lcom/oudmon/ble/base/communication/entity/BleSleepDetails;", "sleepDetailList", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "toSleepDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "oldEntity", "newEntity", "merge", "(Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;)Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;", "saveDownloadSleepToTotal", "(Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;)V", "year", "month", "day", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "dateUtil", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepLunchBean;", "querySleepLunchProtocol", "(Lcom/oudmon/qc_utils/date/DateUtil;)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepLunchBean;", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "querySleepNewProtocol", "(Lcom/oudmon/qc_utils/date/DateUtil;)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "(Ljava/lang/String;Ljava/lang/String;Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "syncTodaySleepDetail", "testSleep", "calcLastSleep", "()Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "dateStr", "querySleepByDate", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "queryLastSleep", "()Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepNewProtocol;", "queryLastSleepNewProtocol", "()Lcom/qcwireless/smart/ui/base/repository/entity/SleepNewProtocol;", "querySleepTotalByDate", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/SleepTotalHistory;", "start", "Lcom/qcwireless/smart/ui/base/view/QSleepWeekBarView$SleepDataBean;", "querySleepWeek", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/base/view/QSleepMonthBarView$SleepDataBean;", "querySleepMonth", "currentDay", "theDayBefore", "calcSleepViewData", "(Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;Lcom/qcwireless/smart/ui/base/repository/entity/SleepDetail;)Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateSleepDetailToServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateSleepDetailToServerNewProtocol", "", "uid", "lastSyncId", "downSleepDetailFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downSleepDetailNewProtocolFromServer", "bedtime", "avgHeart", "spo2", "hrv", "updateSleepTotal", "(Ljava/lang/String;IIII)V", "", "calendarSleep", "(II)Ljava/util/Map;", "startDate", "endDate", "queryByDateRange", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "isUpload", "uploadServerUnixTime", "updateUploadStatus", "(Ljava/lang/String;ZI)I", "updateLunchUploadStatus", "Lcom/qcwireless/smart/ui/base/repository/entity/SleepLunchProtocol;", "queryLunchByDateRange", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepDetailDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepDetailDao;", "sleepDetailDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepTotalDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepTotalDao;", "sleepTotalDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepNewProtocolDao;", "c", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepNewProtocolDao;", "sleepNewDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepLunchProtocolDao;", "d", "Lcom/qcwireless/smart/ui/base/repository/dao/QcSleepLunchProtocolDao;", "sleepLunchDao", "", "e", "Ljava/util/Map;", "historyDate", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSleepDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1474:1\n42#2,2:1475\n33#2:1478\n85#2:1479\n99#3:1477\n1863#4,2:1480\n1863#4,2:1482\n1863#4,2:1484\n1863#4,2:1486\n1863#4,2:1488\n1863#4,2:1490\n1863#4,2:1492\n1863#4,2:1494\n*S KotlinDebug\n*F\n+ 1 SleepDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository\n*L\n88#1:1475,2\n107#1:1478\n107#1:1479\n107#1:1477\n438#1:1480,2\n555#1:1482,2\n568#1:1484,2\n585#1:1486,2\n659#1:1488,2\n672#1:1490,2\n689#1:1492,2\n1323#1:1494,2\n*E\n"})
public final class SleepDetailRepository {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy g = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<SleepDetailRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SleepDetailRepository invoke() {
            return new SleepDetailRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcSleepDetailDao sleepDetailDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcSleepTotalDao sleepTotalDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final QcSleepNewProtocolDao sleepNewDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final QcSleepLunchProtocolDao sleepLunchDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Map historyDate;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SleepDetailRepository getGetInstance() {
            return (SleepDetailRepository) SleepDetailRepository.g.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2", f = "SleepDetailRepository.kt", i = {0, 1}, l = {1241, 1241, 1243}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends SleepDetailResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$1", f = "SleepDetailRepository.kt", i = {}, l = {1242}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends SleepDetailResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<SleepDetailResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<SleepDetailResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends SleepDetailResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<SleepDetailResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<SleepDetailResp>>> flowCollector = this.$$this$flow;
                    NetState<List<SleepDetailResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<SleepDetailResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$2", f = "SleepDetailRepository.kt", i = {}, l = {1244}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00832 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<SleepDetailResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00832(FlowCollector<? super NetState<List<SleepDetailResp>>> flowCollector, Continuation<? super C00832> continuation) {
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
                    FlowCollector<NetState<List<SleepDetailResp>>> flowCollector = this.$$this$flow;
                    NetState<List<SleepDetailResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00832 c00832 = new C00832(this.$$this$flow, continuation);
                c00832.I$0 = i;
                return c00832.invokeSuspend(Unit.a);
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SleepDetailResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SleepDetailResp>>>) flowCollector, continuation);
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
                java.lang.Object r1 = r6.downSleepDetail(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SleepDetailResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$3", f = "SleepDetailRepository.kt", i = {}, l = {1247}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends SleepDetailResp>>>, Continuation<? super Unit>, Object> {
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SleepDetailResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SleepDetailResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SleepDetailResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailFromServer$4", f = "SleepDetailRepository.kt", i = {}, l = {1250}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends SleepDetailResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SleepDetailResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SleepDetailResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SleepDetailResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2", f = "SleepDetailRepository.kt", i = {0, 1}, l = {1277, 1277, 1279}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C05752 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends SleepDetailNewProtocolResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$1", f = "SleepDetailRepository.kt", i = {}, l = {1278}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends SleepDetailNewProtocolResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<? extends SleepDetailNewProtocolResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<? extends SleepDetailNewProtocolResp>>> flowCollector = this.$$this$flow;
                    NetState<List<? extends SleepDetailNewProtocolResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull List<? extends SleepDetailNewProtocolResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$2", f = "SleepDetailRepository.kt", i = {}, l = {BluetoothClassCompat.Device.PERIPHERAL_NON_KEYBOARD_NON_POINTING}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00842 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<? extends SleepDetailNewProtocolResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00842(FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>> flowCollector, Continuation<? super C00842> continuation) {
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
                    FlowCollector<NetState<List<? extends SleepDetailNewProtocolResp>>> flowCollector = this.$$this$flow;
                    NetState<List<? extends SleepDetailNewProtocolResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00842 c00842 = new C00842(this.$$this$flow, continuation);
                c00842.I$0 = i;
                return c00842.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05752(long j, long j2, Continuation<? super C05752> continuation) {
            super(2, continuation);
            this.$uid = j;
            this.$lastSyncId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05752 c05752 = new C05752(this.$uid, this.$lastSyncId, continuation);
            c05752.L$0 = obj;
            return c05752;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SleepDetailNewProtocolResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>>) flowCollector, continuation);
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
                java.lang.Object r1 = r6.downSleepDetailV1(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.C05752.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05752) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$3", f = "SleepDetailRepository.kt", i = {}, l = {1288}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05763 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends SleepDetailNewProtocolResp>>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05763(Continuation<? super C05763> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05763 c05763 = new C05763(continuation);
            c05763.L$0 = obj;
            return c05763;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SleepDetailNewProtocolResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05763) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/SleepDetailNewProtocolResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$downSleepDetailNewProtocolFromServer$4", f = "SleepDetailRepository.kt", i = {}, l = {1291}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05774 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends SleepDetailNewProtocolResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05774(Continuation<? super C05774> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends SleepDetailNewProtocolResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<SleepDetailNewProtocolResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05774 c05774 = new C05774(continuation);
            c05774.L$0 = flowCollector;
            c05774.L$1 = th;
            return c05774.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$syncSleepDetail$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$syncSleepDetail$2", f = "SleepDetailRepository.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05812 extends SuspendLambda implements Function2<FlowCollector<? super Map<String, ? extends Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $deviceAddress;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05812(String str, Continuation<? super C05812> continuation) {
            super(2, continuation);
            this.$deviceAddress = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05812 c05812 = SleepDetailRepository.this.new C05812(this.$deviceAddress, continuation);
            c05812.L$0 = obj;
            return c05812;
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
                for (int i2 = 1; i2 < 7; i2++) {
                    DateUtil dateUtil = new DateUtil();
                    dateUtil.addDay(-i2);
                    Map map = SleepDetailRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    map.put(y_m_d, Boxing.boxInt(i2));
                }
                List<SleepDetail> listQueryDaysHistoryDate = SleepDetailRepository.this.sleepDetailDao.queryDaysHistoryDate(this.$deviceAddress);
                if (listQueryDaysHistoryDate != null) {
                    for (SleepDetail sleepDetail : listQueryDaysHistoryDate) {
                        if (new DateUtil(sleepDetail.getLastSyncTime(), true).isToday()) {
                            SleepDetailRepository.this.historyDate.remove(sleepDetail.getDateStr());
                        }
                    }
                }
                XLog.i("sync sleep detail");
                XLog.i(SleepDetailRepository.this.historyDate);
                Map map2 = SleepDetailRepository.this.historyDate;
                this.label = 1;
                if (flowCollector.emit(map2, this) == coroutine_suspended) {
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
            return ((C05812) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$syncSleepDetail$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$syncSleepDetail$3", f = "SleepDetailRepository.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05823 extends SuspendLambda implements Function3<FlowCollector<? super Map<String, ? extends Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05823(Continuation<? super C05823> continuation) {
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
                for (int i2 = 1; i2 < 7; i2++) {
                    DateUtil dateUtil = new DateUtil();
                    dateUtil.addDay(-i2);
                    Map map = SleepDetailRepository.this.historyDate;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    map.put(y_m_d, Boxing.boxInt(i2));
                }
                Map map2 = SleepDetailRepository.this.historyDate;
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(map2, this) == coroutine_suspended) {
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
            C05823 c05823 = SleepDetailRepository.this.new C05823(continuation);
            c05823.L$0 = flowCollector;
            c05823.L$1 = th;
            return c05823.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$2", f = "SleepDetailRepository.kt", i = {0, 0, 1}, l = {1181, 1181, 1187}, m = "invokeSuspend", n = {"$this$flow", "notUpList", "$this$flow"}, s = {"L$0", "L$1", "L$0"})
    public static final class C05842 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$2$1", f = "SleepDetailRepository.kt", i = {}, l = {1182}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            final /* synthetic */ List<SleepDetail> $notUpList;
            int label;
            final /* synthetic */ SleepDetailRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<Integer>> flowCollector, List<SleepDetail> list, SleepDetailRepository sleepDetailRepository, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
                this.$notUpList = list;
                this.this$0 = sleepDetailRepository;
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
                for (SleepDetail sleepDetail : this.$notUpList) {
                    sleepDetail.setSync(true);
                    this.this$0.sleepDetailDao.insert(sleepDetail);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.$notUpList, this.this$0, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$2$2", f = "SleepDetailRepository.kt", i = {}, l = {1188}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00862 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00862(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00862> continuation) {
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
                C00862 c00862 = new C00862(this.$$this$flow, continuation);
                c00862.I$0 = i;
                return c00862.invokeSuspend(Unit.a);
            }
        }

        public C05842(Continuation<? super C05842> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05842 c05842 = SleepDetailRepository.this.new C05842(continuation);
            c05842.L$0 = obj;
            return c05842;
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x00ee A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 260
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.C05842.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05842) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$3", f = "SleepDetailRepository.kt", i = {}, l = {1192}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05853 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05853(Continuation<? super C05853> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05853 c05853 = new C05853(continuation);
            c05853.L$0 = obj;
            return c05853;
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
            return ((C05853) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServer$4", f = "SleepDetailRepository.kt", i = {}, l = {1195}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05864 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05864(Continuation<? super C05864> continuation) {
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
            C05864 c05864 = new C05864(continuation);
            c05864.L$0 = flowCollector;
            c05864.L$1 = th;
            return c05864.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$2", f = "SleepDetailRepository.kt", i = {0, 0, 1, 1, 2, 2}, l = {1221, 1221, 1227}, m = "invokeSuspend", n = {"$this$flow", "notUpList", "$this$flow", "notUpList", "$this$flow", "notUpList"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nSleepDetailRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SleepDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository$updateSleepDetailToServerNewProtocol$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,1474:1\n1485#2:1475\n1510#2,3:1476\n1513#2,3:1486\n1557#2:1489\n1628#2,2:1490\n1630#2:1495\n381#3,7:1479\n99#4:1492\n33#5:1493\n85#5:1494\n*S KotlinDebug\n*F\n+ 1 SleepDetailRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository$updateSleepDetailToServerNewProtocol$2\n*L\n1203#1:1475\n1203#1:1476,3\n1203#1:1486,3\n1209#1:1489\n1209#1:1490,2\n1209#1:1495\n1203#1:1479,7\n1214#1:1492\n1214#1:1493\n1214#1:1494\n*E\n"})
    public static final class C05872 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$2$1", f = "SleepDetailRepository.kt", i = {}, l = {1222}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            final /* synthetic */ List<SleepNewProtocol> $notUpList;
            int label;
            final /* synthetic */ SleepDetailRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<Integer>> flowCollector, List<SleepNewProtocol> list, SleepDetailRepository sleepDetailRepository, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
                this.$notUpList = list;
                this.this$0 = sleepDetailRepository;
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
                for (SleepNewProtocol sleepNewProtocol : this.$notUpList) {
                    sleepNewProtocol.setSync(true);
                    this.this$0.sleepNewDao.insert(sleepNewProtocol);
                }
                return Unit.a;
            }

            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, int i, @Nullable Continuation<? super Unit> continuation) {
                return new AnonymousClass1(this.$$this$flow, this.$notUpList, this.this$0, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$2$2", f = "SleepDetailRepository.kt", i = {}, l = {1228}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00872 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00872(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00872> continuation) {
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
                C00872 c00872 = new C00872(this.$$this$flow, continuation);
                c00872.I$0 = i;
                return c00872.invokeSuspend(Unit.a);
            }
        }

        public C05872(Continuation<? super C05872> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05872 c05872 = SleepDetailRepository.this.new C05872(continuation);
            c05872.L$0 = obj;
            return c05872;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x0175 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x018b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x018c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x0189 -> B:24:0x00b3). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 399
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.C05872.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05872) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$3", f = "SleepDetailRepository.kt", i = {}, l = {1232}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05883 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05883(Continuation<? super C05883> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05883 c05883 = new C05883(continuation);
            c05883.L$0 = obj;
            return c05883;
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
            return ((C05883) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$updateSleepDetailToServerNewProtocol$4", f = "SleepDetailRepository.kt", i = {}, l = {1235}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05894 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C05894(Continuation<? super C05894> continuation) {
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
            C05894 c05894 = new C05894(continuation);
            c05894.L$0 = flowCollector;
            c05894.L$1 = th;
            return c05894.invokeSuspend(Unit.a);
        }
    }

    public SleepDetailRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.sleepDetailDao = companion.getDatabase(companion2.getCONTEXT()).qcSleepDetailDao();
        this.sleepTotalDao = companion.getDatabase(companion2.getCONTEXT()).qcSleepTotalDao();
        this.sleepNewDao = companion.getDatabase(companion2.getCONTEXT()).qcSleepNewProtocolDao();
        this.sleepLunchDao = companion.getDatabase(companion2.getCONTEXT()).qcSleepLunchProtocolDao();
        this.historyDate = new LinkedHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteLunchSleepData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.deleteLunchSleepData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                invoke2(sleepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                QcSleepLunchProtocolDao qcSleepLunchProtocolDao = ktxRunOnBgSingle.sleepLunchDao;
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                SleepLunchProtocol sleepLunchProtocolQueryByDate = qcSleepLunchProtocolDao.queryByDate(y_m_d, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
                if (sleepLunchProtocolQueryByDate != null) {
                    ktxRunOnBgSingle.sleepLunchDao.delete(sleepLunchProtocolQueryByDate);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deleteNewSleepData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.deleteNewSleepData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                invoke2(sleepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                QcSleepNewProtocolDao qcSleepNewProtocolDao = ktxRunOnBgSingle.sleepNewDao;
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                UserConfig.Companion companion = UserConfig.INSTANCE;
                SleepNewProtocol sleepNewProtocolQueryByDate = qcSleepNewProtocolDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                if (sleepNewProtocolQueryByDate != null) {
                    ktxRunOnBgSingle.sleepNewDao.delete(sleepNewProtocolQueryByDate);
                }
                QcSleepTotalDao qcSleepTotalDao = ktxRunOnBgSingle.sleepTotalDao;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                SleepTotalHistory sleepTotalHistoryQueryTotalSleepByAddressAndDate = qcSleepTotalDao.queryTotalSleepByAddressAndDate(deviceAddressNoClear, y_m_d2);
                if (sleepTotalHistoryQueryTotalSleepByAddressAndDate != null) {
                    ktxRunOnBgSingle.sleepTotalDao.delete(sleepTotalHistoryQueryTotalSleepByAddressAndDate);
                }
            }
        });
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
    public final SleepDetail merge(SleepDetail oldEntity, SleepDetail newEntity) {
        int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(oldEntity.getIndex_str());
        int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(oldEntity.getQuality());
        int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(newEntity.getIndex_str());
        int[] iArrStringToIntArray4 = StringUtilsKt.stringToIntArray(newEntity.getQuality());
        SparseIntArray sparseIntArray = new SparseIntArray();
        int length = iArrStringToIntArray.length;
        for (int i = 0; i < length; i++) {
            sparseIntArray.put(iArrStringToIntArray[i], iArrStringToIntArray2[i]);
        }
        int length2 = iArrStringToIntArray3.length;
        for (int i2 = 0; i2 < length2; i2++) {
            sparseIntArray.put(iArrStringToIntArray3[i2], iArrStringToIntArray4[i2]);
        }
        int size = sparseIntArray.size();
        int[] iArr = new int[size];
        int size2 = sparseIntArray.size();
        for (int i3 = 0; i3 < size2; i3++) {
            iArr[i3] = sparseIntArray.keyAt(i3);
        }
        Arrays.sort(iArr);
        int[] iArr2 = new int[sparseIntArray.size()];
        for (int i4 = 0; i4 < size; i4++) {
            iArr2[i4] = sparseIntArray.get(iArr[i4]);
        }
        oldEntity.setIndex_str(StringUtilsKt.intArrayToString(iArr));
        oldEntity.setQuality(StringUtilsKt.intArrayToString(iArr2));
        return oldEntity;
    }

    private final void parseSleepDetail(final ReadSleepDetailsRsp resultEntity) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.parseSleepDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                invoke2(sleepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList<BleSleepDetails> bleSleepDetailses = resultEntity.getBleSleepDetailses();
                Intrinsics.checkNotNullExpressionValue(bleSleepDetailses, "getBleSleepDetailses(...)");
                if (bleSleepDetailses.size() > 0) {
                    DateUtil dateUtil = new DateUtil(bleSleepDetailses.get(0).getYear(), bleSleepDetailses.get(0).getMonth(), bleSleepDetailses.get(0).getDay());
                    if (dateUtil.getZeroTime() > new DateUtil().getZeroTime()) {
                        return;
                    }
                    QcSleepDetailDao qcSleepDetailDao = ktxRunOnBgSingle.sleepDetailDao;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    UserConfig.Companion companion = UserConfig.INSTANCE;
                    SleepDetail sleepDetailQueryByDate = qcSleepDetailDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                    String deviceNameNoClear = companion.getInstance().getDeviceNameNoClear();
                    String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                    String y_m_d2 = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                    SleepDetail sleepDetail = ktxRunOnBgSingle.toSleepDetail(deviceNameNoClear, deviceAddressNoClear, y_m_d2, 900, bleSleepDetailses);
                    if (DateUtil.isSameDay(dateUtil.toDate(), new Date())) {
                        if (sleepDetailQueryByDate != null) {
                            sleepDetail = ktxRunOnBgSingle.merge(sleepDetailQueryByDate, sleepDetail);
                        }
                        ktxRunOnBgSingle.sleepDetailDao.insert(sleepDetail);
                    } else {
                        ktxRunOnBgSingle.sleepDetailDao.insert(sleepDetail);
                    }
                    DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                    dateUtil2.addDay(-1);
                    String y_m_d3 = dateUtil2.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
                    SleepDetail sleepDetailQuerySleepByDate = ktxRunOnBgSingle.querySleepByDate(y_m_d3);
                    if (sleepDetailQuerySleepByDate == null) {
                        sleepDetailQuerySleepByDate = new SleepDetail(companion.getInstance().getDeviceAddressNoClear(), "", 900, "", "", false, new DateUtil().getUnixTimestamp());
                    }
                    ktxRunOnBgSingle.calcSleepViewData(sleepDetail, sleepDetailQuerySleepByDate);
                }
            }
        });
    }

    private final void parseSleepDetailToday(final ReadSleepDetailsRsp resultEntity, final int dayIndex) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.parseSleepDetailToday.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                invoke2(sleepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList<BleSleepDetails> bleSleepDetailses = resultEntity.getBleSleepDetailses();
                Intrinsics.checkNotNullExpressionValue(bleSleepDetailses, "getBleSleepDetailses(...)");
                if (bleSleepDetailses.size() <= 0) {
                    if (dayIndex == 0) {
                        ThreadExtKt.ktxRunOnBgSingle(ktxRunOnBgSingle, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.parseSleepDetailToday.1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                                invoke2(sleepDetailRepository);
                                return Unit.a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle2) {
                                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle2, "$this$ktxRunOnBgSingle");
                                QcSleepDetailDao qcSleepDetailDao = ktxRunOnBgSingle2.sleepDetailDao;
                                String y_m_d = new DateUtil().getY_M_D();
                                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                                UserConfig.Companion companion = UserConfig.INSTANCE;
                                SleepDetail sleepDetailQueryByDate = qcSleepDetailDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                                if (sleepDetailQueryByDate != null) {
                                    ktxRunOnBgSingle2.sleepDetailDao.delete(sleepDetailQueryByDate);
                                }
                                QcSleepTotalDao qcSleepTotalDao = ktxRunOnBgSingle2.sleepTotalDao;
                                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                                String y_m_d2 = new DateUtil().getY_M_D();
                                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                                SleepTotalHistory sleepTotalHistoryQueryTotalSleepByAddressAndDate = qcSleepTotalDao.queryTotalSleepByAddressAndDate(deviceAddressNoClear, y_m_d2);
                                if (sleepTotalHistoryQueryTotalSleepByAddressAndDate != null) {
                                    ktxRunOnBgSingle2.sleepTotalDao.delete(sleepTotalHistoryQueryTotalSleepByAddressAndDate);
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                DateUtil dateUtil = new DateUtil(bleSleepDetailses.get(0).getYear(), bleSleepDetailses.get(0).getMonth(), bleSleepDetailses.get(0).getDay());
                if (dateUtil.getZeroTime() > new DateUtil().getZeroTime()) {
                    return;
                }
                QcSleepDetailDao qcSleepDetailDao = ktxRunOnBgSingle.sleepDetailDao;
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                UserConfig.Companion companion = UserConfig.INSTANCE;
                SleepDetail sleepDetailQueryByDate = qcSleepDetailDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                String deviceNameNoClear = companion.getInstance().getDeviceNameNoClear();
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                SleepDetail sleepDetail = ktxRunOnBgSingle.toSleepDetail(deviceNameNoClear, deviceAddressNoClear, y_m_d2, 900, bleSleepDetailses);
                if (DateUtil.isSameDay(dateUtil.toDate(), new Date())) {
                    if (sleepDetailQueryByDate != null) {
                        sleepDetail = ktxRunOnBgSingle.merge(sleepDetailQueryByDate, sleepDetail);
                    }
                    ktxRunOnBgSingle.sleepDetailDao.insert(sleepDetail);
                } else {
                    ktxRunOnBgSingle.sleepDetailDao.insert(sleepDetail);
                }
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                dateUtil2.addDay(-1);
                String y_m_d3 = dateUtil2.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate = ktxRunOnBgSingle.querySleepByDate(y_m_d3);
                if (sleepDetailQuerySleepByDate == null) {
                    sleepDetailQuerySleepByDate = new SleepDetail(companion.getInstance().getDeviceAddressNoClear(), "", 900, "", "", false, new DateUtil().getUnixTimestamp());
                }
                ktxRunOnBgSingle.calcSleepViewData(sleepDetail, sleepDetailQuerySleepByDate);
            }
        });
    }

    private final List<SleepTotalHistory> queryWeekSleepByDate(DateUtil dateStart, DateUtil dateEnd) {
        return this.sleepTotalDao.queryByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), String.valueOf(dateStart.getZeroTime()), String.valueOf(dateEnd.getUnixTimestamp()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveDownloadSleepToTotal(SleepDetailNewProtocolResp sleepBean) {
        List<SleepDetailNewProtocolResp.SleepDetail> datas = sleepBean.datas;
        Intrinsics.checkNotNullExpressionValue(datas, "datas");
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (SleepDetailNewProtocolResp.SleepDetail sleepDetail : datas) {
            int i5 = sleepDetail.t;
            if (i5 == 2) {
                i2 += sleepDetail.d;
            } else if (i5 == 3) {
                i += sleepDetail.d;
            } else if (i5 == 4) {
                i4 += sleepDetail.d;
            } else if (i5 == 5) {
                i3 += sleepDetail.d;
            }
        }
        int i6 = i * 60;
        int i7 = i2 * 60;
        int i8 = i3 * 60;
        int i9 = i4 * 60;
        int i10 = ((sleepBean.et - sleepBean.st) / 60) % 20;
        int i11 = (i7 <= 0 || i10 != 0) ? i10 : 20;
        String deviceAddress = sleepBean.deviceAddress;
        Intrinsics.checkNotNullExpressionValue(deviceAddress, "deviceAddress");
        String y_m_d = new DateUtil(sleepBean.et, true).getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        this.sleepTotalDao.insert(new SleepTotalHistory(deviceAddress, y_m_d, i6 + i7 + i8 + i9, i6, i7, i9, i8, sleepBean.st, sleepBean.et, sleepBean.lunchSt, sleepBean.lunchEt, (int) new DateUtil(sleepBean.et, true).getZeroTime(), 0, 0, 0, i11));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveSleepLunchProtocol(SleepNewProtoResp sleepBean) {
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = new DateUtil(sleepBean.getLunchEt(), true).getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        List<SleepNewProtoResp.DetailBean> list = sleepBean.getList();
        Intrinsics.checkNotNullExpressionValue(list, "getList(...)");
        String json = MoshiUtilsKt.toJson(list);
        int lunchSt = sleepBean.getLunchSt();
        int lunchEt = sleepBean.getLunchEt();
        long unixTimestamp = new DateUtil().getUnixTimestamp();
        List<SleepNewProtoResp.LunchSleepBean> lunchList = sleepBean.getLunchList();
        Intrinsics.checkNotNullExpressionValue(lunchList, "getLunchList(...)");
        this.sleepLunchDao.insert(new SleepLunchProtocol(deviceAddressNoClear, y_m_d, json, lunchSt, lunchEt, false, unixTimestamp, false, 0, MoshiUtilsKt.toJson(lunchList), 384, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveSleepNewProtocol(SleepNewProtoResp sleepBean) {
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = new DateUtil(sleepBean.getEt(), true).getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        List<SleepNewProtoResp.DetailBean> list = sleepBean.getList();
        Intrinsics.checkNotNullExpressionValue(list, "getList(...)");
        this.sleepNewDao.insert(new SleepNewProtocol(deviceAddressNoClear, y_m_d, MoshiUtilsKt.toJson(list), sleepBean.getSt(), sleepBean.getEt(), false, new DateUtil().getUnixTimestamp(), null, false, 0, 896, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0084 A[PHI: r2
  0x0084: PHI (r2v1 int) = (r2v0 int), (r2v11 int) binds: [B:22:0x006d, B:25:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void saveSleepToTotal(com.oudmon.ble.base.communication.rsp.SleepNewProtoResp r25) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.saveSleepToTotal(com.oudmon.ble.base.communication.rsp.SleepNewProtoResp):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncDeviceSleepDetail(final String key, int dayIndex, final BaseDeviceResult<ReadSleepDetailsRsp> result) {
        CommandHandle.getInstance().executeReqCmd(new ReadSleepDetailsReq(dayIndex, 0, 95), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.q
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                SleepDetailRepository.syncDeviceSleepDetail$lambda$10(this.a, key, result, (ReadSleepDetailsRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncDeviceSleepDetail$lambda$10(SleepDetailRepository this$0, String key, BaseDeviceResult result, ReadSleepDetailsRsp readSleepDetailsRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (readSleepDetailsRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(readSleepDetailsRsp);
            result.result(-1, readSleepDetailsRsp);
            return;
        }
        ArrayList<BleSleepDetails> bleSleepDetailses = readSleepDetailsRsp.getBleSleepDetailses();
        Intrinsics.checkNotNull(bleSleepDetailses);
        if (bleSleepDetailses.isEmpty()) {
            this$0.historyDate.remove(key);
        } else {
            this$0.historyDate.remove(new DateUtil(bleSleepDetailses.get(0).getYear(), bleSleepDetailses.get(0).getMonth(), bleSleepDetailses.get(0).getDay()).getY_M_D());
        }
        Intrinsics.checkNotNull(readSleepDetailsRsp);
        this$0.parseSleepDetail(readSleepDetailsRsp);
        if (this$0.historyDate.isEmpty()) {
            result.result(0, readSleepDetailsRsp);
            return;
        }
        Iterator it = this$0.historyDate.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            this$0.syncDeviceSleepDetail((String) entry.getKey(), ((Number) entry.getValue()).intValue(), result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncSleepDetail$lambda$1(SleepDetailRepository this$0, final SleepNewProtoResp sleepNewProtoResp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$syncSleepDetail$5$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                invoke2(sleepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SleepNewProtoResp sleepNewProtoResp2 = sleepNewProtoResp;
                if (sleepNewProtoResp2 == null) {
                    ktxRunOnBgSingle.deleteNewSleepData();
                    return;
                }
                XLog.i(sleepNewProtoResp2);
                SleepNewProtoResp it = sleepNewProtoResp;
                Intrinsics.checkNotNullExpressionValue(it, "$it");
                ktxRunOnBgSingle.saveSleepNewProtocol(it);
                SleepNewProtoResp it2 = sleepNewProtoResp;
                Intrinsics.checkNotNullExpressionValue(it2, "$it");
                ktxRunOnBgSingle.saveSleepToTotal(it2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncSleepDetail$lambda$2(SleepDetailRepository this$0, final SleepNewProtoResp sleepNewProtoResp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<SleepDetailRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$syncSleepDetail$6$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepDetailRepository sleepDetailRepository) {
                invoke2(sleepDetailRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull SleepDetailRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                XLog.i(new Gson().toJson(sleepNewProtoResp));
                SleepNewProtoResp it = sleepNewProtoResp;
                if (it == null) {
                    ktxRunOnBgSingle.deleteLunchSleepData();
                } else {
                    Intrinsics.checkNotNullExpressionValue(it, "$it");
                    ktxRunOnBgSingle.saveSleepLunchProtocol(it);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodaySleepDetail$lambda$0(SleepDetailRepository this$0, int i, BaseDeviceResult result, ReadSleepDetailsRsp readSleepDetailsRsp) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (readSleepDetailsRsp.getStatus() != 0) {
            Intrinsics.checkNotNull(readSleepDetailsRsp);
            result.result(-1, readSleepDetailsRsp);
            return;
        }
        Intrinsics.checkNotNull(readSleepDetailsRsp);
        this$0.parseSleepDetailToday(readSleepDetailsRsp, i);
        if (i == 1) {
            result.result(0, readSleepDetailsRsp);
        }
        if (i == 0) {
            this$0.syncTodaySleepDetail(1, result);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SleepDetail toSleepDetail(String deviceName, String deviceAddress, String date, int interval, List<? extends BleSleepDetails> sleepDetailList) {
        SparseIntArray sparseIntArray = new SparseIntArray();
        if (sleepDetailList != null) {
            for (BleSleepDetails bleSleepDetails : sleepDetailList) {
                int[] sleepQualities = bleSleepDetails.getSleepQualities();
                sparseIntArray.put(bleSleepDetails.getTimeIndex(), (sleepQualities[1] * 100000) + (sleepQualities[2] * 1000) + sleepQualities[3]);
            }
        }
        int size = sparseIntArray.size();
        int[] iArr = new int[size];
        int size2 = sparseIntArray.size();
        for (int i = 0; i < size2; i++) {
            iArr[i] = sparseIntArray.keyAt(i);
        }
        Arrays.sort(iArr);
        String strIntArrayToString = StringUtilsKt.intArrayToString(iArr);
        int[] iArr2 = new int[sparseIntArray.size()];
        for (int i2 = 0; i2 < size; i2++) {
            iArr2[i2] = sparseIntArray.get(iArr[i2]);
        }
        return new SleepDetail(deviceAddress, date, interval, strIntArrayToString, StringUtilsKt.intArrayToString(iArr2), false, new DateUtil().getUnixTimestamp());
    }

    @NotNull
    public final SleepViewBean calcLastSleep() {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getNewSleepProtocol()) {
            if (INSTANCE.getGetInstance().queryLastSleepNewProtocol() != null) {
                return querySleepNewProtocol(new DateUtil(r0.getEt(), true));
            }
        } else {
            Companion companion2 = INSTANCE;
            SleepDetail sleepDetailQueryLastSleep = companion2.getGetInstance().queryLastSleep();
            if (sleepDetailQueryLastSleep != null) {
                DateUtil dateUtil = new DateUtil(DateUtil.String2Date("yyyy-MM-dd", sleepDetailQueryLastSleep.getDateStr()));
                SleepDetailRepository getInstance = companion2.getGetInstance();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate = getInstance.querySleepByDate(y_m_d);
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                dateUtil2.addDay(-1);
                SleepDetailRepository getInstance2 = companion2.getGetInstance();
                String y_m_d2 = dateUtil2.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate2 = getInstance2.querySleepByDate(y_m_d2);
                if (sleepDetailQuerySleepByDate2 == null) {
                    sleepDetailQuerySleepByDate2 = new SleepDetail(companion.getInstance().getDeviceAddressNoClear(), "", 900, "", "", false, new DateUtil().getUnixTimestamp());
                }
                if (sleepDetailQuerySleepByDate != null) {
                    SleepViewBean sleepViewBeanCalcSleepViewData = companion2.getGetInstance().calcSleepViewData(sleepDetailQuerySleepByDate, sleepDetailQuerySleepByDate2);
                    if (sleepViewBeanCalcSleepViewData.getTotalSleep() > 0) {
                        return sleepViewBeanCalcSleepViewData;
                    }
                }
            }
        }
        return new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
    }

    @NotNull
    public final SleepViewBean calcSleepViewData(@NotNull SleepDetail currentDay, @NotNull SleepDetail theDayBefore) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        long sleepEnd;
        int iIntValue;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(currentDay, "currentDay");
        Intrinsics.checkNotNullParameter(theDayBefore, "theDayBefore");
        int i = 0;
        SleepViewBean sleepViewBean = new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
        ArrayList<QSleepBarChart.SleepDataBean> arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        String deviceAddress = currentDay.getDeviceAddress();
        String deviceAddress2 = theDayBefore.getDeviceAddress();
        boolean z = deviceAddress.length() > 0 && deviceAddress2.length() > 0 && Intrinsics.areEqual(deviceAddress, deviceAddress2);
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        int[] iArrStringToIntArray = StringUtilsKt.stringToIntArray(currentDay.getIndex_str());
        int[] iArrStringToIntArray2 = StringUtilsKt.stringToIntArray(currentDay.getQuality());
        if (z) {
            int[] iArrStringToIntArray3 = StringUtilsKt.stringToIntArray(theDayBefore.getIndex_str());
            int[] iArrStringToIntArray4 = StringUtilsKt.stringToIntArray(theDayBefore.getQuality());
            for (int i2 : iArrStringToIntArray3) {
                arrayList6.add(Integer.valueOf(i2));
            }
            for (int i3 : iArrStringToIntArray4) {
                arrayList7.add(Integer.valueOf(i3));
            }
        }
        for (int i4 : iArrStringToIntArray) {
            arrayList6.add(Integer.valueOf(i4 + 96));
        }
        for (int i5 : iArrStringToIntArray2) {
            arrayList7.add(Integer.valueOf(i5));
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        if (arrayList6.size() > 0 && (iIntValue = ((Number) arrayList6.get(0)).intValue()) <= (iIntValue2 = ((Number) arrayList6.get(arrayList6.size() - 1)).intValue())) {
            while (true) {
                arrayList8.add(Integer.valueOf(iIntValue));
                if (arrayList6.contains(Integer.valueOf(iIntValue))) {
                    arrayList9.add(arrayList7.get(arrayList6.indexOf(Integer.valueOf(iIntValue))));
                } else {
                    arrayList9.add(600000);
                }
                if (iIntValue == iIntValue2) {
                    break;
                }
                iIntValue++;
            }
        }
        int size = arrayList8.size();
        long j = 0;
        int i6 = 0;
        boolean z2 = false;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        while (i6 < size) {
            int i10 = size;
            if (((Number) arrayList8.get(i6)).intValue() < 71 || ((Number) arrayList8.get(i6)).intValue() > 167) {
                arrayList = arrayList5;
                arrayList2 = arrayList9;
                arrayList3 = arrayList8;
            } else {
                int iIntValue3 = ((Number) arrayList9.get(i6)).intValue() / 100000;
                int iIntValue4 = ((Number) arrayList9.get(i6)).intValue() % 1000;
                arrayList2 = arrayList9;
                int iIntValue5 = (((Number) arrayList9.get(i6)).intValue() % 100000) / 1000;
                arrayList = arrayList5;
                if (iIntValue3 != 1 || z2) {
                    ArrayList arrayList10 = arrayList8;
                    if (iIntValue3 != 2 || arrayList4.size() <= 0 || z2) {
                        if ((iIntValue3 == 3 || iIntValue3 == 4 || iIntValue3 == 5) && arrayList4.size() > 0 && !z2) {
                            QSleepBarChart.SleepDataBean sleepDataBean = new QSleepBarChart.SleepDataBean();
                            int i11 = iIntValue5 * 60;
                            i8 += i11;
                            if (iIntValue4 <= 50) {
                                i7 += i11;
                                sleepDataBean.setType(1);
                            } else {
                                sleepDataBean.setType(2);
                                i += i11;
                            }
                            if (iIntValue5 < 15 || iIntValue4 == 128) {
                                sleepDataBean.setType(3);
                                i9 += i11;
                            }
                            if (iIntValue5 == 15) {
                                sleepDataBean.setSleepStart(j);
                                arrayList3 = arrayList10;
                            } else {
                                arrayList3 = arrayList10;
                                int iIntValue6 = (((Number) arrayList3.get(i6)).intValue() * 900) + ((16 - iIntValue5) * 60);
                                if (iIntValue6 >= 86400) {
                                    iIntValue6 -= 86400;
                                }
                                sleepDataBean.setSleepStart(sleepViewBean.getStartTime() + ((long) iIntValue6));
                            }
                            sleepDataBean.setSleepEnd(j + ((long) i11));
                            sleepEnd = sleepDataBean.getSleepEnd();
                            arrayList4.add(sleepDataBean);
                        } else {
                            arrayList3 = arrayList10;
                            if (arrayList4.size() == 0 && i6 >= 143) {
                                XLog.e("没有睡觉");
                                return new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
                            }
                            if (iIntValue3 == 6 && arrayList4.size() > 0 && !z2) {
                                QSleepBarChart.SleepDataBean sleepDataBean2 = new QSleepBarChart.SleepDataBean();
                                sleepDataBean2.setSleepStart(j);
                                sleepDataBean2.setSleepEnd(j + ((long) 900));
                                sleepDataBean2.setType(4);
                                sleepEnd = sleepDataBean2.getSleepEnd();
                                arrayList4.add(sleepDataBean2);
                            }
                        }
                        j = sleepEnd;
                    } else {
                        int i12 = iIntValue5 * 60;
                        int iIntValue7 = (((Number) arrayList10.get(i6)).intValue() * 900) + i12;
                        if (iIntValue7 >= 86400) {
                            iIntValue7 -= 86400;
                        }
                        QSleepBarChart.SleepDataBean sleepDataBean3 = new QSleepBarChart.SleepDataBean();
                        long zeroTime = new DateUtil(DateUtil.String2Date("yyyy-MM-dd", currentDay.getDateStr())).getZeroTime() + ((long) iIntValue7);
                        sleepViewBean.setEndTime(zeroTime);
                        sleepDataBean3.setSleepEnd(zeroTime);
                        i8 += i12;
                        if (iIntValue4 <= 50) {
                            i7 += i12;
                            sleepDataBean3.setType(1);
                        } else {
                            i += i12;
                            sleepDataBean3.setType(2);
                        }
                        sleepDataBean3.setSleepStart(sleepDataBean3.getSleepEnd() - ((long) i12));
                        arrayList4.add(sleepDataBean3);
                        arrayList3 = arrayList10;
                        z2 = true;
                    }
                } else {
                    int iIntValue8 = (((Number) arrayList8.get(i6)).intValue() * 900) + ((15 - iIntValue5) * 60);
                    if (iIntValue8 >= 86400) {
                        iIntValue8 -= 86400;
                    }
                    QSleepBarChart.SleepDataBean sleepDataBean4 = new QSleepBarChart.SleepDataBean();
                    DateUtil dateUtil = new DateUtil(DateUtil.String2Date("yyyy-MM-dd", currentDay.getDateStr()));
                    if (iIntValue8 >= 64800) {
                        dateUtil.addDay(-1);
                    }
                    ArrayList arrayList11 = arrayList8;
                    long zeroTime2 = dateUtil.getZeroTime() + ((long) iIntValue8);
                    sleepDataBean4.setSleepStart(zeroTime2);
                    sleepViewBean.setStartTime(zeroTime2);
                    int i13 = iIntValue5 * 60;
                    i8 += i13;
                    if (iIntValue4 <= 50) {
                        i7 += i13;
                        sleepDataBean4.setSleepEnd(zeroTime2 + ((long) i13));
                        sleepDataBean4.setType(1);
                    } else {
                        i += i13;
                        sleepDataBean4.setSleepEnd(zeroTime2 + ((long) i13));
                        sleepDataBean4.setType(2);
                    }
                    long sleepEnd2 = sleepDataBean4.getSleepEnd();
                    arrayList4.add(sleepDataBean4);
                    j = sleepEnd2;
                    arrayList3 = arrayList11;
                }
            }
            i6++;
            arrayList8 = arrayList3;
            size = i10;
            arrayList5 = arrayList;
            arrayList9 = arrayList2;
        }
        ArrayList arrayList12 = arrayList5;
        QSleepBarChart.SleepDataBean sleepDataBean5 = new QSleepBarChart.SleepDataBean();
        int i14 = 0;
        for (QSleepBarChart.SleepDataBean sleepDataBean6 : arrayList4) {
            int i15 = i14 + 1;
            if (i14 == 0) {
                sleepDataBean5 = sleepDataBean6;
            }
            if (i15 < arrayList4.size()) {
                if (sleepDataBean6.getType() == ((QSleepBarChart.SleepDataBean) arrayList4.get(i15)).getType()) {
                    sleepDataBean5.setSleepEnd(((QSleepBarChart.SleepDataBean) arrayList4.get(i15)).getSleepEnd());
                } else {
                    arrayList12.add(sleepDataBean5);
                    sleepDataBean5 = (QSleepBarChart.SleepDataBean) arrayList4.get(i15);
                }
                i14 = i15;
            } else {
                ArrayList arrayList13 = arrayList12;
                if (sleepDataBean6.getType() == sleepDataBean5.getType()) {
                    sleepDataBean5.setSleepEnd(sleepDataBean6.getSleepEnd());
                } else {
                    sleepDataBean5 = sleepDataBean6;
                }
                arrayList13.add(sleepDataBean5);
                i14 = i15;
                arrayList12 = arrayList13;
            }
        }
        sleepViewBean.setTotalSleep(i8);
        sleepViewBean.setDeepSleep(i7);
        sleepViewBean.setLightSleep(i);
        sleepViewBean.setAwakeSleep(i9);
        sleepViewBean.setData(arrayList12);
        if (i8 <= 30) {
            return new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
        }
        long endTime = ((sleepViewBean.getEndTime() - sleepViewBean.getStartTime()) / ((long) 60)) % ((long) 20);
        if (sleepViewBean.getTotalSleep() > 0 && ((int) endTime) == 0) {
            endTime = 20;
        }
        this.sleepTotalDao.insert(new SleepTotalHistory(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), currentDay.getDateStr(), i8, i7, i, 0, i9, (int) sleepViewBean.getStartTime(), (int) sleepViewBean.getEndTime(), 0, 0, (int) new DateUtil(DateUtil.String2Date("yyyy-MM-dd", currentDay.getDateStr())).getZeroTime(), 0, 0, 0, (int) endTime));
        return sleepViewBean;
    }

    @NotNull
    public final Map<String, Calendar> calendarSleep(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
        if (targetEntityQueryTarget == null) {
            targetEntityQueryTarget = new TargetEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), 10000, 200.0f, 5.0f, 1.5f, 8.0f, 1320, 540, 660);
        }
        for (int i = 1; i < 32; i++) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            if (companion.getInstance().getNewSleepProtocol()) {
                QcSleepNewProtocolDao qcSleepNewProtocolDao = this.sleepNewDao;
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                SleepNewProtocol sleepNewProtocolQueryByDate = qcSleepNewProtocolDao.queryByDate(y_m_d, companion.getInstance().getDeviceAddressNoClear());
                if (sleepNewProtocolQueryByDate != null) {
                    String str = ((sleepNewProtocolQueryByDate.getEt() - sleepNewProtocolQueryByDate.getSt()) / 60) + "," + targetEntityQueryTarget.getSleepDuration();
                    String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), str).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), str));
                }
            } else {
                String y_m_d2 = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                if (querySleepByDate(y_m_d2) != null) {
                    String string2 = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    linkedHashMap.put(string2, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
                }
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    @Nullable
    public final Object downSleepDetailFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.downSleepDetailFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<SleepDetailResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<SleepDetailResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<SleepDetailResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (SleepDetailResp sleepDetailResp : listIsSuccess) {
                            String deviceId = sleepDetailResp.getDeviceId();
                            Intrinsics.checkNotNull(deviceId);
                            String date = sleepDetailResp.getDate();
                            Intrinsics.checkNotNull(date);
                            SleepDetailRepository.this.sleepDetailDao.insert(new SleepDetail(deviceId, date, sleepDetailResp.getIntervar(), StringUtilsKt.intListToString(sleepDetailResp.getIndexs()), StringUtilsKt.intListToString(sleepDetailResp.getQualitys()), true, new DateUtil().getUnixTimestamp()));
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
    public final Object downSleepDetailNewProtocolFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05752(j, j2, null)), new C05763(null)), Dispatchers.getIO()), new C05774(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.downSleepDetailNewProtocolFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<SleepDetailNewProtocolResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<SleepDetailNewProtocolResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<SleepDetailNewProtocolResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (SleepDetailNewProtocolResp sleepDetailNewProtocolResp : listIsSuccess) {
                            String str = sleepDetailNewProtocolResp.deviceAddress;
                            Intrinsics.checkNotNull(str);
                            String str2 = sleepDetailNewProtocolResp.date;
                            Intrinsics.checkNotNull(str2);
                            List<SleepDetailNewProtocolResp.SleepDetail> list = sleepDetailNewProtocolResp.datas;
                            Intrinsics.checkNotNull(list);
                            SleepDetailRepository.this.sleepNewDao.insert(new SleepNewProtocol(str, str2, MoshiUtilsKt.toJson(list), sleepDetailNewProtocolResp.st, sleepDetailNewProtocolResp.et, true, new DateUtil().getUnixTimestamp(), null, false, 0, 896, null));
                            SleepDetailRepository.this.saveDownloadSleepToTotal(sleepDetailNewProtocolResp);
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
    public final List<SleepNewProtocol> queryByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.sleepNewDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    @Nullable
    public final SleepDetail queryLastSleep() {
        return this.sleepDetailDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @Nullable
    public final SleepNewProtocol queryLastSleepNewProtocol() {
        return this.sleepNewDao.queryLastSyncDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @Nullable
    public final List<SleepLunchProtocol> queryLunchByDateRange(@NotNull String startDate, @NotNull String endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return this.sleepLunchDao.queryByDateRange(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), startDate, endDate);
    }

    @Nullable
    public final SleepDetail querySleepByDate(@NotNull String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.sleepDetailDao.queryByDate(dateStr, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final SleepLunchBean querySleepLunchProtocol(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        SleepLunchBean sleepLunchBean = new SleepLunchBean(0, 0, null, 7, null);
        QcSleepLunchProtocolDao qcSleepLunchProtocolDao = this.sleepLunchDao;
        String y_m_d = dateUtil.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        SleepLunchProtocol sleepLunchProtocolQueryByDate = qcSleepLunchProtocolDao.queryByDate(y_m_d, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        if (sleepLunchProtocolQueryByDate != null) {
            sleepLunchBean.setLunchSt(sleepLunchProtocolQueryByDate.getLunchSt());
            sleepLunchBean.setLunchEt(sleepLunchProtocolQueryByDate.getLunchEt());
            if (sleepLunchProtocolQueryByDate.getLunchList().length() > 0) {
                MoshiUtils moshiUtils = MoshiUtils.a;
                String lunchList = sleepLunchProtocolQueryByDate.getLunchList();
                ParameterizedType parameterizedTypeNewParameterizedType = Types.newParameterizedType(List.class, SleepNewProtoResp.LunchSleepBean.class);
                Intrinsics.checkNotNullExpressionValue(parameterizedTypeNewParameterizedType, "newParameterizedType(...)");
                List<? extends SleepNewProtoResp.LunchSleepBean> arrayList = (List) moshiUtils.fromJson(lunchList, parameterizedTypeNewParameterizedType);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                sleepLunchBean.setList(arrayList);
            }
        }
        return sleepLunchBean;
    }

    @NotNull
    public final List<QSleepMonthBarView.SleepDataBean> querySleepMonth(@NotNull DateUtil start) {
        Intrinsics.checkNotNullParameter(start, "start");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int daysOfMonth = DateUtil.getDaysOfMonth(start.toDate());
        boolean z = true;
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        DateUtil dateUtil2 = new DateUtil(start.getZeroTime() + ((long) 86399), true);
        dateUtil2.addDay(daysOfMonth - 1);
        List<SleepTotalHistory> listQueryWeekSleepByDate = queryWeekSleepByDate(start, dateUtil2);
        int i = 0;
        for (int i2 = 0; i2 < daysOfMonth; i2++) {
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            linkedHashMap.put(y_m_d, new QSleepMonthBarView.SleepDataBean(dateUtil.getUnixTimestamp(), 0, 0, 0, 0, 0, 0.0f, 0.0f, 0.0f, 0.0f));
            dateUtil.addDay(1);
        }
        for (SleepTotalHistory sleepTotalHistory : listQueryWeekSleepByDate) {
            DateUtil dateUtil3 = new DateUtil(sleepTotalHistory.getUnixTime(), z);
            String y_m_d2 = dateUtil3.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
            DaySleepFragmentViewModel.DayStepUI dayStepUI = new DaySleepFragmentViewModel.DayStepUI(0L, 0L, y_m_d2, 0, 0, 0, 0, sleepTotalHistory.getEndTime(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), 0.0f, 0.0f);
            int todayMin = new DateUtil(sleepTotalHistory.getEndTime(), z).getTodayMin();
            HeartRateDetailRepository getInstance = HeartRateDetailRepository.INSTANCE.getGetInstance();
            String y_m_d3 = dateUtil3.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
            int value = i;
            int i3 = value;
            for (QHeartLineChartView.HeartDataBean heartDataBean : getInstance.queryHeartRateDetailByDate(y_m_d3)) {
                if (heartDataBean.getMin() <= todayMin) {
                    value += heartDataBean.getValue();
                    i3++;
                }
            }
            if (value > 0) {
                dayStepUI.setHeart(MathKt.roundToInt((value * 1.0f) / i3));
            }
            int maxValue = i;
            int i4 = maxValue;
            for (BloodOxyDetailBean bloodOxyDetailBean : BloodOxygenRepository.INSTANCE.getGetInstance().queryBloodOxygenByDateDetail(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateUtil3)) {
                if (bloodOxyDetailBean.getSeconds() <= todayMin * 60) {
                    maxValue += bloodOxyDetailBean.getMaxValue();
                    i4++;
                }
            }
            if (maxValue > 0) {
                dayStepUI.setSpo2(MathKt.roundToInt((maxValue * 1.0f) / i4));
            }
            SleepViewBean sleepViewBeanQuerySleepNewProtocol = INSTANCE.getGetInstance().querySleepNewProtocol(dateUtil3);
            if (!sleepViewBeanQuerySleepNewProtocol.getData().isEmpty()) {
                QSleepBarChart.SleepDataBean sleepDataBean = sleepViewBeanQuerySleepNewProtocol.getData().get(i);
                dayStepUI.setBedTime((((int) (sleepDataBean.getSleepEnd() - sleepDataBean.getSleepStart())) / 60) % 20);
            }
            int value2 = i;
            int i5 = value2;
            for (QHrvLineChartView.HeartDataBean heartDataBean2 : HRVRepository.INSTANCE.getGetInstance().queryHrvByDateDetailResp(dateUtil3)) {
                if (heartDataBean2.getMin() <= todayMin) {
                    value2 += heartDataBean2.getValue();
                    i5++;
                }
            }
            if (value2 > 0) {
                dayStepUI.setHrv(MathKt.roundToInt((value2 * 1.0f) / i5));
            }
            SleepDetailRepository getInstance2 = INSTANCE.getGetInstance();
            String y_m_d4 = dateUtil3.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d4, "getY_M_D(...)");
            getInstance2.updateSleepTotal(y_m_d4, dayStepUI.getBedTime(), dayStepUI.getHeart(), dayStepUI.getSpo2(), dayStepUI.getHrv());
            int totalSleep = sleepTotalHistory.getTotalSleep() / 60;
            int deepSleep = sleepTotalHistory.getDeepSleep() / 60;
            int lightSleep = sleepTotalHistory.getLightSleep() / 60;
            int awake = sleepTotalHistory.getAwake() / 60;
            int rapidSleep = sleepTotalHistory.getRapidSleep() / 60;
            if (sleepTotalHistory.getRapidSleep() > 0) {
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setSupportRem(true);
                companion.getInstance().save();
            }
            float f = totalSleep;
            QSleepMonthBarView.SleepDataBean sleepDataBean2 = new QSleepMonthBarView.SleepDataBean(sleepTotalHistory.getUnixTime(), totalSleep, deepSleep, lightSleep, awake, rapidSleep, (deepSleep * 1.0f) / f, (lightSleep * 1.0f) / f, (awake * 1.0f) / f, (rapidSleep * 1.0f) / f, dayStepUI.getBedTime(), dayStepUI.getHeart(), dayStepUI.getSpo2(), dayStepUI.getHrv());
            String y_m_d5 = new DateUtil(sleepTotalHistory.getUnixTime(), true).getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d5, "getY_M_D(...)");
            linkedHashMap.put(y_m_d5, sleepDataBean2);
            z = true;
            i = 0;
        }
        return new ArrayList(linkedHashMap.values());
    }

    @NotNull
    public final SleepViewBean querySleepNewProtocol(@NotNull DateUtil dateUtil) {
        int d;
        int d2;
        int d3;
        Iterator it;
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        SleepViewBean sleepViewBean = new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
        QcSleepNewProtocolDao qcSleepNewProtocolDao = this.sleepNewDao;
        String y_m_d = dateUtil.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        SleepNewProtocol sleepNewProtocolQueryByDate = qcSleepNewProtocolDao.queryByDate(y_m_d, UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
        XLog.i(new Gson().toJson(sleepNewProtocolQueryByDate));
        if (sleepNewProtocolQueryByDate == null) {
            return new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null);
        }
        String detail = sleepNewProtocolQueryByDate.getDetail();
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<List<SleepNewProtoResp.DetailBean>>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository$querySleepNewProtocol$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        List<SleepNewProtoResp.DetailBean> list = (List) jsonAdapterAdapter.fromJson(detail);
        ArrayList arrayList = new ArrayList();
        int d4 = 0;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            SleepNewProtoResp.DetailBean detailBean = new SleepNewProtoResp.DetailBean();
            int i = 0;
            for (SleepNewProtoResp.DetailBean detailBean2 : list) {
                int i2 = i + 1;
                if (i == 0) {
                    detailBean = detailBean2;
                }
                if (i2 >= list.size()) {
                    arrayList2.add(detailBean);
                } else if (detailBean2.getT() == ((SleepNewProtoResp.DetailBean) list.get(i2)).getT()) {
                    detailBean.setD(((SleepNewProtoResp.DetailBean) list.get(i2)).getD() + ((SleepNewProtoResp.DetailBean) list.get(i)).getD());
                } else {
                    arrayList2.add(detailBean);
                    detailBean = (SleepNewProtoResp.DetailBean) list.get(i2);
                }
                i = i2;
            }
            Iterator it2 = arrayList2.iterator();
            d = 0;
            d2 = 0;
            d3 = 0;
            int i3 = 0;
            while (it2.hasNext()) {
                int i4 = i3 + 1;
                SleepNewProtoResp.DetailBean detailBean3 = (SleepNewProtoResp.DetailBean) it2.next();
                int t = detailBean3.getT();
                if (t == 2) {
                    d += detailBean3.getD();
                } else if (t == 3) {
                    d4 += detailBean3.getD();
                } else if (t == 4) {
                    d3 += detailBean3.getD();
                } else if (t == 5) {
                    d2 += detailBean3.getD();
                }
                QSleepBarChart.SleepDataBean sleepDataBean = new QSleepBarChart.SleepDataBean();
                int t2 = detailBean3.getT();
                if (t2 == 0 || t2 == 1) {
                    sleepDataBean.setType(4);
                } else if (t2 == 2) {
                    sleepDataBean.setType(2);
                } else if (t2 == 3) {
                    sleepDataBean.setType(1);
                } else if (t2 == 4) {
                    sleepDataBean.setType(5);
                } else if (t2 == 5) {
                    sleepDataBean.setType(3);
                }
                if (i3 == 0) {
                    sleepDataBean.setSleepStart(sleepNewProtocolQueryByDate.getSt());
                    it = it2;
                    sleepDataBean.setSleepEnd(((long) sleepNewProtocolQueryByDate.getSt()) + ((long) (detailBean3.getD() * 60)));
                    arrayList.add(sleepDataBean);
                } else {
                    it = it2;
                    QSleepBarChart.SleepDataBean sleepDataBean2 = (QSleepBarChart.SleepDataBean) arrayList.get(i3 - 1);
                    sleepDataBean.setSleepStart(sleepDataBean2.getSleepEnd());
                    sleepDataBean.setSleepEnd(sleepDataBean2.getSleepEnd() + ((long) (detailBean3.getD() * 60)));
                    arrayList.add(sleepDataBean);
                }
                i3 = i4;
                it2 = it;
            }
        } else {
            d = 0;
            d2 = 0;
            d3 = 0;
        }
        int i5 = d4 * 60;
        int i6 = d * 60;
        int i7 = d2 * 60;
        int i8 = d3 * 60;
        if (i8 > 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setSupportRem(true);
            companion.getInstance().save();
        }
        sleepViewBean.setStartTime(sleepNewProtocolQueryByDate.getSt());
        sleepViewBean.setEndTime(sleepNewProtocolQueryByDate.getEt());
        sleepViewBean.setTotalSleep(i5 + i6 + i7 + i8);
        sleepViewBean.setDeepSleep(i5);
        sleepViewBean.setLightSleep(i6);
        sleepViewBean.setAwakeSleep(i7);
        sleepViewBean.setRapidSleep(i8);
        sleepViewBean.setData(arrayList);
        return sleepViewBean;
    }

    @Nullable
    public final SleepTotalHistory querySleepTotalByDate(@NotNull String dateStr) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        QcSleepTotalDao qcSleepTotalDao = this.sleepTotalDao;
        String deviceAddress = DeviceManager.getInstance().getDeviceAddress();
        Intrinsics.checkNotNullExpressionValue(deviceAddress, "getDeviceAddress(...)");
        return qcSleepTotalDao.queryTotalSleepByAddressAndDate(deviceAddress, dateStr);
    }

    @NotNull
    public final List<QSleepWeekBarView.SleepDataBean> querySleepWeek(@NotNull DateUtil start) {
        Intrinsics.checkNotNullParameter(start, "start");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = true;
        DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
        DateUtil dateUtil2 = new DateUtil(start.getZeroTime() + ((long) 86399), true);
        dateUtil2.addDay(6);
        List<SleepTotalHistory> listQueryWeekSleepByDate = queryWeekSleepByDate(start, dateUtil2);
        int i = 0;
        for (int i2 = 0; i2 < 7; i2++) {
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            linkedHashMap.put(y_m_d, new QSleepWeekBarView.SleepDataBean(dateUtil.getUnixTimestamp(), 0, 0, 0, 0, 0.0f, 0.0f, 0.0f));
            dateUtil.addDay(1);
        }
        for (SleepTotalHistory sleepTotalHistory : listQueryWeekSleepByDate) {
            DateUtil dateUtil3 = new DateUtil(sleepTotalHistory.getUnixTime(), z);
            String y_m_d2 = dateUtil3.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
            DaySleepFragmentViewModel.DayStepUI dayStepUI = new DaySleepFragmentViewModel.DayStepUI(0L, 0L, y_m_d2, 0, 0, 0, 0, sleepTotalHistory.getEndTime(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), 0.0f, 0.0f);
            int todayMin = new DateUtil(sleepTotalHistory.getEndTime(), z).getTodayMin();
            HeartRateDetailRepository getInstance = HeartRateDetailRepository.INSTANCE.getGetInstance();
            String y_m_d3 = dateUtil3.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d3, "getY_M_D(...)");
            int value = i;
            int i3 = value;
            for (QHeartLineChartView.HeartDataBean heartDataBean : getInstance.queryHeartRateDetailByDate(y_m_d3)) {
                if (heartDataBean.getMin() <= todayMin) {
                    value += heartDataBean.getValue();
                    i3++;
                }
            }
            if (value > 0) {
                dayStepUI.setHeart(MathKt.roundToInt((value * 1.0f) / i3));
            }
            int maxValue = i;
            int i4 = maxValue;
            for (BloodOxyDetailBean bloodOxyDetailBean : BloodOxygenRepository.INSTANCE.getGetInstance().queryBloodOxygenByDateDetail(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateUtil3)) {
                if (bloodOxyDetailBean.getSeconds() <= todayMin * 60) {
                    maxValue += bloodOxyDetailBean.getMaxValue();
                    i4++;
                }
            }
            if (maxValue > 0) {
                dayStepUI.setSpo2(MathKt.roundToInt((maxValue * 1.0f) / i4));
            }
            SleepViewBean sleepViewBeanQuerySleepNewProtocol = INSTANCE.getGetInstance().querySleepNewProtocol(dateUtil3);
            if (!sleepViewBeanQuerySleepNewProtocol.getData().isEmpty()) {
                QSleepBarChart.SleepDataBean sleepDataBean = sleepViewBeanQuerySleepNewProtocol.getData().get(i);
                dayStepUI.setBedTime((((int) (sleepDataBean.getSleepEnd() - sleepDataBean.getSleepStart())) / 60) % 20);
            }
            int value2 = i;
            int i5 = value2;
            for (QHrvLineChartView.HeartDataBean heartDataBean2 : HRVRepository.INSTANCE.getGetInstance().queryHrvByDateDetailResp(dateUtil3)) {
                if (heartDataBean2.getMin() <= todayMin) {
                    value2 += heartDataBean2.getValue();
                    i5++;
                }
            }
            if (value2 > 0) {
                dayStepUI.setHrv(MathKt.roundToInt((value2 * 1.0f) / i5));
            }
            SleepDetailRepository getInstance2 = INSTANCE.getGetInstance();
            String y_m_d4 = dateUtil3.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d4, "getY_M_D(...)");
            getInstance2.updateSleepTotal(y_m_d4, dayStepUI.getBedTime(), dayStepUI.getHeart(), dayStepUI.getSpo2(), dayStepUI.getHrv());
            int totalSleep = sleepTotalHistory.getTotalSleep() / 60;
            int deepSleep = sleepTotalHistory.getDeepSleep() / 60;
            int lightSleep = sleepTotalHistory.getLightSleep() / 60;
            int rapidSleep = sleepTotalHistory.getRapidSleep() / 60;
            int awake = sleepTotalHistory.getAwake() / 60;
            if (sleepTotalHistory.getRapidSleep() > 0) {
                UserConfig.Companion companion = UserConfig.INSTANCE;
                companion.getInstance().setSupportRem(true);
                companion.getInstance().save();
            }
            float f = totalSleep;
            QSleepWeekBarView.SleepDataBean sleepDataBean2 = new QSleepWeekBarView.SleepDataBean(sleepTotalHistory.getUnixTime(), totalSleep, deepSleep, lightSleep, awake, rapidSleep, (deepSleep * 1.0f) / f, (lightSleep * 1.0f) / f, (awake * 1.0f) / f, (rapidSleep * 1.0f) / f, dayStepUI.getBedTime(), dayStepUI.getHeart(), dayStepUI.getSpo2(), dayStepUI.getHrv());
            String y_m_d5 = new DateUtil(sleepTotalHistory.getUnixTime(), true).getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d5, "getY_M_D(...)");
            linkedHashMap.put(y_m_d5, sleepDataBean2);
            z = true;
            i = 0;
        }
        return new ArrayList(linkedHashMap.values());
    }

    @Nullable
    public final Object syncSleepDetail(@NotNull String str, @NotNull String str2, @NotNull final BaseDeviceResult<ReadSleepDetailsRsp> baseDeviceResult, @NotNull Continuation<? super Unit> continuation) {
        if (!BleOperateManager.getInstance().isConnected()) {
            return Unit.a;
        }
        if (UserConfig.INSTANCE.getInstance().getNewSleepProtocol()) {
            syncSleepDetail(255, baseDeviceResult);
            return Unit.a;
        }
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.flow(new C05812(str2, null)), Dispatchers.getIO()), new C05823(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository.syncSleepDetail.4
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((Map<String, Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull Map<String, Integer> map, @NotNull Continuation<? super Unit> continuation2) {
                DateUtil dateUtil = new DateUtil();
                dateUtil.addDay(-1);
                Map map2 = SleepDetailRepository.this.historyDate;
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                map2.put(y_m_d, Boxing.boxInt(1));
                SleepDetailRepository sleepDetailRepository = SleepDetailRepository.this;
                Map<String, Integer> mapSortMapByValue = MapUtils.sortMapByValue(sleepDetailRepository.historyDate);
                Intrinsics.checkNotNullExpressionValue(mapSortMapByValue, "sortMapByValue(...)");
                sleepDetailRepository.historyDate = mapSortMapByValue;
                Iterator it = SleepDetailRepository.this.historyDate.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    SleepDetailRepository.this.syncDeviceSleepDetail((String) entry.getKey(), ((Number) entry.getValue()).intValue(), baseDeviceResult);
                } else {
                    baseDeviceResult.result(0, new ReadSleepDetailsRsp());
                }
                return Unit.a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    public final void syncTodaySleepDetail(final int dayIndex, @NotNull final BaseDeviceResult<ReadSleepDetailsRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (UserConfig.INSTANCE.getInstance().getNewSleepProtocol()) {
            syncSleepDetail(0, result);
        } else {
            CommandHandle.getInstance().executeReqCmd(new ReadSleepDetailsReq(dayIndex, 0, 95), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.x4.n
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    SleepDetailRepository.syncTodaySleepDetail$lambda$0(this.a, dayIndex, result, (ReadSleepDetailsRsp) baseRspCmd);
                }
            });
        }
    }

    public final void testSleep() {
    }

    public final int updateLunchUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.sleepLunchDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }

    @Nullable
    public final Object updateSleepDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05842(null)), new C05853(null)), Dispatchers.getIO()), new C05864(null));
    }

    @Nullable
    public final Object updateSleepDetailToServerNewProtocol(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05872(null)), new C05883(null)), Dispatchers.getIO()), new C05894(null));
    }

    public final void updateSleepTotal(@NotNull String dateStr, int bedtime, int avgHeart, int spo2, int hrv) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        SleepTotalHistory sleepTotalHistoryQueryTotalSleepByAddressAndDate = this.sleepTotalDao.queryTotalSleepByAddressAndDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr);
        if (sleepTotalHistoryQueryTotalSleepByAddressAndDate != null) {
            if (bedtime > 0) {
                sleepTotalHistoryQueryTotalSleepByAddressAndDate.setBedtime(bedtime);
            }
            if (avgHeart > 0) {
                sleepTotalHistoryQueryTotalSleepByAddressAndDate.setAvgHeart(avgHeart);
            }
            if (spo2 > 0) {
                sleepTotalHistoryQueryTotalSleepByAddressAndDate.setAvgBloodOxygen(spo2);
            }
            if (hrv > 0) {
                sleepTotalHistoryQueryTotalSleepByAddressAndDate.setAvgHrv(hrv);
            }
            this.sleepTotalDao.insert(sleepTotalHistoryQueryTotalSleepByAddressAndDate);
        }
    }

    public final int updateUploadStatus(@NotNull String dateStr, boolean isUpload, int uploadServerUnixTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        return this.sleepNewDao.updateUploadStatus(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateStr, isUpload, uploadServerUnixTime);
    }

    private final void syncSleepDetail(int offset, BaseDeviceResult<ReadSleepDetailsRsp> result) {
        LargeDataHandler.getInstance().syncSleepList(offset, new ILargeDataSleepResponse() { // from class: com.realsil.sdk.bbpro.x4.o
            @Override // com.oudmon.ble.base.communication.ILargeDataSleepResponse
            public final void sleepData(SleepNewProtoResp sleepNewProtoResp) {
                SleepDetailRepository.syncSleepDetail$lambda$1(this.a, sleepNewProtoResp);
            }
        }, new ILargeDataSleepResponse() { // from class: com.realsil.sdk.bbpro.x4.p
            @Override // com.oudmon.ble.base.communication.ILargeDataSleepResponse
            public final void sleepData(SleepNewProtoResp sleepNewProtoResp) {
                SleepDetailRepository.syncSleepDetail$lambda$2(this.a, sleepNewProtoResp);
            }
        });
        result.result(0, new ReadSleepDetailsRsp());
    }
}
