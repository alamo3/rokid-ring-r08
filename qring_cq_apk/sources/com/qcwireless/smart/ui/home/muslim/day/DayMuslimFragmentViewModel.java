package com.qcwireless.smart.ui.home.muslim.day;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.rsp.MuslimRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.bean.device.DeviceSetting;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.view.QMuslimBarChart;
import com.qcwireless.smart.ui.home.pressure.bean.PressureDetailBean;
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
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001*B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0014R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00120\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00060\"8F¢\u0006\u0006\u001a\u0004\b&\u0010$R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8F¢\u0006\u0006\u001a\u0004\b(\u0010$¨\u0006+"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "pressureRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "syncTodayData", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "syncTodayDataOnly", "()V", "queryLastData", "queryPressureByDate", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/MuslimRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragmentViewModel$DayPressureUI;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "c", "_lastDate", "", "Lcom/qcwireless/smart/ui/home/pressure/bean/PressureDetailBean;", "d", "Ljava/util/List;", "getManualList", "()Ljava/util/List;", "manualList", "Lcom/qcwireless/smart/ui/base/bean/device/DeviceSetting;", "e", "_deviceSetting", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "getDeviceSetting", "deviceSetting", "DayPressureUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DayMuslimFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final MuslimRepository pressureRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final List manualList;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _deviceSetting;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ*\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragmentViewModel$DayPressureUI;", "", "", "today", "", "Lcom/qcwireless/smart/ui/base/view/QMuslimBarChart$MuslimDataBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(ZLjava/util/List;)V", "component1", "()Z", "component2", "()Ljava/util/List;", "copy", "(ZLjava/util/List;)Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragmentViewModel$DayPressureUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getToday", "b", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DayPressureUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean today;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List data;

        public DayPressureUI(boolean z, @NotNull List<? extends QMuslimBarChart.MuslimDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.today = z;
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DayPressureUI copy$default(DayPressureUI dayPressureUI, boolean z, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                z = dayPressureUI.today;
            }
            if ((i & 2) != 0) {
                list = dayPressureUI.data;
            }
            return dayPressureUI.copy(z, list);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getToday() {
            return this.today;
        }

        @NotNull
        public final List<QMuslimBarChart.MuslimDataBean> component2() {
            return this.data;
        }

        @NotNull
        public final DayPressureUI copy(boolean today, @NotNull List<? extends QMuslimBarChart.MuslimDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new DayPressureUI(today, data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayPressureUI)) {
                return false;
            }
            DayPressureUI dayPressureUI = (DayPressureUI) other;
            return this.today == dayPressureUI.today && Intrinsics.areEqual(this.data, dayPressureUI.data);
        }

        @NotNull
        public final List<QMuslimBarChart.MuslimDataBean> getData() {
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
            return "DayPressureUI(today=" + this.today + ", data=" + this.data + ")";
        }
    }

    public DayMuslimFragmentViewModel(@NotNull MuslimRepository pressureRepository) {
        Intrinsics.checkNotNullParameter(pressureRepository, "pressureRepository");
        this.pressureRepository = pressureRepository;
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this.manualList = new ArrayList();
        this._deviceSetting = new MutableLiveData();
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
    public final List<PressureDetailBean> getManualList() {
        return this.manualList;
    }

    @NotNull
    public final LiveData<DayPressureUI> getUiState() {
        return this._uiState;
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void queryPressureByDate(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgFix(this, new Function1<DayMuslimFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragmentViewModel.queryPressureByDate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayMuslimFragmentViewModel dayMuslimFragmentViewModel) {
                invoke2(dayMuslimFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DayMuslimFragmentViewModel ktxRunOnBgFix) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgFix, "$this$ktxRunOnBgFix");
                List<QMuslimBarChart.MuslimDataBean> listQueryPressureByDateDetailResp = ktxRunOnBgFix.pressureRepository.queryPressureByDateDetailResp(date);
                if (date.isToday()) {
                    ktxRunOnBgFix._uiState.postValue(new DayPressureUI(true, listQueryPressureByDateDetailResp));
                } else {
                    ktxRunOnBgFix._uiState.postValue(new DayPressureUI(false, listQueryPressureByDateDetailResp));
                }
            }
        });
    }

    public final void syncTodayData(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        if (date.isToday()) {
            this.pressureRepository.syncTodayMuslim(new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragmentViewModel.syncTodayData.1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull MuslimRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    DayMuslimFragmentViewModel.this.queryPressureByDate(date);
                    EventBus.getDefault().post(new ManualRefreshEvent());
                }
            });
        }
    }

    public final void syncTodayDataOnly() {
        this.pressureRepository.syncTodayMuslim(new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragmentViewModel.syncTodayDataOnly.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull MuslimRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
            }
        });
    }
}
