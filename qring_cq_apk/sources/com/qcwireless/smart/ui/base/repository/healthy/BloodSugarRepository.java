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
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarContinuousDao;
import com.qcwireless.smart.ui.base.repository.dao.QcAppManualSugarDao;
import com.qcwireless.smart.ui.base.repository.dao.QcBloodSugarDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarContinuousEntity;
import com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarEntity;
import com.qcwireless.smart.ui.base.repository.entity.BloodSugarEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.view.QBloodSugarLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QBloodSugarLineChartView;
import com.qcwireless.smart.ui.home.bloodsugar.bean.BloodSugarDetailBean;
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
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 B2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001eJ#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00162\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u0019J\u000f\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\b¢\u0006\u0004\b#\u0010\u0003J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'J#\u0010,\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00062\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b.\u0010\nJ\u001b\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001c0$2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b1\u00102J)\u00104\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010032\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b4\u00105R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "", "<init>", "()V", "", "dataTime", "", "value", "", "querySugarByDate", "(JI)V", "year", "month", "day", "", "text", "Lcom/haibin/calendarview/Calendar;", "getSchemeCalendar", "(IIILjava/lang/String;)Lcom/haibin/calendarview/Calendar;", "mac", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "Lcom/qcwireless/smart/ui/base/view/QBloodSugarLineChartView$DataBean;", "queryBloodSugarByDate", "(Ljava/lang/String;Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "Lcom/qcwireless/smart/ui/home/bloodsugar/bean/BloodSugarDetailBean;", "queryBloodSugarByDateDetailAll", "Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarEntity;", "queryManualBloodSugar", "(Ljava/lang/String;)Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarEntity;", "queryBloodSugarByDateDetail", "Lcom/qcwireless/smart/ui/base/repository/entity/BloodSugarEntity;", "queryLastBloodSugarDate", "()Lcom/qcwireless/smart/ui/base/repository/entity/BloodSugarEntity;", "deleteData", "", "Lcom/qcwireless/smart/ui/base/view/QBloodSugarLineChartHomeView$DataBean;", "queryLastBloodSugar", "(Ljava/lang/String;)Ljava/util/List;", "offset", "Lcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;", "Lcom/oudmon/ble/base/communication/rsp/ReadBlePressureRsp;", "result", "syncBloodSugar", "(ILcom/qcwireless/smart/ui/base/repository/base/BaseDeviceResult;)V", "saveManualSugar", "queryManualAppSugar", "(Lcom/oudmon/qc_utils/date/DateUtil;)Ljava/util/List;", "queryAppSugarLast", "()Lcom/qcwireless/smart/ui/base/repository/entity/AppBloodSugarEntity;", "", "calendarBloodSugar", "(II)Ljava/util/Map;", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodSugarDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcBloodSugarDao;", "bloodSugarDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarDao;", "qcAppManualSugarDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarContinuousDao;", "c", "Lcom/qcwireless/smart/ui/base/repository/dao/QcAppManualSugarContinuousDao;", "qcAppManualSugarContinuousDao", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBloodSugarRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BloodSugarRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,342:1\n1863#2,2:343\n1863#2,2:345\n1863#2,2:347\n1019#2,2:349\n1863#2,2:351\n*S KotlinDebug\n*F\n+ 1 BloodSugarRepository.kt\ncom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository\n*L\n65#1:343,2\n84#1:345,2\n118#1:347,2\n127#1:349,2\n182#1:351,2\n*E\n"})
public final class BloodSugarRepository {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy e = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<BloodSugarRepository>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final BloodSugarRepository invoke() {
            return new BloodSugarRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcBloodSugarDao bloodSugarDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcAppManualSugarDao qcAppManualSugarDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final BloodSugarRepository getGetInstance() {
            return (BloodSugarRepository) BloodSugarRepository.e.getValue();
        }

        private Companion() {
        }
    }

