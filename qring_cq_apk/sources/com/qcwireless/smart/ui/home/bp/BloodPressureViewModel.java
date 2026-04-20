package com.qcwireless.smart.ui.home.bp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.req.BpSettingReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BpSettingRsp;
import com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository;
import com.qcwireless.smart.ui.base.view.QBloodPressureChartView;
import com.qcwireless.smart.ui.home.bp.BloodPressureViewModel;
import com.qcwireless.smart.ui.home.bp.bean.BpDetailBean;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0002=>B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\f¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00110'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010*R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020.0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010*R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\n0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010*R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020(038F¢\u0006\u0006\u001a\u0004\b4\u00105R\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020\u0011038F¢\u0006\u0006\u001a\u0004\b7\u00105R\u0017\u0010:\u001a\b\u0012\u0004\u0012\u00020.038F¢\u0006\u0006\u001a\u0004\b9\u00105R\u0017\u0010<\u001a\b\u0012\u0004\u0012\u00020\n038F¢\u0006\u0006\u001a\u0004\b;\u00105¨\u0006?"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "bloodPressureRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "", "mac", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initData", "(Ljava/lang/String;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "queryBloodPressureByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "queryBloodPressureByDateDetail", "syncBp", "()V", "queryLastData", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodPressureRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "", "Lcom/qcwireless/smart/ui/home/bp/bean/BpDetailBean;", "c", "Ljava/util/List;", "getDetailList", "()Ljava/util/List;", "detailList", "d", "getManualList", "manualList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel$BloodPressureUI;", "e", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "f", "_lastDate", "Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel$BloodPressureDetail;", "g", "_uiDetail", "h", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "getUiDetail", "uiDetail", "getDeviceSetting", "deviceSetting", "BloodPressureDetail", "BloodPressureUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodPressureViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BloodPressureRepository bloodPressureRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List detailList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List manualList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData _uiDetail;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel$BloodPressureDetail;", "", "", "Lcom/qcwireless/smart/ui/home/bp/bean/BpDetailBean;", "listData", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel$BloodPressureDetail;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getListData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BloodPressureDetail {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List listData;

        public BloodPressureDetail(@NotNull List<BpDetailBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            this.listData = listData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BloodPressureDetail copy$default(BloodPressureDetail bloodPressureDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bloodPressureDetail.listData;
            }
            return bloodPressureDetail.copy(list);
        }

        @NotNull
        public final List<BpDetailBean> component1() {
            return this.listData;
        }

        @NotNull
        public final BloodPressureDetail copy(@NotNull List<BpDetailBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            return new BloodPressureDetail(listData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BloodPressureDetail) && Intrinsics.areEqual(this.listData, ((BloodPressureDetail) other).listData);
        }

        @NotNull
        public final List<BpDetailBean> getListData() {
            return this.listData;
        }

        public int hashCode() {
            return this.listData.hashCode();
        }

        @NotNull
        public String toString() {
            return "BloodPressureDetail(listData=" + this.listData + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel$BloodPressureUI;", "", "", "today", "", "Lcom/qcwireless/smart/ui/base/view/QBloodPressureChartView$BpDataBean;", "listData", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/home/bp/BloodPressureViewModel$BloodPressureUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getToday", "b", "Ljava/util/List;", "getListData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BloodPressureUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean today;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List listData;

        public BloodPressureUI(boolean z, @NotNull List<? extends QBloodPressureChartView.BpDataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            this.today = z;
            this.listData = listData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BloodPressureUI copy$default(BloodPressureUI bloodPressureUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = bloodPressureUI.today;
            }
            if ((i & 2) != 0) {
                list = bloodPressureUI.listData;
            }
            return bloodPressureUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToday() {
            return this.today;
        }

        @NotNull
        public final List<QBloodPressureChartView.BpDataBean> component2() {
            return this.listData;
        }

        @NotNull
        public final BloodPressureUI copy(boolean today, @NotNull List<? extends QBloodPressureChartView.BpDataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            return new BloodPressureUI(today, listData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BloodPressureUI)) {
                return false;
            }
            BloodPressureUI bloodPressureUI = (BloodPressureUI) other;
            return this.today == bloodPressureUI.today && Intrinsics.areEqual(this.listData, bloodPressureUI.listData);
        }

        @NotNull
        public final List<QBloodPressureChartView.BpDataBean> getListData() {
            return this.listData;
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
            return (r0 * 31) + this.listData.hashCode();
        }

        @NotNull
        public String toString() {
            return "BloodPressureUI(today=" + this.today + ", listData=" + this.listData + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$initData$1", f = "BloodPressureViewModel.kt", i = {}, l = {78, 78}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BloodPressureViewModel.this.new AnonymousClass1(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = BloodPressureViewModel.this.deviceSettingRepository;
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
            final BloodPressureViewModel bloodPressureViewModel = BloodPressureViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    bloodPressureViewModel._deviceSetting.postValue(deviceSetting);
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

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$syncBp$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$syncBp$1", f = "BloodPressureViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class C08861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C08861(Continuation<? super C08861> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return BloodPressureViewModel.this.new C08861(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BloodPressureRepository bloodPressureRepository = BloodPressureViewModel.this.bloodPressureRepository;
            final BloodPressureViewModel bloodPressureViewModel = BloodPressureViewModel.this;
            bloodPressureRepository.syncAutoBp(new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$syncBp$1$1$1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    final BloodPressureViewModel bloodPressureViewModel2 = bloodPressureViewModel;
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodPressureViewModel$syncBp$1$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$syncBp$1$1$1$result$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BloodPressureViewModel$syncBp$1$1$1 bloodPressureViewModel$syncBp$1$1$1) {
                            invoke2(bloodPressureViewModel$syncBp$1$1$1);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BloodPressureViewModel$syncBp$1$1$1 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            bloodPressureViewModel2.queryBloodPressureByDateDetail(new DateUtil());
                        }
                    });
                    EventBus.getDefault().post(new ManualRefreshEvent());
                }
            });
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C08861) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public BloodPressureViewModel(@NotNull BloodPressureRepository bloodPressureRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(bloodPressureRepository, "bloodPressureRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.bloodPressureRepository = bloodPressureRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.detailList = new ArrayList();
        this.manualList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this._uiDetail = new MutableLiveData();
        this._deviceSetting = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveDeviceSetting$lambda$0(BpSettingRsp bpSettingRsp) {
    }

    @NotNull
    public final List<BpDetailBean> getDetailList() {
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
    public final List<BpDetailBean> getManualList() {
        return this.manualList;
    }

    @NotNull
    public final LiveData<BloodPressureDetail> getUiDetail() {
        return this._uiDetail;
    }

    @NotNull
    public final LiveData<BloodPressureUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(mac, null), 3, null);
    }

    public final void queryBloodPressureByDate(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodPressureViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.queryBloodPressureByDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureViewModel bloodPressureViewModel) {
                invoke2(bloodPressureViewModel);
                return Unit.a;
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void invoke2(@org.jetbrains.annotations.NotNull com.qcwireless.smart.ui.home.bp.BloodPressureViewModel r18) {
                /*
                    r17 = this;
                    r0 = r17
                    java.lang.String r1 = "$this$ktxRunOnBgSingle"
                    r2 = r18
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    com.qcwireless.smart.ui.base.repository.healthy.BloodPressureRepository r3 = com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.access$getBloodPressureRepository$p(r18)
                    com.oudmon.qc_utils.date.DateUtil r4 = r1
                    long r4 = r4.getZeroTime()
                    com.oudmon.qc_utils.date.DateUtil r6 = r1
                    long r6 = r6.getZeroTime()
                    r8 = 86399(0x1517f, float:1.21071E-40)
                    long r8 = (long) r8
                    long r6 = r6 + r8
                    java.util.List r3 = r3.queryBpByDate(r4, r6)
                    r4 = 0
                    r5 = 1
                    if (r3 == 0) goto L88
                    java.util.Iterator r6 = r3.iterator()
                    r7 = r4
                L30:
                    boolean r8 = r6.hasNext()
                    if (r8 == 0) goto L88
                    int r8 = r7 + 1
                    java.lang.Object r9 = r6.next()
                    com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r9 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r9
                    r10 = 60
                    if (r7 <= 0) goto L63
                    int r11 = r7 + (-1)
                    java.lang.Object r11 = r3.get(r11)
                    com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r11 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r11
                    long r11 = r11.getUnixTime()
                    long r13 = (long) r10
                    long r11 = r11 / r13
                    java.lang.Object r7 = r3.get(r7)
                    com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity r7 = (com.qcwireless.smart.ui.base.repository.entity.BloodPressureEntity) r7
                    long r15 = r7.getUnixTime()
                    long r15 = r15 / r13
                    int r7 = (r11 > r15 ? 1 : (r11 == r15 ? 0 : -1))
                    if (r7 != 0) goto L63
                    com.elvishew.xlog.XLog.i(r9)
                    goto L86
                L63:
                    com.oudmon.qc_utils.date.DateUtil r7 = new com.oudmon.qc_utils.date.DateUtil
                    long r11 = r9.getUnixTime()
                    r7.<init>(r11, r5)
                    int r11 = r7.getHour()
                    int r11 = r11 * r10
                    int r7 = r7.getMinute()
                    int r11 = r11 + r7
                    com.qcwireless.smart.ui.base.view.QBloodPressureChartView$BpDataBean r7 = new com.qcwireless.smart.ui.base.view.QBloodPressureChartView$BpDataBean
                    int r10 = r9.getSbp()
                    int r9 = r9.getDbp()
                    r7.<init>(r11, r10, r9)
                    r1.add(r7)
                L86:
                    r7 = r8
                    goto L30
                L88:
                    com.oudmon.qc_utils.date.DateUtil r3 = r1
                    boolean r3 = r3.isToday()
                    if (r3 == 0) goto L9d
                    androidx.lifecycle.MutableLiveData r2 = com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.access$get_uiState$p(r18)
                    com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$BloodPressureUI r3 = new com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$BloodPressureUI
                    r3.<init>(r5, r1)
                    r2.postValue(r3)
                    goto La9
                L9d:
                    androidx.lifecycle.MutableLiveData r2 = com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.access$get_uiState$p(r18)
                    com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$BloodPressureUI r3 = new com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$BloodPressureUI
                    r3.<init>(r4, r1)
                    r2.postValue(r3)
                La9:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.C08841.invoke2(com.qcwireless.smart.ui.home.bp.BloodPressureViewModel):void");
            }
        });
    }

    public final void queryBloodPressureByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodPressureViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel.queryBloodPressureByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodPressureViewModel bloodPressureViewModel) {
                invoke2(bloodPressureViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodPressureViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList arrayList = new ArrayList();
                List<BloodPressureEntity> listQueryBpByDate = ktxRunOnBgSingle.bloodPressureRepository.queryBpByDate(date.getZeroTime(), date.getZeroTime() + ((long) 86399));
                if (listQueryBpByDate != null) {
                    for (BloodPressureEntity bloodPressureEntity : listQueryBpByDate) {
                        DateUtil dateUtil = new DateUtil(bloodPressureEntity.getUnixTime(), true);
                        arrayList.add(new BpDetailBean((dateUtil.getHour() * 60) + dateUtil.getMinute(), bloodPressureEntity.getSbp(), bloodPressureEntity.getDbp(), 0, 8, null));
                    }
                }
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new Comparator() { // from class: com.qcwireless.smart.ui.home.bp.BloodPressureViewModel$queryBloodPressureByDateDetail$1$invoke$$inlined$sortByDescending$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t, T t2) {
                            return ComparisonsKt.compareValues(Integer.valueOf(((BpDetailBean) t2).getMin()), Integer.valueOf(((BpDetailBean) t).getMin()));
                        }
                    });
                }
                ktxRunOnBgSingle._uiDetail.postValue(new BloodPressureDetail(arrayList));
            }
        });
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(BpSettingReq.getWriteInstance(setting.getBpSwitch(), new StartEndTimeEntity(0, 0, 23, 59), 60), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.j6.o
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                BloodPressureViewModel.saveDeviceSetting$lambda$0((BpSettingRsp) baseRspCmd);
            }
        });
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void syncBp() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C08861(null), 3, null);
    }
}
