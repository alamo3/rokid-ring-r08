package com.qcwireless.smart.ui.home.sleep.month;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.SleepDetail;
import com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.view.QSleepMonthBarView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00158F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "sleepDetailRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "", "showDaySleepView", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "start", "queryWeekSleepHistory", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/qcwireless/smart/ui/base/view/QSleepMonthBarView$SleepDataBean;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MonthSleepFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SleepDetailRepository sleepDetailRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    public MonthSleepFragmentViewModel(@NotNull SleepDetailRepository sleepDetailRepository) {
        Intrinsics.checkNotNullParameter(sleepDetailRepository, "sleepDetailRepository");
        this.sleepDetailRepository = sleepDetailRepository;
        this._uiState = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDaySleepView(final DateUtil dateUtil) {
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MonthSleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragmentViewModel.showDaySleepView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthSleepFragmentViewModel monthSleepFragmentViewModel) {
                invoke2(monthSleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MonthSleepFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SleepDetailRepository sleepDetailRepository = ktxRunOnBgSingle.sleepDetailRepository;
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate = sleepDetailRepository.querySleepByDate(y_m_d);
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                dateUtil2.addDay(-1);
                SleepDetailRepository sleepDetailRepository2 = ktxRunOnBgSingle.sleepDetailRepository;
                String y_m_d2 = dateUtil2.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate2 = sleepDetailRepository2.querySleepByDate(y_m_d2);
                if (sleepDetailQuerySleepByDate2 == null) {
                    sleepDetailQuerySleepByDate2 = new SleepDetail(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), "", 900, "", "", false, new DateUtil().getUnixTimestamp());
                }
                if (sleepDetailQuerySleepByDate != null) {
                    ktxRunOnBgSingle.sleepDetailRepository.calcSleepViewData(sleepDetailQuerySleepByDate, sleepDetailQuerySleepByDate2);
                }
            }
        });
    }

    @NotNull
    public final LiveData<List<QSleepMonthBarView.SleepDataBean>> getUiState() {
        return this._uiState;
    }

    public final void queryWeekSleepHistory(@NotNull final DateUtil start) {
        Intrinsics.checkNotNullParameter(start, "start");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MonthSleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragmentViewModel.queryWeekSleepHistory.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthSleepFragmentViewModel monthSleepFragmentViewModel) {
                invoke2(monthSleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MonthSleepFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                if (!UserConfig.INSTANCE.getInstance().getNewSleepProtocol()) {
                    DateUtil dateUtil = new DateUtil(start.getUnixTimestamp(), true);
                    int daysOfMonth = DateUtil.getDaysOfMonth(dateUtil.toDate());
                    for (int i = 0; i < daysOfMonth; i++) {
                        SleepDetailRepository sleepDetailRepository = ktxRunOnBgSingle.sleepDetailRepository;
                        String y_m_d = dateUtil.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                        SleepDetail sleepDetailQuerySleepByDate = sleepDetailRepository.querySleepByDate(y_m_d);
                        SleepDetailRepository sleepDetailRepository2 = ktxRunOnBgSingle.sleepDetailRepository;
                        String y_m_d2 = dateUtil.getY_M_D();
                        Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                        SleepTotalHistory sleepTotalHistoryQuerySleepTotalByDate = sleepDetailRepository2.querySleepTotalByDate(y_m_d2);
                        if (sleepDetailQuerySleepByDate != null && sleepTotalHistoryQuerySleepTotalByDate == null) {
                            ktxRunOnBgSingle.showDaySleepView(dateUtil);
                        }
                        dateUtil.addDay(1);
                    }
                }
                ktxRunOnBgSingle._uiState.postValue(ktxRunOnBgSingle.sleepDetailRepository.querySleepMonth(start));
            }
        });
    }
}