    public BloodSugarRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.bloodSugarDao = companion.getDatabase(companion2.getCONTEXT()).qcBloodSugar();
        this.qcAppManualSugarDao = companion.getDatabase(companion2.getCONTEXT()).qcAppManualSugarDao();
        this.qcAppManualSugarContinuousDao = companion.getDatabase(companion2.getCONTEXT()).qcAppManualSugarContinuousDao();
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
    public final void querySugarByDate(long dataTime, int value) {
        DateUtil dateUtil = new DateUtil(dataTime, true);
        QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao = this.qcAppManualSugarContinuousDao;
        UserConfig.Companion companion = UserConfig.INSTANCE;
        String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
        String y_m_d = dateUtil.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        AppBloodSugarContinuousEntity appBloodSugarContinuousEntityQueryDataDate = qcAppManualSugarContinuousDao.queryDataDate(deviceAddressNoClear, y_m_d, dateUtil.getHour());
        if (appBloodSugarContinuousEntityQueryDataDate == null) {
            String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
            String y_m_d2 = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
            appBloodSugarContinuousEntityQueryDataDate = new AppBloodSugarContinuousEntity(deviceAddressNoClear2, y_m_d2, (int) dateUtil.getUnixTimestamp(), value, value, dateUtil.getHour());
        } else {
            int minSugar = appBloodSugarContinuousEntityQueryDataDate.getMinSugar();
            int maxSugar = appBloodSugarContinuousEntityQueryDataDate.getMaxSugar();
            if (value < minSugar) {
                appBloodSugarContinuousEntityQueryDataDate.setMinSugar(value);
            }
            if (value > maxSugar) {
                appBloodSugarContinuousEntityQueryDataDate.setMaxSugar(value);
            }
        }
        this.qcAppManualSugarContinuousDao.insert(appBloodSugarContinuousEntityQueryDataDate);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncBloodSugar$lambda$5(BloodSugarRepository this$0, BaseDeviceResult result, int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(result, "$result");
        if (i == 71) {
            int iBytesToInt = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 4)) / 49;
            int i2 = 0;
            while (i2 < iBytesToInt) {
                int i3 = (i2 * 49) + 6;
                i2++;
                byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i3, (i2 * 49) + 6);
                XLog.i(bArrCopyOfRange);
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
                ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodSugarRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository$syncBloodSugar$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodSugarRepository bloodSugarRepository) {
                        invoke2(bloodSugarRepository);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodSugarRepository ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        String y_m_d = dateUtil.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        BloodSugarEntity bloodSugarEntity = new BloodSugarEntity(deviceAddressNoClear, y_m_d, MoshiUtilsKt.toJson(arrayList2), MoshiUtilsKt.toJson(arrayList), dateUtil.getZeroTime(), false, new DateUtil().getUnixTimestamp());
                        XLog.i(bloodSugarEntity);
                        ktxRunOnBgSingle.bloodSugarDao.insert(bloodSugarEntity);
                    }
                });
            }
            if (iBytesToInt == 0) {
                ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<BloodSugarRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository$syncBloodSugar$1$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodSugarRepository bloodSugarRepository) {
                        invoke2(bloodSugarRepository);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodSugarRepository ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        QcBloodSugarDao qcBloodSugarDao = ktxRunOnBgSingle.bloodSugarDao;
                        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                        String y_m_d = new DateUtil().getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        BloodSugarEntity bloodSugarEntityQueryBloodSugarByDate = qcBloodSugarDao.queryBloodSugarByDate(deviceAddressNoClear, y_m_d);
                        if (bloodSugarEntityQueryBloodSugarByDate != null) {
                            ktxRunOnBgSingle.bloodSugarDao.delete(bloodSugarEntityQueryBloodSugarByDate);
                        }
                    }
                });
            }
            result.result(0, new ReadBlePressureRsp());
        }
    }

    @NotNull
    public final Map<String, Calendar> calendarBloodSugar(int year, int month) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DateUtil dateUtil = new DateUtil(year, month, 1);
        for (int i = 1; i < 32; i++) {
            QcBloodSugarDao qcBloodSugarDao = this.bloodSugarDao;
            String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
            String y_m_d = dateUtil.getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            if (qcBloodSugarDao.queryBloodSugarByDate(deviceAddressNoClear, y_m_d) != null) {
                String string = getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), "").toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put(string, getSchemeCalendar(dateUtil.getYear(), dateUtil.getMonth(), dateUtil.getDay(), ""));
            }
            dateUtil.addDay(1);
        }
        return linkedHashMap;
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<BloodSugarRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarRepository bloodSugarRepository) {
                invoke2(bloodSugarRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                QcAppManualSugarDao qcAppManualSugarDao = ktxRunOnBgSingleAnother.qcAppManualSugarDao;
                UserConfig.Companion companion = UserConfig.INSTANCE;
                String deviceAddressNoClear = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                List<AppBloodSugarEntity> listQueryByDate = qcAppManualSugarDao.queryByDate(deviceAddressNoClear, y_m_d);
                if (!listQueryByDate.isEmpty()) {
                    QcAppManualSugarDao qcAppManualSugarDao2 = ktxRunOnBgSingleAnother.qcAppManualSugarDao;
                    Intrinsics.checkNotNull(listQueryByDate, "null cannot be cast to non-null type kotlin.collections.MutableList<com.qcwireless.smart.ui.base.repository.entity.AppBloodSugarEntity>");
                    qcAppManualSugarDao2.deleteList(TypeIntrinsics.asMutableList(listQueryByDate));
                }
                QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao = ktxRunOnBgSingleAnother.qcAppManualSugarContinuousDao;
                String deviceAddressNoClear2 = companion.getInstance().getDeviceAddressNoClear();
                String y_m_d2 = new DateUtil().getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                List<AppBloodSugarContinuousEntity> listQueryBloodSugarByDate = qcAppManualSugarContinuousDao.queryBloodSugarByDate(deviceAddressNoClear2, y_m_d2);
                if (listQueryBloodSugarByDate != null) {
                    ktxRunOnBgSingleAnother.qcAppManualSugarContinuousDao.deleteList(TypeIntrinsics.asMutableList(listQueryBloodSugarByDate));
                }
            }
        });
    }

    @Nullable
    public final AppBloodSugarEntity queryAppSugarLast() {
        return this.qcAppManualSugarDao.queryLastDataTimesTamp(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<QBloodSugarLineChartView.DataBean> queryBloodSugarByDate(@NotNull String mac, @NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao = this.qcAppManualSugarContinuousDao;
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        List<AppBloodSugarContinuousEntity> listQueryBloodSugarByDate = qcAppManualSugarContinuousDao.queryBloodSugarByDate(mac, y_m_d);
        if (listQueryBloodSugarByDate != null) {
            Iterator<T> it = listQueryBloodSugarByDate.iterator();
            while (it.hasNext()) {
                float f = 10;
                arrayList.add(new QBloodSugarLineChartView.DataBean(((AppBloodSugarContinuousEntity) it.next()).getHour() * 3600, (r8.getMinSugar() * 1.0f) / f, (r8.getMaxSugar() * 1.0f) / f));
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<BloodSugarDetailBean> queryBloodSugarByDateDetail(@NotNull String mac, @NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao = this.qcAppManualSugarContinuousDao;
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        List<AppBloodSugarContinuousEntity> listQueryBloodSugarByDate = qcAppManualSugarContinuousDao.queryBloodSugarByDate(mac, y_m_d);
        if (listQueryBloodSugarByDate != null) {
            Iterator<T> it = listQueryBloodSugarByDate.iterator();
            while (it.hasNext()) {
                float f = 10;
                arrayList.add(new BloodSugarDetailBean(((AppBloodSugarContinuousEntity) it.next()).getHour() * 3600, (r8.getMinSugar() * 1.0f) / f, (r8.getMaxSugar() * 1.0f) / f));
            }
        }
        if (arrayList.size() > 1) {
            CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository$queryBloodSugarByDateDetail$$inlined$sortByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((BloodSugarDetailBean) t2).getSeconds()), Integer.valueOf(((BloodSugarDetailBean) t).getSeconds()));
                }
            });
        }
        return arrayList;
    }

    @NotNull
    public final List<BloodSugarDetailBean> queryBloodSugarByDateDetailAll(@NotNull String mac, @NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(date, "date");
        ArrayList arrayList = new ArrayList();
        QcAppManualSugarDao qcAppManualSugarDao = this.qcAppManualSugarDao;
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        Iterator<T> it = qcAppManualSugarDao.queryByDate(mac, y_m_d).iterator();
        while (it.hasNext()) {
            float f = 10;
            arrayList.add(new BloodSugarDetailBean(((AppBloodSugarEntity) it.next()).getTimestamp(), (r8.getSugar() * 1.0f) / f, (r8.getSugar() * 1.0f) / f));
        }
        return arrayList;
    }

    @NotNull
    public final List<QBloodSugarLineChartHomeView.DataBean> queryLastBloodSugar(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        ArrayList arrayList = new ArrayList();
        BloodSugarEntity bloodSugarEntityQueryLastBloodSugarDate = queryLastBloodSugarDate();
        String y_m_d = new DateUtil().getY_M_D();
        long unixTimestamp = new DateUtil().getUnixTimestamp();
        if (bloodSugarEntityQueryLastBloodSugarDate != null) {
            y_m_d = bloodSugarEntityQueryLastBloodSugarDate.getDateStr();
            unixTimestamp = bloodSugarEntityQueryLastBloodSugarDate.getUnixTime();
        }
        QcAppManualSugarContinuousDao qcAppManualSugarContinuousDao = this.qcAppManualSugarContinuousDao;
        Intrinsics.checkNotNull(y_m_d);
        List<AppBloodSugarContinuousEntity> listQueryBloodSugarByDate = qcAppManualSugarContinuousDao.queryBloodSugarByDate(mac, y_m_d);
        if (listQueryBloodSugarByDate != null) {
            Iterator<T> it = listQueryBloodSugarByDate.iterator();
            while (it.hasNext()) {
                float f = 10;
                arrayList.add(new QBloodSugarLineChartHomeView.DataBean(((AppBloodSugarContinuousEntity) it.next()).getHour() * 3600, (r1.getMinSugar() * 1.0f) / f, (r1.getMaxSugar() * 1.0f) / f, (int) unixTimestamp));
            }
        }
        return arrayList;
    }

    @Nullable
    public final BloodSugarEntity queryLastBloodSugarDate() {
        return this.bloodSugarDao.queryBloodSugarByDateDesc(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
    }

    @NotNull
    public final List<AppBloodSugarEntity> queryManualAppSugar(@NotNull DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        QcAppManualSugarDao qcAppManualSugarDao = this.qcAppManualSugarDao;
        String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
        String y_m_d = date.getY_M_D();
        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
        return qcAppManualSugarDao.queryDataLimit(deviceAddressNoClear, y_m_d);
    }

    @Nullable
    public final AppBloodSugarEntity queryManualBloodSugar(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        return this.qcAppManualSugarDao.queryLastDataTimesTamp(mac);
    }

    public final void saveManualSugar(final long dataTime, final int value) {
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<BloodSugarRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository.saveManualSugar.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarRepository bloodSugarRepository) {
                invoke2(bloodSugarRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarRepository ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                DateUtil dateUtil = new DateUtil(dataTime, true);
                String deviceAddressNoClear = UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear();
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                ktxRunOnBgSingleAnother.qcAppManualSugarDao.insert(new AppBloodSugarEntity(deviceAddressNoClear, y_m_d, (int) dataTime, value));
                ktxRunOnBgSingleAnother.querySugarByDate(dataTime, value);
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }

    public final void syncBloodSugar(int offset, @NotNull final BaseDeviceResult<ReadBlePressureRsp> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        LargeDataHandler.getInstance().syncBloodSugar(offset, new ILargeDataResponse() { // from class: com.realsil.sdk.bbpro.x4.d
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public final void parseData(int i, byte[] bArr) {
                BloodSugarRepository.syncBloodSugar$lambda$5(this.a, result, i, bArr);
            }
        });
    }
}
