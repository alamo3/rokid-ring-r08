package com.qcwireless.smart.ui.home.step.day;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.firebase.messaging.Constants;
import com.oudmon.ble.base.communication.rsp.ReadDetailSportDataRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.device.DeviceSettingRepository;
import com.qcwireless.smart.ui.base.repository.entity.StepDetail;
import com.qcwireless.smart.ui.base.repository.entity.StepTotal;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.healthy.StepDetailRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.view.StepDataBean;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001b0)8F¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\f0)8F¢\u0006\u0006\u001a\u0004\b-\u0010+¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "stepDetailRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;)V", "", "date", "", "syncStepDetailAgain", "(Ljava/lang/String;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "", "click", "queryTagData", "(Lcom/oudmon/qc_utils/date/DateUtil;I)V", "queryStepDetailByDate", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/StepDetailRepository;", "", "Lcom/qcwireless/smart/ui/home/step/bean/WeekDayTag;", "b", "Ljava/util/List;", "getWeekTagList", "()Ljava/util/List;", "weekTagList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel$DayStepUI;", "c", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "", "d", "Z", "again", "e", "_tagState", "", "f", "[Ljava/lang/String;", "weeks", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getTagState", "tagState", "DayStepUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DayStepFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final StepDetailRepository stepDetailRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List weekTagList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean again;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _tagState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public String[] weeks;

    public DayStepFragmentViewModel(@NotNull StepDetailRepository stepDetailRepository) {
        Intrinsics.checkNotNullParameter(stepDetailRepository, "stepDetailRepository");
        this.stepDetailRepository = stepDetailRepository;
        this.weekTagList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._tagState = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncStepDetailAgain(final String date) {
        this.stepDetailRepository.syncTodayStepDetail(0, new BaseDeviceResult<ReadDetailSportDataRsp>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel.syncStepDetailAgain.1
            @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
            public void result(int errorCode, @NotNull ReadDetailSportDataRsp t) {
                Intrinsics.checkNotNullParameter(t, "t");
                DayStepFragmentViewModel.this.queryStepDetailByDate(date);
            }
        });
    }

    @NotNull
    public final LiveData<Integer> getTagState() {
        return this._tagState;
    }

    @NotNull
    public final LiveData<DayStepUI> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final List<WeekDayTag> getWeekTagList() {
        return this.weekTagList;
    }

    public final void queryStepDetailByDate(@NotNull final String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DayStepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel.queryStepDetailByDate.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayStepFragmentViewModel dayStepFragmentViewModel) {
                invoke2(dayStepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DayStepFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                List<StepDataBean> listQueryStepDetail = ktxRunOnBgSingle.stepDetailRepository.queryStepDetail(date);
                StepTotal stepTotalQueryStepTotal = ktxRunOnBgSingle.stepDetailRepository.queryStepTotal(date);
                int steps = 0;
                int distance = 0;
                int carolie = 0;
                for (StepDataBean stepDataBean : listQueryStepDetail) {
                    steps += stepDataBean.getSteps();
                    distance += stepDataBean.getDistance();
                    carolie += stepDataBean.getCalorie();
                }
                if (stepTotalQueryStepTotal != null && steps != stepTotalQueryStepTotal.getStep() && !ktxRunOnBgSingle.again) {
                    ktxRunOnBgSingle.again = true;
                    ktxRunOnBgSingle.syncStepDetailAgain(date);
                }
                if (stepTotalQueryStepTotal != null && stepTotalQueryStepTotal.getCarolie() > 0 && stepTotalQueryStepTotal.getStep() != steps) {
                    stepTotalQueryStepTotal.setStep(steps);
                    stepTotalQueryStepTotal.setDistance(distance);
                    stepTotalQueryStepTotal.setCarolie(carolie);
                    ktxRunOnBgSingle.stepDetailRepository.saveTotalDate(stepTotalQueryStepTotal);
                    StepDetail stepDetailQueryStepDetailError = ktxRunOnBgSingle.stepDetailRepository.queryStepDetailError(date);
                    if (stepDetailQueryStepDetailError != null && !StringsKt.equals(stepDetailQueryStepDetailError.getDateStr(), new DateUtil().getY_M_D(), true)) {
                        ktxRunOnBgSingle.stepDetailRepository.deleteStepDetailError(stepDetailQueryStepDetailError);
                    }
                    DeviceSettingRepository.INSTANCE.getGetInstance().saveSyncHistoryDataInfo(0L);
                }
                if (stepTotalQueryStepTotal != null && stepTotalQueryStepTotal.getCarolie() != carolie && stepTotalQueryStepTotal.getCarolie() > carolie) {
                    carolie = stepTotalQueryStepTotal.getCarolie();
                }
                ktxRunOnBgSingle._uiState.postValue(new DayStepUI(listQueryStepDetail, String.valueOf(steps), String.valueOf(distance), String.valueOf(carolie)));
            }
        });
    }

    public final void queryTagData(@NotNull final DateUtil date, final int click) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<DayStepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.step.day.DayStepFragmentViewModel.queryTagData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayStepFragmentViewModel dayStepFragmentViewModel) {
                invoke2(dayStepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DayStepFragmentViewModel ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ktxRunOnBgSingleAnother.weeks = new String[]{GlobalKt.getString(R.string.qc_text_6202), GlobalKt.getString(R.string.qc_text_6203), GlobalKt.getString(R.string.qc_text_6204), GlobalKt.getString(R.string.qc_text_6205), GlobalKt.getString(R.string.qc_text_6206), GlobalKt.getString(R.string.qc_text_6207), GlobalKt.getString(R.string.qc_text_6208)};
                TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                if (targetEntityQueryTarget == null) {
                    targetEntityQueryTarget = TargetEntity.INSTANCE.getDeFault();
                }
                ktxRunOnBgSingleAnother.getWeekTagList().clear();
                DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
                int i = 0;
                while (i < 7) {
                    DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(date);
                    dateUtilFirstDayOfWeekRing.addDay(i);
                    WeekDayTag weekDayTag = new WeekDayTag();
                    weekDayTag.setTag(new DateUtil().fetchToDay(dateUtilFirstDayOfWeekRing.getDay()));
                    String[] strArr = ktxRunOnBgSingleAnother.weeks;
                    if (strArr == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("weeks");
                        strArr = null;
                    }
                    weekDayTag.setWeekStr(strArr[i]);
                    weekDayTag.setCheck(i == click);
                    StepDetailRepository stepDetailRepository = ktxRunOnBgSingleAnother.stepDetailRepository;
                    String y_m_d = dateUtilFirstDayOfWeekRing.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    StepTotal stepTotalQueryStepTotal = stepDetailRepository.queryStepTotal(y_m_d);
                    weekDayTag.setDateUtil(new DateUtil(dateUtilFirstDayOfWeekRing.getZeroTime(), true));
                    if (stepTotalQueryStepTotal != null) {
                        weekDayTag.setStep(stepTotalQueryStepTotal.getStep());
                        weekDayTag.setTargetStep(targetEntityQueryTarget.getGoalSteps());
                        weekDayTag.setStand(stepTotalQueryStepTotal.getDistance());
                        float f = 1000;
                        weekDayTag.setTargetStand((int) (targetEntityQueryTarget.getGoalDistance() * f));
                        if (stepTotalQueryStepTotal.getCarolie() >= 1000) {
                            weekDayTag.setActivity(stepTotalQueryStepTotal.getCarolie());
                        } else {
                            weekDayTag.setActivity(0);
                        }
                        weekDayTag.setTargetActivity((int) (targetEntityQueryTarget.getGoalCalorie() * f));
                    } else {
                        weekDayTag.setStep(0);
                        weekDayTag.setTargetStep(10000);
                        weekDayTag.setStand(0);
                        weekDayTag.setTargetStand(200);
                        weekDayTag.setActivity(0);
                        weekDayTag.setTargetActivity(1000);
                    }
                    ktxRunOnBgSingleAnother.getWeekTagList().add(weekDayTag);
                    i++;
                }
                ktxRunOnBgSingleAnother._tagState.postValue(1);
            }
        });
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ>\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u000e¨\u0006%"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel$DayStepUI;", "", "", "Lcom/qcwireless/smart/ui/base/view/StepDataBean;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "", "stepTotal", "distanceTotal", "calorieTotal", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/home/step/day/DayStepFragmentViewModel$DayStepUI;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getData", "b", "Ljava/lang/String;", "getStepTotal", "c", "getDistanceTotal", "d", "getCalorieTotal", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DayStepUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List data;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String stepTotal;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String distanceTotal;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String calorieTotal;

        public DayStepUI(@NotNull List<? extends StepDataBean> data, @NotNull String stepTotal, @NotNull String distanceTotal, @NotNull String calorieTotal) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(stepTotal, "stepTotal");
            Intrinsics.checkNotNullParameter(distanceTotal, "distanceTotal");
            Intrinsics.checkNotNullParameter(calorieTotal, "calorieTotal");
            this.data = data;
            this.stepTotal = stepTotal;
            this.distanceTotal = distanceTotal;
            this.calorieTotal = calorieTotal;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DayStepUI copy$default(DayStepUI dayStepUI, List list, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                list = dayStepUI.data;
            }
            if ((i & 2) != 0) {
                str = dayStepUI.stepTotal;
            }
            if ((i & 4) != 0) {
                str2 = dayStepUI.distanceTotal;
            }
            if ((i & 8) != 0) {
                str3 = dayStepUI.calorieTotal;
            }
            return dayStepUI.copy(list, str, str2, str3);
        }

        @NotNull
        public final List<StepDataBean> component1() {
            return this.data;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getStepTotal() {
            return this.stepTotal;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDistanceTotal() {
            return this.distanceTotal;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCalorieTotal() {
            return this.calorieTotal;
        }

        @NotNull
        public final DayStepUI copy(@NotNull List<? extends StepDataBean> data, @NotNull String stepTotal, @NotNull String distanceTotal, @NotNull String calorieTotal) {
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(stepTotal, "stepTotal");
            Intrinsics.checkNotNullParameter(distanceTotal, "distanceTotal");
            Intrinsics.checkNotNullParameter(calorieTotal, "calorieTotal");
            return new DayStepUI(data, stepTotal, distanceTotal, calorieTotal);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayStepUI)) {
                return false;
            }
            DayStepUI dayStepUI = (DayStepUI) other;
            return Intrinsics.areEqual(this.data, dayStepUI.data) && Intrinsics.areEqual(this.stepTotal, dayStepUI.stepTotal) && Intrinsics.areEqual(this.distanceTotal, dayStepUI.distanceTotal) && Intrinsics.areEqual(this.calorieTotal, dayStepUI.calorieTotal);
        }

        @NotNull
        public final String getCalorieTotal() {
            return this.calorieTotal;
        }

        @NotNull
        public final List<StepDataBean> getData() {
            return this.data;
        }

        @NotNull
        public final String getDistanceTotal() {
            return this.distanceTotal;
        }

        @NotNull
        public final String getStepTotal() {
            return this.stepTotal;
        }

        public int hashCode() {
            return (((((this.data.hashCode() * 31) + this.stepTotal.hashCode()) * 31) + this.distanceTotal.hashCode()) * 31) + this.calorieTotal.hashCode();
        }

        @NotNull
        public String toString() {
            return "DayStepUI(data=" + this.data + ", stepTotal=" + this.stepTotal + ", distanceTotal=" + this.distanceTotal + ", calorieTotal=" + this.calorieTotal + ")";
        }

        public /* synthetic */ DayStepUI(List list, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(list, (i & 2) != 0 ? "0" : str, (i & 4) != 0 ? "0" : str2, str3);
        }
    }
}
