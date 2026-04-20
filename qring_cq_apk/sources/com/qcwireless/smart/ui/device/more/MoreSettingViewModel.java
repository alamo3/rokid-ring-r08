package com.qcwireless.smart.ui.device.more;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.baidu.location.LocationConst;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.TimeFormatReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.TimeFormatRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.entity.UserEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.repository.healthy.PressureRepository;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.device.more.MoreSettingViewModel;
import java.util.ArrayList;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u00014B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001cR\"\u0010&\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010-\u001a\b\u0012\u0004\u0012\u00020'0\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001c\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u001a0.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\n0.8F¢\u0006\u0006\u001a\u0004\b2\u00100¨\u00065"}, d2 = {"Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "cleanContact", "()V", "cleanData", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "deviceSetting", "", "heartValue", "queryUserAndSaveToCmd", "(Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;I)V", "", "mac", "initData", "(Ljava/lang/String;)V", "setting", "saveReminder", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel$MoreUI;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "c", "_uiDeviceState", "d", "I", "getMax", "()I", "setMax", "(I)V", "max", "", "e", "getSaveHeartWaringLD", "()Landroidx/lifecycle/MutableLiveData;", "setSaveHeartWaringLD", "(Landroidx/lifecycle/MutableLiveData;)V", "saveHeartWaringLD", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiDeviceState", "uiDeviceState", "MoreUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MoreSettingViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiDeviceState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int max;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MutableLiveData saveHeartWaringLD;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\t\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\t\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel$MoreUI;", "", "", "screenSeconds", "totalNeedle", "currNeedle", "<init>", "(III)V", "component1", "()I", "component2", "component3", "copy", "(III)Lcom/qcwireless/smart/ui/device/more/MoreSettingViewModel$MoreUI;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getScreenSeconds", "b", "getTotalNeedle", "setTotalNeedle", "(I)V", "c", "getCurrNeedle", "setCurrNeedle", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MoreUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int screenSeconds;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public int totalNeedle;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public int currNeedle;

        public MoreUI(int i, int i2, int i3) {
            this.screenSeconds = i;
            this.totalNeedle = i2;
            this.currNeedle = i3;
        }

        public static /* synthetic */ MoreUI copy$default(MoreUI moreUI, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i = moreUI.screenSeconds;
            }
            if ((i4 & 2) != 0) {
                i2 = moreUI.totalNeedle;
            }
            if ((i4 & 4) != 0) {
                i3 = moreUI.currNeedle;
            }
            return moreUI.copy(i, i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getScreenSeconds() {
            return this.screenSeconds;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getTotalNeedle() {
            return this.totalNeedle;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getCurrNeedle() {
            return this.currNeedle;
        }

        @NotNull
        public final MoreUI copy(int screenSeconds, int totalNeedle, int currNeedle) {
            return new MoreUI(screenSeconds, totalNeedle, currNeedle);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MoreUI)) {
                return false;
            }
            MoreUI moreUI = (MoreUI) other;
            return this.screenSeconds == moreUI.screenSeconds && this.totalNeedle == moreUI.totalNeedle && this.currNeedle == moreUI.currNeedle;
        }

        public final int getCurrNeedle() {
            return this.currNeedle;
        }

        public final int getScreenSeconds() {
            return this.screenSeconds;
        }

        public final int getTotalNeedle() {
            return this.totalNeedle;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.screenSeconds) * 31) + Integer.hashCode(this.totalNeedle)) * 31) + Integer.hashCode(this.currNeedle);
        }

        public final void setCurrNeedle(int i) {
            this.currNeedle = i;
        }

        public final void setTotalNeedle(int i) {
            this.totalNeedle = i;
        }

        @NotNull
        public String toString() {
            return "MoreUI(screenSeconds=" + this.screenSeconds + ", totalNeedle=" + this.totalNeedle + ", currNeedle=" + this.currNeedle + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.more.MoreSettingViewModel$cleanContact$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.more.MoreSettingViewModel$cleanContact$1", f = "MoreSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MoreSettingViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MoreSettingViewModel.this.deviceSettingRepository.saveContact(new ArrayList());
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.more.MoreSettingViewModel$cleanData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.more.MoreSettingViewModel$cleanData$1", f = "MoreSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07041 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C07041(Continuation<? super C07041> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C07041(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BloodSugarRepository.INSTANCE.getGetInstance().deleteData();
            BloodOxygenRepository.INSTANCE.getGetInstance().deleteData();
            HeartRateDetailRepository.INSTANCE.getGetInstance().deleteData();
            PressureRepository.INSTANCE.getGetInstance().deleteData();
            BloodPressureRepository.INSTANCE.getGetInstance().deleteData();
            HRVRepository.INSTANCE.getGetInstance().deleteData();
            MuslimRepository.INSTANCE.getGetInstance().deleteData();
            TemperatureRepository.INSTANCE.getGetInstance().deleteData();
            XLog.i("-----factory");
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07041) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.more.MoreSettingViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.more.MoreSettingViewModel$initData$1", f = "MoreSettingViewModel.kt", i = {}, l = {LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED, LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_MODEL_CUL_FAILED}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07051(String str, Continuation<? super C07051> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MoreSettingViewModel.this.new C07051(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = MoreSettingViewModel.this.deviceSettingRepository;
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
            final MoreSettingViewModel moreSettingViewModel = MoreSettingViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    if (deviceSetting != null) {
                        moreSettingViewModel._uiDeviceState.postValue(deviceSetting);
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
            return ((C07051) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.more.MoreSettingViewModel$queryUserAndSaveToCmd$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.device.more.MoreSettingViewModel$queryUserAndSaveToCmd$1", f = "MoreSettingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C07061 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DeviceSetting $deviceSetting;
        final /* synthetic */ int $heartValue;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MoreSettingViewModel this$0;

        /* JADX INFO: renamed from: com.qcwireless.smart.ui.device.more.MoreSettingViewModel$queryUserAndSaveToCmd$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class C01421 extends Lambda implements Function1<CoroutineScope, Unit> {
            final /* synthetic */ int $age;
            final /* synthetic */ DeviceSetting $deviceSetting;
            final /* synthetic */ int $heartValue;
            final /* synthetic */ Ref.ObjectRef<UserEntity> $userEntity;
            final /* synthetic */ MoreSettingViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01421(DeviceSetting deviceSetting, Ref.ObjectRef<UserEntity> objectRef, int i, int i2, MoreSettingViewModel moreSettingViewModel) {
                super(1);
                this.$deviceSetting = deviceSetting;
                this.$userEntity = objectRef;
                this.$age = i;
                this.$heartValue = i2;
                this.this$0 = moreSettingViewModel;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invoke$lambda$0(MoreSettingViewModel this$0, TimeFormatRsp timeFormatRsp) {
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.getSaveHeartWaringLD().postValue(Boolean.TRUE);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CoroutineScope coroutineScope) {
                invoke2(coroutineScope);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull CoroutineScope ktxRunOnUi) {
                Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                CommandHandle commandHandle = CommandHandle.getInstance();
                TimeFormatReq writeInstance = TimeFormatReq.getWriteInstance(this.$deviceSetting.getTimeFormat() == 0, this.$deviceSetting.getMetricUnit(), this.$userEntity.element.getGender() - 1, this.$age, (int) this.$userEntity.element.getHeight(), (int) this.$userEntity.element.getWeight(), 120, 90, this.$heartValue, this.$deviceSetting.getOpen());
                final MoreSettingViewModel moreSettingViewModel = this.this$0;
                commandHandle.executeReqCmd(writeInstance, new ICommandResponse() { // from class: com.qcwireless.smart.ui.device.more.a
                    @Override // com.oudmon.ble.base.communication.ICommandResponse
                    public final void onDataResponse(BaseRspCmd baseRspCmd) {
                        MoreSettingViewModel.C07061.C01421.invoke$lambda$0(moreSettingViewModel, (TimeFormatRsp) baseRspCmd);
                    }
                });
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07061(DeviceSetting deviceSetting, int i, MoreSettingViewModel moreSettingViewModel, Continuation<? super C07061> continuation) {
            super(2, continuation);
            this.$deviceSetting = deviceSetting;
            this.$heartValue = i;
            this.this$0 = moreSettingViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C07061 c07061 = new C07061(this.$deviceSetting, this.$heartValue, this.this$0, continuation);
            c07061.L$0 = obj;
            return c07061;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v13, types: [T, com.qcwireless.smart.ui.base.repository.entity.UserEntity] */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, com.qcwireless.smart.ui.base.repository.entity.UserEntity] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? QueryUserByUid = UserProfileRepository.INSTANCE.getGetInstance().queryUserByUid(UserConfig.INSTANCE.getInstance().getUid());
            objectRef.element = QueryUserByUid;
            if (QueryUserByUid == 0) {
                objectRef.element = UserEntity.INSTANCE.getDefaultUserEntity();
            }
            ThreadExtKt.ktxRunOnUi(coroutineScope, new C01421(this.$deviceSetting, objectRef, DateUtil.getAgeByBirthday(DateUtil.String2Date("yyyy-MM-dd", ((UserEntity) objectRef.element).getBirthday() + "-01")), this.$heartValue, this.this$0));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C07061) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public MoreSettingViewModel(@NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.deviceSettingRepository = deviceSettingRepository;
        this._uiState = new MutableLiveData();
        this._uiDeviceState = new MutableLiveData();
        this.max = 10;
        this.saveHeartWaringLD = new MutableLiveData();
    }

    public final void cleanContact() {
        launchOnUI(new AnonymousClass1(null));
    }

    public final void cleanData() {
        launchOnUI(new C07041(null));
    }

    public final int getMax() {
        return this.max;
    }

    @NotNull
    public final MutableLiveData<Boolean> getSaveHeartWaringLD() {
        return this.saveHeartWaringLD;
    }

    @NotNull
    public final LiveData<DeviceSetting> getUiDeviceState() {
        return this._uiDeviceState;
    }

    @NotNull
    public final LiveData<MoreUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        launchOnUI(new C07051(mac, null));
    }

    public final void queryUserAndSaveToCmd(@NotNull DeviceSetting deviceSetting, int heartValue) {
        Intrinsics.checkNotNullParameter(deviceSetting, "deviceSetting");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C07061(deviceSetting, heartValue, this, null), 2, null);
    }

    public final void saveReminder(@NotNull final String mac, @NotNull final DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MoreSettingViewModel, Unit>() { // from class: com.qcwireless.smart.ui.device.more.MoreSettingViewModel.saveReminder.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MoreSettingViewModel moreSettingViewModel) {
                invoke2(moreSettingViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MoreSettingViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
            }
        });
    }

    public final void setMax(int i) {
        this.max = i;
    }

    public final void setSaveHeartWaringLD(@NotNull MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.saveHeartWaringLD = mutableLiveData;
    }
}
