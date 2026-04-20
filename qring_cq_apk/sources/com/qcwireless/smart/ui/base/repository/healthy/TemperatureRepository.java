package com.qcwireless.smart.ui.base.repository.healthy;

import com.google.firebase.messaging.Constants;
import com.haibin.calendarview.Calendar;
import com.oudmon.ble.base.communication.dfu_temperature.TemperatureEntity;
import com.oudmon.ble.base.communication.dfu_temperature.TemperatureOnceEntity;
import com.oudmon.ble.base.communication.file.FileHandle;
import com.oudmon.ble.base.communication.file.SimpleCallback;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.bean.response.healthy.TemperatureDownResp;
import com.qcwireless.smart.ui.base.repository.dao.QcAppManualTemperatureDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcTemperatureDao;
import com.qcwireless.smart.ui.base.repository.entity.AppTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.entity.BodyTemperatureEntity;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.base.view.QTemperatureLineChartView;
import com.qcwireless.smart.ui.base.view.QTemperatureLineHomeChartView;
import com.qcwireless.smart.ui.home.temperature.bean.AppTemperatureDetailBean;
import com.qcwireless.smart.ui.home.temperature.bean.TemperatureDetailBean;
import java.util.ArrayList;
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
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 E2\u00020\u0001:\u0002FGB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0003J\u0015\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u0003J\r\u0010\u001b\u001a\u00020\u0015¢\u0006\u0004\b\u001b\u0010\u0003J\u001b\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001d2\u0006\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010 J\u0013\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u001d¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040'0&H\u0086@ø\u0001\u0000¢\u0006\u0004\b(\u0010)J#\u0010-\u001a\u00020\u00152\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*H\u0086@ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u001d\u00102\u001a\u00020\u00152\u0006\u0010/\u001a\u00020*2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\b\u0012\u0004\u0012\u00020\u000e042\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b5\u0010 J\u001b\u00107\u001a\b\u0012\u0004\u0012\u0002060\u001d2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b7\u0010 J\u001b\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001d2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b8\u0010 J\r\u00109\u001a\u00020\u0015¢\u0006\u0004\b9\u0010\u0003J)\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0:2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006H"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "", "<init>", "()V", "", "year", "month", "day", "", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "mac", "Lcom/qcwireless/smart/ui/base/repository/entity/AppTemperatureEntity;", "queryLastData", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/AppTemperatureEntity;", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "queryAppTemperatureLast", "(Lcom/oudmon/qc_utils/date/DateUtil;)Lcom/qcwireless/smart/ui/base/repository/entity/AppTemperatureEntity;", "", "initData", "index", "syncSingleCheckTemperature", "(I)V", "syncAutoCheckTemperature", "syncTodayTemperature", "dateUtil", "", "Lcom/qcwireless/smart/ui/base/view/QTemperatureLineChartView$TemperatureDataBean;", "queryTemperatureByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/home/temperature/bean/TemperatureDetailBean;", "queryTemperatureDetailByDate", "Lcom/qcwireless/smart/ui/base/view/QTemperatureLineHomeChartView$TemperatureDataBean;", "queryTemperatureLast", "()Ljava/util/List;", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "updateTemperatureDetailToServer", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "uid", "lastSyncId", "downTemperatureFromServer", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dataTime", "", "value", "saveManualTemperature", "(JF)V", "", "queryManualAppTemperature", "Lcom/qcwireless/smart/ui/home/temperature/bean/AppTemperatureDetailBean;", "queryAppTemperatureByDateDetailResp", "queryManualPressureAll", "deleteData", "", "calendarTempDetail", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcTemperatureDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcTemperatureDao;", "temperatureDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualTemperatureDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualTemperatureDao;", "appTemperatureDao", "c", "Callback", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemperatureRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemperatureRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,432:1\n1863#2,2:433\n1863#2,2:435\n1863#2,2:437\n1863#2,2:439\n*S KotlinDebug\n*F\n+ 1 TemperatureRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository\n*L\n107#1:433,2\n126#1:435,2\n144#1:437,2\n355#1:439,2\n*E\n"})
public final class TemperatureRepository {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<TemperatureRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final TemperatureRepository invoke() {
            return new TemperatureRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcTemperatureDao temperatureDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcAppManualTemperatureDao appTemperatureDao;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010\u0007\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository$Callback;", "Lcom/oudmon/ble/base/communication/file/SimpleCallback;", "(Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;)V", "onUpdateTemperature", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Lcom/oudmon/ble/base/communication/dfu_temperature/TemperatureEntity;", "onUpdateTemperatureList", "array", "", "Lcom/oudmon/ble/base/communication/dfu_temperature/TemperatureOnceEntity;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Callback extends SimpleCallback {
        public Callback() {
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onUpdateTemperature(@Nullable final TemperatureEntity data) {
            final TemperatureRepository temperatureRepository = TemperatureRepository.this;
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<Callback, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$Callback$onUpdateTemperature$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TemperatureRepository.Callback callback) {
                    invoke2(callback);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull TemperatureRepository.Callback ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    if (data == null) {
                        QcTemperatureDao qcTemperatureDao = temperatureRepository.temperatureDao;
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        String y_m_d = new DateUtil().getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        List<BodyTemperatureEntity> listQueryTemperatureListByFlag = qcTemperatureDao.queryTemperatureListByFlag(deviceAddressNoClear, y_m_d, 0);
                        if (listQueryTemperatureListByFlag != null) {
                            temperatureRepository.temperatureDao.deleteList(TypeIntrinsics.asMutableList(listQueryTemperatureListByFlag));
                            return;
                        }
                        return;
                    }
                    DateUtil dateUtil = new DateUtil();
                    dateUtil.addDay(-data.a);
                    TemperatureEntity temperatureEntity = data;
                    int i = temperatureEntity.b;
                    float[] mValues = temperatureEntity.c;
                    Intrinsics.checkNotNullExpressionValue(mValues, "mValues");
                    int length = mValues.length;
                    for (int i2 = 0; i2 < length; i2++) {
                        float f = mValues[i2];
                        if (f > 0.0f) {
                            String deviceAddressNoClear2 = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                            String y_m_d2 = dateUtil.getY_M_D();
                            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                            temperatureRepository.temperatureDao.insert(new BodyTemperatureEntity(deviceAddressNoClear2, y_m_d2, dateUtil.getZeroTime(), f, i2 * i, false, 0, new DateUtil().getUnixTimestamp()));
                        }
                    }
                    EventBus.getDefault().post(new ManualRefreshEvent());
                }
            });
        }

        @Override // com.oudmon.ble.base.communication.file.SimpleCallback, com.oudmon.ble.base.communication.file.ICallback
        public void onUpdateTemperatureList(@Nullable final List<TemperatureOnceEntity> array) {
            final TemperatureRepository temperatureRepository = TemperatureRepository.this;
            ThreadExtKt.ktxRunOnBgSingle(this, new Function1<Callback, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$Callback$onUpdateTemperatureList$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TemperatureRepository.Callback callback) {
                    invoke2(callback);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull TemperatureRepository.Callback ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    List<TemperatureOnceEntity> list = array;
                    if (list == null) {
                        QcTemperatureDao qcTemperatureDao = temperatureRepository.temperatureDao;
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        String y_m_d = new DateUtil().getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        List<BodyTemperatureEntity> listQueryTemperatureListByFlag = qcTemperatureDao.queryTemperatureListByFlag(deviceAddressNoClear, y_m_d, 1);
                        if (listQueryTemperatureListByFlag != null) {
                            temperatureRepository.temperatureDao.deleteList(TypeIntrinsics.asMutableList(listQueryTemperatureListByFlag));
                        }
                        EventBus.getDefault().post(new ManualRefreshEvent());
                        return;
                    }
                    if (list.size() > 0) {
                        List<TemperatureOnceEntity> list2 = array;
                        TemperatureRepository temperatureRepository2 = temperatureRepository;
                        for (TemperatureOnceEntity temperatureOnceEntity : list2) {
                            DateUtil dateUtil = new DateUtil(temperatureOnceEntity.a, true);
                            String deviceAddressNoClear2 = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                            String y_m_d2 = dateUtil.getY_M_D();
                            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                            temperatureRepository2.temperatureDao.insert(new BodyTemperatureEntity(deviceAddressNoClear2, y_m_d2, dateUtil.getZeroTime(), temperatureOnceEntity.b, dateUtil.getTodayMin(), false, 1, new DateUtil().getUnixTimestamp()));
                        }
                        EventBus.getDefault().post(new ManualRefreshEvent());
                    }
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TemperatureRepository getGetInstance() {
            return (TemperatureRepository) TemperatureRepository.d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/TemperatureDownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2", f = "TemperatureRepository.kt", i = {0, 1}, l = {285, 285, 287}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends TemperatureDownResp>>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $lastSyncId;
        final /* synthetic */ long $uid;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/TemperatureDownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$1", f = "TemperatureRepository.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, List<? extends TemperatureDownResp>, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<TemperatureDownResp>>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<List<TemperatureDownResp>>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(3, continuation);
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, List<? extends TemperatureDownResp> list, Continuation<? super Unit> continuation) {
                return invoke2(coroutineScope, (List<TemperatureDownResp>) list, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List list = (List) this.L$0;
                    FlowCollector<NetState<List<TemperatureDownResp>>> flowCollector = this.$$this$flow;
                    NetState<List<TemperatureDownResp>> netState = new NetState<>(false, list, 0, false, 12, null);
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
            public final Object invoke2(@NotNull CoroutineScope coroutineScope, @NotNull List<TemperatureDownResp> list, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = list;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$2", f = "TemperatureRepository.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00932 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<List<TemperatureDownResp>>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00932(FlowCollector<? super NetState<List<TemperatureDownResp>>> flowCollector, Continuation<? super C00932> continuation) {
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
                    FlowCollector<NetState<List<TemperatureDownResp>>> flowCollector = this.$$this$flow;
                    NetState<List<TemperatureDownResp>> netState = new NetState<>(false, null, i2, true, 3, null);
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
                C00932 c00932 = new C00932(this.$$this$flow, continuation);
                c00932.I$0 = i;
                return c00932.invokeSuspend(Unit.a);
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends TemperatureDownResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<TemperatureDownResp>>>) flowCollector, continuation);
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
                com.qcwireless.smart.ui.base.bean.request.healthy.TemperatureDownloadRequest r1 = new com.qcwireless.smart.ui.base.bean.request.healthy.TemperatureDownloadRequest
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
                java.lang.Object r1 = r6.downTemperature(r1, r13)
                if (r1 != r0) goto L53
                return r0
            L53:
                r12 = r1
                r1 = r14
                r14 = r12
            L56:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$1
                r4.<init>(r1, r5)
                r13.L$0 = r1
                r13.label = r3
                java.lang.Object r14 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r14, r4, r13)
                if (r14 != r0) goto L68
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcResponse r14 = (com.qcwireless.smart.ui.base.api.QcResponse) r14
                com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$2$2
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
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<TemperatureDownResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/TemperatureDownResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$3", f = "TemperatureRepository.kt", i = {}, l = {291}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<List<? extends TemperatureDownResp>>>, Continuation<? super Unit>, Object> {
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
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends TemperatureDownResp>>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<TemperatureDownResp>>>) flowCollector, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<TemperatureDownResp>>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/TemperatureDownResp;", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$downTemperatureFromServer$4", f = "TemperatureRepository.kt", i = {}, l = {294}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<List<? extends TemperatureDownResp>>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super NetState<List<? extends TemperatureDownResp>>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super NetState<List<TemperatureDownResp>>>) flowCollector, th, continuation);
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
        public final Object invoke2(@NotNull FlowCollector<? super NetState<List<TemperatureDownResp>>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            anonymousClass4.L$1 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$2", f = "TemperatureRepository.kt", i = {0, 1}, l = {270, 270, 272}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nTemperatureRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemperatureRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository$updateTemperatureDetailToServer$2\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,432:1\n216#2,2:433\n*S KotlinDebug\n*F\n+ 1 TemperatureRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository$updateTemperatureDetailToServer$2\n*L\n263#1:433,2\n*E\n"})
    public static final class C06042 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$2$2", f = "TemperatureRepository.kt", i = {}, l = {271}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00942 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00942(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00942> continuation) {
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
                return new C00942(this.$$this$flow, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$2$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$2$3", f = "TemperatureRepository.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass3(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super AnonymousClass3> continuation) {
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
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$$this$flow, continuation);
                anonymousClass3.I$0 = i;
                return anonymousClass3.invokeSuspend(Unit.a);
            }
        }

        public C06042(Continuation<? super C06042> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06042 c06042 = TemperatureRepository.this.new C06042(continuation);
            c06042.L$0 = obj;
            return c06042;
        }

        /* JADX WARN: Removed duplicated region for block: B:39:0x014f A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 358
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository.C06042.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C06042) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$3", f = "TemperatureRepository.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06053 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C06053(Continuation<? super C06053> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C06053 c06053 = new C06053(continuation);
            c06053.L$0 = obj;
            return c06053;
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
            return ((C06053) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "e", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository$updateTemperatureDetailToServer$4", f = "TemperatureRepository.kt", i = {}, l = {280}, m = "invokeSuspend", n = {}, s = {})
    public static final class C06064 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C06064(Continuation<? super C06064> continuation) {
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
            C06064 c06064 = new C06064(continuation);
            c06064.L$0 = flowCollector;
            c06064.L$1 = th;
            return c06064.invokeSuspend(Unit.a);
        }
    }

    public TemperatureRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.temperatureDao = companion.getDatabase(companion2.getCONTEXT()).qcTemperatureDao();
        this.appTemperatureDao = companion.getDatabase(companion2.getCONTEXT()).qcAppManualTemperatureDao();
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

    @NotNull
    public final Map<String, Calendar> calendarTempDetail(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcTemperatureDao qcTemperatureDao = this.temperatureDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            List<BodyTemperatureEntity> listQueryTemperatureList = qcTemperatureDao.queryTemperatureList(deviceAddressNoClear, y_m_d);
            if (listQueryTemperatureList != null && !listQueryTemperatureList.isEmpty()) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<TemperatureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureRepository temperatureRepository) {
                invoke2(temperatureRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                QcTemperatureDao qcTemperatureDao = ktxRunOnBgSingleAnother.temperatureDao;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<BodyTemperatureEntity> listQueryTemperatureList = qcTemperatureDao.queryTemperatureList(deviceAddressNoClear, y_m_d);
                QcAppManualTemperatureDao qcAppManualTemperatureDao = ktxRunOnBgSingleAnother.appTemperatureDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                List<AppTemperatureEntity> listQueryByDate = qcAppManualTemperatureDao.queryByDate(deviceAddressNoClear2, y_m_d2);
                if (listQueryTemperatureList != null) {
                    ktxRunOnBgSingleAnother.temperatureDao.deleteList(TypeIntrinsics.asMutableList(listQueryTemperatureList));
                }
                if (listQueryByDate != null) {
                    ktxRunOnBgSingleAnother.appTemperatureDao.deleteList(TypeIntrinsics.asMutableList(listQueryByDate));
                }
            }
        });
    }

    @Nullable
    public final Object downTemperatureFromServer(long j, long j2, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(j, j2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository.downTemperatureFromServer.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<List<TemperatureDownResp>>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<List<TemperatureDownResp>> netState, @NotNull Continuation<? super Unit> continuation2) {
                List<TemperatureDownResp> listIsSuccess;
                if (netState.getRetCode() == 0 && (listIsSuccess = netState.isSuccess()) != null) {
                    try {
                        for (TemperatureDownResp temperatureDownResp : listIsSuccess) {
                            Iterator<Float> it = temperatureDownResp.getTemperatures().iterator();
                            int i = 0;
                            while (true) {
                                int i2 = i;
                                if (it.hasNext()) {
                                    i = i2 + 1;
                                    float fFloatValue = it.next().floatValue();
                                    if (fFloatValue > 20.0f) {
                                        DateUtil dateUtil = DateUtil.parse(temperatureDownResp.getDateStr(), DateUtil.DateFormater.dFyyyyMMdd);
                                        String deviceAddress = temperatureDownResp.getDeviceAddress();
                                        Intrinsics.checkNotNull(deviceAddress);
                                        try {
                                            TemperatureRepository.this.temperatureDao.insert(new BodyTemperatureEntity(deviceAddress, temperatureDownResp.getDateStr(), dateUtil.getZeroTime(), fFloatValue, i2, true, 0, new DateUtil().getUnixTimestamp()));
                                        } catch (Exception e) {
                                            e = e;
                                            e.printStackTrace();
                                            return Unit.a;
                                        }
                                    }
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

    public final void initData() {
        FileHandle.getInstance().clearCallback();
        FileHandle.getInstance().registerCallback(new Callback());
        FileHandle.getInstance().initRegister();
    }

    @NotNull
    public final List<AppTemperatureDetailBean> queryAppTemperatureByDateDetailResp(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcAppManualTemperatureDao qcAppManualTemperatureDao = this.appTemperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        Iterator<T> it = qcAppManualTemperatureDao.queryByDate(deviceAddressNoClear, y_m_d).iterator();
        while (it.hasNext()) {
            arrayList.add(new AppTemperatureDetailBean(r1.getTimestamp(), ((AppTemperatureEntity) it.next()).getTemperature()));
        }
        return arrayList;
    }

    @Nullable
    public final AppTemperatureEntity queryAppTemperatureLast(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        QcAppManualTemperatureDao qcAppManualTemperatureDao = this.appTemperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return qcAppManualTemperatureDao.queryLastData(deviceAddressNoClear, y_m_d);
    }

    @Nullable
    public final AppTemperatureEntity queryLastData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return this.appTemperatureDao.queryDataDate(mac);
    }

    @NotNull
    public final List<AppTemperatureEntity> queryManualAppTemperature(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        QcAppManualTemperatureDao qcAppManualTemperatureDao = this.appTemperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return qcAppManualTemperatureDao.queryDataLimit(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<AppTemperatureEntity> queryManualPressureAll(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        QcAppManualTemperatureDao qcAppManualTemperatureDao = this.appTemperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return qcAppManualTemperatureDao.queryByDate(deviceAddressNoClear, y_m_d);
    }

    @NotNull
    public final List<QTemperatureLineChartView.TemperatureDataBean> queryTemperatureByDate(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        ArrayList arrayList = new ArrayList();
        QcTemperatureDao qcTemperatureDao = this.temperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = dateUtil.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        List<BodyTemperatureEntity> listQueryTemperatureList = qcTemperatureDao.queryTemperatureList(deviceAddressNoClear, y_m_d);
        if (listQueryTemperatureList != null) {
            for (BodyTemperatureEntity bodyTemperatureEntity : listQueryTemperatureList) {
                if (bodyTemperatureEntity.getTemperature() > 20.0f) {
                    arrayList.add(new QTemperatureLineChartView.TemperatureDataBean(bodyTemperatureEntity.getMin(), bodyTemperatureEntity.getTemperature(), false));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<TemperatureDetailBean> queryTemperatureDetailByDate(@NotNull DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        ArrayList arrayList = new ArrayList();
        QcTemperatureDao qcTemperatureDao = this.temperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = dateUtil.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        List<BodyTemperatureEntity> listQueryTemperatureListDesc = qcTemperatureDao.queryTemperatureListDesc(deviceAddressNoClear, y_m_d);
        if (listQueryTemperatureListDesc != null) {
            for (BodyTemperatureEntity bodyTemperatureEntity : listQueryTemperatureListDesc) {
                if (bodyTemperatureEntity.getTemperature() > 20.0f) {
                    arrayList.add(new TemperatureDetailBean(bodyTemperatureEntity.getMin(), bodyTemperatureEntity.getTemperature()));
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<QTemperatureLineHomeChartView.TemperatureDataBean> queryTemperatureLast() {
        List<BodyTemperatureEntity> listQueryTemperatureList;
        ArrayList arrayList = new ArrayList();
        QcTemperatureDao qcTemperatureDao = this.temperatureDao;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        BodyTemperatureEntity bodyTemperatureEntityQueryTemperatureLast = qcTemperatureDao.queryTemperatureLast(companion.getInstance().getDeviceAddressNoClear());
        if (bodyTemperatureEntityQueryTemperatureLast != null && (listQueryTemperatureList = this.temperatureDao.queryTemperatureList(companion.getInstance().getDeviceAddressNoClear(), bodyTemperatureEntityQueryTemperatureLast.getDateStr())) != null) {
            for (BodyTemperatureEntity bodyTemperatureEntity : listQueryTemperatureList) {
                if (bodyTemperatureEntity.getTemperature() > 20.0f) {
                    arrayList.add(new QTemperatureLineHomeChartView.TemperatureDataBean(bodyTemperatureEntity.getMin(), bodyTemperatureEntity.getTemperature(), false, bodyTemperatureEntity.getUnixTime()));
                }
            }
        }
        return arrayList;
    }

    public final void saveManualTemperature(final long dataTime, final float value) {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<TemperatureRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository.saveManualTemperature.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureRepository temperatureRepository) {
                invoke2(temperatureRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                DateUtil dateUtil = new DateUtil(dataTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingleAnother.appTemperatureDao.insert(new AppTemperatureEntity(deviceAddressNoClear, y_m_d, (int) dataTime, value));
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    public final void syncAutoCheckTemperature() {
        QcTemperatureDao qcTemperatureDao = this.temperatureDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = new DateUtil().getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        BodyTemperatureEntity bodyTemperatureEntityQueryTemperatureLastByDate = qcTemperatureDao.queryTemperatureLastByDate(deviceAddressNoClear, y_m_d);
        if (bodyTemperatureEntityQueryTemperatureLastByDate == null) {
            FileHandle.getInstance().startObtainTemperatureSeries(6);
        } else if (DateUtil.isSameDay(new Date(), new DateUtil(bodyTemperatureEntityQueryTemperatureLastByDate.getLastSyncTime(), true).toDate())) {
            FileHandle.getInstance().startObtainTemperatureSeries(2);
        } else {
            FileHandle.getInstance().startObtainTemperatureSeries(6);
        }
    }

    public final void syncSingleCheckTemperature(int index) {
        FileHandle.getInstance().startObtainTemperatureOnce(index);
    }

    public final void syncTodayTemperature() {
        FileHandle.getInstance().startObtainTemperatureSeries(0);
    }

    @Nullable
    public final Object updateTemperatureDetailToServer(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C06042(null)), new C06053(null)), Dispatchers.getIO()), new C06064(null));
    }
}
