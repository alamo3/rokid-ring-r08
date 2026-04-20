package com.qcwireless.smart.ui.home.heart;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.bigData.bean.ManualHeartRate;
import com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse;
import com.oudmon.ble.base.communication.req.HeartRateSettingReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.HeartRateSettingRsp;
import com.oudmon.ble.base.communication.rsp.ReadHeartRateRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.MoshiUtilsKt;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceFunctionList;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.DeviceSettingEntity;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.home.heart.HeartActivityViewModel;
import com.qcwireless.smart.ui.home.heart.bean.HeartRateDetailBean;
import com.realsil.sdk.core.bluetooth.connection.le.GattError;
import com.squareup.moshi.JsonAdapter;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001:\u0003GHIB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u000eJ\u001d\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001d\u0010)\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020$0#8\u0006¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010(R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u00104\u001a\b\u0012\u0004\u0012\u0002020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00100R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\n0-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100R\u001a\u00109\u001a\b\u0012\u0004\u0012\u0002070-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00100R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00100R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020.0<8F¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u0002020<8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010>R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\n0<8F¢\u0006\u0006\u001a\u0004\bA\u0010>R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u0002070<8F¢\u0006\u0006\u001a\u0004\bC\u0010>R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00160<8F¢\u0006\u0006\u001a\u0004\bE\u0010>¨\u0006J"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "heartRateDetailRepository", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "userProfileRepository", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "deviceSettingRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "showHeartRateDetail", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "getAge", "()V", "queryLastData", "queryHeartRateByDateDetail", "queryAppHeartRateByDateDetail", "", "mac", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "setting", "saveDeviceSetting", "(Ljava/lang/String;Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;)V", "initData", "(Ljava/lang/String;)V", "syncTodayData", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/HeartRateDetailRepository;", "b", "Lcom/qcwireless/smart/ui/base/repository/mine/UserProfileRepository;", "c", "Lcom/qcwireless/smart/ui/base/repository/device/DeviceSettingRepository;", "", "Lcom/qcwireless/smart/ui/home/heart/bean/HeartRateDetailBean;", "d", "Ljava/util/List;", "getDetailList", "()Ljava/util/List;", "detailList", "e", "getManualList", "manualList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$HeartDetailUI;", "f", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$UserAge;", "g", "_age", "h", "_lastDate", "Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$HeartRateDetail;", "i", "_uiDetail", "j", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "age", "getLastDate", "lastDate", "getUiDetail", "uiDetail", "getDeviceSetting", "deviceSetting", "HeartDetailUI", "HeartRateDetail", "UserAge", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHeartActivityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeartActivityViewModel.kt\ncom/qcwireless/smart/ui/home/heart/HeartActivityViewModel\n+ 2 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n*L\n1#1,204:1\n99#2:205\n33#3:206\n85#3:207\n*S KotlinDebug\n*F\n+ 1 HeartActivityViewModel.kt\ncom/qcwireless/smart/ui/home/heart/HeartActivityViewModel\n*L\n156#1:205\n156#1:206\n156#1:207\n*E\n"})
public final class HeartActivityViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HeartRateDetailRepository heartRateDetailRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final UserProfileRepository userProfileRepository;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DeviceSettingRepository deviceSettingRepository;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List detailList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final List manualList;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData _age;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MutableLiveData _uiDetail;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$HeartDetailUI;", "", "", "today", "", "Lcom/qcwireless/smart/ui/base/view/QHeartLineChartView$HeartDataBean;", "listData", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$HeartDetailUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getToday", "b", "Ljava/util/List;", "getListData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HeartDetailUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean today;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List listData;

        public HeartDetailUI(boolean z, @NotNull List<? extends QHeartLineChartView.HeartDataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            this.today = z;
            this.listData = listData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HeartDetailUI copy$default(HeartDetailUI heartDetailUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = heartDetailUI.today;
            }
            if ((i & 2) != 0) {
                list = heartDetailUI.listData;
            }
            return heartDetailUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToday() {
            return this.today;
        }

        @NotNull
        public final List<QHeartLineChartView.HeartDataBean> component2() {
            return this.listData;
        }

        @NotNull
        public final HeartDetailUI copy(boolean today, @NotNull List<? extends QHeartLineChartView.HeartDataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            return new HeartDetailUI(today, listData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HeartDetailUI)) {
                return false;
            }
            HeartDetailUI heartDetailUI = (HeartDetailUI) other;
            return this.today == heartDetailUI.today && Intrinsics.areEqual(this.listData, heartDetailUI.listData);
        }

        @NotNull
        public final List<QHeartLineChartView.HeartDataBean> getListData() {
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
            return "HeartDetailUI(today=" + this.today + ", listData=" + this.listData + ")";
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$HeartRateDetail;", "", "", "Lcom/qcwireless/smart/ui/home/heart/bean/HeartRateDetailBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$HeartRateDetail;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class HeartRateDetail {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List data;

        public HeartRateDetail(@NotNull List<HeartRateDetailBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ HeartRateDetail copy$default(HeartRateDetail heartRateDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = heartRateDetail.data;
            }
            return heartRateDetail.copy(list);
        }

        @NotNull
        public final List<HeartRateDetailBean> component1() {
            return this.data;
        }

        @NotNull
        public final HeartRateDetail copy(@NotNull List<HeartRateDetailBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new HeartRateDetail(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof HeartRateDetail) && Intrinsics.areEqual(this.data, ((HeartRateDetail) other).data);
        }

        @NotNull
        public final List<HeartRateDetailBean> getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "HeartRateDetail(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u0007J\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$UserAge;", "", "", "age", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lcom/qcwireless/smart/ui/home/heart/HeartActivityViewModel$UserAge;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getAge", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class UserAge {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int age;

        public UserAge(int i) {
            this.age = i;
        }

        public static /* synthetic */ UserAge copy$default(UserAge userAge, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = userAge.age;
            }
            return userAge.copy(i);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getAge() {
            return this.age;
        }

        @NotNull
        public final UserAge copy(int age) {
            return new UserAge(age);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UserAge) && this.age == ((UserAge) other).age;
        }

        public final int getAge() {
            return this.age;
        }

        public int hashCode() {
            return Integer.hashCode(this.age);
        }

        @NotNull
        public String toString() {
            return "UserAge(age=" + this.age + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$getAge$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$getAge$1", f = "HeartActivityViewModel.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HeartActivityViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<Integer> userAge = HeartActivityViewModel.this.userProfileRepository.getUserAge();
                final HeartActivityViewModel heartActivityViewModel = HeartActivityViewModel.this;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel.getAge.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit(((Number) obj2).intValue(), (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(int i2, @NotNull Continuation<? super Unit> continuation) {
                        heartActivityViewModel._age.postValue(new UserAge(i2));
                        return Unit.a;
                    }
                };
                this.label = 1;
                if (userAge.collect(flowCollector, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$initData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$initData$1", f = "HeartActivityViewModel.kt", i = {}, l = {GattError.GATT_CONNECTION_TIMEOUT, GattError.GATT_CONNECTION_TIMEOUT}, m = "invokeSuspend", n = {}, s = {})
    public static final class C09721 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mac;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C09721(String str, Continuation<? super C09721> continuation) {
            super(2, continuation);
            this.$mac = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return HeartActivityViewModel.this.new C09721(this.$mac, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DeviceSettingRepository deviceSettingRepository = HeartActivityViewModel.this.deviceSettingRepository;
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
            final HeartActivityViewModel heartActivityViewModel = HeartActivityViewModel.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel.initData.1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((DeviceSetting) obj2, (Continuation<? super Unit>) continuation);
                }

                @Nullable
                public final Object emit(@Nullable DeviceSetting deviceSetting, @NotNull Continuation<? super Unit> continuation) {
                    heartActivityViewModel._deviceSetting.postValue(deviceSetting);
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
            return ((C09721) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public HeartActivityViewModel(@NotNull HeartRateDetailRepository heartRateDetailRepository, @NotNull UserProfileRepository userProfileRepository, @NotNull DeviceSettingRepository deviceSettingRepository) {
        Intrinsics.checkNotNullParameter(heartRateDetailRepository, "heartRateDetailRepository");
        Intrinsics.checkNotNullParameter(userProfileRepository, "userProfileRepository");
        Intrinsics.checkNotNullParameter(deviceSettingRepository, "deviceSettingRepository");
        this.heartRateDetailRepository = heartRateDetailRepository;
        this.userProfileRepository = userProfileRepository;
        this.deviceSettingRepository = deviceSettingRepository;
        this.detailList = new ArrayList();
        this.manualList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._age = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this._uiDetail = new MutableLiveData();
        this._deviceSetting = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveDeviceSetting$lambda$0(HeartRateSettingRsp heartRateSettingRsp) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void syncTodayData$lambda$2$lambda$1(HeartRateDetailRepository this_run, final HeartActivityViewModel this$0, ManualHeartRate manualHeartRate) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        HeartRateDetailRepository.syncTodayHeartRate$default(this_run, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$1$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                final HeartActivityViewModel heartActivityViewModel = this.a;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivityViewModel$syncTodayData$1$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$1$1$1$result$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel$syncTodayData$1$1$1 heartActivityViewModel$syncTodayData$1$1$1) {
                        invoke2(heartActivityViewModel$syncTodayData$1$1$1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull HeartActivityViewModel$syncTodayData$1$1$1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        heartActivityViewModel.queryHeartRateByDateDetail(new DateUtil());
                        EventBus.getDefault().post(new ManualRefreshEvent());
                    }
                });
            }
        }, null, 4, null);
    }

    @NotNull
    public final LiveData<UserAge> getAge() {
        return this._age;
    }

    @NotNull
    public final List<HeartRateDetailBean> getDetailList() {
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
    public final List<HeartRateDetailBean> getManualList() {
        return this.manualList;
    }

    @NotNull
    public final LiveData<HeartRateDetail> getUiDetail() {
        return this._uiDetail;
    }

    @NotNull
    public final LiveData<HeartDetailUI> getUiState() {
        return this._uiState;
    }

    public final void initData(@NotNull String mac) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new C09721(mac, null), 3, null);
    }

    public final void queryAppHeartRateByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel.queryAppHeartRateByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel heartActivityViewModel) {
                invoke2(heartActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartActivityViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiDetail.postValue(new HeartRateDetail(ktxRunOnBgSingle.heartRateDetailRepository.queryAppHeartRateByDateDetailResp(date)));
            }
        });
    }

    public final void queryHeartRateByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel.queryHeartRateByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel heartActivityViewModel) {
                invoke2(heartActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartActivityViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiDetail.postValue(new HeartRateDetail(ktxRunOnBgSingle.heartRateDetailRepository.queryHeartRateByDateDetailResp(date)));
            }
        });
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void saveDeviceSetting(@NotNull String mac, @NotNull DeviceSetting setting) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(setting, "setting");
        CommandHandle.getInstance().executeReqCmd(HeartRateSettingReq.getWriteInstance(setting.getHrDetection(), setting.getHrInterval(), setting.getHrStart(), setting.getHrTooLow(), setting.getHrTooHigh()), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.q6.q
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                HeartActivityViewModel.saveDeviceSetting$lambda$0((HeartRateSettingRsp) baseRspCmd);
            }
        });
        this.deviceSettingRepository.saveDeviceSetting(new DeviceSettingEntity(mac, "com.qcwxkjvip.WatchSetting", MoshiUtilsKt.toJson(setting)));
    }

    public final void showHeartRateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel.showHeartRateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel heartActivityViewModel) {
                invoke2(heartActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull HeartActivityViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<QHeartLineChartView.HeartDataBean> listQueryHeartDetail = ktxRunOnBgSingle.heartRateDetailRepository.queryHeartDetail(date);
                if (date.isToday()) {
                    ktxRunOnBgSingle._uiState.postValue(new HeartDetailUI(true, listQueryHeartDetail));
                } else {
                    ktxRunOnBgSingle._uiState.postValue(new HeartDetailUI(false, listQueryHeartDetail));
                }
            }
        });
    }

    public final void syncTodayData() {
        final HeartRateDetailRepository heartRateDetailRepository = this.heartRateDetailRepository;
        String deviceFunctionList = UserConfig.INSTANCE.getInstance().getDeviceFunctionList();
        JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<DeviceFunctionList>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$lambda$2$$inlined$fromJson$1
        }.getType());
        Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
        DeviceFunctionList deviceFunctionList2 = (DeviceFunctionList) jsonAdapterAdapter.fromJson(deviceFunctionList);
        if (deviceFunctionList2 == null) {
            HeartRateDetailRepository.syncTodayHeartRate$default(heartRateDetailRepository, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$1$3
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    final HeartActivityViewModel heartActivityViewModel = this.a;
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivityViewModel$syncTodayData$1$3, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$1$3$result$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel$syncTodayData$1$3 heartActivityViewModel$syncTodayData$1$3) {
                            invoke2(heartActivityViewModel$syncTodayData$1$3);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HeartActivityViewModel$syncTodayData$1$3 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            heartActivityViewModel.queryHeartRateByDateDetail(new DateUtil());
                            EventBus.getDefault().post(new ManualRefreshEvent());
                        }
                    });
                }
            }, null, 4, null);
        } else if (deviceFunctionList2.getManualHeart()) {
            heartRateDetailRepository.syncManualHeartRate(0, new ILargeDataManualHeartRateResponse() { // from class: com.realsil.sdk.bbpro.q6.r
                @Override // com.oudmon.ble.base.communication.bigData.resp.ILargeDataManualHeartRateResponse
                public final void manualHeart(ManualHeartRate manualHeartRate) {
                    HeartActivityViewModel.syncTodayData$lambda$2$lambda$1(heartRateDetailRepository, this, manualHeartRate);
                }
            });
        } else {
            HeartRateDetailRepository.syncTodayHeartRate$default(heartRateDetailRepository, new DateUtil(), new BaseDeviceResult<ReadHeartRateRsp>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$1$2
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull ReadHeartRateRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    final HeartActivityViewModel heartActivityViewModel = this.a;
                    ThreadExtKt.ktxRunOnBgSingle(this, new Function1<HeartActivityViewModel$syncTodayData$1$2, Unit>() { // from class: com.qcwireless.smart.ui.home.heart.HeartActivityViewModel$syncTodayData$1$2$result$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(HeartActivityViewModel$syncTodayData$1$2 heartActivityViewModel$syncTodayData$1$2) {
                            invoke2(heartActivityViewModel$syncTodayData$1$2);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull HeartActivityViewModel$syncTodayData$1$2 ktxRunOnBgSingle) {
                            Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                            heartActivityViewModel.queryHeartRateByDateDetail(new DateUtil());
                            EventBus.getDefault().post(new ManualRefreshEvent());
                        }
                    });
                }
            }, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: getAge, reason: collision with other method in class */
    public final void m65getAge() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }
}
