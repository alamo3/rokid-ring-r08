package com.qcwireless.smart.ui.home.temperature.vm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.SugarLipidsSettingReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BloodSugarLipidsSettingRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.view.QTemperatureLineChartView;
import com.qcwireless.smart.ui.home.temperature.bean.AppTemperatureDetailBean;
import com.qcwireless.smart.ui.home.temperature.bean.TemperatureDetailBean;
import com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001;B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u001a8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001fR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00110%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010(R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u000b0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010(R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020&018F¢\u0006\u0006\u001a\u0004\b2\u00103R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020\u0011018F¢\u0006\u0006\u001a\u0004\b5\u00103R\u001d\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0,018F¢\u0006\u0006\u001a\u0004\b7\u00103R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b018F¢\u0006\u0006\u001a\u0004\b9\u00103¨\u0006<"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "temperatureRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;)V", "", "mac", "", "initData", "(Ljava/lang/String;)V", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "queryLastDate", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "getTemperatureByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "date", "queryTemperatureByDateDetail", "syncTemperatureSingleCheck", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/TemperatureRepository;", "", "Lcom/qcwireless/smart/ui/home/temperature/bean/TemperatureDetailBean;", "b", "Ljava/util/List;", "getDetailList", "()Ljava/util/List;", "detailList", "Lcom/qcwireless/smart/ui/home/temperature/bean/AppTemperatureDetailBean;", "c", "getManualList", "manualList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel$TemperatureUI;", "d", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "e", "_lastDate", "", "f", "_uiDetail", "g", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "getUiDetail", "uiDetail", "getDeviceSetting", "deviceSetting", "TemperatureUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TemperatureViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final TemperatureRepository temperatureRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List detailList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List manualList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _uiDetail;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel$TemperatureUI;", "", "", "Lcom/qcwireless/smart/ui/base/view/QTemperatureLineChartView$TemperatureDataBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/home/temperature/vm/TemperatureViewModel$TemperatureUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class TemperatureUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List data;

        public TemperatureUI(@NotNull List<? extends QTemperatureLineChartView.TemperatureDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TemperatureUI copy$default(TemperatureUI temperatureUI, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = temperatureUI.data;
            }
            return temperatureUI.copy(list);
        }

        @NotNull
        public final List<QTemperatureLineChartView.TemperatureDataBean> component1() {
            return this.data;
        }

        @NotNull
        public final TemperatureUI copy(@NotNull List<? extends QTemperatureLineChartView.TemperatureDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new TemperatureUI(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TemperatureUI) && Intrinsics.areEqual(this.data, ((TemperatureUI) other).data);
        }

        @NotNull
        public final List<QTemperatureLineChartView.TemperatureDataBean> getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "TemperatureUI(data=" + this.data + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel$initData$1", f = "TemperatureViewModel.kt", i = {}, l = {61, 61}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;
        final /* synthetic */ TemperatureViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C10391(String str, TemperatureViewModel temperatureViewModel, Continuation<? super C10391> continuation) {
            super(2, continuation);
            this.$mac = str;
            this.this$0 = temperatureViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C10391(this.$mac, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository getInstance = DeviceSettingRepository.INSTANCE.getGetInstance();
                String str = this.$mac;
                this.label = 1;
                obj = getInstance.getDeviceSetting(str, this);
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
            final TemperatureViewModel temperatureViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    temperatureViewModel._deviceSetting.postValue(deviceSetting);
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
            return ((C10391) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel$syncTemperatureSingleCheck$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel$syncTemperatureSingleCheck$1", f = "TemperatureViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C10411 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C10411(Continuation<? super C10411> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return TemperatureViewModel.this.new C10411(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            TemperatureRepository temperatureRepository = TemperatureViewModel.this.temperatureRepository;
            temperatureRepository.initData();
            temperatureRepository.syncTodayTemperature();
            ThreadExtKt.ktxRunOnUiDelay(temperatureRepository, 500L, new Function1<TemperatureRepository, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel$syncTemperatureSingleCheck$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(TemperatureRepository temperatureRepository2) {
                    invoke2(temperatureRepository2);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull TemperatureRepository ktxRunOnUiDelay) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                    ktxRunOnUiDelay.syncSingleCheckTemperature(0);
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C10411) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public TemperatureViewModel(@NotNull TemperatureRepository temperatureRepository) {
        Intrinsics.checkNotNullParameter(temperatureRepository, "temperatureRepository");
        this.temperatureRepository = temperatureRepository;
        this.detailList = new ArrayList();
        this.manualList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this._uiDetail = new MutableLiveData();
        this._deviceSetting = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveDeviceSetting$lambda$0(BloodSugarLipidsSettingRsp bloodSugarLipidsSettingRsp) {
    }

    @NotNull
    public final List<TemperatureDetailBean> getDetailList() {
        return this.detailList;
    }

    @NotNull
    public final LiveData<DeviceSetting> getDeviceSetting() {
        return this._deviceSetting;
    }

    @NotNull
    public final LiveData<DateUtil> getLastDate() {
        return this._lastDate;
    }

    @NotNull
    public final List<AppTemperatureDetailBean> getManualList() {
        return this.manualList;
    }

    public final void getTemperatureByDate(@NotNull final DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<TemperatureViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel.getTemperatureByDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureViewModel temperatureViewModel) {
                invoke2(temperatureViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiState.postValue(new TemperatureUI(ktxRunOnBgSingle.temperatureRepository.queryTemperatureByDate(dateUtil)));
            }
        });
    }

    @NotNull
    public final LiveData<List<TemperatureDetailBean>> getUiDetail() {
        return this._uiDetail;
    }

    @NotNull
    public final LiveData<TemperatureUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10391(mac, this, null), 3, null);
    }

    public final void queryLastDate() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void queryTemperatureByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<TemperatureViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.temperature.vm.TemperatureViewModel.queryTemperatureByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TemperatureViewModel temperatureViewModel) {
                invoke2(temperatureViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull TemperatureViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiDetail.postValue(ktxRunOnBgSingle.temperatureRepository.queryTemperatureDetailByDate(date));
            }
        });
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(SugarLipidsSettingReq.getWriteInstance((byte) 3, setting.getTempDetection(), 0), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.o7.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                TemperatureViewModel.saveDeviceSetting$lambda$0((BloodSugarLipidsSettingRsp) baseRspCmd);
            }
        });
        DeviceSettingRepository.INSTANCE.getGetInstance().saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void syncTemperatureSingleCheck() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C10411(null), 3, null);
    }
}
