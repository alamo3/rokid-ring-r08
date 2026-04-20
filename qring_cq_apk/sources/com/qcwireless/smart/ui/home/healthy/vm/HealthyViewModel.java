package com.qcwireless.smart.ui.home.healthy.vm;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.location.LocationConst;
import com.batoulapps.adhan2.CalculationMethod;
import com.batoulapps.adhan2.CalculationParameters;
import com.batoulapps.adhan2.Coordinates;
import com.batoulapps.adhan2.Madhab;
import com.batoulapps.adhan2.PrayerTimes;
import com.batoulapps.adhan2.data.DateComponents;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.elvishew.xlog.Logger;
import com.elvishew.xlog.XLog;
import com.google.android.gms.location.DeviceOrientationRequest;
import com.google.gson.Gson;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.ble.base.bluetooth.DeviceManager;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.bigData.bean.IntervalHeartRateEntity;
import com.oudmon.ble.base.communication.bigData.bean.ManualHeartRate;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.file.SimpleCallback;
import com.oudmon.ble.base.communication.req.MuslimRemindReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.HRVRsp;
import com.oudmon.ble.base.communication.rsp.MuslimRemindRsp;
import com.oudmon.ble.base.communication.rsp.MuslimRsp;
import com.oudmon.ble.base.communication.rsp.PressureRsp;
import com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp;
import com.oudmon.ble.base.communication.rsp.ReadDetailSportDataRsp;
import com.oudmon.ble.base.communication.rsp.ReadHeartRateRsp;
import com.oudmon.ble.base.communication.rsp.ReadSleepDetailsRsp;
import com.oudmon.ble.base.communication.rsp.TodaySportDataRsp;
import com.oudmon.ble.base.communication.sport.SportPlusEntity;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.base.event.DataSyncEvent;
import com.qcwireless.smart.base.event.DeviceSyncTodayStepsAndDetailEvent;
import com.qcwireless.smart.base.event.LoginSuccessEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.TodayDataSyncEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.PreUtil;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionList;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionSupport;
import com.qcwireless.smart.ui.base.bean.device.OneKeySupport;
import com.qcwireless.smart.ui.base.bean.event.HealthItemRefreshEvent;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.device.DeviceSupportRepository;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.repository.entity.WorshipTimeEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimV2Repository;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceRepository;
import com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState;
import com.qcwireless.smart.ui.base.util.NotificationUtils;
import com.qcwireless.smart.ui.base.view.StepDataBean;
import com.qcwireless.smart.ui.friends.model.LoverSpaceModel;
import com.qcwireless.smart.ui.friends.vm.FriendsRepository;
import com.qcwireless.smart.ui.friends.vm.LoverRepository;
import com.qcwireless.smart.ui.home.drag.helper.ItemEntity;
import com.qcwireless.smart.ui.home.healthy.sync.SyncStatus;
import com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel;
import com.qcwireless.smart.ui.home.muslim.bean.TimerCmdBean;
import com.qcwireless.smart.ui.mine.thirdSync.googlefit.GoogleFitSync;
import com.squareup.moshi.JsonAdapter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.datetime.Instant;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bB\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 å\u00012\u00020\u0001:\næ\u0001ç\u0001è\u0001é\u0001ê\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020&H\u0002¢\u0006\u0004\b*\u0010(J\u000f\u0010+\u001a\u00020&H\u0002¢\u0006\u0004\b+\u0010(J\u000f\u0010,\u001a\u00020&H\u0002¢\u0006\u0004\b,\u0010(J\u000f\u0010-\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010(J\u000f\u0010.\u001a\u00020&H\u0002¢\u0006\u0004\b.\u0010(J\u000f\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b/\u0010(J\u000f\u00100\u001a\u00020&H\u0002¢\u0006\u0004\b0\u0010(J\u000f\u00101\u001a\u00020&H\u0002¢\u0006\u0004\b1\u0010(J\u000f\u00102\u001a\u00020&H\u0002¢\u0006\u0004\b2\u0010(J\u000f\u00103\u001a\u00020&H\u0002¢\u0006\u0004\b3\u0010(J\u000f\u00104\u001a\u00020&H\u0002¢\u0006\u0004\b4\u0010(J\u000f\u00105\u001a\u00020&H\u0002¢\u0006\u0004\b5\u0010(J\u0017\u00108\u001a\u00020&2\u0006\u00107\u001a\u000206H\u0002¢\u0006\u0004\b8\u00109J\r\u0010:\u001a\u00020&¢\u0006\u0004\b:\u0010(J\r\u0010;\u001a\u00020&¢\u0006\u0004\b;\u0010(J\u001d\u0010?\u001a\u00020&2\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<¢\u0006\u0004\b?\u0010@J\u0015\u0010C\u001a\u00020&2\u0006\u0010B\u001a\u00020A¢\u0006\u0004\bC\u0010DJ\u001d\u0010G\u001a\u00020&2\u0006\u0010E\u001a\u00020A2\u0006\u0010F\u001a\u00020A¢\u0006\u0004\bG\u0010HJ!\u0010L\u001a\u000e\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020A0K2\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020&¢\u0006\u0004\bN\u0010(J\r\u0010O\u001a\u00020&¢\u0006\u0004\bO\u0010(J\r\u0010P\u001a\u00020&¢\u0006\u0004\bP\u0010(J\r\u0010Q\u001a\u00020&¢\u0006\u0004\bQ\u0010(J\r\u0010R\u001a\u00020&¢\u0006\u0004\bR\u0010(J\u001b\u0010V\u001a\u00020&2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020&¢\u0006\u0004\bX\u0010(J\r\u0010Y\u001a\u00020&¢\u0006\u0004\bY\u0010(J\r\u0010Z\u001a\u00020&¢\u0006\u0004\bZ\u0010(J\r\u0010[\u001a\u00020&¢\u0006\u0004\b[\u0010(J\u0015\u0010^\u001a\u00020&2\u0006\u0010]\u001a\u00020\\¢\u0006\u0004\b^\u0010_J\r\u0010`\u001a\u00020&¢\u0006\u0004\b`\u0010(J\r\u0010a\u001a\u00020&¢\u0006\u0004\ba\u0010(J\r\u0010b\u001a\u00020&¢\u0006\u0004\bb\u0010(J\r\u0010c\u001a\u00020&¢\u0006\u0004\bc\u0010(J\r\u0010d\u001a\u00020&¢\u0006\u0004\bd\u0010(J\r\u0010e\u001a\u00020&¢\u0006\u0004\be\u0010(J\r\u0010f\u001a\u00020&¢\u0006\u0004\bf\u0010(J\r\u0010g\u001a\u00020&¢\u0006\u0004\bg\u0010(J\u0015\u0010i\u001a\u00020&2\u0006\u0010h\u001a\u000206¢\u0006\u0004\bi\u00109J\r\u0010j\u001a\u00020&¢\u0006\u0004\bj\u0010(J\r\u0010k\u001a\u00020&¢\u0006\u0004\bk\u0010(J\r\u0010l\u001a\u00020&¢\u0006\u0004\bl\u0010(J\u0015\u0010n\u001a\u00020&2\u0006\u0010m\u001a\u00020A¢\u0006\u0004\bn\u0010DJ\u0015\u0010o\u001a\u00020&2\u0006\u0010m\u001a\u00020A¢\u0006\u0004\bo\u0010DJ\r\u0010p\u001a\u00020&¢\u0006\u0004\bp\u0010(J\r\u0010q\u001a\u00020&¢\u0006\u0004\bq\u0010(J\r\u0010r\u001a\u00020&¢\u0006\u0004\br\u0010(J\r\u0010s\u001a\u00020&¢\u0006\u0004\bs\u0010(J\r\u0010t\u001a\u00020&¢\u0006\u0004\bt\u0010(J\r\u0010u\u001a\u00020&¢\u0006\u0004\bu\u0010(J\r\u0010v\u001a\u00020&¢\u0006\u0004\bv\u0010(J\u0015\u0010x\u001a\u00020&2\u0006\u0010w\u001a\u00020A¢\u0006\u0004\bx\u0010DJ\r\u0010y\u001a\u00020&¢\u0006\u0004\by\u0010(J\u0015\u0010{\u001a\u00020&2\u0006\u0010z\u001a\u000206¢\u0006\u0004\b{\u00109J\r\u0010|\u001a\u00020&¢\u0006\u0004\b|\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010~R\u0015\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u007f\u0010\u0080\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R1\u0010§\u0001\u001a\n\u0012\u0005\u0012\u00030 \u00010\u009f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R\u001f\u0010¬\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001c\u0010°\u0001\u001a\u00070\u00ad\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b®\u0001\u0010¯\u0001R\u001c\u0010´\u0001\u001a\u00070±\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R0\u0010¸\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002060µ\u0001j\t\u0012\u0004\u0012\u000206`¶\u00010¨\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010«\u0001R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010À\u0001\u001a\u00070½\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R3\u0010Ç\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Á\u00010¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÂ\u0001\u0010«\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R8\u0010Ì\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030Á\u00010È\u00010¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÉ\u0001\u0010«\u0001\u001a\u0006\bÊ\u0001\u0010Ä\u0001\"\u0006\bË\u0001\u0010Æ\u0001R0\u0010Ð\u0001\u001a\t\u0012\u0004\u0012\u00020\\0¨\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÍ\u0001\u0010«\u0001\u001a\u0006\bÎ\u0001\u0010Ä\u0001\"\u0006\bÏ\u0001\u0010Æ\u0001R\u0018\u0010Ô\u0001\u001a\u00030Ñ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÒ\u0001\u0010Ó\u0001R\u0018\u0010=\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0018\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÖ\u0001\u0010Ö\u0001R$\u0010Ú\u0001\u001a\n\u0012\u0005\u0012\u00030×\u00010\u009f\u00018\u0006¢\u0006\u0010\n\u0006\bØ\u0001\u0010¢\u0001\u001a\u0006\bÙ\u0001\u0010¤\u0001R\u001e\u0010Þ\u0001\u001a\t\u0012\u0004\u0012\u00020A0Û\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010Ý\u0001R\u001c\u0010â\u0001\u001a\n\u0012\u0005\u0012\u00030©\u00010ß\u00018F¢\u0006\b\u001a\u0006\bà\u0001\u0010á\u0001R-\u0010ä\u0001\u001a\u001b\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002060µ\u0001j\t\u0012\u0004\u0012\u000206`¶\u00010ß\u00018F¢\u0006\b\u001a\u0006\bã\u0001\u0010á\u0001¨\u0006ë\u0001"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "healthyRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "stepDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "sleepDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "heartDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "sportPlusRepository", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "watchFaceRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "bloodPressureRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "bloodOxygenRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "temperatureRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "bloodSugarRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "pressureRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "hrvRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "muslimRepository", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "muslimV2Repository", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "friendsRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "loverRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;)V", "", "syncTodayStep", "()V", "syncTodayStepTotal", "syncHistoryData", "syncHistoryStepDetail", "syncHistorySleepDetail", "syncHistoryPressure", "syncHistoryHeartDetail", "syncBloodPressure", "syncBloodOxygen", "syncBloodSugar", "syncManualHeart", "syncTemperatureAuto", "syncTemperatureSingleCheck", "getWatchDismissFile", "", "hardwareVersion", "getWatchFaceFromService", "(Ljava/lang/String;)V", "refreshMuslimCardSort", "queryWorshipTimeDelayAndRemind", "", "latitude", "longitude", "calculateWorshipTime", "(DD)V", "", "tempIndex", "readTimerFromCmd", "(I)V", "algorithmIndex", "arsAlgorithmIndex", "realCalculateWorshipTime", "(II)V", "", LocationConst.HDYawConst.KEY_HD_YAW_TIMESTAMP, "Lkotlin/Pair;", "timeMillisecondsToHourAndMinute", "(J)Lkotlin/Pair;", "insertOrReplaceDevice", "syncWatchData", "syncTodayStepNotification", "syncTodayStepDetail", "syncMuslimToday", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "Lcom/oudmon/ble/base/communication/rsp/MuslimRsp;", "result", "syncMuslimTodayOnly", "(Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "syncMuslimHistory", "syncTodaySleepDetail", "syncTodayHeartRateDetail", "syncFriendsDataToServer", "", "isUpdate", "resetHealthDataUpdateStateEvent", "(Z)V", "syncTodayHeartRateDetailAfter", "initSupportFunction", "syncTodaySportPlusDetail", "syncTodayPressure", "syncTodayHrvSingle", "syncTodayPressureSingle", "syncTodayHrv", "syncHistoryHrv", "friendId", "reminderOfLover", "getLoverSpaceInfo", "syncTodayHeartSingleData", "syncBpSingle", "offset", "syncTodaySpo2Single", "syncTodayBloodSugar", "syncTodayStepDetailSingle", "syncTodayTemperatureSingle", "syncTodaySportPlusDetailSingle", "queryHealthData", "queryInitHealthData", "queryNotificationHealthData", "queryStepAndDetail", "index", "getWorshipTimeStatue", "getAllWorshipTime", "version", "checkWatchFaceDownload", "getTokenNotLogin", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/HealthyRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "c", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "d", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "e", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "f", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceRepository;", "g", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "h", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "i", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "j", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "k", "Lcom/qcwireless/smart/ui/base/repository/healthy/PressureRepository;", "l", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "m", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "n", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimV2Repository;", "o", "Lcom/qcwireless/smart/ui/friends/vm/FriendsRepository;", "p", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "q", "Lcom/qcwireless/smart/ui/friends/vm/LoverRepository;", "", "Lcom/chad/library/adapter/base/entity/MultiItemEntity;", "r", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "setItemList", "(Ljava/util/List;)V", "itemList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$HealthUI;", "s", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$Callback;", "t", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$Callback;", "callback", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$DetailBarStatus;", "u", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$DetailBarStatus;", "detailBarRunnable", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "v", "_fileDismissStatue", "Lcom/qcwireless/smart/ui/base/bean/device/OneKeySupport;", "w", "Lcom/qcwireless/smart/ui/base/bean/device/OneKeySupport;", "support", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$MyRunnable;", "x", "Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$MyRunnable;", "myRunnable", "Lcom/qcwireless/smart/ui/base/repository/entity/WorshipTimeEntity;", "y", "getWorshipTimeStatusLD", "()Landroidx/lifecycle/MutableLiveData;", "setWorshipTimeStatusLD", "(Landroidx/lifecycle/MutableLiveData;)V", "worshipTimeStatusLD", "", "z", "getAllWorshipTimesLD", "setAllWorshipTimesLD", "allWorshipTimesLD", "A", "getWorshipTimeCalculateSuccessLD", "setWorshipTimeCalculateSuccessLD", "worshipTimeCalculateSuccessLD", "Landroid/os/Handler;", "B", "Landroid/os/Handler;", "handler", "C", "D", "Lcom/qcwireless/smart/ui/home/muslim/bean/TimerCmdBean;", "E", "getTimerCmdList", "timerCmdList", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "F", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "readTimerQueue", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getFileDismissStatue", "fileDismissStatue", "G", "Callback", "Companion", "DetailBarStatus", "HealthUI", "MyRunnable", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHealthyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,1915:1\n99#2:1916\n99#2:1919\n99#2:1922\n33#3:1917\n85#3:1918\n33#3:1920\n85#3:1921\n33#3:1923\n85#3:1924\n*S KotlinDebug\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel\n*L\n1195#1:1916\n1223#1:1919\n1530#1:1922\n1195#1:1917\n1195#1:1918\n1223#1:1920\n1223#1:1921\n1530#1:1923\n1530#1:1924\n*E\n"})
public final class HealthyViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public MutableLiveData worshipTimeCalculateSuccessLD;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Handler handler;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public double latitude;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public double longitude;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final List timerCmdList;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final ConcurrentLinkedQueue readTimerQueue;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HealthyRepository healthyRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final StepDetailRepository stepDetailRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final SleepDetailRepository sleepDetailRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final HeartRateDetailRepository heartDetailRepository;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SportPlusRepository sportPlusRepository;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final WatchFaceRepository watchFaceRepository;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final BloodPressureRepository bloodPressureRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final BloodOxygenRepository bloodOxygenRepository;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final TemperatureRepository temperatureRepository;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final BloodSugarRepository bloodSugarRepository;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final PressureRepository pressureRepository;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final HRVRepository hrvRepository;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final MuslimRepository muslimRepository;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final MuslimV2Repository muslimV2Repository;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final FriendsRepository friendsRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final LoverRepository loverRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public List itemList;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Callback callback;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final DetailBarStatus detailBarRunnable;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final MutableLiveData _fileDismissStatue;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public OneKeySupport support;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final MyRunnable myRunnable;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public MutableLiveData worshipTimeStatusLD;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public MutableLiveData allWorshipTimesLD;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0016\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bH\u0016¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$Callback;", "Lcom/oudmon/ble/base/communication/file/SimpleCallback;", "(Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;)V", "onFileNames", "", "fileNames", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Callback extends SimpleCallback {
        public Callback() {
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onFileNames(@NotNull ArrayList<String> fileNames) {
            Intrinsics.checkNotNullParameter(fileNames, "fileNames");
            XLog.i(new Gson().toJson(fileNames));
            HealthyViewModel.this.handler.removeMessages(1);
            if (!fileNames.isEmpty()) {
                HealthyViewModel healthyViewModel = HealthyViewModel.this;
                healthyViewModel.launchOnUI(new HealthyViewModel$Callback$onFileNames$1(healthyViewModel, fileNames, null));
                return;
            }
            FileHandle.getInstance().removeCallback(HealthyViewModel.this.callback);
            HealthyViewModel.this.syncTodayStep();
            XLog.i("开始同步步数详情2");
            HealthyViewModel.this.syncTodayStepDetail();
            HealthyViewModel.this.handler.sendEmptyMessageDelayed(2, 2000L);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$DetailBarStatus;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class DetailBarStatus implements Runnable {
        public DetailBarStatus() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HealthyViewModel.this.queryHealthData();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B'\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0002\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\"\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\r\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\u0011¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$HealthUI;", "", "<init>", "()V", "", "errorCode", "Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "total", "", "Lcom/qcwireless/smart/ui/base/view/StepDataBean;", "stepHourData", "(ILcom/qcwireless/smart/ui/base/repository/entity/StepTotal;Ljava/util/List;)V", "a", "I", "getErrorCode", "()I", "setErrorCode", "(I)V", "b", "Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "getTotalSteps", "()Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;", "setTotalSteps", "(Lcom/qcwireless/smart/ui/base/repository/entity/StepTotal;)V", "totalSteps", "c", "Ljava/util/List;", "getStepHourData", "()Ljava/util/List;", "setStepHourData", "(Ljava/util/List;)V", "d", "getRefreshType", "setRefreshType", "refreshType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class HealthUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public int errorCode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public StepTotal totalSteps;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public List stepHourData;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int refreshType;

        public HealthUI() {
        }

        public final int getErrorCode() {
            return this.errorCode;
        }

        public final int getRefreshType() {
            return this.refreshType;
        }

        @Nullable
        public final List<StepDataBean> getStepHourData() {
            return this.stepHourData;
        }

        @Nullable
        public final StepTotal getTotalSteps() {
            return this.totalSteps;
        }

        public final void setErrorCode(int i) {
            this.errorCode = i;
        }

        public final void setRefreshType(int i) {
            this.refreshType = i;
        }

        public final void setStepHourData(@Nullable List<? extends StepDataBean> list) {
            this.stepHourData = list;
        }

        public final void setTotalSteps(@Nullable StepTotal stepTotal) {
            this.totalSteps = stepTotal;
        }

        public HealthUI(int i, @NotNull StepTotal total, @NotNull List<? extends StepDataBean> stepHourData) {
            Intrinsics.checkNotNullParameter(total, "total");
            Intrinsics.checkNotNullParameter(stepHourData, "stepHourData");
            this.errorCode = i;
            this.totalSteps = total;
            this.stepHourData = stepHourData;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$MyRunnable;", "Ljava/lang/Runnable;", "(Lcom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel;)V", "run", "", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyRunnable implements Runnable {
        public MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SyncStatus.INSTANCE.getGetInstance().setSync(false);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$calculateWorshipTime$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$calculateWorshipTime$1", f = "HealthyViewModel.kt", i = {}, l = {400}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$calculateWorshipTime$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$calculateWorshipTime$1$1", f = "HealthyViewModel.kt", i = {}, l = {400}, m = "invokeSuspend", n = {}, s = {})
        public static final class C02891 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
            int label;
            final /* synthetic */ HealthyViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02891(HealthyViewModel healthyViewModel, Continuation<? super C02891> continuation) {
                super(2, continuation);
                this.this$0 = healthyViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C02891(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuslimV2Repository muslimV2Repository = this.this$0.muslimV2Repository;
                    this.label = 1;
                    obj = muslimV2Repository.deleteAllWorshipTime(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Integer> continuation) {
                return ((C02891) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HealthyViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new C02891(HealthyViewModel.this, null), 3, null);
                this.label = 1;
                if (deferredAsync$default.await(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HealthyViewModel.this.readTimerQueue.clear();
            HealthyViewModel.this.getTimerCmdList().clear();
            for (int i2 = 0; i2 < 6; i2++) {
                HealthyViewModel.this.readTimerQueue.add(Boxing.boxInt(i2));
            }
            Integer num = (Integer) HealthyViewModel.this.readTimerQueue.poll();
            if (num != null) {
                HealthyViewModel.this.readTimerFromCmd(num.intValue());
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1", f = "HealthyViewModel.kt", i = {}, l = {1796, 1796}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $version;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09261(String str, Continuation<? super C09261> continuation) {
            super(2, continuation);
            this.$version = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09261(this.$version, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WatchFaceRepository watchFaceRepository = HealthyViewModel.this.watchFaceRepository;
                String str = this.$version;
                this.label = 1;
                obj = watchFaceRepository.getWatchFaceServiceVersion(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            C02901 c02901 = new C02901(HealthyViewModel.this);
            this.label = 2;
            if (((Flow) obj).collect(c02901, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09261) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;", "", "emit", "(Lcom/qcwireless/smart/ui/base/repository/watchface/WatchFaceState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C02901<T> implements FlowCollector {
            public final /* synthetic */ HealthyViewModel a;

            public C02901(HealthyViewModel healthyViewModel) {
                this.a = healthyViewModel;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState<java.lang.String> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1
                    if (r0 == 0) goto L13
                    r0 = r9
                    com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1 r0 = (com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1 r0 = new com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$emit$1
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.result
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L3e
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L95
                L2c:
                    java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                    java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                    r8.<init>(r9)
                    throw r8
                L34:
                    int r8 = r0.I$0
                    java.lang.Object r2 = r0.L$0
                    com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1 r2 = (com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.C09261.C02901) r2
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L80
                L3e:
                    kotlin.ResultKt.throwOnFailure(r9)
                    int r9 = r8.getRetCode()
                    if (r9 != 0) goto L98
                    java.lang.Object r8 = r8.isSuccess()
                    java.lang.String r8 = java.lang.String.valueOf(r8)
                    int r8 = java.lang.Integer.parseInt(r8)
                    com.qcwireless.smart.base.pref.UserConfig$Companion r9 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE
                    com.qcwireless.smart.base.pref.UserConfig r2 = r9.getInstance()
                    long r5 = (long) r8
                    r2.setWatchFaceMarketVersion(r5)
                    com.qcwireless.smart.base.pref.UserConfig r2 = r9.getInstance()
                    r2.save()
                    com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel r2 = r7.a
                    com.qcwireless.smart.ui.base.repository.healthy.HealthyRepository r2 = com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.access$getHealthyRepository$p(r2)
                    com.qcwireless.smart.base.pref.UserConfig r9 = r9.getInstance()
                    java.lang.String r9 = r9.getDeviceAddressNoClear()
                    r0.L$0 = r7
                    r0.I$0 = r8
                    r0.label = r4
                    java.lang.Object r9 = r2.getLocalWatchFaceVersion(r9, r0)
                    if (r9 != r1) goto L7f
                    return r1
                L7f:
                    r2 = r7
                L80:
                    kotlinx.coroutines.flow.Flow r9 = (kotlinx.coroutines.flow.Flow) r9
                    com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$1 r4 = new com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$checkWatchFaceDownload$1$1$1
                    com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel r2 = r2.a
                    r4.<init>()
                    r8 = 0
                    r0.L$0 = r8
                    r0.label = r3
                    java.lang.Object r8 = r9.collect(r4, r0)
                    if (r8 != r1) goto L95
                    return r1
                L95:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                L98:
                    kotlin.Unit r8 = kotlin.Unit.a
                    return r8
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.C09261.C02901.emit(com.qcwireless.smart.ui.base.repository.watchface.WatchFaceState, kotlin.coroutines.Continuation):java.lang.Object");
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((WatchFaceState<String>) obj, (Continuation<? super Unit>) continuation);
            }
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getAllWorshipTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getAllWorshipTime$1", f = "HealthyViewModel.kt", i = {}, l = {1788}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09271 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C09271(Continuation<? super C09271> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09271 c09271 = HealthyViewModel.this.new C09271(continuation);
            c09271.L$0 = obj;
            return c09271;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new HealthyViewModel$getAllWorshipTime$1$list$1(HealthyViewModel.this, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HealthyViewModel.this.getAllWorshipTimesLD().postValue((List) obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09271) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getLoverSpaceInfo$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getLoverSpaceInfo$1", f = "HealthyViewModel.kt", i = {}, l = {1514, 1514}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09281(Continuation<? super C09281> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09281(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = HealthyViewModel.this.loverRepository;
                this.label = 1;
                obj = loverRepository.loverSpace(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final HealthyViewModel healthyViewModel = HealthyViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.getLoverSpaceInfo.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<LoverSpaceModel>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<LoverSpaceModel> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        if (netState.isSuccess() != null) {
                            healthyViewModel.reminderOfLover(netState.isSuccess().getUid());
                        }
                    } else if (netState.getRetCode() == 10404) {
                        XLog.i("没有情侣");
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09281) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getTokenNotLogin$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getTokenNotLogin$1", f = "HealthyViewModel.kt", i = {}, l = {1841, 1841}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09291 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09291(Continuation<? super C09291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09291(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HealthyRepository healthyRepository = HealthyViewModel.this.healthyRepository;
                this.label = 1;
                obj = healthyRepository.getTokenNotLogin(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            C02931 c02931 = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.getTokenNotLogin.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    UserConfig.INSTANCE.getInstance().setUserToken(String.valueOf(netState.isSuccess()));
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c02931, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09291) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getWorshipTimeStatue$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$getWorshipTimeStatue$1", f = "HealthyViewModel.kt", i = {}, l = {1781}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $index;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09301(int i, Continuation<? super C09301> continuation) {
            super(2, continuation);
            this.$index = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09301 c09301 = HealthyViewModel.this.new C09301(this.$index, continuation);
            c09301.L$0 = obj;
            return c09301;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new HealthyViewModel$getWorshipTimeStatue$1$list$1(HealthyViewModel.this, null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HealthyViewModel.this.getWorshipTimeStatusLD().postValue(CollectionsKt.getOrNull((List) obj, this.$index));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09301) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$insertOrReplaceDevice$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$insertOrReplaceDevice$1", f = "HealthyViewModel.kt", i = {0, 0}, l = {679, 684}, m = "invokeSuspend", n = {"$this$launch", "device"}, s = {"L$0", "L$1"})
    public static final class C09311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public C09311(Continuation<? super C09311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09311 c09311 = HealthyViewModel.this.new C09311(continuation);
            c09311.L$0 = obj;
            return c09311;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object objAwait;
            CoroutineScope coroutineScope;
            QcDeviceEntity qcDeviceEntity;
            Object objAwait2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getDeviceAddress().length() <= 0) {
                    XLog.i("设备mac地址不能为空");
                    return Unit.a;
                }
                QcDeviceEntity qcDeviceEntity2 = new QcDeviceEntity(companion.getInstance().getDeviceAddress(), companion.getInstance().getDeviceName(), companion.getInstance().getFmVersion(), null, null, 0, System.currentTimeMillis(), 56, null);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope2, null, null, new HealthyViewModel$insertOrReplaceDevice$1$oldDevice$1(HealthyViewModel.this, null), 3, null);
                this.L$0 = coroutineScope2;
                this.L$1 = qcDeviceEntity2;
                this.label = 1;
                objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
                coroutineScope = coroutineScope2;
                qcDeviceEntity = qcDeviceEntity2;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    objAwait2 = obj;
                    XLog.i("设备插入结果：" + ((Number) objAwait2).longValue());
                    return Unit.a;
                }
                qcDeviceEntity = (QcDeviceEntity) this.L$1;
                CoroutineScope coroutineScope3 = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
                coroutineScope = coroutineScope3;
                objAwait = obj;
            }
            QcDeviceEntity qcDeviceEntity3 = (QcDeviceEntity) objAwait;
            if (qcDeviceEntity3 != null) {
                qcDeviceEntity.setImgUrl(qcDeviceEntity3.getImgUrl());
                qcDeviceEntity.setImgLocalUrl(qcDeviceEntity3.getImgLocalUrl());
            }
            Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new HealthyViewModel$insertOrReplaceDevice$1$ret$1(HealthyViewModel.this, qcDeviceEntity, null), 3, null);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            objAwait2 = deferredAsync$default2.await(this);
            if (objAwait2 == coroutine_suspended) {
                return coroutine_suspended;
            }
            XLog.i("设备插入结果：" + ((Number) objAwait2).longValue());
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09311) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$queryWorshipTimeDelayAndRemind$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$queryWorshipTimeDelayAndRemind$1", f = "HealthyViewModel.kt", i = {}, l = {336}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C09361(Continuation<? super C09361> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09361 c09361 = new C09361(continuation);
            c09361.L$0 = obj;
            return c09361;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new HealthyViewModel$queryWorshipTimeDelayAndRemind$1$allTimes$1(null), 3, null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            if (!list.isEmpty()) {
                Calendar calendar = Calendar.getInstance();
                int i2 = (calendar.get(11) * 60) + calendar.get(12);
                Iterator it = list.iterator();
                int i3 = -1;
                while (it.hasNext()) {
                    i3++;
                    if (i2 < ((WorshipTimeEntity) it.next()).getWorshipTime()) {
                        break;
                    }
                }
                if (i3 != -1) {
                    if (i3 >= list.size()) {
                        i3 = 0;
                    }
                    WorshipTimeEntity worshipTimeEntity = (WorshipTimeEntity) CollectionsKt.getOrNull(list, i3);
                    if (worshipTimeEntity != null && worshipTimeEntity.getAdvanceTime() != 100) {
                        worshipTimeEntity.getAdvanceTime();
                        worshipTimeEntity.getWorshipTime();
                    }
                }
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09361) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$readTimerFromCmd$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$readTimerFromCmd$1", f = "HealthyViewModel.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09371 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $tempIndex;
        int label;
        final /* synthetic */ HealthyViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09371(int i, HealthyViewModel healthyViewModel, Continuation<? super C09371> continuation) {
            super(2, continuation);
            this.$tempIndex = i;
            this.this$0 = healthyViewModel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(final HealthyViewModel healthyViewModel, MuslimRemindRsp muslimRemindRsp) {
            XLog.i("开关状态：" + muslimRemindRsp.getTimerIndex() + "," + muslimRemindRsp.getTimerEnable());
            healthyViewModel.getTimerCmdList().add(new TimerCmdBean(muslimRemindRsp.getTimerEnable() != 0, muslimRemindRsp.getOffsetTime(), muslimRemindRsp.getAdvanceTime()));
            if (healthyViewModel.readTimerQueue.isEmpty()) {
                CommandHandle.getInstance().executeReqCmd(new MuslimRemindReq(), new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.healthy.vm.a
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        HealthyViewModel.C09371.invokeSuspend$lambda$2$lambda$1(healthyViewModel, (MuslimRemindRsp) baseRspCmd);
                    }
                });
                return;
            }
            Integer num = (Integer) healthyViewModel.readTimerQueue.poll();
            if (num != null) {
                healthyViewModel.readTimerFromCmd(num.intValue());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2$lambda$1(HealthyViewModel healthyViewModel, MuslimRemindRsp muslimRemindRsp) {
            healthyViewModel.realCalculateWorshipTime(muslimRemindRsp.getAlgorithmIndex(), muslimRemindRsp.getAsrAlgorithmIndex());
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C09371(this.$tempIndex, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(200L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CommandHandle commandHandle = CommandHandle.getInstance();
            MuslimRemindReq muslimRemindReq = new MuslimRemindReq(true, this.$tempIndex);
            final HealthyViewModel healthyViewModel = this.this$0;
            commandHandle.executeReqCmd(muslimRemindReq, new ICommandResponse() { // from class: com.qcwireless.smart.ui.home.healthy.vm.b
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    HealthyViewModel.C09371.invokeSuspend$lambda$2(healthyViewModel, (MuslimRemindRsp) baseRspCmd);
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09371) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$realCalculateWorshipTime$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$realCalculateWorshipTime$1", f = "HealthyViewModel.kt", i = {0, 0, 1, 2, 2, 2}, l = {628, 630, 634}, m = "invokeSuspend", n = {"$this$launch", "listTime", "listTime", "timer", "index$iv", "index"}, s = {"L$0", "L$1", "L$0", "L$1", "I$0", "I$1"})
    @SourceDebugExtension({"SMAP\nHealthyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$realCalculateWorshipTime$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1915:1\n1872#2,3:1916\n*S KotlinDebug\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$realCalculateWorshipTime$1\n*L\n633#1:1916,3\n*E\n"})
    public static final class C09381 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Instant $asr;
        final /* synthetic */ Instant $dhuhr;
        final /* synthetic */ Instant $fajr;
        final /* synthetic */ SimpleDateFormat $formatter;
        final /* synthetic */ Instant $isha;
        final /* synthetic */ Instant $maghrib;
        final /* synthetic */ Instant $sunrise;
        final /* synthetic */ DateUtil $today;
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$realCalculateWorshipTime$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$realCalculateWorshipTime$1$1", f = "HealthyViewModel.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
        public static final class C02941 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
            int label;

            public C02941(Continuation<? super C02941> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C02941(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuslimV2Repository getInstance = MuslimV2Repository.INSTANCE.getGetInstance();
                    this.label = 1;
                    obj = getInstance.deleteAllWorshipTime(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return obj;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Integer> continuation) {
                return ((C02941) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$realCalculateWorshipTime$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$realCalculateWorshipTime$1$2", f = "HealthyViewModel.kt", i = {}, l = {630}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<WorshipTimeEntity> $listTime;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(List<WorshipTimeEntity> list, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$listTime = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$listTime, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    MuslimV2Repository getInstance = MuslimV2Repository.INSTANCE.getGetInstance();
                    List<WorshipTimeEntity> list = this.$listTime;
                    this.label = 1;
                    if (getInstance.insertWorshipList(list, this) == coroutine_suspended) {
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09381(Instant instant, DateUtil dateUtil, SimpleDateFormat simpleDateFormat, Instant instant2, Instant instant3, Instant instant4, Instant instant5, Instant instant6, Continuation<? super C09381> continuation) {
            super(2, continuation);
            this.$fajr = instant;
            this.$today = dateUtil;
            this.$formatter = simpleDateFormat;
            this.$sunrise = instant2;
            this.$dhuhr = instant3;
            this.$asr = instant4;
            this.$maghrib = instant5;
            this.$isha = instant6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09381 c09381 = HealthyViewModel.this.new C09381(this.$fajr, this.$today, this.$formatter, this.$sunrise, this.$dhuhr, this.$asr, this.$maghrib, this.$isha, continuation);
            c09381.L$0 = obj;
            return c09381;
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x061e  */
        /* JADX WARN: Removed duplicated region for block: B:114:0x066c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:112:0x063e -> B:113:0x0641). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r26) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 1677
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.C09381.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09381) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$refreshMuslimCardSort$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$refreshMuslimCardSort$1", f = "HealthyViewModel.kt", i = {}, l = {305, 306}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09391(Continuation<? super C09391> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C09391(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSupportRepository getInstance = DeviceSupportRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getDeviceSupport(deviceAddressNoClear, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            C02951 c02951 = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.refreshMuslimCardSort.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Map<Integer, ItemEntity>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable Map<Integer, ItemEntity> map, @NotNull Continuation<? super Unit> continuation) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (map != null) {
                        for (Map.Entry<Integer, ItemEntity> entry : map.entrySet()) {
                            int iIntValue = entry.getKey().intValue();
                            ItemEntity value = entry.getValue();
                            if (iIntValue == 14 || iIntValue == 18 || iIntValue == 20) {
                                linkedHashMap.put(Boxing.boxInt(iIntValue), value);
                            } else {
                                linkedHashMap2.put(Boxing.boxInt(iIntValue), value);
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        linkedHashMap3.put(Boxing.boxInt(((Number) entry2.getKey()).intValue()), (ItemEntity) entry2.getValue());
                    }
                    for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                        linkedHashMap3.put(Boxing.boxInt(((Number) entry3.getKey()).intValue()), (ItemEntity) entry3.getValue());
                    }
                    XLog.i("穆斯林卡片初始顺序：" + linkedHashMap3);
                    DeviceSupportRepository.INSTANCE.getGetInstance().saveDragSelectDeviceSupport(linkedHashMap3);
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c02951, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09391) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$reminderOfLover$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$reminderOfLover$1", f = "HealthyViewModel.kt", i = {}, l = {1504, 1504}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09401 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $friendId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09401(String str, Continuation<? super C09401> continuation) {
            super(2, continuation);
            this.$friendId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09401(this.$friendId, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LoverRepository loverRepository = HealthyViewModel.this.loverRepository;
                String str = this.$friendId;
                this.label = 1;
                obj = loverRepository.reminderOfLover(str, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            C02961 c02961 = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.reminderOfLover.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((NetState<String>) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@NotNull NetState<String> netState, @NotNull Continuation<? super Unit> continuation) {
                    if (netState.getRetCode() == 0) {
                        XLog.i("戳一戳上报服务器成功！");
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(c02961, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09401) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodOxygen$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodOxygen$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09411(Continuation<? super C09411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09411(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HealthyViewModel.this.bloodOxygenRepository.syncAutoBloodOxygen(255, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodOxygen$1$1$1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09411) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodPressure$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodPressure$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09421(Continuation<? super C09421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09421(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HealthyViewModel.this.bloodPressureRepository.syncAutoBp(new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodPressure$1$1$1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09421) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodSugar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodSugar$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09431(Continuation<? super C09431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09431(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HealthyViewModel.this.bloodSugarRepository.syncBloodSugar(255, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBloodSugar$1$1$1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09431) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBpSingle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBpSingle$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09441 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09441(Continuation<? super C09441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09441(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HealthyViewModel.this.bloodPressureRepository.syncAutoBp(new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncBpSingle$1$1$1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    EventBus.getDefault().post(new ManualRefreshEvent());
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09441) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncFriendsDataToServer$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncFriendsDataToServer$1", f = "HealthyViewModel.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8}, l = {849, 852, 859, 861, 868, 875, 877, 884, 1094, 1094}, m = "invokeSuspend", n = {"$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "stepResult", "$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "stepResult", "resultSleep", "$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "stepResult", "resultSleep", "resultLunchSleep", "$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "stepResult", "resultSleep", "resultLunchSleep", "resultHeart", "$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "stepResult", "resultSleep", "resultLunchSleep", "resultHeart", "resultManualHeart", "$this$launch", "endDateStr", "startDateStr", "uploadDataModelMap", "stepResult", "resultSleep", "resultLunchSleep", "resultHeart", "resultManualHeart", "resultAppManualHeart", "uploadDataModelMap", "stepResult", "resultSleep", "resultLunchSleep", "resultHeart", "resultManualHeart", "resultAppManualHeart", "resultBloodOxygen", "list", "dateUtil"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1"})
    @SourceDebugExtension({"SMAP\nHealthyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$syncFriendsDataToServer$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1915:1\n1872#2,3:1916\n1872#2,3:1919\n1872#2,2:1922\n1872#2,3:1927\n1874#2:1930\n1872#2,3:1931\n1872#2,2:1934\n1874#2:1939\n1872#2,3:1940\n1872#2,2:1943\n1874#2:1948\n1872#2,3:1949\n99#3:1924\n99#3:1936\n99#3:1945\n33#4:1925\n85#4:1926\n33#4:1937\n85#4:1938\n33#4:1946\n85#4:1947\n216#5,2:1952\n*S KotlinDebug\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$syncFriendsDataToServer$1\n*L\n887#1:1916,3\n901#1:1919,3\n915#1:1922,2\n927#1:1927,3\n915#1:1930\n942#1:1931,3\n972#1:1934,2\n972#1:1939\n1003#1:1940,3\n1022#1:1943,2\n1022#1:1948\n1054#1:1949,3\n921#1:1924\n977#1:1936\n1027#1:1945\n921#1:1925\n921#1:1926\n977#1:1937\n977#1:1938\n1027#1:1946\n1027#1:1947\n1074#1:1952,2\n*E\n"})
    public static final class C09451 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;

        public C09451(Continuation<? super C09451> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C09451 c09451 = HealthyViewModel.this.new C09451(continuation);
            c09451.L$0 = obj;
            return c09451;
        }

        /* JADX WARN: Removed duplicated region for block: B:115:0x05ef  */
        /* JADX WARN: Removed duplicated region for block: B:117:0x05f3  */
        /* JADX WARN: Removed duplicated region for block: B:144:0x06a6  */
        /* JADX WARN: Removed duplicated region for block: B:174:0x0770  */
        /* JADX WARN: Removed duplicated region for block: B:194:0x07f4  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x08c6  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x01e0 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x01e1  */
        /* JADX WARN: Removed duplicated region for block: B:252:0x0976  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0211 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:270:0x09ef  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x0a2c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:276:0x0a2d  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0242 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0243  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0286 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0287  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x02c9 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x02ca  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x0306 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0307  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0349 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x034a  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0357  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x03f5  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x04b4  */
        /* JADX WARN: Removed duplicated region for block: B:82:0x04ba  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r46) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 2636
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.C09451.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09451) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryData$1", f = "HealthyViewModel.kt", i = {}, l = {1294, 1295}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09461 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09461(Continuation<? super C09461> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09461(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                this.label = 1;
                obj = getInstance.getSyncHistoryDataInfo(deviceAddressNoClear, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.a;
                }
                ResultKt.throwOnFailure(obj);
            }
            final HealthyViewModel healthyViewModel = HealthyViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncHistoryData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((Long) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable Long l, @NotNull Continuation<? super Unit> continuation) {
                    if (l == null) {
                        XLog.i("同步历史，步数2");
                        healthyViewModel.syncHistoryStepDetail();
                    } else if (!new DateUtil(l.longValue(), true).isToday()) {
                        XLog.i("同步历史，步数1");
                        healthyViewModel.syncHistoryStepDetail();
                    }
                    return Unit.a;
                }
            };
            this.label = 2;
            if (((Flow) obj).collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09461) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHeartDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHeartDetail$1", f = "HealthyViewModel.kt", i = {}, l = {1390, 1413}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nHealthyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$syncHistoryHeartDetail$1\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,1915:1\n99#2:1916\n33#3:1917\n85#3:1918\n*S KotlinDebug\n*F\n+ 1 HealthyViewModel.kt\ncom/qcwireless/smart/ui/home/healthy/vm/HealthyViewModel$syncHistoryHeartDetail$1\n*L\n1383#1:1916\n1383#1:1917\n1383#1:1918\n*E\n"})
    public static final class C09471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09471(Continuation<? super C09471> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09471(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            DeviceFunctionSupport deviceFunctionSupport;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HeartRateDetailRepository heartRateDetailRepository = HealthyViewModel.this.heartDetailRepository;
                final HealthyViewModel healthyViewModel = HealthyViewModel.this;
                String deviceSupportList = UserConfig.INSTANCE.getInstance().getDeviceSupportList();
                if (deviceSupportList.length() > 0) {
                    JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionSupport>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHeartDetail$1$invokeSuspend$lambda$0$$inlined$fromJson$1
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
                    XLog.i("同步历史，心率数据开始,支持实时心率");
                    String deviceAddress = DeviceManager.getInstance().getDeviceAddress();
                    Intrinsics.checkNotNullExpressionValue(deviceAddress, "getDeviceAddress(...)");
                    BaseDeviceResult<IntervalHeartRateEntity> baseDeviceResult = new BaseDeviceResult<IntervalHeartRateEntity>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHeartDetail$1$1$1
                        @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                        public void result(int errorCode, @NotNull IntervalHeartRateEntity t) {
                            Intrinsics.checkNotNullParameter(t, "t");
                            SyncStatus.INSTANCE.getGetInstance().setSync(false);
                            healthyViewModel.handler.removeMessages(8);
                            EventBus.getDefault().post(new DataSyncEvent(false));
                            EventBus.getDefault().post(new HealthItemRefreshEvent());
                            XLog.i("同步历史，结束");
                            EventBus.getDefault().post(new LoginSuccessEvent(0));
                            if (BleOperateManager.getInstance().isConnected()) {
                                DeviceSettingRepository.INSTANCE.getGetInstance().saveSyncHistoryDataInfo(new DateUtil().getUnixTimestamp());
                            }
                            UserConfig.Companion companion = UserConfig.INSTANCE;
                            companion.getInstance().setLastTenMinSyncTime(((long) 600) + new DateUtil().getUnixTimestamp());
                            companion.getInstance().save();
                        }
                    };
                    this.label = 1;
                    if (heartRateDetailRepository.syncHistoryHeartDetailNew(deviceAddress, baseDeviceResult, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    XLog.i("同步历史，心率数据开始,不支持实时心率");
                    String deviceAddress2 = DeviceManager.getInstance().getDeviceAddress();
                    Intrinsics.checkNotNullExpressionValue(deviceAddress2, "getDeviceAddress(...)");
                    BaseDeviceResult<ReadHeartRateRsp> baseDeviceResult2 = new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHeartDetail$1$1$2
                        @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                        public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                            Intrinsics.checkNotNullParameter(t, "t");
                            SyncStatus.INSTANCE.getGetInstance().setSync(false);
                            healthyViewModel.handler.removeMessages(8);
                            EventBus.getDefault().post(new DataSyncEvent(false));
                            EventBus.getDefault().post(new HealthItemRefreshEvent());
                            XLog.i("历史同步结束");
                            XLog.i("同步历史，结束");
                            EventBus.getDefault().post(new LoginSuccessEvent(0));
                            if (BleOperateManager.getInstance().isConnected()) {
                                DeviceSettingRepository.INSTANCE.getGetInstance().saveSyncHistoryDataInfo(new DateUtil().getUnixTimestamp());
                            }
                            UserConfig.Companion companion = UserConfig.INSTANCE;
                            companion.getInstance().setLastTenMinSyncTime(((long) 600) + new DateUtil().getUnixTimestamp());
                            companion.getInstance().save();
                        }
                    };
                    this.label = 2;
                    if (heartRateDetailRepository.syncHistoryHeartDetail(deviceAddress2, baseDeviceResult2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09471) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHrv$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryHrv$1", f = "HealthyViewModel.kt", i = {}, l = {1488}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09481(Continuation<? super C09481> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09481(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HRVRepository hRVRepository = HealthyViewModel.this.hrvRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                final HealthyViewModel healthyViewModel = HealthyViewModel.this;
                BaseDeviceResult<HRVRsp> baseDeviceResult = new BaseDeviceResult<HRVRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncHistoryHrv.1.1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull HRVRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        healthyViewModel.handler.removeMessages(23);
                        XLog.i("同步压力历史数据");
                        XLog.i("同步历史，压力数据开始");
                        healthyViewModel.syncHistoryPressure();
                        healthyViewModel.handler.sendEmptyMessageDelayed(21, 3000L);
                    }
                };
                this.label = 1;
                if (hRVRepository.syncHistoryHrvDetail(deviceAddressNoClear, baseDeviceResult, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09481) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryPressure$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryPressure$1", f = "HealthyViewModel.kt", i = {}, l = {1363}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09491 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09491(Continuation<? super C09491> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09491(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PressureRepository pressureRepository = HealthyViewModel.this.pressureRepository;
                String deviceAddress = DeviceManager.getInstance().getDeviceAddress();
                Intrinsics.checkNotNullExpressionValue(deviceAddress, "getDeviceAddress(...)");
                final HealthyViewModel healthyViewModel = HealthyViewModel.this;
                BaseDeviceResult<PressureRsp> baseDeviceResult = new BaseDeviceResult<PressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncHistoryPressure.1.1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull PressureRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        XLog.i("同步压力历史结束");
                        healthyViewModel.handler.removeMessages(21);
                        XLog.i("同步历史，心率数据开始");
                        healthyViewModel.syncHistoryHeartDetail();
                        healthyViewModel.handler.sendEmptyMessageDelayed(8, 3000L);
                    }
                };
                this.label = 1;
                if (pressureRepository.syncHistoryPressureDetail(deviceAddress, baseDeviceResult, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09491) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistorySleepDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistorySleepDetail$1", f = "HealthyViewModel.kt", i = {}, l = {1338}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09501 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09501(Continuation<? super C09501> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09501(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HealthyViewModel.this.handler.sendEmptyMessageDelayed(888, 3000L);
                SleepDetailRepository sleepDetailRepository = HealthyViewModel.this.sleepDetailRepository;
                final HealthyViewModel healthyViewModel = HealthyViewModel.this;
                String deviceName = DeviceManager.getInstance().getDeviceName();
                Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                String deviceAddress = DeviceManager.getInstance().getDeviceAddress();
                Intrinsics.checkNotNullExpressionValue(deviceAddress, "getDeviceAddress(...)");
                BaseDeviceResult<ReadSleepDetailsRsp> baseDeviceResult = new BaseDeviceResult<ReadSleepDetailsRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistorySleepDetail$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadSleepDetailsRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        healthyViewModel.handler.removeMessages(7);
                        healthyViewModel.handler.removeMessages(888);
                        XLog.i("-------------syncHistorySleepDetail");
                        if (UserConfig.INSTANCE.getInstance().getDeviceSupportMuslim()) {
                            healthyViewModel.handler.sendEmptyMessageDelayed(25, 3000L);
                            XLog.i("同步历史，穆斯林数据开始");
                            healthyViewModel.syncMuslimHistory();
                        } else {
                            XLog.i("同步历史，心率变异性数据开始");
                            healthyViewModel.syncHistoryHrv();
                            healthyViewModel.handler.sendEmptyMessageDelayed(23, 3000L);
                        }
                    }
                };
                this.label = 1;
                if (sleepDetailRepository.syncSleepDetail(deviceName, deviceAddress, baseDeviceResult, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09501) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryStepDetail$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryStepDetail$1", f = "HealthyViewModel.kt", i = {}, l = {1318}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09511(Continuation<? super C09511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09511(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HealthyViewModel.this.handler.sendEmptyMessageDelayed(6, 4000L);
                StepDetailRepository stepDetailRepository = HealthyViewModel.this.stepDetailRepository;
                final HealthyViewModel healthyViewModel = HealthyViewModel.this;
                String deviceName = DeviceManager.getInstance().getDeviceName();
                Intrinsics.checkNotNullExpressionValue(deviceName, "getDeviceName(...)");
                String deviceAddress = DeviceManager.getInstance().getDeviceAddress();
                Intrinsics.checkNotNullExpressionValue(deviceAddress, "getDeviceAddress(...)");
                BaseDeviceResult<ReadDetailSportDataRsp> baseDeviceResult = new BaseDeviceResult<ReadDetailSportDataRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncHistoryStepDetail$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadDetailSportDataRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        healthyViewModel.handler.removeMessages(6);
                        XLog.i("同步历史，睡眠数据开始");
                        healthyViewModel.syncHistorySleepDetail();
                        healthyViewModel.handler.sendEmptyMessageDelayed(7, 3000L);
                    }
                };
                this.label = 1;
                if (stepDetailRepository.syncHistoryStepDetail(deviceName, deviceAddress, baseDeviceResult, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09511) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncManualHeart$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncManualHeart$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09521 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09521(Continuation<? super C09521> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1$lambda$0(ManualHeartRate manualHeartRate) {
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09521(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HealthyViewModel.this.heartDetailRepository.syncManualHeartRate(new ILargeDataManualHeartRateResponse() { // from class: com.qcwireless.smart.ui.home.healthy.vm.d
                @Override // com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse
                public final void manualHeart(ManualHeartRate manualHeartRate) {
                    HealthyViewModel.C09521.invokeSuspend$lambda$1$lambda$0(manualHeartRate);
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09521) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncMuslimHistory$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncMuslimHistory$1", f = "HealthyViewModel.kt", i = {}, l = {784}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09531(Continuation<? super C09531> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09531(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MuslimRepository muslimRepository = HealthyViewModel.this.muslimRepository;
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                final HealthyViewModel healthyViewModel = HealthyViewModel.this;
                BaseDeviceResult<MuslimRsp> baseDeviceResult = new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncMuslimHistory.1.1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull MuslimRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        XLog.i("同步muslin数据历史回调");
                        healthyViewModel.handler.removeMessages(25);
                        XLog.i("同步历史，心率变异性数据开始2");
                        healthyViewModel.syncHistoryHrv();
                        healthyViewModel.handler.sendEmptyMessageDelayed(23, 3000L);
                    }
                };
                this.label = 1;
                if (muslimRepository.syncHistoryMuslimDetail(deviceAddressNoClear, baseDeviceResult, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09531) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTemperatureAuto$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTemperatureAuto$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09561(Continuation<? super C09561> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09561(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TemperatureRepository temperatureRepository = HealthyViewModel.this.temperatureRepository;
            temperatureRepository.initData();
            XLog.i("---sync auto temp");
            temperatureRepository.syncAutoCheckTemperature();
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09561) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTemperatureSingleCheck$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTemperatureSingleCheck$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09571 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09571(Continuation<? super C09571> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09571(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            HealthyViewModel.this.temperatureRepository.syncSingleCheckTemperature(6);
            XLog.i("---sync single check temp");
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09571) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayTemperatureSingle$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayTemperatureSingle$1", f = "HealthyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C09691(Continuation<? super C09691> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HealthyViewModel.this.new C09691(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            final TemperatureRepository temperatureRepository = HealthyViewModel.this.temperatureRepository;
            HealthyViewModel healthyViewModel = HealthyViewModel.this;
            temperatureRepository.initData();
            XLog.i("---sync today temp");
            temperatureRepository.syncTodayTemperature();
            healthyViewModel.handler.postDelayed(new Runnable() { // from class: com.qcwireless.smart.ui.home.healthy.vm.e
                @Override // java.lang.Runnable
                public final void run() {
                    temperatureRepository.syncSingleCheckTemperature(0);
                }
            }, 800L);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C09691) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public HealthyViewModel(@NotNull HealthyRepository healthyRepository, @NotNull StepDetailRepository stepDetailRepository, @NotNull SleepDetailRepository sleepDetailRepository, @NotNull HeartRateDetailRepository heartDetailRepository, @NotNull SportPlusRepository sportPlusRepository, @NotNull WatchFaceRepository watchFaceRepository, @NotNull BloodPressureRepository bloodPressureRepository, @NotNull BloodOxygenRepository bloodOxygenRepository, @NotNull TemperatureRepository temperatureRepository, @NotNull BloodSugarRepository bloodSugarRepository, @NotNull PressureRepository pressureRepository, @NotNull HRVRepository hrvRepository, @NotNull MuslimRepository muslimRepository, @NotNull MuslimV2Repository muslimV2Repository, @NotNull FriendsRepository friendsRepository, @NotNull DeviceSettingRepository deviceSettingRepository, @NotNull LoverRepository loverRepository) {
        Intrinsics.checkNotNullParameter(healthyRepository, "healthyRepository");
        Intrinsics.checkNotNullParameter(stepDetailRepository, "stepDetailRepository");
        Intrinsics.checkNotNullParameter(sleepDetailRepository, "sleepDetailRepository");
        Intrinsics.checkNotNullParameter(heartDetailRepository, "heartDetailRepository");
        Intrinsics.checkNotNullParameter(sportPlusRepository, "sportPlusRepository");
        Intrinsics.checkNotNullParameter(watchFaceRepository, "watchFaceRepository");
        Intrinsics.checkNotNullParameter(bloodPressureRepository, "bloodPressureRepository");
        Intrinsics.checkNotNullParameter(bloodOxygenRepository, "bloodOxygenRepository");
        Intrinsics.checkNotNullParameter(temperatureRepository, "temperatureRepository");
        Intrinsics.checkNotNullParameter(bloodSugarRepository, "bloodSugarRepository");
        Intrinsics.checkNotNullParameter(pressureRepository, "pressureRepository");
        Intrinsics.checkNotNullParameter(hrvRepository, "hrvRepository");
        Intrinsics.checkNotNullParameter(muslimRepository, "muslimRepository");
        Intrinsics.checkNotNullParameter(muslimV2Repository, "muslimV2Repository");
        Intrinsics.checkNotNullParameter(friendsRepository, "friendsRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        Intrinsics.checkNotNullParameter(loverRepository, "loverRepository");
        this.healthyRepository = healthyRepository;
        this.stepDetailRepository = stepDetailRepository;
        this.sleepDetailRepository = sleepDetailRepository;
        this.heartDetailRepository = heartDetailRepository;
        this.sportPlusRepository = sportPlusRepository;
        this.watchFaceRepository = watchFaceRepository;
        this.bloodPressureRepository = bloodPressureRepository;
        this.bloodOxygenRepository = bloodOxygenRepository;
        this.temperatureRepository = temperatureRepository;
        this.bloodSugarRepository = bloodSugarRepository;
        this.pressureRepository = pressureRepository;
        this.hrvRepository = hrvRepository;
        this.muslimRepository = muslimRepository;
        this.muslimV2Repository = muslimV2Repository;
        this.friendsRepository = friendsRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.loverRepository = loverRepository;
        this.itemList = new ArrayList();
        this._uiState = new MutableLiveData();
        this.callback = new Callback();
        this.detailBarRunnable = new DetailBarStatus();
        this._fileDismissStatue = new MutableLiveData();
        this.myRunnable = new MyRunnable();
        this.worshipTimeStatusLD = new MutableLiveData();
        this.allWorshipTimesLD = new MutableLiveData();
        this.worshipTimeCalculateSuccessLD = new MutableLiveData();
        final Looper mainLooper = Looper.getMainLooper();
        this.handler = new Handler(mainLooper) { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$handler$1
            @Override // android.os.Handler
            public void handleMessage(@NotNull Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                XLog.i("sync action:-->" + msg.what);
                if (BleOperateManager.getInstance().isConnected()) {
                    int i = msg.what;
                    if (i == 1) {
                        this.a.syncTodayStep();
                        XLog.i("开始同步步数详情1");
                        this.a.syncTodayStepDetail();
                    } else {
                        if (i != 887) {
                            return;
                        }
                        SyncStatus.INSTANCE.getGetInstance().setSyncSportPlus(false);
                        this.a.initSupportFunction();
                    }
                }
            }
        };
        this.timerCmdList = new ArrayList();
        this.readTimerQueue = new ConcurrentLinkedQueue();
    }

    private final void getWatchDismissFile() {
        FileHandle.getInstance().initRegister();
        FileHandle.getInstance().removeCallback(this.callback);
        FileHandle.getInstance().registerCallback(this.callback);
        FileHandle.getInstance().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getWatchFaceFromService(String hardwareVersion) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSupportFunction$lambda$2(HealthyViewModel this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("开始同步血压数据");
        this$0.syncBloodPressure();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSupportFunction$lambda$3(HealthyViewModel this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("开始同步温度数据");
        this$0.syncTemperatureAuto();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSupportFunction$lambda$4(HealthyViewModel this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("开始同步自动心率数据");
        this$0.syncManualHeart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSupportFunction$lambda$5(HealthyViewModel this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        XLog.i("开始同步血糖数据");
        this$0.syncBloodSugar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initSupportFunction$lambda$6() {
        SyncStatus.INSTANCE.getGetInstance().setSync(false);
    }

    private final void syncBloodOxygen() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09411(null), 3, null);
    }

    private final void syncBloodPressure() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09421(null), 3, null);
    }

    private final void syncBloodSugar() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09431(null), 3, null);
    }

    private final void syncHistoryData() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09461(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHistoryHeartDetail() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09471(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHistoryPressure() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09491(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHistorySleepDetail() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09501(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncHistoryStepDetail() {
        XLog.i("同步所有历史数据");
        SyncStatus.INSTANCE.getGetInstance().setSync(true);
        this.handler.postDelayed(this.myRunnable, 13000L);
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09511(null), 3, null);
    }

    private final void syncManualHeart() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09521(null), 3, null);
    }

    private final void syncTemperatureAuto() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09561(null), 3, null);
    }

    private final void syncTemperatureSingleCheck() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09571(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayHeartSingleData$lambda$8$lambda$7(HeartRateDetailRepository this_run, ManualHeartRate manualHeartRate) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        HeartRateDetailRepository.syncTodayHeartRate$default(this_run, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel$syncTodayHeartSingleData$1$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$1$1$result$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel$syncTodayHeartSingleData$1$1$1 healthyViewModel$syncTodayHeartSingleData$1$1$1) {
                        invoke2(healthyViewModel$syncTodayHeartSingleData$1$1$1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HealthyViewModel$syncTodayHeartSingleData$1$1$1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        EventBus.getDefault().post(new ManualRefreshEvent());
                    }
                });
            }
        }, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncTodayStep() {
        this.stepDetailRepository.syncTodayStep(new BaseDeviceResult<TodaySportDataRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayStep$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull TodaySportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                this.a.handler.removeMessages(2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncTodayStepTotal() {
        this.stepDetailRepository.syncTodayStep(new BaseDeviceResult<TodaySportDataRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayStepTotal$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull TodaySportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                try {
                    PreUtil.putInt("com.qc.today_steps", t.getSportTotal().getTotalSteps());
                    new NotificationUtils(QJavaApplication.getInstance().getApplication()).initBandNotification();
                    this.a.queryNotificationHealthData();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public final void calculateWorshipTime(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
        new DateUtil().getY_M_D();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void checkWatchFaceDownload(@NotNull String version) {
        Intrinsics.checkNotNullParameter(version, "version");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09261(version, null), 3, null);
    }

    public final void getAllWorshipTime() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09271(null), 2, null);
    }

    @NotNull
    public final MutableLiveData<List<WorshipTimeEntity>> getAllWorshipTimesLD() {
        return this.allWorshipTimesLD;
    }

    @NotNull
    public final LiveData<ArrayList<String>> getFileDismissStatue() {
        return this._fileDismissStatue;
    }

    @NotNull
    public final List<MultiItemEntity> getItemList() {
        return this.itemList;
    }

    public final void getLoverSpaceInfo() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09281(null), 2, null);
    }

    @NotNull
    public final List<TimerCmdBean> getTimerCmdList() {
        return this.timerCmdList;
    }

    public final void getTokenNotLogin() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09291(null), 3, null);
    }

    @NotNull
    public final LiveData<HealthUI> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final MutableLiveData<Boolean> getWorshipTimeCalculateSuccessLD() {
        return this.worshipTimeCalculateSuccessLD;
    }

    public final void getWorshipTimeStatue(int index) {
        launchOnUI(new C09301(index, null));
    }

    @NotNull
    public final MutableLiveData<WorshipTimeEntity> getWorshipTimeStatusLD() {
        return this.worshipTimeStatusLD;
    }

    public final void initSupportFunction() {
        try {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            String oneKeySupport = companion.getInstance().getOneKeySupport();
            MoshiUtils moshiUtils = MoshiUtils.a;
            JsonAdapter jsonAdapterAdapter = moshiUtils.getMoshiBuild().adapter(new TypeToken<OneKeySupport>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$initSupportFunction$$inlined$fromJson$1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
            OneKeySupport oneKeySupport2 = (OneKeySupport) jsonAdapterAdapter.fromJson(oneKeySupport);
            if (oneKeySupport2 != null) {
                XLog.i(oneKeySupport2);
                this.support = oneKeySupport2;
            }
            Logger.Builder builderTag = XLog.tag("OXYTest");
            OneKeySupport oneKeySupport3 = this.support;
            OneKeySupport oneKeySupport4 = null;
            if (oneKeySupport3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("support");
                oneKeySupport3 = null;
            }
            builderTag.d("OXY supportBloodOxygen:" + oneKeySupport3.getSupportBloodOxygen());
            OneKeySupport oneKeySupport5 = this.support;
            if (oneKeySupport5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("support");
                oneKeySupport5 = null;
            }
            if (oneKeySupport5.getSupportBloodOxygen()) {
                XLog.i("开始同步血氧数据");
                syncBloodOxygen();
            }
            OneKeySupport oneKeySupport6 = this.support;
            if (oneKeySupport6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("support");
                oneKeySupport6 = null;
            }
            if (oneKeySupport6.getSupportBloodPressure()) {
                this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.p6.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyViewModel.initSupportFunction$lambda$2(this.a);
                    }
                }, 1600L);
            }
            OneKeySupport oneKeySupport7 = this.support;
            if (oneKeySupport7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("support");
                oneKeySupport7 = null;
            }
            if (oneKeySupport7.getSupportTemp()) {
                this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.p6.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyViewModel.initSupportFunction$lambda$3(this.a);
                    }
                }, 3200L);
            }
            String deviceFunctionList = companion.getInstance().getDeviceFunctionList();
            JsonAdapter jsonAdapterAdapter2 = moshiUtils.getMoshiBuild().adapter(new TypeToken<DeviceFunctionList>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$initSupportFunction$$inlined$fromJson$2
            }.getType());
            Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter2, "adapter(...)");
            DeviceFunctionList deviceFunctionList2 = (DeviceFunctionList) jsonAdapterAdapter2.fromJson(deviceFunctionList);
            boolean manualHeart = deviceFunctionList2 != null ? deviceFunctionList2.getManualHeart() : false;
            OneKeySupport oneKeySupport8 = this.support;
            if (oneKeySupport8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("support");
            } else {
                oneKeySupport4 = oneKeySupport8;
            }
            if (oneKeySupport4.getSupportManualHeart() || manualHeart) {
                this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.p6.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyViewModel.initSupportFunction$lambda$4(this.a);
                    }
                }, 800L);
            }
            if (companion.getInstance().getBloodSugarSupport()) {
                this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.p6.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        HealthyViewModel.initSupportFunction$lambda$5(this.a);
                    }
                }, 2400L);
            }
            XLog.i("同步历史000");
            syncHistoryData();
            EventBus.getDefault().post(new DataSyncEvent(false));
            EventBus.getDefault().post(new TodayDataSyncEvent(false));
            XLog.i("开始同步当天数据结束");
            XLog.i("当天数据同步结束");
            companion.getInstance().setLastTenMinSyncTime(((long) 600) + new DateUtil().getUnixTimestamp());
            companion.getInstance().save();
            this.handler.removeCallbacks(this.detailBarRunnable);
            this.handler.postDelayed(this.detailBarRunnable, 1000L);
            this.handler.postDelayed(new Runnable() { // from class: com.realsil.sdk.bbpro.p6.e
                @Override // java.lang.Runnable
                public final void run() {
                    HealthyViewModel.initSupportFunction$lambda$6();
                }
            }, 4000L);
        } catch (Exception unused) {
        }
    }

    public final void insertOrReplaceDevice() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09311(null), 2, null);
    }

    public final void queryHealthData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.queryHealthData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                HealthUI healthUI = new HealthUI();
                StepDetailRepository stepDetailRepository = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                healthUI.setTotalSteps(stepDetailRepository.queryStepTotal(y_m_d));
                StepDetailRepository stepDetailRepository2 = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                healthUI.setStepHourData(stepDetailRepository2.queryStepDetail(y_m_d2));
                healthUI.setRefreshType(1);
                ktxRunOnBgSingle._uiState.postValue(healthUI);
            }
        });
    }

    public final void queryInitHealthData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.queryInitHealthData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                HealthUI healthUI = new HealthUI();
                StepDetailRepository stepDetailRepository = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                healthUI.setTotalSteps(stepDetailRepository.queryStepTotal(y_m_d));
                StepDetailRepository stepDetailRepository2 = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                healthUI.setStepHourData(stepDetailRepository2.queryStepDetail(y_m_d2));
                healthUI.setRefreshType(2);
                ktxRunOnBgSingle._uiState.postValue(healthUI);
            }
        });
    }

    public final void queryNotificationHealthData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.queryNotificationHealthData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                HealthUI healthUI = new HealthUI();
                StepDetailRepository stepDetailRepository = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                healthUI.setTotalSteps(stepDetailRepository.queryStepTotal(y_m_d));
                StepDetailRepository stepDetailRepository2 = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                healthUI.setStepHourData(stepDetailRepository2.queryStepDetail(y_m_d2));
                healthUI.setRefreshType(3);
                ktxRunOnBgSingle._uiState.postValue(healthUI);
            }
        });
    }

    public final void queryStepAndDetail() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.queryStepAndDetail.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                HealthUI healthUI = new HealthUI();
                StepDetailRepository stepDetailRepository = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                healthUI.setTotalSteps(stepDetailRepository.queryStepTotal(y_m_d));
                StepDetailRepository stepDetailRepository2 = ktxRunOnBgSingle.stepDetailRepository;
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                healthUI.setStepHourData(stepDetailRepository2.queryStepDetail(y_m_d2));
                healthUI.setRefreshType(4);
                ktxRunOnBgSingle._uiState.postValue(healthUI);
            }
        });
    }

    public final void queryWorshipTimeDelayAndRemind() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09361(null), 2, null);
    }

    public final void readTimerFromCmd(int tempIndex) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09371(tempIndex, this, null), 2, null);
    }

    public final void realCalculateWorshipTime(int algorithmIndex, int arsAlgorithmIndex) {
        XLog.i("算法index：" + algorithmIndex + "," + arsAlgorithmIndex);
        List list = this.timerCmdList;
        StringBuilder sb = new StringBuilder();
        sb.append("算法时间：");
        sb.append(list);
        XLog.i(sb.toString());
        DateUtil dateUtil = new DateUtil();
        Coordinates coordinates = new Coordinates(this.latitude, this.longitude);
        CalculationMethod calculationMethod = CalculationMethod.MUSLIM_WORLD_LEAGUE;
        CalculationParameters parameters = calculationMethod.getParameters();
        CalculationParameters calculationParametersCopy = parameters.copy((1007 & 1) != 0 ? parameters.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters.ishaInterval : 0, (1007 & 8) != 0 ? parameters.method : null, (1007 & 16) != 0 ? parameters.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters.highLatitudeRule : null, (1007 & 64) != 0 ? parameters.prayerAdjustments : null, (1007 & 128) != 0 ? parameters.methodAdjustments : null, (1007 & 256) != 0 ? parameters.rounding : null, (1007 & 512) != 0 ? parameters.shafaq : null);
        if (algorithmIndex == 1) {
            CalculationParameters parameters2 = CalculationMethod.OTHER.getParameters();
            parameters2.copy((1007 & 1) != 0 ? parameters2.fajrAngle : 16.0d, (1007 & 2) != 0 ? parameters2.ishaAngle : 14.0d, (1007 & 4) != 0 ? parameters2.ishaInterval : 0, (1007 & 8) != 0 ? parameters2.method : null, (1007 & 16) != 0 ? parameters2.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters2.highLatitudeRule : null, (1007 & 64) != 0 ? parameters2.prayerAdjustments : null, (1007 & 128) != 0 ? parameters2.methodAdjustments : null, (1007 & 256) != 0 ? parameters2.rounding : null, (1007 & 512) != 0 ? parameters2.shafaq : null);
        } else if (algorithmIndex == 2) {
            CalculationParameters parameters3 = CalculationMethod.KARACHI.getParameters();
            parameters3.copy((1007 & 1) != 0 ? parameters3.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters3.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters3.ishaInterval : 0, (1007 & 8) != 0 ? parameters3.method : null, (1007 & 16) != 0 ? parameters3.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters3.highLatitudeRule : null, (1007 & 64) != 0 ? parameters3.prayerAdjustments : null, (1007 & 128) != 0 ? parameters3.methodAdjustments : null, (1007 & 256) != 0 ? parameters3.rounding : null, (1007 & 512) != 0 ? parameters3.shafaq : null);
        } else if (algorithmIndex == 3) {
            CalculationParameters parameters4 = CalculationMethod.NORTH_AMERICA.getParameters();
            parameters4.copy((1007 & 1) != 0 ? parameters4.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters4.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters4.ishaInterval : 0, (1007 & 8) != 0 ? parameters4.method : null, (1007 & 16) != 0 ? parameters4.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters4.highLatitudeRule : null, (1007 & 64) != 0 ? parameters4.prayerAdjustments : null, (1007 & 128) != 0 ? parameters4.methodAdjustments : null, (1007 & 256) != 0 ? parameters4.rounding : null, (1007 & 512) != 0 ? parameters4.shafaq : null);
        } else if (algorithmIndex == 4) {
            CalculationParameters parameters5 = CalculationMethod.UMM_AL_QURA.getParameters();
            parameters5.copy((1007 & 1) != 0 ? parameters5.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters5.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters5.ishaInterval : 0, (1007 & 8) != 0 ? parameters5.method : null, (1007 & 16) != 0 ? parameters5.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters5.highLatitudeRule : null, (1007 & 64) != 0 ? parameters5.prayerAdjustments : null, (1007 & 128) != 0 ? parameters5.methodAdjustments : null, (1007 & 256) != 0 ? parameters5.rounding : null, (1007 & 512) != 0 ? parameters5.shafaq : null);
        } else if (algorithmIndex != 5) {
            CalculationParameters parameters6 = calculationMethod.getParameters();
            parameters6.copy((1007 & 1) != 0 ? parameters6.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters6.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters6.ishaInterval : 0, (1007 & 8) != 0 ? parameters6.method : null, (1007 & 16) != 0 ? parameters6.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters6.highLatitudeRule : null, (1007 & 64) != 0 ? parameters6.prayerAdjustments : null, (1007 & 128) != 0 ? parameters6.methodAdjustments : null, (1007 & 256) != 0 ? parameters6.rounding : null, (1007 & 512) != 0 ? parameters6.shafaq : null);
        } else {
            CalculationParameters parameters7 = CalculationMethod.EGYPTIAN.getParameters();
            parameters7.copy((1007 & 1) != 0 ? parameters7.fajrAngle : 0.0d, (1007 & 2) != 0 ? parameters7.ishaAngle : 0.0d, (1007 & 4) != 0 ? parameters7.ishaInterval : 0, (1007 & 8) != 0 ? parameters7.method : null, (1007 & 16) != 0 ? parameters7.madhab : arsAlgorithmIndex == 0 ? Madhab.SHAFI : Madhab.HANAFI, (1007 & 32) != 0 ? parameters7.highLatitudeRule : null, (1007 & 64) != 0 ? parameters7.prayerAdjustments : null, (1007 & 128) != 0 ? parameters7.methodAdjustments : null, (1007 & 256) != 0 ? parameters7.rounding : null, (1007 & 512) != 0 ? parameters7.shafaq : null);
        }
        PrayerTimes prayerTimes = new PrayerTimes(coordinates, new DateComponents(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay()), calculationParametersCopy);
        Instant fajr = prayerTimes.getFajr();
        Instant sunrise = prayerTimes.getSunrise();
        Instant dhuhr = prayerTimes.getDhuhr();
        Instant asr = prayerTimes.getAsr();
        Instant maghrib = prayerTimes.getMaghrib();
        Instant isha = prayerTimes.getIsha();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09381(fajr, dateUtil, simpleDateFormat, sunrise, dhuhr, asr, maghrib, isha, null), 2, null);
    }

    public final void refreshMuslimCardSort() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09391(null), 2, null);
    }

    public final void reminderOfLover(@NotNull String friendId) {
        Intrinsics.checkNotNullParameter(friendId, "friendId");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C09401(friendId, null), 3, null);
    }

    public final void resetHealthDataUpdateStateEvent(boolean isUpdate) {
        DateUtil dateUtil = new DateUtil();
        int unixTimestamp = (int) dateUtil.getUnixTimestamp();
        int i = 0;
        while (true) {
            dateUtil.addDay(i);
            String y_m_d = dateUtil.getY_M_D();
            StepDetailRepository stepDetailRepository = this.stepDetailRepository;
            Intrinsics.checkNotNull(y_m_d);
            stepDetailRepository.updateUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.sleepDetailRepository.updateUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.sleepDetailRepository.updateLunchUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.heartDetailRepository.updateUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.heartDetailRepository.updateManualUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.heartDetailRepository.updateAppManualUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.bloodOxygenRepository.updateUploadStatus(y_m_d, isUpdate, unixTimestamp);
            this.bloodOxygenRepository.updateManualUploadStatus(y_m_d, isUpdate, unixTimestamp);
            if (i == 6) {
                return;
            } else {
                i++;
            }
        }
    }

    public final void setAllWorshipTimesLD(@NotNull MutableLiveData<List<WorshipTimeEntity>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.allWorshipTimesLD = mutableLiveData;
    }

    public final void setItemList(@NotNull List<MultiItemEntity> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.itemList = list;
    }

    public final void setWorshipTimeCalculateSuccessLD(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.worshipTimeCalculateSuccessLD = mutableLiveData;
    }

    public final void setWorshipTimeStatusLD(@NotNull MutableLiveData<WorshipTimeEntity> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.worshipTimeStatusLD = mutableLiveData;
    }

    public final void syncBpSingle() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09441(null), 3, null);
    }

    public final void syncFriendsDataToServer() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C09451(null), 2, null);
    }

    public final void syncHistoryHrv() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09481(null), 3, null);
    }

    public final void syncMuslimHistory() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09531(null), 3, null);
    }

    public final void syncMuslimToday() {
        this.muslimRepository.syncTodayMuslim(new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncMuslimToday.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull MuslimRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                HealthyViewModel.this.handler.removeMessages(24);
                XLog.i("开始同步心率详情1");
                HealthyViewModel.this.syncTodayHeartRateDetail();
                XLog.tag("OXYTest").d("syncMuslimToday");
                XLog.i("结束同步----syncMuslimToday详情");
                HealthyViewModel.this.handler.sendEmptyMessageDelayed(4, 3000L);
            }
        });
    }

    public final void syncMuslimTodayOnly(@NotNull final BaseDeviceResult<MuslimRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.muslimRepository.syncTodayMuslim(new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncMuslimTodayOnly.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull MuslimRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                result.result(errorCode, t);
            }
        });
    }

    public final void syncTodayBloodSugar(int offset) {
        this.bloodSugarRepository.syncBloodSugar(offset, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayBloodSugar$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    public final void syncTodayHeartRateDetail() {
        XLog.tag("OXYTest").d("syncTodayHeartRateDetail");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayHeartRateDetail.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.heartDetailRepository.syncTodayHeartRate(new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartRateDetail$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        ktxRunOnBgSingle.syncTodayHeartRateDetailAfter();
                    }
                }, new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartRateDetail$1$1$2
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        ktxRunOnBgSingle.syncTodayHeartRateDetailAfter();
                    }
                });
            }
        });
    }

    public final void syncTodayHeartRateDetailAfter() {
        this.handler.removeMessages(4);
        this.handler.sendEmptyMessageDelayed(12, 7000L);
        XLog.tag("OXYTest").d("syncTodayHeartRate result");
        XLog.i("开始同步运动数据");
        syncTodaySportPlusDetail();
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getGoogleFit()) {
            GoogleFitSync.INSTANCE.getGetInstance().syncGoogleFit();
        }
        XLog.i("开始同步上传亲友数据:supportFriends:" + companion.getInstance().getSupportFriends() + ", supportLoverSpace:" + companion.getInstance().getSupportLoverSpace() + ", isLogin:" + companion.getInstance().isLogin());
        if ((companion.getInstance().getSupportFriends() || companion.getInstance().getSupportLoverSpace()) && companion.getInstance().isLogin()) {
            XLog.i("开始同步上传亲友数据 开始");
            syncFriendsDataToServer();
        }
    }

    public final void syncTodayHeartSingleData() {
        final HeartRateDetailRepository heartRateDetailRepository = this.heartDetailRepository;
        String deviceFunctionList = UserConfig.INSTANCE.getInstance().getDeviceFunctionList();
        if (deviceFunctionList.length() <= 0) {
            HeartRateDetailRepository.syncTodayHeartRate$default(heartRateDetailRepository, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$4
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel$syncTodayHeartSingleData$1$4, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$4$result$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel$syncTodayHeartSingleData$1$4 healthyViewModel$syncTodayHeartSingleData$1$4) {
                            invoke2(healthyViewModel$syncTodayHeartSingleData$1$4);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HealthyViewModel$syncTodayHeartSingleData$1$4 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            EventBus.getDefault().post(new ManualRefreshEvent());
                        }
                    });
                }
            }, null, 4, null);
            return;
        }
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionList>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$lambda$8$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        DeviceFunctionList deviceFunctionList2 = (DeviceFunctionList) jsonAdapterAdapter.fromJson(deviceFunctionList);
        if (deviceFunctionList2 == null) {
            HeartRateDetailRepository.syncTodayHeartRate$default(heartRateDetailRepository, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$3
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel$syncTodayHeartSingleData$1$3, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$3$result$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel$syncTodayHeartSingleData$1$3 healthyViewModel$syncTodayHeartSingleData$1$3) {
                            invoke2(healthyViewModel$syncTodayHeartSingleData$1$3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HealthyViewModel$syncTodayHeartSingleData$1$3 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            EventBus.getDefault().post(new ManualRefreshEvent());
                        }
                    });
                }
            }, null, 4, null);
        } else if (deviceFunctionList2.getManualHeart()) {
            heartRateDetailRepository.syncManualHeartRate(0, new ILargeDataManualHeartRateResponse() { // from class: com.realsil.sdk.bbpro.p6.f
                @Override // com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse
                public final void manualHeart(ManualHeartRate manualHeartRate) {
                    HealthyViewModel.syncTodayHeartSingleData$lambda$8$lambda$7(heartRateDetailRepository, manualHeartRate);
                }
            });
        } else {
            HeartRateDetailRepository.syncTodayHeartRate$default(heartRateDetailRepository, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$2
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel$syncTodayHeartSingleData$1$2, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayHeartSingleData$1$2$result$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel$syncTodayHeartSingleData$1$2 healthyViewModel$syncTodayHeartSingleData$1$2) {
                            invoke2(healthyViewModel$syncTodayHeartSingleData$1$2);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HealthyViewModel$syncTodayHeartSingleData$1$2 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            EventBus.getDefault().post(new ManualRefreshEvent());
                        }
                    });
                }
            }, null, 4, null);
        }
    }

    public final void syncTodayHrv() {
        this.hrvRepository.syncTodayHrv(new BaseDeviceResult<HRVRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayHrv.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull HRVRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                HealthyViewModel.this.handler.removeMessages(22);
                if (UserConfig.INSTANCE.getInstance().getDeviceSupportMuslim()) {
                    XLog.i("开始同步穆斯林详情");
                    HealthyViewModel.this.syncMuslimToday();
                    HealthyViewModel.this.handler.sendEmptyMessageDelayed(24, 3000L);
                } else {
                    XLog.tag("OXYTest").d("syncTodayHeartRateDetail 开始同步心率详情");
                    HealthyViewModel.this.syncTodayHeartRateDetail();
                    XLog.i("开始同步心率详情");
                    HealthyViewModel.this.handler.sendEmptyMessageDelayed(4, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
                }
            }
        });
    }

    public final void syncTodayHrvSingle() {
        this.hrvRepository.syncTodayHrv(new BaseDeviceResult<HRVRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayHrvSingle.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull HRVRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
            }
        });
    }

    public final void syncTodayPressure() {
        this.pressureRepository.syncTodayPressure(new BaseDeviceResult<PressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayPressure.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull PressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                HealthyViewModel.this.handler.removeMessages(20);
                HealthyViewModel.this.syncTodayHrv();
                XLog.i("开始同步Hrv详情");
                HealthyViewModel.this.handler.sendEmptyMessageDelayed(22, DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
            }
        });
    }

    public final void syncTodayPressureSingle() {
        this.pressureRepository.syncTodayPressure(new BaseDeviceResult<PressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayPressureSingle.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull PressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
            }
        });
    }

    public final void syncTodaySleepDetail() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodaySleepDetail.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.sleepDetailRepository.syncTodaySleepDetail(0, new BaseDeviceResult<ReadSleepDetailsRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodaySleepDetail$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadSleepDetailsRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        ktxRunOnBgSingle.handler.removeMessages(3);
                        ktxRunOnBgSingle.syncTodayPressure();
                        XLog.i("开始同步压力详情");
                        ktxRunOnBgSingle.handler.sendEmptyMessageDelayed(20, 3000L);
                    }
                });
            }
        });
    }

    public final void syncTodaySpo2Single(int offset) {
        this.bloodOxygenRepository.syncAutoBloodOxygen(offset, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodaySpo2Single$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    public final void syncTodaySportPlusDetail() {
        XLog.tag("OXYTest").d("运动同步");
        SyncStatus.INSTANCE.getGetInstance().setSyncSportPlus(true);
        this.handler.sendEmptyMessageDelayed(887, 4000L);
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodaySportPlusDetail.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.sportPlusRepository.syncTodaySportPlus(new BaseDeviceResult<List<? extends SportPlusEntity>>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodaySportPlusDetail$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull List<? extends SportPlusEntity> t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        XLog.tag("OXYTest").d("运动同步结束");
                        XLog.i("运动同步结束");
                        ktxRunOnBgSingle.handler.removeMessages(12);
                        ktxRunOnBgSingle.handler.removeMessages(887);
                        SyncStatus.INSTANCE.getGetInstance().setSyncSportPlus(false);
                        XLog.i("开始同步支持功能数据");
                        ktxRunOnBgSingle.initSupportFunction();
                    }
                });
            }
        });
    }

    public final void syncTodaySportPlusDetailSingle() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodaySportPlusDetailSingle.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.sportPlusRepository.syncTodaySportPlus(new BaseDeviceResult<List<? extends SportPlusEntity>>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodaySportPlusDetailSingle$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull List<? extends SportPlusEntity> t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        EventBus.getDefault().post(new ManualRefreshEvent());
                    }
                });
            }
        });
    }

    public final void syncTodayStepDetail() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayStepDetail.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.stepDetailRepository.syncTodayStepDetail(0, new BaseDeviceResult<ReadDetailSportDataRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayStepDetail$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadDetailSportDataRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        ktxRunOnBgSingle.handler.removeMessages(5);
                        XLog.i("开始同步当天睡眠");
                        ktxRunOnBgSingle.syncTodaySleepDetail();
                        ktxRunOnBgSingle.handler.sendEmptyMessageDelayed(3, 3000L);
                        EventBus.getDefault().post(new DeviceSyncTodayStepsAndDetailEvent());
                    }
                });
            }
        });
    }

    public final void syncTodayStepDetailSingle() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayStepDetailSingle.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.stepDetailRepository.syncTodayStepDetail(0, new BaseDeviceResult<ReadDetailSportDataRsp>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel$syncTodayStepDetailSingle$1$1$1
                    @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                    public void result(int errorCode, @NotNull ReadDetailSportDataRsp t) {
                        Intrinsics.checkNotNullParameter(t, "t");
                        EventBus.getDefault().post(new ManualRefreshEvent());
                    }
                });
            }
        });
    }

    public final void syncTodayStepNotification() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HealthyViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.healthy.vm.HealthyViewModel.syncTodayStepNotification.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HealthyViewModel healthyViewModel) {
                invoke2(healthyViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HealthyViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                QCApplication.Companion companion = QCApplication.INSTANCE;
                if (companion.getGetInstance().getUpdating() == 1 || companion.getGetInstance().getUpdating() == 2 || companion.getGetInstance().getUpdating() == 3 || companion.getGetInstance().getUpdating() == 4) {
                    XLog.i("正在固件升级");
                } else {
                    StepDetailRepository unused = ktxRunOnBgSingle.stepDetailRepository;
                    ktxRunOnBgSingle.syncTodayStepTotal();
                }
            }
        });
    }

    public final void syncTodayTemperatureSingle() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09691(null), 3, null);
    }

    public final void syncWatchData() {
        getWatchDismissFile();
        this.handler.sendEmptyMessageDelayed(1, 3000L);
        XLog.i("开始同步所有数据开始");
    }

    @NotNull
    public final Pair<Integer, Integer> timeMillisecondsToHourAndMinute(long timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(timestamp);
        return new Pair<>(Integer.valueOf(calendar.get(11)), Integer.valueOf(calendar.get(12)));
    }
}
