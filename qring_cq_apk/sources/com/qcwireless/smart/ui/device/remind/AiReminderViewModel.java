package com.qcwireless.smart.ui.device.remind;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.ILargeDataResponse;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.oudmon.ble.base.communication.bigData.AlarmNewEntity;
import com.oudmon.ble.base.communication.entity.AlarmEntity;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.req.DegreeSwitchReq;
import com.oudmon.ble.base.communication.req.ReadDrinkAlarmReq;
import com.oudmon.ble.base.communication.req.SimpleKeyReq;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.DegreeSwitchRsp;
import com.oudmon.ble.base.communication.rsp.ReadAlarmRsp;
import com.oudmon.ble.base.communication.rsp.ReadSitLongRsp;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.dialog.bean.ListDataBean;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.AlarmBean;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.bean.device.DrinkBean;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.device.remind.AiReminderViewModel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0017\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00062\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u000eJ\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u000eJ\u0015\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\n2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b#\u0010\u000eJ\u0015\u0010$\u001a\u00020\n2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b$\u0010\u000eJ\u001d\u0010%\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b%\u0010\"J\u0015\u0010&\u001a\u00020\n2\u0006\u0010 \u001a\u00020\b¢\u0006\u0004\b&\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020)0\u00108\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\b0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u001a\u0010;\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010A\u001a\b\u0012\u0004\u0012\u00020<0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010+\u001a\u0004\b>\u0010-\"\u0004\b?\u0010@R(\u0010E\u001a\b\u0012\u0004\u0012\u00020<0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u0010+\u001a\u0004\bC\u0010-\"\u0004\bD\u0010@R\u0017\u0010I\u001a\b\u0012\u0004\u0012\u00020\b0F8F¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006J"}, d2 = {"Lcom/qcwireless/smart/ui/device/remind/AiReminderViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "index", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "", "readDrinkData", "(ILcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "readAlarmOnly", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "total", "", "Lcom/oudmon/ble/base/communication/bigData/AlarmNewEntity$AlarmBean;", "list", "", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "alarmLength", "alarmStart", "parseAlarm", "(ILjava/util/List;[BII)V", "readLongSit", "it", "initDialogData", "", "mac", "initData", "(Ljava/lang/String;)V", "setting", "saveReminder", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "execWeather", "execUnit", "saveDeviceSetting", "execAlarm", "a", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Lcom/qcwireless/smart/ui/base/bean/device/AlarmBean;", "b", "Ljava/util/List;", "getAlarmList", "()Ljava/util/List;", "alarmList", "Landroidx/lifecycle/MutableLiveData;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "", "d", "Ljava/util/Map;", "drinkIndexMap", "e", "I", "getMax", "()I", "max", "Lcom/qcwireless/smart/base/dialog/bean/ListDataBean;", "f", "getUnitList", "setUnitList", "(Ljava/util/List;)V", "unitList", "g", "getWeatherUnitList", "setWeatherUnitList", "weatherUnitList", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AiReminderViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List alarmList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Map drinkIndexMap;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int max;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public List unitList;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public List weatherUnitList;

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.remind.AiReminderViewModel$execUnit$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/qcwireless/smart/ui/device/remind/AiReminderViewModel;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function1<AiReminderViewModel, Unit> {
        final /* synthetic */ DeviceSetting $setting;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DeviceSetting deviceSetting) {
            super(1);
            this.$setting = deviceSetting;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(TimeFormatRsp timeFormatRsp) {
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AiReminderViewModel aiReminderViewModel) {
            invoke2(aiReminderViewModel);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull AiReminderViewModel ktxRunOnBgSingle) {
            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
            UserProfileRepository getInstance = UserProfileRepository.INSTANCE.getGetInstance();
            UserConfig.Companion companion = UserConfig.INSTANCE;
            UserEntity userEntityQueryUserByUid = getInstance.queryUserByUid(companion.getInstance().getUid());
            if (userEntityQueryUserByUid == null) {
                userEntityQueryUserByUid = UserEntity.INSTANCE.getDefaultUserEntity();
            }
            CommandHandle.getInstance().executeReqCmd(TimeFormatReq.getWriteInstance(this.$setting.getTimeFormat() == 0, this.$setting.getMetricUnit(), userEntityQueryUserByUid.getGender() - 1, userEntityQueryUserByUid.getAge(), (int) userEntityQueryUserByUid.getHeight(), (int) userEntityQueryUserByUid.getWeight(), 120, 90, this.$setting.getWarmingHeart(), this.$setting.getOpen()), new ICommandResponse() { // from class: com.qcwireless.smart.ui.device.remind.a
                @Override // com.oudmon.ble.base.communication.ICommandResponse
                public final void onDataResponse(BaseRspCmd baseRspCmd) {
                    AiReminderViewModel.AnonymousClass1.invoke$lambda$0((TimeFormatRsp) baseRspCmd);
                }
            });
            ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(companion.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(this.$setting)));
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.remind.AiReminderViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.remind.AiReminderViewModel$initData$1", f = "AiReminderViewModel.kt", i = {}, l = {81, 81}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07351(String str, Continuation<? super C07351> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AiReminderViewModel.this.new C07351(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AiReminderViewModel.this.getUnitList().clear();
                AiReminderViewModel.this.getWeatherUnitList().clear();
                DeviceSettingRepository deviceSettingRepository = AiReminderViewModel.this.deviceSettingRepository;
                String str = this.$mac;
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(str, this);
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
            final AiReminderViewModel aiReminderViewModel = AiReminderViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    aiReminderViewModel._uiState.postValue(deviceSetting);
                    if (deviceSetting != null) {
                        aiReminderViewModel.initDialogData(deviceSetting);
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
            return ((C07351) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.remind.AiReminderViewModel$initData$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.remind.AiReminderViewModel$initData$2", f = "AiReminderViewModel.kt", i = {}, l = {94, 94}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AiReminderViewModel.this.new AnonymousClass2(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = AiReminderViewModel.this.deviceSettingRepository;
                String str = this.$mac;
                this.label = 1;
                obj = deviceSettingRepository.getDeviceSetting(str, this);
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
            final AiReminderViewModel aiReminderViewModel = AiReminderViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderViewModel.initData.2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        aiReminderViewModel.readAlarmOnly(deviceSetting);
                        aiReminderViewModel.readLongSit(deviceSetting);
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
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public AiReminderViewModel(@NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.deviceSettingRepository = deviceSettingRepository;
        this.alarmList = new ArrayList();
        this._uiState = new MutableLiveData();
        this.drinkIndexMap = new LinkedHashMap();
        this.max = 10;
        this.unitList = new ArrayList();
        this.weatherUnitList = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execWeather$lambda$3(DegreeSwitchRsp degreeSwitchRsp) {
    }

    private final void parseAlarm(int total, List<AlarmNewEntity.AlarmBean> list, byte[] data, int alarmLength, int alarmStart) {
        AlarmNewEntity.AlarmBean alarmBean = new AlarmNewEntity.AlarmBean();
        alarmBean.setAlarmLength(alarmLength);
        int i = alarmStart + 2;
        alarmBean.setRepeatAndEnable(ByteUtil.bytesToInt(ArraysKt.copyOfRange(data, alarmStart + 1, i)));
        int i2 = alarmStart + 4;
        alarmBean.setMin(ByteUtil.bytesToInt(ArraysKt.copyOfRange(data, i, i2)));
        if (alarmLength > 4) {
            byte[] bArrCopyOfRange = ArraysKt.copyOfRange(data, i2, alarmStart + alarmLength);
            Charset charsetDefaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
            alarmBean.setContent(new String(bArrCopyOfRange, charsetDefaultCharset));
        }
        list.add(alarmBean);
        if (list.size() < total) {
            int i3 = alarmStart + alarmLength;
            parseAlarm(total, list, data, ByteUtil.bytesToInt(ArraysKt.copyOfRange(data, i3, i3 + 1)), i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readAlarmOnly(final DeviceSetting deviceSetting) {
        deviceSetting.getAlarmList().clear();
        LargeDataHandler.getInstance().readAlarm(new ILargeDataResponse() { // from class: com.realsil.sdk.bbpro.y5.d
            @Override // com.oudmon.ble.base.communication.ILargeDataResponse
            public final void parseData(int i, byte[] bArr) {
                AiReminderViewModel.readAlarmOnly$lambda$1(this.a, deviceSetting, i, bArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readAlarmOnly$lambda$1(AiReminderViewModel this$0, DeviceSetting deviceSetting, int i, byte[] bArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        if (i == 44) {
            if (ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 6, 7)) == 1) {
                ArrayList arrayList = new ArrayList();
                AlarmNewEntity alarmNewEntity = new AlarmNewEntity();
                alarmNewEntity.setTotal(ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 7, 8)));
                if (alarmNewEntity.getTotal() > 0) {
                    int total = alarmNewEntity.getTotal();
                    Intrinsics.checkNotNull(bArr);
                    this$0.parseAlarm(total, arrayList, bArr, ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 8, 9)), 8);
                    int i2 = 0;
                    for (AlarmNewEntity.AlarmBean alarmBean : arrayList) {
                        int i3 = i2 + 1;
                        if (alarmBean.getContent() == null) {
                            alarmBean.setContent("");
                        }
                        int min = alarmBean.getMin();
                        String content = alarmBean.getContent();
                        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
                        deviceSetting.getAlarmList().add(new AlarmBean(i2, min, content, (alarmBean.getRepeatAndEnable() & 128) == 128, alarmBean.getRepeatAndEnable(), true));
                        i2 = i3;
                    }
                } else {
                    deviceSetting.setAlarmList(new ArrayList());
                }
            }
            this$0.readLongSit(deviceSetting);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readDrinkData(int index, final DeviceSetting deviceSetting) {
        this.drinkIndexMap.remove(Integer.valueOf(index));
        CommandHandle.getInstance().executeReqCmd(new ReadDrinkAlarmReq(index), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.y5.f
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                AiReminderViewModel.readDrinkData$lambda$0(deviceSetting, this, (ReadAlarmRsp) baseRspCmd);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readDrinkData$lambda$0(DeviceSetting deviceSetting, AiReminderViewModel this$0, ReadAlarmRsp readAlarmRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        AlarmEntity alarmEntity = readAlarmRsp.getAlarmEntity();
        DrinkBean drinkBean = new DrinkBean("", (alarmEntity.getHour() * 60) + alarmEntity.getMinute(), alarmEntity.isEnable());
        if (alarmEntity.isEnable()) {
            deviceSetting.setDrinkSwitch(true);
        }
        if (alarmEntity.getWeekMask() == -1) {
            deviceSetting.setDrinkWeek(0);
            deviceSetting.setDrinkSwitch(false);
        } else {
            deviceSetting.setDrinkWeek(alarmEntity.getWeekMask());
        }
        if (alarmEntity.getWeekMask() == 0) {
            deviceSetting.setDrinkSwitch(false);
        }
        deviceSetting.getDrinkArray()[alarmEntity.getAlarmIndex()] = drinkBean;
        if (this$0.drinkIndexMap.isEmpty()) {
            this$0.saveReminder(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), deviceSetting);
            this$0._uiState.postValue(deviceSetting);
        } else {
            Iterator it = this$0.drinkIndexMap.entrySet().iterator();
            if (it.hasNext()) {
                this$0.readDrinkData(((Number) ((Map.Entry) it.next()).getKey()).intValue(), deviceSetting);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void readLongSit(final DeviceSetting deviceSetting) {
        CommandHandle.getInstance().executeReqCmd(new SimpleKeyReq((byte) 38), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.y5.c
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                AiReminderViewModel.readLongSit$lambda$2(deviceSetting, this, (ReadSitLongRsp) baseRspCmd);
            }
        });
        saveReminder(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), deviceSetting);
        this._uiState.postValue(deviceSetting);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void readLongSit$lambda$2(final DeviceSetting deviceSetting, AiReminderViewModel this$0, ReadSitLongRsp readSitLongRsp) {
        Intrinsics.checkNotNullParameter(deviceSetting, "$deviceSetting");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        deviceSetting.setLongSitSwitch(readSitLongRsp.isEnable());
        StartEndTimeEntity startEndTimeEntity = readSitLongRsp.getStartEndTimeEntity();
        deviceSetting.setLongSitStart((startEndTimeEntity.getStartHour() * 60) + startEndTimeEntity.getStartMinute());
        deviceSetting.setLongSitEnd((startEndTimeEntity.getEndHour() * 60) + startEndTimeEntity.getEndMinute());
        deviceSetting.setLongSitDuring(readSitLongRsp.getCycle());
        deviceSetting.setLongSitWeek(readSitLongRsp.getWeekMask());
        Iterator it = this$0.drinkIndexMap.entrySet().iterator();
        if (it.hasNext()) {
            final Map.Entry entry = (Map.Entry) it.next();
            ThreadExtKt.ktxRunOnBgSingle(this$0, new Function1<AiReminderViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderViewModel$readLongSit$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AiReminderViewModel aiReminderViewModel) {
                    invoke2(aiReminderViewModel);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull AiReminderViewModel ktxRunOnBgSingle) {
                    Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                    ktxRunOnBgSingle.readDrinkData(entry.getKey().intValue(), deviceSetting);
                }
            });
        }
    }

    public final void execAlarm(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        AlarmNewEntity alarmNewEntity = new AlarmNewEntity();
        List<AlarmBean> alarmList = setting.getAlarmList();
        ArrayList arrayList = new ArrayList();
        for (AlarmBean alarmBean : alarmList) {
            if (alarmBean.getDefault()) {
                AlarmNewEntity.AlarmBean alarmBean2 = new AlarmNewEntity.AlarmBean();
                alarmBean2.setMin(alarmBean.getTime());
                alarmBean2.setContent(alarmBean.getTitle());
                String content = alarmBean2.getContent();
                Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
                alarmBean2.setAlarmLength(StringsKt.encodeToByteArray(content).length + 4);
                if (alarmBean.getSwitch()) {
                    alarmBean2.setRepeatAndEnable(alarmBean.getWeek() | 128);
                } else {
                    alarmBean2.setRepeatAndEnable(alarmBean.getWeek() & (-129));
                }
                arrayList.add(alarmBean2);
            }
        }
        alarmNewEntity.setTotal(arrayList.size());
        alarmNewEntity.setData(arrayList);
        if (arrayList.size() > 0) {
            LargeDataHandler.getInstance().writeAlarm(alarmNewEntity);
            this._uiState.postValue(setting);
        } else {
            alarmNewEntity.setTotal(0);
            LargeDataHandler.getInstance().writeAlarm(alarmNewEntity);
        }
    }

    public final void execUnit(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new AnonymousClass1(setting));
    }

    public final void execWeather(@NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(DegreeSwitchReq.getWriteInstance(true, setting.getWeatherFormat() == 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.y5.e
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                AiReminderViewModel.execWeather$lambda$3((DegreeSwitchRsp) baseRspCmd);
            }
        });
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    @NotNull
    public final List<AlarmBean> getAlarmList() {
        return this.alarmList;
    }

    public final int getMax() {
        return this.max;
    }

    @NotNull
    public final LiveData<DeviceSetting> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final List<ListDataBean> getUnitList() {
        return this.unitList;
    }

    @NotNull
    public final List<ListDataBean> getWeatherUnitList() {
        return this.weatherUnitList;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C07351(mac, null), 3, null);
        this.drinkIndexMap.clear();
        for (int i = 0; i < 8; i++) {
            this.drinkIndexMap.put(Integer.valueOf(i), Integer.valueOf(i));
        }
        launchOnUI(new AnonymousClass2(mac, null));
    }

    public final void initDialogData(@NotNull DeviceSetting it) {
        Intrinsics.checkNotNullParameter(it, "it");
        this.unitList.clear();
        this.weatherUnitList.clear();
        if (it.getMetricUnit() == 0) {
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_35), true));
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_36), false));
        } else {
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_35), false));
            this.unitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_36), true));
        }
        if (it.getWeatherFormat() == 0) {
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_27), true));
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_28), false));
        } else {
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_27), false));
            this.weatherUnitList.add(new ListDataBean(GlobalKt.getString(R.string.qc_text_28), true));
        }
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void saveReminder(@NotNull final String mac, @NotNull final DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<AiReminderViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.remind.AiReminderViewModel.saveReminder.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AiReminderViewModel aiReminderViewModel) {
                invoke2(aiReminderViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull AiReminderViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
            }
        });
    }

    public final void setUnitList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.unitList = list;
    }

    public final void setWeatherUnitList(@NotNull List<ListDataBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.weatherUnitList = list;
    }
}
