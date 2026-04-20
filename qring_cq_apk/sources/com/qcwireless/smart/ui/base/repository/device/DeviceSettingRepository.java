package com.qcwireless.smart.ui.base.repository.device;

import android.text.TextUtils;
import com.bumptech.glide.request.target.Target;
import com.elvishew.xlog.XLog;
import com.google.firebase.messaging.Constants;
import com.qcwireless.smart.QCApplication;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.bean.device.DevicePictureBean;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.bean.response.device.DevicePictureResp;
import com.qcwireless.smart.ui.base.bean.response.device.FirmwareOtaResp;
import com.qcwireless.smart.ui.base.bean.response.healthy.ShowPageResp;
import com.qcwireless.smart.ui.base.bean.weather.MyLocationBean;
import com.qcwireless.smart.ui.base.repository.dao.QcDatabase;
import com.qcwireless.smart.ui.base.repository.dao.QcDeviceDao;
import com.qcwireless.smart.ui.base.repository.dao.QcDeviceSettingDao;
import com.qcwireless.smart.ui.base.repository.entity.ContactsEntity;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.QcDeviceEntity;
import com.qcwireless.smart.ui.base.repository.mine.NetState;
import com.qcwireless.smart.ui.device.more.ecard.bean.SoftwareLinks;
import com.qcwireless.smart.ui.home.healthy.bean.DFUInformationBean;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 `2\u00020\u0001:\u0001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\u0012H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ+\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010\u0018J#\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010$0!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b%\u0010\u0018J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010(\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\"¢\u0006\u0004\b(\u0010+J#\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b,\u0010\u0018J\u0015\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u000f¢\u0006\u0004\b.\u0010/J#\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001000!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b1\u0010\u0018J#\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001020!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\b3\u0010\u0018J\u001d\u00105\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00152\u0006\u00104\u001a\u000202¢\u0006\u0004\b5\u00106J\u0015\u00108\u001a\u00020\u00062\u0006\u00107\u001a\u000200¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u00020\u0006¢\u0006\u0004\b<\u0010\u0003J\u001b\u0010?\u001a\u00020\u00062\f\u00107\u001a\b\u0012\u0004\u0012\u00020>0=¢\u0006\u0004\b?\u0010@J#\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bA\u0010\u0018J#\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bB\u0010\u0018J)\u0010C\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020>\u0018\u00010=0!2\u0006\u0010 \u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bC\u0010\u0018J\u001d\u0010G\u001a\u00020F2\u0006\u0010D\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u0015¢\u0006\u0004\bG\u0010HJ'\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0J0!2\u0006\u0010I\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bL\u0010\u0018J\u001b\u0010M\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bM\u0010\u0018J/\u0010P\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0J0!2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ/\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020O0J0!2\u0006\u0010I\u001a\u00020\u00152\u0006\u0010N\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bR\u0010QJ'\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150J0!2\u0006\u0010S\u001a\u00020\u0015H\u0086@ø\u0001\u0000¢\u0006\u0004\bT\u0010\u0018J\u001f\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020U0J0!H\u0086@ø\u0001\u0000¢\u0006\u0004\bV\u0010\u0014J\u001f\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040J0!H\u0086@ø\u0001\u0000¢\u0006\u0004\bW\u0010\u0014R\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010_\u001a\u00020\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006b"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "", "<init>", "()V", "", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "", "saveDeviceDisplay", "(I)V", "Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinks;", "links", "saveSoftwareQrCode", "(Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinks;)V", "Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;", "device", "", "insertDevice", "(Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getAllDevicesOrderByUpdateTimeAsc", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "deviceAddress", "getDeviceByAddress", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newTime", "updateDeviceTime", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "localUrl", "remoteUrl", "updateDeviceImageUrls", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mac", "Lkotlinx/coroutines/flow/Flow;", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "getDeviceSetting", "Lcom/qcwireless/smart/ui/home/healthy/bean/DFUInformationBean;", "getFirmwareInfo", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;", "deviceSettingEntity", "saveDeviceSetting", "(Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;)V", "deviceSetting", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "getSyncHistoryDataInfo", "unixTime", "saveSyncHistoryDataInfo", "(J)V", "Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;", "getDevicePictureFromLocal", "Lcom/qcwireless/smart/ui/base/bean/weather/MyLocationBean;", "getDeviceLocation", "locationBean", "saveDeviceLocation", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/weather/MyLocationBean;)V", "bean", "saveDevicePicture", "(Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;)V", "deleteDeviceFromUser", "(Lcom/qcwireless/smart/ui/base/repository/entity/QcDeviceEntity;)V", "deleteData", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "saveContact", "(Ljava/util/List;)V", "getDeviceDisplay", "getSoftwareQrCode", "getDeviceContact", "currentVersion", "remoteVersion", "", "compareVersion", "(Ljava/lang/String;Ljava/lang/String;)Z", "hardwareVersion", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;", "getDevicePictureFromServer", "getDeviceConfig", "romVersion", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "checkOtaFromServer", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkOtaFromServerChina", "name", "getDeviceScanConfigFromServer", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;", "getShowPage", "getAppUpgrade", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "a", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceSettingDao;", "qcDeviceSettingDao", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceDao;", "b", "Lcom/qcwireless/smart/ui/base/repository/dao/QcDeviceDao;", "qcDeviceDao", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceSettingRepository.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 5 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 6 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,499:1\n49#2:500\n51#2:504\n49#2:505\n51#2:509\n49#2:510\n51#2:514\n49#2:515\n51#2:519\n49#2:520\n51#2:524\n49#2:525\n51#2:529\n49#2:530\n51#2:534\n49#2:535\n51#2:539\n46#3:501\n51#3:503\n46#3:506\n51#3:508\n46#3:511\n51#3:513\n46#3:516\n51#3:518\n46#3:521\n51#3:523\n46#3:526\n51#3:528\n46#3:531\n51#3:533\n46#3:536\n51#3:538\n105#4:502\n105#4:507\n105#4:512\n105#4:517\n105#4:522\n105#4:527\n105#4:532\n105#4:537\n108#5:540\n80#5,22:541\n108#5:563\n80#5,22:564\n37#6,2:586\n37#6,2:588\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n76#1:500\n76#1:504\n97#1:505\n97#1:509\n138#1:510\n138#1:514\n159#1:515\n159#1:519\n173#1:520\n173#1:524\n244#1:525\n244#1:529\n268#1:530\n268#1:534\n280#1:535\n280#1:539\n76#1:501\n76#1:503\n97#1:506\n97#1:508\n138#1:511\n138#1:513\n159#1:516\n159#1:518\n173#1:521\n173#1:523\n244#1:526\n244#1:528\n268#1:531\n268#1:533\n280#1:536\n280#1:538\n76#1:502\n97#1:507\n138#1:512\n159#1:517\n173#1:522\n244#1:527\n268#1:532\n280#1:537\n295#1:540\n295#1:541,22\n296#1:563\n296#1:564,22\n297#1:586,2\n298#1:588,2\n*E\n"})
public final class DeviceSettingRepository {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<DeviceSettingRepository>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final DeviceSettingRepository invoke() {
            return new DeviceSettingRepository();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final QcDeviceSettingDao qcDeviceSettingDao;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final QcDeviceDao qcDeviceDao;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "getGetInstance", "()Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DeviceSettingRepository getGetInstance() {
            return (DeviceSettingRepository) DeviceSettingRepository.d.getValue();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$2", f = "DeviceSettingRepository.kt", i = {1, 2}, l = {363, 371, 380, 382}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<FlowCollector<? super NetState<FirmwareOtaResp>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        final /* synthetic */ String $romVersion;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "otaResp", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {381}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, FirmwareOtaResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<FirmwareOtaResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    FirmwareOtaResp firmwareOtaResp = (FirmwareOtaResp) this.L$0;
                    FlowCollector<NetState<FirmwareOtaResp>> flowCollector = this.$$this$flow;
                    NetState<FirmwareOtaResp> netState = new NetState<>(false, firmwareOtaResp, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull FirmwareOtaResp firmwareOtaResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = firmwareOtaResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {383}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00652 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<FirmwareOtaResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00652(FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, Continuation<? super C00652> continuation) {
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
                    FlowCollector<NetState<FirmwareOtaResp>> flowCollector = this.$$this$flow;
                    NetState<FirmwareOtaResp> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00652 c00652 = new C00652(this.$$this$flow, continuation);
                c00652.I$0 = i;
                return c00652.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, String str2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
            this.$romVersion = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$hardwareVersion, this.$romVersion, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00cd A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 230
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<FlowCollector<? super NetState<FirmwareOtaResp>>, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServer$4", f = "DeviceSettingRepository.kt", i = {}, l = {391}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass4 extends SuspendLambda implements Function3<FlowCollector<? super NetState<FirmwareOtaResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(continuation);
            anonymousClass4.L$0 = flowCollector;
            return anonymousClass4.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$2", f = "DeviceSettingRepository.kt", i = {1, 2}, l = {397, 405, 414, 416}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C04722 extends SuspendLambda implements Function2<FlowCollector<? super NetState<FirmwareOtaResp>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        final /* synthetic */ String $romVersion;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "otaResp", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {415}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, FirmwareOtaResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<FirmwareOtaResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    FirmwareOtaResp firmwareOtaResp = (FirmwareOtaResp) this.L$0;
                    FlowCollector<NetState<FirmwareOtaResp>> flowCollector = this.$$this$flow;
                    NetState<FirmwareOtaResp> netState = new NetState<>(false, firmwareOtaResp, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull FirmwareOtaResp firmwareOtaResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = firmwareOtaResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {417}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00662 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<FirmwareOtaResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00662(FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, Continuation<? super C00662> continuation) {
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
                    FlowCollector<NetState<FirmwareOtaResp>> flowCollector = this.$$this$flow;
                    NetState<FirmwareOtaResp> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00662 c00662 = new C00662(this.$$this$flow, continuation);
                c00662.I$0 = i;
                return c00662.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04722(String str, String str2, Continuation<? super C04722> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
            this.$romVersion = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04722 c04722 = new C04722(this.$hardwareVersion, this.$romVersion, continuation);
            c04722.L$0 = obj;
            return c04722;
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00cf A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 233
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.C04722.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04722) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04733 extends SuspendLambda implements Function2<FlowCollector<? super NetState<FirmwareOtaResp>>, Continuation<? super Unit>, Object> {
        int label;

        public C04733(Continuation<? super C04733> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04733(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04733) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/FirmwareOtaResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$checkOtaFromServerChina$4", f = "DeviceSettingRepository.kt", i = {}, l = {425}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04744 extends SuspendLambda implements Function3<FlowCollector<? super NetState<FirmwareOtaResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04744(Continuation<? super C04744> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<FirmwareOtaResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04744 c04744 = new C04744(continuation);
            c04744.L$0 = flowCollector;
            return c04744.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2", f = "DeviceSettingRepository.kt", i = {0, 1}, l = {479, 479, 481}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C04762 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {480}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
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
                    int i2 = this.I$0;
                    FlowCollector<NetState<Integer>> flowCollector = this.$$this$flow;
                    NetState<Integer> netState = new NetState<>(false, Boxing.boxInt(i2), 0, false, 9, null);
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.I$0 = i;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {482}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00672 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00672(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00672> continuation) {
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
                    NetState<Integer> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00672 c00672 = new C00672(this.$$this$flow, continuation);
                c00672.I$0 = i;
                return c00672.invokeSuspend(Unit.a);
            }
        }

        public C04762(Continuation<? super C04762> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04762 c04762 = new C04762(continuation);
            c04762.L$0 = obj;
            return c04762;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.String r0 = "getApplication(...)"
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L34
                if (r2 == r5) goto L2c
                if (r2 == r4) goto L24
                if (r2 != r3) goto L1c
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L19
                goto La9
            L19:
                r11 = move-exception
                goto La6
            L1c:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L24:
                java.lang.Object r0 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L19
                goto L94
            L2c:
                java.lang.Object r0 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L19
                goto L82
            L34:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                com.qcwireless.smart.QJavaApplication r2 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L19
                android.app.Application r2 = r2.getApplication()     // Catch: java.lang.Exception -> L19
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)     // Catch: java.lang.Exception -> L19
                java.lang.String r2 = com.qcwireless.smart.base.view.GlobalKt.getAppName(r2)     // Catch: java.lang.Exception -> L19
                com.qcwireless.smart.QJavaApplication r7 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L19
                android.app.Application r7 = r7.getApplication()     // Catch: java.lang.Exception -> L19
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Exception -> L19
                int r7 = com.qcwireless.smart.base.view.GlobalKt.getVersionCode(r7)     // Catch: java.lang.Exception -> L19
                com.qcwireless.smart.QJavaApplication r8 = com.qcwireless.smart.QJavaApplication.getInstance()     // Catch: java.lang.Exception -> L19
                android.app.Application r8 = r8.getApplication()     // Catch: java.lang.Exception -> L19
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)     // Catch: java.lang.Exception -> L19
                java.lang.String r0 = com.qcwireless.smart.base.view.GlobalKt.getVersionName(r8)     // Catch: java.lang.Exception -> L19
                com.qcwireless.smart.ui.base.bean.request.app.AppVersionRequest r8 = new com.qcwireless.smart.ui.base.bean.request.app.AppVersionRequest     // Catch: java.lang.Exception -> L19
                r8.<init>(r2, r7, r0)     // Catch: java.lang.Exception -> L19
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r0 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L19
                r2 = 0
                com.qcwireless.smart.ui.base.api.QcService r0 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r0, r2, r5, r6)     // Catch: java.lang.Exception -> L19
                r10.L$0 = r11     // Catch: java.lang.Exception -> L19
                r10.label = r5     // Catch: java.lang.Exception -> L19
                java.lang.Object r0 = r0.appLastVersion(r8, r10)     // Catch: java.lang.Exception -> L19
                if (r0 != r1) goto L7f
                return r1
            L7f:
                r9 = r0
                r0 = r11
                r11 = r9
            L82:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L19
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$1 r2 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$1     // Catch: java.lang.Exception -> L19
                r2.<init>(r0, r6)     // Catch: java.lang.Exception -> L19
                r10.L$0 = r0     // Catch: java.lang.Exception -> L19
                r10.label = r4     // Catch: java.lang.Exception -> L19
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r11, r2, r10)     // Catch: java.lang.Exception -> L19
                if (r11 != r1) goto L94
                return r1
            L94:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L19
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$2 r2 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$2$2     // Catch: java.lang.Exception -> L19
                r2.<init>(r0, r6)     // Catch: java.lang.Exception -> L19
                r10.L$0 = r6     // Catch: java.lang.Exception -> L19
                r10.label = r3     // Catch: java.lang.Exception -> L19
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r11, r2, r10)     // Catch: java.lang.Exception -> L19
                if (r11 != r1) goto La9
                return r1
            La6:
                r11.printStackTrace()
            La9:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.C04762.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04762) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04773 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        int label;

        public C04773(Continuation<? super C04773> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04773(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04773) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getAppUpgrade$4", f = "DeviceSettingRepository.kt", i = {}, l = {490}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04784 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04784(Continuation<? super C04784> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
            C04784 c04784 = new C04784(continuation);
            c04784.L$0 = flowCollector;
            return c04784.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2", f = "DeviceSettingRepository.kt", i = {1, 2}, l = {340, 344, 344, 346}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C04792 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {345}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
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
                    int i2 = this.I$0;
                    FlowCollector<NetState<Integer>> flowCollector = this.$$this$flow;
                    NetState<Integer> netState = new NetState<>(false, Boxing.boxInt(i2), 0, false, 9, null);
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
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.I$0 = i;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {347}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00682 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<Integer>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00682(FlowCollector<? super NetState<Integer>> flowCollector, Continuation<? super C00682> continuation) {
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
                    NetState<Integer> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00682 c00682 = new C00682(this.$$this$flow, continuation);
                c00682.I$0 = i;
                return c00682.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04792(String str, Continuation<? super C04792> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04792 c04792 = new C04792(this.$hardwareVersion, continuation);
            c04792.L$0 = obj;
            return c04792;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) throws java.lang.Throwable {
            /*
                r16 = this;
                r1 = r16
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r1.label
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                r7 = 0
                if (r2 == 0) goto L3f
                if (r2 == r6) goto L3b
                if (r2 == r5) goto L31
                if (r2 == r4) goto L27
                if (r2 != r3) goto L1f
                kotlin.ResultKt.throwOnFailure(r17)     // Catch: java.lang.Exception -> L1c
                goto La3
            L1c:
                r0 = move-exception
                goto La0
            L1f:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r2)
                throw r0
            L27:
                java.lang.Object r2 = r1.L$0
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.ResultKt.throwOnFailure(r17)     // Catch: java.lang.Exception -> L1c
                r4 = r17
                goto L8e
            L31:
                java.lang.Object r2 = r1.L$0
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                kotlin.ResultKt.throwOnFailure(r17)     // Catch: java.lang.Exception -> L1c
                r5 = r17
                goto L7c
            L3b:
                kotlin.ResultKt.throwOnFailure(r17)
                goto L65
            L3f:
                kotlin.ResultKt.throwOnFailure(r17)
                java.lang.Object r2 = r1.L$0
                kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
                java.lang.String r8 = r1.$hardwareVersion
                int r8 = r8.length()
                if (r8 != 0) goto L68
                com.qcwireless.smart.ui.base.repository.mine.NetState r3 = new com.qcwireless.smart.ui.base.repository.mine.NetState
                r14 = 11
                r15 = 0
                r10 = 0
                r11 = 0
                r12 = -10001(0xffffffffffffd8ef, float:NaN)
                r13 = 0
                r9 = r3
                r9.<init>(r10, r11, r12, r13, r14, r15)
                r1.label = r6
                java.lang.Object r2 = r2.emit(r3, r1)
                if (r2 != r0) goto L65
                return r0
            L65:
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            L68:
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r8 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L1c
                r9 = 0
                com.qcwireless.smart.ui.base.api.QcService r6 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r8, r9, r6, r7)     // Catch: java.lang.Exception -> L1c
                java.lang.String r8 = r1.$hardwareVersion     // Catch: java.lang.Exception -> L1c
                r1.L$0 = r2     // Catch: java.lang.Exception -> L1c
                r1.label = r5     // Catch: java.lang.Exception -> L1c
                java.lang.Object r5 = r6.getDeviceConfig(r8, r1)     // Catch: java.lang.Exception -> L1c
                if (r5 != r0) goto L7c
                return r0
            L7c:
                com.qcwireless.smart.ui.base.api.QcResponse r5 = (com.qcwireless.smart.ui.base.api.QcResponse) r5     // Catch: java.lang.Exception -> L1c
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$1 r6 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$1     // Catch: java.lang.Exception -> L1c
                r6.<init>(r2, r7)     // Catch: java.lang.Exception -> L1c
                r1.L$0 = r2     // Catch: java.lang.Exception -> L1c
                r1.label = r4     // Catch: java.lang.Exception -> L1c
                java.lang.Object r4 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r5, r6, r1)     // Catch: java.lang.Exception -> L1c
                if (r4 != r0) goto L8e
                return r0
            L8e:
                com.qcwireless.smart.ui.base.api.QcResponse r4 = (com.qcwireless.smart.ui.base.api.QcResponse) r4     // Catch: java.lang.Exception -> L1c
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$2 r5 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$2$2     // Catch: java.lang.Exception -> L1c
                r5.<init>(r2, r7)     // Catch: java.lang.Exception -> L1c
                r1.L$0 = r7     // Catch: java.lang.Exception -> L1c
                r1.label = r3     // Catch: java.lang.Exception -> L1c
                java.lang.Object r2 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r4, r5, r1)     // Catch: java.lang.Exception -> L1c
                if (r2 != r0) goto La3
                return r0
            La0:
                r0.printStackTrace()
            La3:
                kotlin.Unit r0 = kotlin.Unit.a
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.C04792.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04792) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04803 extends SuspendLambda implements Function2<FlowCollector<? super NetState<Integer>>, Continuation<? super Unit>, Object> {
        int label;

        public C04803(Continuation<? super C04803> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04803(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<Integer>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04803) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceConfig$4", f = "DeviceSettingRepository.kt", i = {}, l = {355}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04814 extends SuspendLambda implements Function3<FlowCollector<? super NetState<Integer>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04814(Continuation<? super C04814> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
            C04814 c04814 = new C04814(continuation);
            c04814.L$0 = flowCollector;
            return c04814.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$2", f = "DeviceSettingRepository.kt", i = {}, l = {279}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04822 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04822(String str, Continuation<? super C04822> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04822 c04822 = DeviceSettingRepository.this.new C04822(this.$mac, continuation);
            c04822.L$0 = obj;
            return c04822;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.ContactSyncDevice");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04822) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04834 extends SuspendLambda implements Function2<FlowCollector<? super List<ContactsEntity>>, Continuation<? super Unit>, Object> {
        int label;

        public C04834(Continuation<? super C04834> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04834(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super List<ContactsEntity>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04834) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/qcwireless/smart/ui/base/repository/entity/ContactsEntity;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$5", f = "DeviceSettingRepository.kt", i = {}, l = {285}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04845 extends SuspendLambda implements Function3<FlowCollector<? super List<ContactsEntity>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04845(Continuation<? super C04845> continuation) {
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
                ArrayList arrayList = new ArrayList();
                this.label = 1;
                if (flowCollector.emit(arrayList, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super List<ContactsEntity>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04845 c04845 = new C04845(continuation);
            c04845.L$0 = flowCollector;
            return c04845.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$2", f = "DeviceSettingRepository.kt", i = {}, l = {243}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04852 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04852(String str, Continuation<? super C04852> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04852 c04852 = DeviceSettingRepository.this.new C04852(this.$mac, continuation);
            c04852.L$0 = obj;
            return c04852;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DeviceDisplay");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04852) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04864 extends SuspendLambda implements Function2<FlowCollector<? super Integer>, Continuation<? super Unit>, Object> {
        int label;

        public C04864(Continuation<? super C04864> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04864(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Integer> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04864) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$5", f = "DeviceSettingRepository.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04875 extends SuspendLambda implements Function3<FlowCollector<? super Integer>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04875(Continuation<? super C04875> continuation) {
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
                Integer numBoxInt = Boxing.boxInt(0);
                this.label = 1;
                if (flowCollector.emit(numBoxInt, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super Integer> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04875 c04875 = new C04875(continuation);
            c04875.L$0 = flowCollector;
            return c04875.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$2", f = "DeviceSettingRepository.kt", i = {}, l = {172}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04882 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04882(String str, Continuation<? super C04882> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04882 c04882 = DeviceSettingRepository.this.new C04882(this.$mac, continuation);
            c04882.L$0 = obj;
            return c04882;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.myLocation");
                XLog.i(deviceSettingEntityQueryByMacAndAction);
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04882) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/bean/weather/MyLocationBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04894 extends SuspendLambda implements Function2<FlowCollector<? super MyLocationBean>, Continuation<? super Unit>, Object> {
        int label;

        public C04894(Continuation<? super C04894> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04894(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super MyLocationBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04894) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/bean/weather/MyLocationBean;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$5", f = "DeviceSettingRepository.kt", i = {}, l = {179}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04905 extends SuspendLambda implements Function3<FlowCollector<? super MyLocationBean>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public C04905(Continuation<? super C04905> continuation) {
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
                XLog.i(Unit.a);
                MyLocationBean myLocationBean = new MyLocationBean(0.0f, 0.0f, "en", "深圳市", "");
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(myLocationBean, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super MyLocationBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04905 c04905 = new C04905(continuation);
            c04905.L$0 = flowCollector;
            c04905.L$1 = th;
            return c04905.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$2", f = "DeviceSettingRepository.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04912 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04912(String str, Continuation<? super C04912> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04912 c04912 = DeviceSettingRepository.this.new C04912(this.$mac, continuation);
            c04912.L$0 = obj;
            return c04912;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DevicePicture");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04912) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04924 extends SuspendLambda implements Function2<FlowCollector<? super DevicePictureBean>, Continuation<? super Unit>, Object> {
        int label;

        public C04924(Continuation<? super C04924> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04924(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DevicePictureBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04924) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/bean/device/DevicePictureBean;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$5", f = "DeviceSettingRepository.kt", i = {}, l = {164}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04935 extends SuspendLambda implements Function3<FlowCollector<? super DevicePictureBean>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04935(Continuation<? super C04935> continuation) {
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
                DevicePictureBean devicePictureBean = new DevicePictureBean("", "", "");
                this.label = 1;
                if (flowCollector.emit(devicePictureBean, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DevicePictureBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04935 c04935 = new C04935(continuation);
            c04935.L$0 = flowCollector;
            return c04935.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2", f = "DeviceSettingRepository.kt", i = {1, 2, 4, 5}, l = {309, 314, 315, 317, 321, 321, 323}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0", "L$0"})
    public static final class C04942 extends SuspendLambda implements Function2<FlowCollector<? super NetState<DevicePictureResp>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $hardwareVersion;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {316}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, DevicePictureResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<DevicePictureResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<DevicePictureResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    DevicePictureResp devicePictureResp = (DevicePictureResp) this.L$0;
                    FlowCollector<NetState<DevicePictureResp>> flowCollector = this.$$this$flow;
                    NetState<DevicePictureResp> netState = new NetState<>(false, devicePictureResp, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull DevicePictureResp devicePictureResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = devicePictureResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {318}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00692 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<DevicePictureResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00692(FlowCollector<? super NetState<DevicePictureResp>> flowCollector, Continuation<? super C00692> continuation) {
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
                    FlowCollector<NetState<DevicePictureResp>> flowCollector = this.$$this$flow;
                    NetState<DevicePictureResp> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00692 c00692 = new C00692(this.$$this$flow, continuation);
                c00692.I$0 = i;
                return c00692.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$3, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$3", f = "DeviceSettingRepository.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function3<CoroutineScope, DevicePictureResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<DevicePictureResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass3(FlowCollector<? super NetState<DevicePictureResp>> flowCollector, Continuation<? super AnonymousClass3> continuation) {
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
                    DevicePictureResp devicePictureResp = (DevicePictureResp) this.L$0;
                    FlowCollector<NetState<DevicePictureResp>> flowCollector = this.$$this$flow;
                    NetState<DevicePictureResp> netState = new NetState<>(false, devicePictureResp, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull DevicePictureResp devicePictureResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$$this$flow, continuation);
                anonymousClass3.L$0 = devicePictureResp;
                return anonymousClass3.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$4, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$2$4", f = "DeviceSettingRepository.kt", i = {}, l = {324}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass4 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<DevicePictureResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass4(FlowCollector<? super NetState<DevicePictureResp>> flowCollector, Continuation<? super AnonymousClass4> continuation) {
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
                    FlowCollector<NetState<DevicePictureResp>> flowCollector = this.$$this$flow;
                    NetState<DevicePictureResp> netState = new NetState<>(false, null, i2, false, 11, null);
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
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$$this$flow, continuation);
                anonymousClass4.I$0 = i;
                return anonymousClass4.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04942(String str, Continuation<? super C04942> continuation) {
            super(2, continuation);
            this.$hardwareVersion = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04942 c04942 = new C04942(this.$hardwareVersion, continuation);
            c04942.L$0 = obj;
            return c04942;
        }

        /* JADX WARN: Removed duplicated region for block: B:38:0x0099 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00ac A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00d7 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00ea A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.C04942.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<DevicePictureResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04942) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04953 extends SuspendLambda implements Function2<FlowCollector<? super NetState<DevicePictureResp>>, Continuation<? super Unit>, Object> {
        int label;

        public C04953(Continuation<? super C04953> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04953(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<DevicePictureResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04953) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/device/DevicePictureResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromServer$4", f = "DeviceSettingRepository.kt", i = {}, l = {333}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04964 extends SuspendLambda implements Function3<FlowCollector<? super NetState<DevicePictureResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04964(Continuation<? super C04964> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<DevicePictureResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04964 c04964 = new C04964(continuation);
            c04964.L$0 = flowCollector;
            return c04964.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2", f = "DeviceSettingRepository.kt", i = {0, 1}, l = {432, 432, 434}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C04972 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {433}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, String, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    String str = (String) this.L$0;
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, str, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull String str, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = str;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {435}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00702 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<String>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00702(FlowCollector<? super NetState<String>> flowCollector, Continuation<? super C00702> continuation) {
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
                    FlowCollector<NetState<String>> flowCollector = this.$$this$flow;
                    NetState<String> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00702 c00702 = new C00702(this.$$this$flow, continuation);
                c00702.I$0 = i;
                return c00702.invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04972(String str, Continuation<? super C04972> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C04972 c04972 = new C04972(this.$name, continuation);
            c04972.L$0 = obj;
            return c04972;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0071 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) throws java.lang.Throwable {
            /*
                r8 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r8.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L30
                if (r1 == r4) goto L28
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L75
            L16:
                r9 = move-exception
                goto L72
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r0)
                throw r9
            L20:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L60
            L28:
                java.lang.Object r1 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L16
                goto L4e
            L30:
                kotlin.ResultKt.throwOnFailure(r9)
                java.lang.Object r9 = r8.L$0
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L16
                r6 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r6, r4, r5)     // Catch: java.lang.Exception -> L16
                java.lang.String r6 = r8.$name     // Catch: java.lang.Exception -> L16
                r8.L$0 = r9     // Catch: java.lang.Exception -> L16
                r8.label = r4     // Catch: java.lang.Exception -> L16
                java.lang.Object r1 = r1.scanConfig(r6, r8)     // Catch: java.lang.Exception -> L16
                if (r1 != r0) goto L4b
                return r0
            L4b:
                r7 = r1
                r1 = r9
                r9 = r7
            L4e:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$1     // Catch: java.lang.Exception -> L16
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r1     // Catch: java.lang.Exception -> L16
                r8.label = r3     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r9, r4, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L60
                return r0
            L60:
                com.qcwireless.smart.ui.base.api.QcResponse r9 = (com.qcwireless.smart.ui.base.api.QcResponse) r9     // Catch: java.lang.Exception -> L16
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$2 r3 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$2$2     // Catch: java.lang.Exception -> L16
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L16
                r8.L$0 = r5     // Catch: java.lang.Exception -> L16
                r8.label = r2     // Catch: java.lang.Exception -> L16
                java.lang.Object r9 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r9, r3, r8)     // Catch: java.lang.Exception -> L16
                if (r9 != r0) goto L75
                return r0
            L72:
                r9.printStackTrace()
            L75:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.C04972.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04972) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04983 extends SuspendLambda implements Function2<FlowCollector<? super NetState<String>>, Continuation<? super Unit>, Object> {
        int label;

        public C04983(Continuation<? super C04983> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C04983(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C04983) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceScanConfigFromServer$4", f = "DeviceSettingRepository.kt", i = {}, l = {443}, m = "invokeSuspend", n = {}, s = {})
    public static final class C04994 extends SuspendLambda implements Function3<FlowCollector<? super NetState<String>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C04994(Continuation<? super C04994> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<String>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C04994 c04994 = new C04994(continuation);
            c04994.L$0 = flowCollector;
            return c04994.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$2", f = "DeviceSettingRepository.kt", i = {}, l = {75}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05002 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05002(String str, Continuation<? super C05002> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05002 c05002 = DeviceSettingRepository.this.new C05002(this.$mac, continuation);
            c05002.L$0 = obj;
            return c05002;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.WatchSetting");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05002) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05014 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSetting>, Continuation<? super Unit>, Object> {
        int label;

        public C05014(Continuation<? super C05014> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05014(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DeviceSetting> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05014) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$5", f = "DeviceSettingRepository.kt", i = {}, l = {90}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05025 extends SuspendLambda implements Function3<FlowCollector<? super DeviceSetting>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05025(String str, Continuation<? super C05025> continuation) {
            super(3, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                final DeviceSettingRepository deviceSettingRepository = DeviceSettingRepository.this;
                final String str = this.$mac;
                ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super DeviceSetting>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.getDeviceSetting.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super DeviceSetting> flowCollector2) {
                        invoke2(flowCollector2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FlowCollector<? super DeviceSetting> ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        deviceSettingRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(new DeviceSetting(false, false, false, false, 0, 0, 0, false, false, 0, 0, 0, 0, false, false, false, false, 0, 0, 0, 0, false, false, 0, 0, null, 0, false, 0, 0, 0, 0, false, 0, 0, 0, 0, false, 0, null, null, 0, 0, 0, false, false, false, false, false, false, false, 0, 0, 0, 0, 0, 0, -1, 33554431, null))));
                    }
                });
                DeviceSetting deviceSetting = new DeviceSetting(false, false, false, false, 0, 0, 0, false, false, 0, 0, 0, 0, false, false, false, false, 0, 0, 0, 0, false, false, 0, 0, null, 0, false, 0, 0, 0, 0, false, 0, 0, 0, 0, false, 0, null, null, 0, 0, 0, false, false, false, false, false, false, false, 0, 0, 0, 0, 0, 0, -1, 33554431, null);
                this.label = 1;
                if (flowCollector.emit(deviceSetting, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSetting> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05025 c05025 = DeviceSettingRepository.this.new C05025(this.$mac, continuation);
            c05025.L$0 = flowCollector;
            return c05025.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$2", f = "DeviceSettingRepository.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05032 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05032(String str, Continuation<? super C05032> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05032 c05032 = DeviceSettingRepository.this.new C05032(this.$mac, continuation);
            c05032.L$0 = obj;
            return c05032;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DFUInfo");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05032) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/DFUInformationBean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05044 extends SuspendLambda implements Function2<FlowCollector<? super DFUInformationBean>, Continuation<? super Unit>, Object> {
        int label;

        public C05044(Continuation<? super C05044> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05044(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super DFUInformationBean> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05044) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/home/healthy/bean/DFUInformationBean;", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$5", f = "DeviceSettingRepository.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05055 extends SuspendLambda implements Function3<FlowCollector<? super DFUInformationBean>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05055(String str, Continuation<? super C05055> continuation) {
            super(3, continuation);
            this.$mac = str;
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
                XLog.i(Unit.a);
                final DeviceSettingRepository deviceSettingRepository = DeviceSettingRepository.this;
                final String str = this.$mac;
                ThreadExtKt.ktxRunOnBgSingle(flowCollector, new Function1<FlowCollector<? super DFUInformationBean>, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.getFirmwareInfo.5.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FlowCollector<? super DFUInformationBean> flowCollector2) {
                        invoke2(flowCollector2);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FlowCollector<? super DFUInformationBean> ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        deviceSettingRepository.qcDeviceSettingDao.insert(new DeviceSettingEntity(str, "com.qcwxkjvip.DFUInfo", MoshiUtilsKt.toJson(new DFUInformationBean())));
                    }
                });
                DFUInformationBean dFUInformationBean = new DFUInformationBean();
                this.L$0 = null;
                this.label = 1;
                if (flowCollector.emit(dFUInformationBean, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DFUInformationBean> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05055 c05055 = DeviceSettingRepository.this.new C05055(this.$mac, continuation);
            c05055.L$0 = flowCollector;
            c05055.L$1 = th;
            return c05055.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2", f = "DeviceSettingRepository.kt", i = {0, 1}, l = {457, 457, 459}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
    public static final class C05062 extends SuspendLambda implements Function2<FlowCollector<? super NetState<ShowPageResp>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "resp", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$1", f = "DeviceSettingRepository.kt", i = {}, l = {458}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function3<CoroutineScope, ShowPageResp, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<ShowPageResp>> $$this$flow;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(FlowCollector<? super NetState<ShowPageResp>> flowCollector, Continuation<? super AnonymousClass1> continuation) {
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
                    ShowPageResp showPageResp = (ShowPageResp) this.L$0;
                    FlowCollector<NetState<ShowPageResp>> flowCollector = this.$$this$flow;
                    NetState<ShowPageResp> netState = new NetState<>(false, showPageResp, 0, false, 9, null);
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
            public final Object invoke(@NotNull CoroutineScope coroutineScope, @NotNull ShowPageResp showPageResp, @Nullable Continuation<? super Unit> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
                anonymousClass1.L$0 = showPageResp;
                return anonymousClass1.invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "errorCode", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$2", f = "DeviceSettingRepository.kt", i = {}, l = {460}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00712 extends SuspendLambda implements Function3<CoroutineScope, Integer, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<NetState<ShowPageResp>> $$this$flow;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C00712(FlowCollector<? super NetState<ShowPageResp>> flowCollector, Continuation<? super C00712> continuation) {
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
                    FlowCollector<NetState<ShowPageResp>> flowCollector = this.$$this$flow;
                    NetState<ShowPageResp> netState = new NetState<>(false, null, i2, false, 11, null);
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
                C00712 c00712 = new C00712(this.$$this$flow, continuation);
                c00712.I$0 = i;
                return c00712.invokeSuspend(Unit.a);
            }
        }

        public C05062(Continuation<? super C05062> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05062 c05062 = new C05062(continuation);
            c05062.L$0 = obj;
            return c05062;
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00a1 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r10.label
                r2 = 3
                r3 = 2
                r4 = 1
                r5 = 0
                if (r1 == 0) goto L32
                if (r1 == r4) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto La5
            L17:
                r11 = move-exception
                goto La2
            L1a:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L22:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L90
            L2a:
                java.lang.Object r1 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
                kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Exception -> L17
                goto L7e
            L32:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.L$0
                kotlinx.coroutines.flow.FlowCollector r11 = (kotlinx.coroutines.flow.FlowCollector) r11
                com.qcwireless.smart.base.pref.UserConfig$Companion r1 = com.qcwireless.smart.base.pref.UserConfig.INSTANCE     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r6 = r1.getInstance()     // Catch: java.lang.Exception -> L17
                java.lang.String r6 = r6.getHwVersion()     // Catch: java.lang.Exception -> L17
                int r6 = r6.length()     // Catch: java.lang.Exception -> L17
                if (r6 != 0) goto L4c
                kotlin.Unit r11 = kotlin.Unit.a     // Catch: java.lang.Exception -> L17
                return r11
            L4c:
                com.qcwireless.smart.ui.base.bean.request.app.ShowHtmlPageRequest r6 = new com.qcwireless.smart.ui.base.bean.request.app.ShowHtmlPageRequest     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r7 = r1.getInstance()     // Catch: java.lang.Exception -> L17
                java.lang.String r7 = r7.getHwVersion()     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r8 = r1.getInstance()     // Catch: java.lang.Exception -> L17
                java.lang.String r8 = r8.getDeviceAddressNoClear()     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.base.pref.UserConfig r1 = r1.getInstance()     // Catch: java.lang.Exception -> L17
                java.lang.String r1 = r1.getDeviceName()     // Catch: java.lang.Exception -> L17
                r6.<init>(r7, r8, r1)     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.base.api.QcRetrofitClient r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.b     // Catch: java.lang.Exception -> L17
                r7 = 0
                com.qcwireless.smart.ui.base.api.QcService r1 = com.qcwireless.smart.ui.base.api.QcRetrofitClient.service$default(r1, r7, r4, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r11     // Catch: java.lang.Exception -> L17
                r10.label = r4     // Catch: java.lang.Exception -> L17
                java.lang.Object r1 = r1.appShowPage(r6, r10)     // Catch: java.lang.Exception -> L17
                if (r1 != r0) goto L7b
                return r0
            L7b:
                r9 = r1
                r1 = r11
                r11 = r9
            L7e:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$1     // Catch: java.lang.Exception -> L17
                r4.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r1     // Catch: java.lang.Exception -> L17
                r10.label = r3     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.success(r11, r4, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto L90
                return r0
            L90:
                com.qcwireless.smart.ui.base.api.QcResponse r11 = (com.qcwireless.smart.ui.base.api.QcResponse) r11     // Catch: java.lang.Exception -> L17
                com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$2 r3 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$2$2     // Catch: java.lang.Exception -> L17
                r3.<init>(r1, r5)     // Catch: java.lang.Exception -> L17
                r10.L$0 = r5     // Catch: java.lang.Exception -> L17
                r10.label = r2     // Catch: java.lang.Exception -> L17
                java.lang.Object r11 = com.qcwireless.smart.ui.base.api.QcResponseKt.error(r11, r3, r10)     // Catch: java.lang.Exception -> L17
                if (r11 != r0) goto La5
                return r0
            La2:
                r11.printStackTrace()
            La5:
                kotlin.Unit r11 = kotlin.Unit.a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.C05062.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<ShowPageResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05062) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$3, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$3", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05073 extends SuspendLambda implements Function2<FlowCollector<? super NetState<ShowPageResp>>, Continuation<? super Unit>, Object> {
        int label;

        public C05073(Continuation<? super C05073> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05073(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super NetState<ShowPageResp>> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05073) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/mine/NetState;", "Lcom/qcwireless/smart/ui/base/bean/response/healthy/ShowPageResp;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getShowPage$4", f = "DeviceSettingRepository.kt", i = {}, l = {468}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05084 extends SuspendLambda implements Function3<FlowCollector<? super NetState<ShowPageResp>>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05084(Continuation<? super C05084> continuation) {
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
                NetState netState = new NetState(false, null, -11111, false, 11, null);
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
        public final Object invoke(@NotNull FlowCollector<? super NetState<ShowPageResp>> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05084 c05084 = new C05084(continuation);
            c05084.L$0 = flowCollector;
            return c05084.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$2", f = "DeviceSettingRepository.kt", i = {}, l = {267}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05092 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05092(String str, Continuation<? super C05092> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05092 c05092 = DeviceSettingRepository.this.new C05092(this.$mac, continuation);
            c05092.L$0 = obj;
            return c05092;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.DeviceSoftWareQrCode");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05092) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinks;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05104 extends SuspendLambda implements Function2<FlowCollector<? super SoftwareLinks>, Continuation<? super Unit>, Object> {
        int label;

        public C05104(Continuation<? super C05104> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05104(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super SoftwareLinks> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05104) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/device/more/ecard/bean/SoftwareLinks;", "it", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$5", f = "DeviceSettingRepository.kt", i = {}, l = {273}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05115 extends SuspendLambda implements Function3<FlowCollector<? super SoftwareLinks>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05115(Continuation<? super C05115> continuation) {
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
                SoftwareLinks softwareLinks = new SoftwareLinks();
                this.label = 1;
                if (flowCollector.emit(softwareLinks, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super SoftwareLinks> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05115 c05115 = new C05115(continuation);
            c05115.L$0 = flowCollector;
            return c05115.invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$2, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/qcwireless/smart/ui/base/repository/entity/DeviceSettingEntity;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$2", f = "DeviceSettingRepository.kt", i = {}, l = {GattError.GATT_AUTH_FAIL}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05122 extends SuspendLambda implements Function2<FlowCollector<? super DeviceSettingEntity>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C05122(String str, Continuation<? super C05122> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C05122 c05122 = DeviceSettingRepository.this.new C05122(this.$mac, continuation);
            c05122.L$0 = obj;
            return c05122;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                DeviceSettingEntity deviceSettingEntityQueryByMacAndAction = DeviceSettingRepository.this.qcDeviceSettingDao.queryByMacAndAction(this.$mac, "com.qcwxkjvip.LastSyncHistoryTimeStamp");
                this.label = 1;
                if (flowCollector.emit(deviceSettingEntityQueryByMacAndAction, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super DeviceSettingEntity> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05122) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$4, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$4", f = "DeviceSettingRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05134 extends SuspendLambda implements Function2<FlowCollector<? super Long>, Continuation<? super Unit>, Object> {
        int label;

        public C05134(Continuation<? super C05134> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C05134(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull FlowCollector<? super Long> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C05134) create(flowCollector, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$5, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "t", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$5", f = "DeviceSettingRepository.kt", i = {}, l = {GattError.GATT_ENCRYPED_NO_MITM}, m = "invokeSuspend", n = {}, s = {})
    public static final class C05145 extends SuspendLambda implements Function3<FlowCollector<? super Long>, Throwable, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        public C05145(Continuation<? super C05145> continuation) {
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
                Long lBoxLong = Boxing.boxLong(0L);
                this.label = 1;
                if (flowCollector.emit(lBoxLong, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull FlowCollector<? super Long> flowCollector, @NotNull Throwable th, @Nullable Continuation<? super Unit> continuation) {
            C05145 c05145 = new C05145(continuation);
            c05145.L$0 = flowCollector;
            return c05145.invokeSuspend(Unit.a);
        }
    }

    public DeviceSettingRepository() {
        QcDatabase.Companion companion = QcDatabase.INSTANCE;
        QCApplication.Companion companion2 = QCApplication.INSTANCE;
        this.qcDeviceSettingDao = companion.getDatabase(companion2.getCONTEXT()).qcDeviceSettingDao();
        this.qcDeviceDao = companion.getDatabase(companion2.getCONTEXT()).qcDeviceDao();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveDeviceDisplay(final int display) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveDeviceDisplay.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.DeviceDisplay", MoshiUtilsKt.toJson(Integer.valueOf(display))));
            }
        });
    }

    private final void saveSoftwareQrCode(final SoftwareLinks links) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveSoftwareQrCode.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.DeviceSoftWareQrCode", MoshiUtilsKt.toJson(links)));
            }
        });
    }

    @Nullable
    public final Object checkOtaFromServer(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Flow<NetState<FirmwareOtaResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new AnonymousClass2(str, str2, null)), new AnonymousClass3(null)), Dispatchers.getIO()), new AnonymousClass4(null));
    }

    @Nullable
    public final Object checkOtaFromServerChina(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Flow<NetState<FirmwareOtaResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C04722(str, str2, null)), new C04733(null)), Dispatchers.getIO()), new C04744(null));
    }

    public final boolean compareVersion(@NotNull String currentVersion, @NotNull String remoteVersion) {
        Intrinsics.checkNotNullParameter(currentVersion, "currentVersion");
        Intrinsics.checkNotNullParameter(remoteVersion, "remoteVersion");
        if (TextUtils.isEmpty(currentVersion) || TextUtils.isEmpty(remoteVersion)) {
            return false;
        }
        int length = currentVersion.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = Intrinsics.compare((int) currentVersion.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        String string = currentVersion.subSequence(i, length + 1).toString();
        int length2 = remoteVersion.length() - 1;
        int i2 = 0;
        boolean z3 = false;
        while (i2 <= length2) {
            boolean z4 = Intrinsics.compare((int) remoteVersion.charAt(!z3 ? i2 : length2), 32) <= 0;
            if (z3) {
                if (!z4) {
                    break;
                }
                length2--;
            } else if (z4) {
                i2++;
            } else {
                z3 = true;
            }
        }
        String string2 = remoteVersion.subSequence(i2, length2 + 1).toString();
        String[] strArr = (String[]) new Regex("_").split(string, 0).toArray(new String[0]);
        String[] strArr2 = (String[]) new Regex("_").split(string2, 0).toArray(new String[0]);
        try {
            return Integer.parseInt(strArr2[strArr2.length - 1]) > Integer.parseInt(strArr[strArr.length - 1]);
        } catch (Exception unused) {
            return false;
        }
    }

    public final void deleteData() {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.deleteData.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.deleteDataWhereMacNotNull(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear());
            }
        });
    }

    public final void deleteDeviceFromUser(@NotNull final QcDeviceEntity device) {
        Intrinsics.checkNotNullParameter(device, "device");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.deleteDeviceFromUser.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceDao.delete(device);
            }
        });
    }

    @Nullable
    public final Object getAllDevicesOrderByUpdateTimeAsc(@NotNull Continuation<? super List<QcDeviceEntity>> continuation) {
        return this.qcDeviceDao.getAllDevicesOrderByUpdateTimeDesc(continuation);
    }

    @Nullable
    public final Object getAppUpgrade(@NotNull Continuation<? super Flow<NetState<Integer>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C04762(null)), new C04773(null)), Dispatchers.getIO()), new C04784(null));
    }

    @Nullable
    public final Object getDeviceByAddress(@NotNull String str, @NotNull Continuation<? super QcDeviceEntity> continuation) {
        return this.qcDeviceDao.getDeviceByAddress(str, continuation);
    }

    @Nullable
    public final Object getDeviceConfig(@NotNull String str, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C04792(str, null)), new C04803(null)), Dispatchers.getIO()), new C04814(null)).collect(new FlowCollector() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.getDeviceConfig.5
            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return emit((NetState<Integer>) obj, (Continuation<? super Unit>) continuation2);
            }

            @Nullable
            public final Object emit(@NotNull NetState<Integer> netState, @NotNull Continuation<? super Unit> continuation2) {
                Integer numIsSuccess = netState.isSuccess();
                if (numIsSuccess != null) {
                    DeviceSettingRepository.this.saveDeviceDisplay(numIsSuccess.intValue());
                }
                return Unit.a;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
    }

    @Nullable
    public final Object getDeviceContact(@NotNull String str, @NotNull Continuation<? super Flow<? extends List<ContactsEntity>>> continuation) {
        final Flow flow = FlowKt.flow(new C04822(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<List<ContactsEntity>>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n281#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n281#1:52\n281#1:53\n281#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$lambda$7$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$lambda$7$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceContact$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<ContactsEntity>> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C04834(null)), Dispatchers.getIO()), new C04845(null));
    }

    @Nullable
    public final Object getDeviceDisplay(@NotNull String str, @NotNull Continuation<? super Flow<Integer>> continuation) {
        final Flow flow = FlowKt.flow(new C04852(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<Integer>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n245#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n245#1:52\n245#1:53\n245#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$lambda$5$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$lambda$5$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceDisplay$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Integer> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C04864(null)), Dispatchers.getIO()), new C04875(null));
    }

    @Nullable
    public final Object getDeviceLocation(@NotNull String str, @NotNull Continuation<? super Flow<MyLocationBean>> continuation) {
        final Flow flow = FlowKt.flow(new C04882(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<MyLocationBean>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n174#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n174#1:52\n174#1:53\n174#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$lambda$4$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$lambda$4$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceLocation$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super MyLocationBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C04894(null)), Dispatchers.getIO()), new C04905(null));
    }

    @Nullable
    public final Object getDevicePictureFromLocal(@NotNull String str, @NotNull Continuation<? super Flow<DevicePictureBean>> continuation) {
        final Flow flow = FlowKt.flow(new C04912(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<DevicePictureBean>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n160#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n160#1:52\n160#1:53\n160#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$lambda$3$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$lambda$3$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDevicePictureFromLocal$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DevicePictureBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C04924(null)), Dispatchers.getIO()), new C04935(null));
    }

    @Nullable
    public final Object getDevicePictureFromServer(@NotNull String str, @NotNull Continuation<? super Flow<NetState<DevicePictureResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C04942(str, null)), new C04953(null)), Dispatchers.getIO()), new C04964(null));
    }

    @Nullable
    public final Object getDeviceScanConfigFromServer(@NotNull String str, @NotNull Continuation<? super Flow<NetState<String>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C04972(str, null)), new C04983(null)), Dispatchers.getIO()), new C04994(null));
    }

    @Nullable
    public final Object getDeviceSetting(@NotNull String str, @NotNull Continuation<? super Flow<DeviceSetting>> continuation) {
        final Flow flow = FlowKt.flow(new C05002(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<DeviceSetting>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n77#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n77#1:52\n77#1:53\n77#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$lambda$0$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$lambda$0$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getDeviceSetting$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DeviceSetting> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05014(null)), Dispatchers.getIO()), new C05025(str, null));
    }

    @Nullable
    public final Object getFirmwareInfo(@NotNull String str, @NotNull Continuation<? super Flow<DFUInformationBean>> continuation) {
        final Flow flow = FlowKt.flow(new C05032(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<DFUInformationBean>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n98#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n98#1:52\n98#1:53\n98#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$lambda$1$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$lambda$1$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getFirmwareInfo$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super DFUInformationBean> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05044(null)), Dispatchers.getIO()), new C05055(str, null));
    }

    @Nullable
    public final Object getShowPage(@NotNull Continuation<? super Flow<NetState<ShowPageResp>>> continuation) {
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(FlowKt.flow(new C05062(null)), new C05073(null)), Dispatchers.getIO()), new C05084(null));
    }

    @Nullable
    public final Object getSoftwareQrCode(@NotNull String str, @NotNull Continuation<? super Flow<SoftwareLinks>> continuation) {
        final Flow flow = FlowKt.flow(new C05092(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<SoftwareLinks>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n269#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n269#1:52\n269#1:53\n269#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$lambda$6$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$lambda$6$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSoftwareQrCode$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super SoftwareLinks> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05104(null)), Dispatchers.getIO()), new C05115(null));
    }

    @Nullable
    public final Object getSyncHistoryDataInfo(@NotNull String str, @NotNull Continuation<? super Flow<Long>> continuation) {
        final Flow flow = FlowKt.flow(new C05122(str, null));
        return FlowKt.m1614catch(FlowKt.flowOn(FlowKt.onStart(new Flow<Long>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1

            /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1$2, reason: invalid class name */
            @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 5 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,49:1\n50#2:50\n139#3:51\n99#4:52\n33#5:53\n85#5:54\n*S KotlinDebug\n*F\n+ 1 DeviceSettingRepository.kt\ncom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository\n*L\n139#1:52\n139#1:53\n139#1:54\n*E\n"})
            public static final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector a;

                /* JADX INFO: renamed from: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                @DebugMetadata(c = "com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1$2", f = "DeviceSettingRepository.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Target.SIZE_ORIGINAL;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.a = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1$2$1 r0 = (com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1$2$1 r0 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r7)
                        goto L61
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.ResultKt.throwOnFailure(r7)
                        kotlinx.coroutines.flow.FlowCollector r7 = r5.a
                        com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity r6 = (com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity) r6
                        java.lang.String r6 = r6.getContent()
                        com.qcwireless.smart.base.utils.MoshiUtils r2 = com.qcwireless.smart.base.utils.MoshiUtils.a
                        com.squareup.moshi.Moshi r2 = r2.getMoshiBuild()
                        com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$lambda$2$$inlined$fromJson$1 r4 = new com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$lambda$2$$inlined$fromJson$1
                        r4.<init>()
                        java.lang.reflect.Type r4 = r4.getType()
                        com.squareup.moshi.JsonAdapter r2 = r2.adapter(r4)
                        java.lang.String r4 = "adapter(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
                        java.lang.Object r6 = r2.fromJson(r6)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L61
                        return r1
                    L61:
                        kotlin.Unit r6 = kotlin.Unit.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository$getSyncHistoryDataInfo$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super Long> flowCollector, Continuation continuation2) {
                Object objCollect = flow.collect(new AnonymousClass2(flowCollector), continuation2);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.a;
            }
        }, new C05134(null)), Dispatchers.getIO()), new C05145(null));
    }

    @Nullable
    public final Object insertDevice(@NotNull QcDeviceEntity qcDeviceEntity, @NotNull Continuation<? super Long> continuation) {
        return this.qcDeviceDao.insertDevice(qcDeviceEntity, continuation);
    }

    public final void saveContact(@NotNull final List<ContactsEntity> bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveContact.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.ContactSyncDevice", MoshiUtilsKt.toJson(bean)));
            }
        });
    }

    public final void saveDeviceLocation(@NotNull String mac, @NotNull final MyLocationBean locationBean) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(locationBean, "locationBean");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveDeviceLocation.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.myLocation", MoshiUtilsKt.toJson(locationBean)));
            }
        });
    }

    public final void saveDevicePicture(@NotNull final DevicePictureBean bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveDevicePicture.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.DevicePicture", MoshiUtilsKt.toJson(bean)));
            }
        });
    }

    public final void saveDeviceSetting(@NotNull final DeviceSettingEntity deviceSettingEntity) {
        Intrinsics.checkNotNullParameter(deviceSettingEntity, "deviceSettingEntity");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveDeviceSetting.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(deviceSettingEntity);
            }
        });
    }

    public final void saveSyncHistoryDataInfo(final long unixTime) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DeviceSettingRepository, Unit>() { // from class: com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository.saveSyncHistoryDataInfo.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DeviceSettingRepository deviceSettingRepository) {
                invoke2(deviceSettingRepository);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DeviceSettingRepository ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.qcDeviceSettingDao.insert(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.LastSyncHistoryTimeStamp", MoshiUtilsKt.toJson(Long.valueOf(unixTime))));
            }
        });
    }

    @Nullable
    public final Object updateDeviceImageUrls(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Integer> continuation) {
        return this.qcDeviceDao.updateDeviceImageUrls(str, str2, str3, continuation);
    }

    @Nullable
    public final Object updateDeviceTime(@NotNull String str, int i, @NotNull Continuation<? super Unit> continuation) {
        Object objUpdateDeviceTime = this.qcDeviceDao.updateDeviceTime(str, i, continuation);
        return objUpdateDeviceTime == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateDeviceTime : Unit.a;
    }

    public final void saveDeviceSetting(@NotNull DeviceSetting deviceSetting) {
        Intrinsics.checkNotNullParameter(deviceSetting, "deviceSetting");
        INSTANCE.getGetInstance().saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(deviceSetting)));
    }
}
