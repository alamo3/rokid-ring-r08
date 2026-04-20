package com.qcwireless.smart.ui.home.step.month;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.healthy.StepHistoryRepository;
import com.qcwireless.smart.ui.base.view.QStepMonthHistoryBarChart;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepHistoryRepository;", "stepHistoryRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/StepHistoryRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "end", "", "queryHistoryStepsByDate", "(Lcom/oudmon/qc_utils/date/DateUtil;Lcom/oudmon/qc_utils/date/DateUtil;)V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepHistoryRepository;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragmentViewModel$MonthStepUI;", "b", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "MonthStepUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MonthStepFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StepHistoryRepository stepHistoryRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragmentViewModel$MonthStepUI;", "", "", "Lcom/qcwireless/smart/ui/base/view/QStepMonthHistoryBarChart$StepDataBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragmentViewModel$MonthStepUI;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MonthStepUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List data;

        public MonthStepUI(@NotNull List<? extends QStepMonthHistoryBarChart.StepDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MonthStepUI copy$default(MonthStepUI monthStepUI, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = monthStepUI.data;
            }
            return monthStepUI.copy(list);
        }

        @NotNull
        public final List<QStepMonthHistoryBarChart.StepDataBean> component1() {
            return this.data;
        }

        @NotNull
        public final MonthStepUI copy(@NotNull List<? extends QStepMonthHistoryBarChart.StepDataBean> data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new MonthStepUI(data);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MonthStepUI) && Intrinsics.areEqual(this.data, ((MonthStepUI) other).data);
        }

        @NotNull
        public final List<QStepMonthHistoryBarChart.StepDataBean> getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "MonthStepUI(data=" + this.data + ")";
        }
    }

    public MonthStepFragmentViewModel(@NotNull StepHistoryRepository stepHistoryRepository) {
        Intrinsics.checkNotNullParameter(stepHistoryRepository, "stepHistoryRepository");
        this.stepHistoryRepository = stepHistoryRepository;
        this._uiState = new MutableLiveData();
    }

    @NotNull
    public final LiveData<MonthStepUI> getUiState() {
        return this._uiState;
    }

    public final void queryHistoryStepsByDate(@NotNull final DateUtil start, @NotNull final DateUtil end) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<MonthStepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.step.month.MonthStepFragmentViewModel.queryHistoryStepsByDate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthStepFragmentViewModel monthStepFragmentViewModel) {
                invoke2(monthStepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull MonthStepFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiState.postValue(new MonthStepUI(ktxRunOnBgSingle.stepHistoryRepository.queryMonthHistoryStepByDate(start, end)));
            }
        });
    }
}
