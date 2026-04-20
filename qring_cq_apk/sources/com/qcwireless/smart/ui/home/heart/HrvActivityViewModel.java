package com.qcwireless.smart.ui.home.heart;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.HrvSettingReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.HRVRsp;
import com.oudmon.ble.base.communication.rsp.HRVSettingRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.view.QHrvLineChartView;
import com.qcwireless.smart.ui.home.heart.HrvActivityViewModel;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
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
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001bR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020 0\u001f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010\u001bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00190(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0(8F¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00110(8F¢\u0006\u0006\u001a\u0004\b.\u0010*¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "hrvRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;)V", "", "queryLastData", "()V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "queryPressureByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "", "mac", "initData", "(Ljava/lang/String;)V", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "syncTodayData", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/HRVRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel$HrvUI;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "c", "_lastDate", "", "Lcom/qcwireless/smart/ui/home/heart/bean/HeartRateDetailBean;", "d", "Ljava/util/List;", "getManualList", "()Ljava/util/List;", "manualList", "e", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "getDeviceSetting", "deviceSetting", "HrvUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HrvActivityViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HRVRepository hrvRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List manualList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel$HrvUI;", "", "", "today", "", "Lcom/qcwireless/smart/ui/base/view/QHrvLineChartView$HeartDataBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/home/heart/HrvActivityViewModel$HrvUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getToday", "b", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HrvUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean today;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List data;

        public HrvUI(boolean z, @NotNull List<? extends QHrvLineChartView.HeartDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.today = z;
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HrvUI copy$default(HrvUI hrvUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = hrvUI.today;
            }
            if ((i & 2) != 0) {
                list = hrvUI.data;
            }
            return hrvUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToday() {
            return this.today;
        }

        @NotNull
        public final List<QHrvLineChartView.HeartDataBean> component2() {
            return this.data;
        }

        @NotNull
        public final HrvUI copy(boolean today, @NotNull List<? extends QHrvLineChartView.HeartDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new HrvUI(today, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HrvUI)) {
                return false;
            }
            HrvUI hrvUI = (HrvUI) other;
            return this.today == hrvUI.today && Intrinsics.areEqual(this.data, hrvUI.data);
        }

        @NotNull
        public final List<QHrvLineChartView.HeartDataBean> getData() {
            return this.data;
        }

        public final boolean getToday() {
            return this.today;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.today;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "HrvUI(today=" + this.today + ", data=" + this.data + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.heart.HrvActivityViewModel$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.heart.HrvActivityViewModel$initData$1", f = "HrvActivityViewModel.kt", i = {}, l = {92, 92}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;
        final /* synthetic */ HrvActivityViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, HrvActivityViewModel hrvActivityViewModel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mac = str;
            this.this$0 = hrvActivityViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$mac, this.this$0, continuation);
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
            final HrvActivityViewModel hrvActivityViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivityViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    hrvActivityViewModel._deviceSetting.postValue(deviceSetting);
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public HrvActivityViewModel(@NotNull HRVRepository hrvRepository) {
        Intrinsics.checkNotNullParameter(hrvRepository, "hrvRepository");
        this.hrvRepository = hrvRepository;
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this.manualList = new ArrayList();
        this._deviceSetting = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveDeviceSetting$lambda$0(HRVSettingRsp hRVSettingRsp) {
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
    public final List<HeartRateDetailBean> getManualList() {
        return this.manualList;
    }

    @NotNull
    public final LiveData<HrvUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(mac, this, null), 3, null);
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void queryPressureByDate(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<HrvActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivityViewModel.queryPressureByDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HrvActivityViewModel hrvActivityViewModel) {
                invoke2(hrvActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HrvActivityViewModel ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<QHrvLineChartView.HeartDataBean> listQueryHrvByDateDetailRespAsc = ktxRunOnBgFix.hrvRepository.queryHrvByDateDetailRespAsc(date);
                if (date.isToday()) {
                    ktxRunOnBgFix._uiState.postValue(new HrvUI(true, listQueryHrvByDateDetailRespAsc));
                } else {
                    ktxRunOnBgFix._uiState.postValue(new HrvUI(false, listQueryHrvByDateDetailRespAsc));
                }
            }
        });
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(new HrvSettingReq(setting.getHrvEnable()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.q6.g0
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HrvActivityViewModel.saveDeviceSetting$lambda$0((HRVSettingRsp) baseRspCmd);
            }
        });
        DeviceSettingRepository.INSTANCE.getGetInstance().saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void syncTodayData() {
        this.hrvRepository.syncTodayHrv(new BaseDeviceResult<HRVRsp>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivityViewModel$syncTodayData$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull HRVRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                final HrvActivityViewModel hrvActivityViewModel = this.a;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HrvActivityViewModel$syncTodayData$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HrvActivityViewModel$syncTodayData$1$1$result$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HrvActivityViewModel$syncTodayData$1$1 hrvActivityViewModel$syncTodayData$1$1) {
                        invoke2(hrvActivityViewModel$syncTodayData$1$1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HrvActivityViewModel$syncTodayData$1$1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        hrvActivityViewModel.queryPressureByDate(new DateUtil());
                        EventBus.getDefault().post(new ManualRefreshEvent());
                    }
                });
            }
        });
    }
}
