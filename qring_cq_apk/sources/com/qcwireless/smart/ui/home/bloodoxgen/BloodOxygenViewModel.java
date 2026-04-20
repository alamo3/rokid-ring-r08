package com.qcwireless.smart.ui.home.bloodoxgen;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.BloodOxygenSettingReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.BloodOxygenSettingRsp;
import com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.BloodOxygenManualEntity;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartView;
import com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel;
import com.qcwireless.smart.ui.home.bloodoxgen.bean.BloodOxyDetailBean;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u0002>?B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010#R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010+R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020/0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010+R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00140(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010+R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020)048F¢\u0006\u0006\u001a\u0004\b5\u00106R\u0017\u00109\u001a\b\u0012\u0004\u0012\u00020\b048F¢\u0006\u0006\u001a\u0004\b8\u00106R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020/048F¢\u0006\u0006\u001a\u0004\b:\u00106R\u0017\u0010=\u001a\b\u0012\u0004\u0012\u00020\u0014048F¢\u0006\u0006\u001a\u0004\b<\u00106¨\u0006@"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "bloodOxygenRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryBloodOxygenByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "queryBloodOxygenByDateDetail", "queryAppBloodOxygenByDateDetail", "syncTodayData", "()V", "queryLastData", "", "mac", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initData", "(Ljava/lang/String;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodOxygenRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "", "Lcom/qcwireless/smart/ui/home/bloodoxgen/bean/BloodOxyDetailBean;", "c", "Ljava/util/List;", "getDetailList", "()Ljava/util/List;", "detailList", "d", "getManualList", "manualList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel$BloodOxygenUI;", "e", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "f", "_lastDate", "Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel$BloodOxygenDetail;", "g", "_uiDetail", "h", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "getUiDetail", "uiDetail", "getDeviceSetting", "deviceSetting", "BloodOxygenDetail", "BloodOxygenUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodOxygenViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BloodOxygenRepository bloodOxygenRepository;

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

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel$BloodOxygenDetail;", "", "", "Lcom/qcwireless/smart/ui/home/bloodoxgen/bean/BloodOxyDetailBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel$BloodOxygenDetail;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BloodOxygenDetail {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List data;

        public BloodOxygenDetail(@NotNull List<BloodOxyDetailBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BloodOxygenDetail copy$default(BloodOxygenDetail bloodOxygenDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bloodOxygenDetail.data;
            }
            return bloodOxygenDetail.copy(list);
        }

        @NotNull
        public final List<BloodOxyDetailBean> component1() {
            return this.data;
        }

        @NotNull
        public final BloodOxygenDetail copy(@NotNull List<BloodOxyDetailBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new BloodOxygenDetail(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BloodOxygenDetail) && Intrinsics.areEqual(this.data, ((BloodOxygenDetail) other).data);
        }

        @NotNull
        public final List<BloodOxyDetailBean> getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "BloodOxygenDetail(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel$BloodOxygenUI;", "", "", "today", "", "Lcom/qcwireless/smart/ui/base/view/QBloodOxygenLineChartView$DataBean;", "listData", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/home/bloodoxgen/BloodOxygenViewModel$BloodOxygenUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getToday", "b", "Ljava/util/List;", "getListData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BloodOxygenUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean today;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List listData;

        public BloodOxygenUI(boolean z, @NotNull List<? extends QBloodOxygenLineChartView.DataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            this.today = z;
            this.listData = listData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BloodOxygenUI copy$default(BloodOxygenUI bloodOxygenUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = bloodOxygenUI.today;
            }
            if ((i & 2) != 0) {
                list = bloodOxygenUI.listData;
            }
            return bloodOxygenUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToday() {
            return this.today;
        }

        @NotNull
        public final List<QBloodOxygenLineChartView.DataBean> component2() {
            return this.listData;
        }

        @NotNull
        public final BloodOxygenUI copy(boolean today, @NotNull List<? extends QBloodOxygenLineChartView.DataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            return new BloodOxygenUI(today, listData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BloodOxygenUI)) {
                return false;
            }
            BloodOxygenUI bloodOxygenUI = (BloodOxygenUI) other;
            return this.today == bloodOxygenUI.today && Intrinsics.areEqual(this.listData, bloodOxygenUI.listData);
        }

        @NotNull
        public final List<QBloodOxygenLineChartView.DataBean> getListData() {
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
            return "BloodOxygenUI(today=" + this.today + ", listData=" + this.listData + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel$initData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel$initData$1", f = "BloodOxygenViewModel.kt", i = {}, l = {152, 152}, m = "invokeSuspend", n = {}, s = {})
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
            return BloodOxygenViewModel.this.new AnonymousClass1(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = BloodOxygenViewModel.this.deviceSettingRepository;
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
            final BloodOxygenViewModel bloodOxygenViewModel = BloodOxygenViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    bloodOxygenViewModel._deviceSetting.postValue(deviceSetting);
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

    public BloodOxygenViewModel(@NotNull BloodOxygenRepository bloodOxygenRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(bloodOxygenRepository, "bloodOxygenRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.bloodOxygenRepository = bloodOxygenRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.detailList = new ArrayList();
        this.manualList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this._uiDetail = new MutableLiveData();
        this._deviceSetting = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveDeviceSetting$lambda$1(BloodOxygenSettingRsp bloodOxygenSettingRsp) {
    }

    @NotNull
    public final List<BloodOxyDetailBean> getDetailList() {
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
    public final List<BloodOxyDetailBean> getManualList() {
        return this.manualList;
    }

    @NotNull
    public final LiveData<BloodOxygenDetail> getUiDetail() {
        return this._uiDetail;
    }

    @NotNull
    public final LiveData<BloodOxygenUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(mac, null), 3, null);
    }

    public final void queryAppBloodOxygenByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel.queryAppBloodOxygenByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenViewModel bloodOxygenViewModel) {
                invoke2(bloodOxygenViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ArrayList arrayList = new ArrayList();
                for (BloodOxygenManualEntity bloodOxygenManualEntity : ktxRunOnBgSingle.bloodOxygenRepository.queryManualBloodOxygenAll(date)) {
                    arrayList.add(new BloodOxyDetailBean(bloodOxygenManualEntity.getTimestamp(), bloodOxygenManualEntity.getBloodOxygen(), bloodOxygenManualEntity.getBloodOxygen()));
                }
                ktxRunOnBgSingle._uiDetail.postValue(new BloodOxygenDetail(arrayList));
            }
        });
    }

    public final void queryBloodOxygenByDate(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel.queryBloodOxygenByDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenViewModel bloodOxygenViewModel) {
                invoke2(bloodOxygenViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<QBloodOxygenLineChartView.DataBean> listQueryBloodOxygenByDate = ktxRunOnBgSingle.bloodOxygenRepository.queryBloodOxygenByDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
                if (date.isToday()) {
                    ktxRunOnBgSingle._uiState.postValue(new BloodOxygenUI(true, listQueryBloodOxygenByDate));
                } else {
                    ktxRunOnBgSingle._uiState.postValue(new BloodOxygenUI(false, listQueryBloodOxygenByDate));
                }
            }
        });
    }

    public final void queryBloodOxygenByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel.queryBloodOxygenByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenViewModel bloodOxygenViewModel) {
                invoke2(bloodOxygenViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodOxygenViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiDetail.postValue(new BloodOxygenDetail(ktxRunOnBgSingle.bloodOxygenRepository.queryBloodOxygenByDateDetail(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date)));
            }
        });
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(BloodOxygenSettingReq.getWriteInstance(setting.getBo2Detection()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.h6.o
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                BloodOxygenViewModel.saveDeviceSetting$lambda$1((BloodOxygenSettingRsp) baseRspCmd);
            }
        });
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void syncTodayData() {
        this.bloodOxygenRepository.syncAutoBloodOxygen(0, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel$syncTodayData$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                final BloodOxygenViewModel bloodOxygenViewModel = this.a;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodOxygenViewModel$syncTodayData$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodoxgen.BloodOxygenViewModel$syncTodayData$1$1$result$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodOxygenViewModel$syncTodayData$1$1 bloodOxygenViewModel$syncTodayData$1$1) {
                        invoke2(bloodOxygenViewModel$syncTodayData$1$1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodOxygenViewModel$syncTodayData$1$1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        bloodOxygenViewModel.queryBloodOxygenByDateDetail(new DateUtil());
                    }
                });
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }
}
