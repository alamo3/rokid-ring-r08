package com.qcwireless.smart.ui.home.bloodsugar;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.rsp.ReadBlePressureRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.healthy.BloodSugarRepository;
import com.qcwireless.smart.ui.base.view.QBloodSugarLineChartView;
import com.qcwireless.smart.ui.home.bloodsugar.bean.AppSugarDetailBean;
import com.qcwireless.smart.ui.home.bloodsugar.bean.BloodSugarDetailBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u000201B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000eJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00138\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010!R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001f0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00060(8F¢\u0006\u0006\u001a\u0004\b,\u0010*R\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020%0(8F¢\u0006\u0006\u001a\u0004\b.\u0010*¨\u00062"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "bloodSugarRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "queryBloodSugarByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "queryBloodSugarByDateDetail", "queryAppBloodSugarByDateDetail", "queryLastData", "()V", "syncBloodSugarSugar", "syncTodayData", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/BloodSugarRepository;", "", "Lcom/qcwireless/smart/ui/home/bloodsugar/bean/BloodSugarDetailBean;", "b", "Ljava/util/List;", "getDetailList", "()Ljava/util/List;", "detailList", "Lcom/qcwireless/smart/ui/home/bloodsugar/bean/AppSugarDetailBean;", "c", "getManualList", "manualList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel$BloodSugarUI;", "d", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "e", "_lastDate", "Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel$BloodSugarDetail;", "f", "_uiDetail", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "getUiDetail", "uiDetail", "BloodSugarDetail", "BloodSugarUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class BloodSugarActivityViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BloodSugarRepository bloodSugarRepository;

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

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel$BloodSugarDetail;", "", "", "Lcom/qcwireless/smart/ui/home/bloodsugar/bean/BloodSugarDetailBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel$BloodSugarDetail;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BloodSugarDetail {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List data;

        public BloodSugarDetail(@NotNull List<BloodSugarDetailBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BloodSugarDetail copy$default(BloodSugarDetail bloodSugarDetail, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = bloodSugarDetail.data;
            }
            return bloodSugarDetail.copy(list);
        }

        @NotNull
        public final List<BloodSugarDetailBean> component1() {
            return this.data;
        }

        @NotNull
        public final BloodSugarDetail copy(@NotNull List<BloodSugarDetailBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new BloodSugarDetail(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BloodSugarDetail) && Intrinsics.areEqual(this.data, ((BloodSugarDetail) other).data);
        }

        @NotNull
        public final List<BloodSugarDetailBean> getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "BloodSugarDetail(data=" + this.data + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel$BloodSugarUI;", "", "", "today", "", "Lcom/qcwireless/smart/ui/base/view/QBloodSugarLineChartView$DataBean;", "listData", "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/home/bloodsugar/BloodSugarActivityViewModel$BloodSugarUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getToday", "b", "Ljava/util/List;", "getListData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class BloodSugarUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean today;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List listData;

        public BloodSugarUI(boolean z, @NotNull List<? extends QBloodSugarLineChartView.DataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            this.today = z;
            this.listData = listData;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ BloodSugarUI copy$default(BloodSugarUI bloodSugarUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = bloodSugarUI.today;
            }
            if ((i & 2) != 0) {
                list = bloodSugarUI.listData;
            }
            return bloodSugarUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToday() {
            return this.today;
        }

        @NotNull
        public final List<QBloodSugarLineChartView.DataBean> component2() {
            return this.listData;
        }

        @NotNull
        public final BloodSugarUI copy(boolean today, @NotNull List<? extends QBloodSugarLineChartView.DataBean> listData) {
            Intrinsics.checkNotNullParameter(listData, "listData");
            return new BloodSugarUI(today, listData);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BloodSugarUI)) {
                return false;
            }
            BloodSugarUI bloodSugarUI = (BloodSugarUI) other;
            return this.today == bloodSugarUI.today && Intrinsics.areEqual(this.listData, bloodSugarUI.listData);
        }

        @NotNull
        public final List<QBloodSugarLineChartView.DataBean> getListData() {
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
            return "BloodSugarUI(today=" + this.today + ", listData=" + this.listData + ")";
        }
    }

    public BloodSugarActivityViewModel(@NotNull BloodSugarRepository bloodSugarRepository) {
        Intrinsics.checkNotNullParameter(bloodSugarRepository, "bloodSugarRepository");
        this.bloodSugarRepository = bloodSugarRepository;
        this.detailList = new ArrayList();
        this.manualList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this._uiDetail = new MutableLiveData();
    }

    @NotNull
    public final List<BloodSugarDetailBean> getDetailList() {
        return this.detailList;
    }

    @NotNull
    public final LiveData<DateUtil> getLastDate() {
        return this._lastDate;
    }

    @NotNull
    public final List<AppSugarDetailBean> getManualList() {
        return this.manualList;
    }

    @NotNull
    public final LiveData<BloodSugarDetail> getUiDetail() {
        return this._uiDetail;
    }

    @NotNull
    public final LiveData<BloodSugarUI> getUiState() {
        return this._uiState;
    }

    public final void queryAppBloodSugarByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodSugarActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel.queryAppBloodSugarByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivityViewModel bloodSugarActivityViewModel) {
                invoke2(bloodSugarActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarActivityViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiDetail.postValue(new BloodSugarDetail(ktxRunOnBgSingle.bloodSugarRepository.queryBloodSugarByDateDetailAll(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date)));
            }
        });
    }

    public final void queryBloodSugarByDate(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodSugarActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel.queryBloodSugarByDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivityViewModel bloodSugarActivityViewModel) {
                invoke2(bloodSugarActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarActivityViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<QBloodSugarLineChartView.DataBean> listQueryBloodSugarByDate = ktxRunOnBgSingle.bloodSugarRepository.queryBloodSugarByDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date);
                if (date.isToday()) {
                    ktxRunOnBgSingle._uiState.postValue(new BloodSugarUI(true, listQueryBloodSugarByDate));
                } else {
                    ktxRunOnBgSingle._uiState.postValue(new BloodSugarUI(false, listQueryBloodSugarByDate));
                }
            }
        });
    }

    public final void queryBloodSugarByDateDetail(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodSugarActivityViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel.queryBloodSugarByDateDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivityViewModel bloodSugarActivityViewModel) {
                invoke2(bloodSugarActivityViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BloodSugarActivityViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiDetail.postValue(new BloodSugarDetail(ktxRunOnBgSingle.bloodSugarRepository.queryBloodSugarByDateDetail(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), date)));
            }
        });
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void syncBloodSugarSugar() {
        this.bloodSugarRepository.syncBloodSugar(255, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel.syncBloodSugarSugar.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
            }
        });
    }

    public final void syncTodayData() {
        this.bloodSugarRepository.syncBloodSugar(0, new BaseDeviceResult<ReadBlePressureRsp>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel$syncTodayData$1$1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadBlePressureRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                final BloodSugarActivityViewModel bloodSugarActivityViewModel = this.a;
                ThreadExtKt.ktxRunOnBgSingle(this, new Function1<BloodSugarActivityViewModel$syncTodayData$1$1, Unit>() { // from class: com.qcwireless.smart.ui.home.bloodsugar.BloodSugarActivityViewModel$syncTodayData$1$1$result$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(BloodSugarActivityViewModel$syncTodayData$1$1 bloodSugarActivityViewModel$syncTodayData$1$1) {
                        invoke2(bloodSugarActivityViewModel$syncTodayData$1$1);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull BloodSugarActivityViewModel$syncTodayData$1$1 ktxRunOnBgSingle) {
                        Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                        bloodSugarActivityViewModel.queryBloodSugarByDateDetail(new DateUtil());
                    }
                });
                EventBus.getDefault().post(new ManualRefreshEvent());
            }
        });
    }
}
