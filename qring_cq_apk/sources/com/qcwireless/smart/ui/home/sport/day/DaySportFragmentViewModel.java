package com.qcwireless.smart.ui.home.sport.day;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.healthy.SportPlusRepository;
import com.qcwireless.smart.ui.home.sport.bean.SportDetail;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001+B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u000bR\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010!R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001f0%8F¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0%8F¢\u0006\u0006\u001a\u0004\b)\u0010'¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/day/DaySportFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "sportPlusRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;)V", "", "Lcom/qcwireless/smart/ui/home/sport/bean/SportDetail;", "sportDetailList", "", "calcSportTotal", "(Ljava/util/List;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "start", "daySportPlusDetail", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "queryLastData", "()V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/SportPlusRepository;", "", "b", "Ljava/util/List;", "getSportDetailList", "()Ljava/util/List;", "setSportDetailList", "Ljava/text/DecimalFormat;", "c", "Ljava/text/DecimalFormat;", "df", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/sport/day/DaySportFragmentViewModel$DaySportUI;", "d", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "e", "_lastDate", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getLastDate", "lastDate", "DaySportUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DaySportFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SportPlusRepository sportPlusRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List sportDetailList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DecimalFormat df;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b \u0010\n¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/day/DaySportFragmentViewModel$DaySportUI;", "", "", "sportTimes", "sportCounts", "sportCalorie", "days", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/qcwireless/smart/ui/home/sport/day/DaySportFragmentViewModel$DaySportUI;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSportTimes", "b", "getSportCounts", "c", "getSportCalorie", "d", "getDays", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DaySportUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String sportTimes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String sportCounts;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String sportCalorie;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String days;

        public DaySportUI(@NotNull String sportTimes, @NotNull String sportCounts, @NotNull String sportCalorie, @NotNull String days) {
            Intrinsics.checkNotNullParameter(sportTimes, "sportTimes");
            Intrinsics.checkNotNullParameter(sportCounts, "sportCounts");
            Intrinsics.checkNotNullParameter(sportCalorie, "sportCalorie");
            Intrinsics.checkNotNullParameter(days, "days");
            this.sportTimes = sportTimes;
            this.sportCounts = sportCounts;
            this.sportCalorie = sportCalorie;
            this.days = days;
        }

        public static /* synthetic */ DaySportUI copy$default(DaySportUI daySportUI, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = daySportUI.sportTimes;
            }
            if ((i & 2) != 0) {
                str2 = daySportUI.sportCounts;
            }
            if ((i & 4) != 0) {
                str3 = daySportUI.sportCalorie;
            }
            if ((i & 8) != 0) {
                str4 = daySportUI.days;
            }
            return daySportUI.copy(str, str2, str3, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSportTimes() {
            return this.sportTimes;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getSportCounts() {
            return this.sportCounts;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSportCalorie() {
            return this.sportCalorie;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getDays() {
            return this.days;
        }

        @NotNull
        public final DaySportUI copy(@NotNull String sportTimes, @NotNull String sportCounts, @NotNull String sportCalorie, @NotNull String days) {
            Intrinsics.checkNotNullParameter(sportTimes, "sportTimes");
            Intrinsics.checkNotNullParameter(sportCounts, "sportCounts");
            Intrinsics.checkNotNullParameter(sportCalorie, "sportCalorie");
            Intrinsics.checkNotNullParameter(days, "days");
            return new DaySportUI(sportTimes, sportCounts, sportCalorie, days);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DaySportUI)) {
                return false;
            }
            DaySportUI daySportUI = (DaySportUI) other;
            return Intrinsics.areEqual(this.sportTimes, daySportUI.sportTimes) && Intrinsics.areEqual(this.sportCounts, daySportUI.sportCounts) && Intrinsics.areEqual(this.sportCalorie, daySportUI.sportCalorie) && Intrinsics.areEqual(this.days, daySportUI.days);
        }

        @NotNull
        public final String getDays() {
            return this.days;
        }

        @NotNull
        public final String getSportCalorie() {
            return this.sportCalorie;
        }

        @NotNull
        public final String getSportCounts() {
            return this.sportCounts;
        }

        @NotNull
        public final String getSportTimes() {
            return this.sportTimes;
        }

        public int hashCode() {
            return (((((this.sportTimes.hashCode() * 31) + this.sportCounts.hashCode()) * 31) + this.sportCalorie.hashCode()) * 31) + this.days.hashCode();
        }

        @NotNull
        public String toString() {
            return "DaySportUI(sportTimes=" + this.sportTimes + ", sportCounts=" + this.sportCounts + ", sportCalorie=" + this.sportCalorie + ", days=" + this.days + ")";
        }
    }

    public DaySportFragmentViewModel(@NotNull SportPlusRepository sportPlusRepository) {
        Intrinsics.checkNotNullParameter(sportPlusRepository, "sportPlusRepository");
        this.sportPlusRepository = sportPlusRepository;
        this.sportDetailList = new ArrayList();
        this.df = new DecimalFormat("0");
        this._uiState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void calcSportTotal(List<SportDetail> sportDetailList) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int duration = 0;
        int calorie = 0;
        for (SportDetail sportDetail : sportDetailList) {
            duration += sportDetail.getDuration();
            calorie += ((int) sportDetail.getCalorie()) / 1000;
            String y_m_d = new DateUtil(sportDetail.getStartTime(), true).getY_M_D();
            Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
            linkedHashMap.put(y_m_d, 1);
        }
        this.df.setRoundingMode(RoundingMode.DOWN);
        MutableLiveData mutableLiveData = this._uiState;
        String strMinsToHHmmdd = DateUtil.minsToHHmmdd(duration);
        Intrinsics.checkNotNullExpressionValue(strMinsToHHmmdd, "minsToHHmmdd(...)");
        String strValueOf = String.valueOf(sportDetailList.size());
        String str = this.df.format(Integer.valueOf(calorie));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableLiveData.postValue(new DaySportUI(strMinsToHHmmdd, strValueOf, str, String.valueOf(linkedHashMap.keySet().size())));
    }

    public final void daySportPlusDetail(@NotNull final DateUtil start) {
        Intrinsics.checkNotNullParameter(start, "start");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DaySportFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.day.DaySportFragmentViewModel.daySportPlusDetail.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySportFragmentViewModel daySportFragmentViewModel) {
                invoke2(daySportFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DaySportFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                SportPlusRepository sportPlusRepository = ktxRunOnBgSingle.sportPlusRepository;
                DateUtil dateUtil = start;
                List<SportDetail> listQuerySportPlus = sportPlusRepository.querySportPlus(dateUtil, dateUtil);
                if (listQuerySportPlus.isEmpty()) {
                    ktxRunOnBgSingle.getSportDetailList().clear();
                    ktxRunOnBgSingle._uiState.postValue(new DaySportUI("00:00:00", "0", "0", "0"));
                } else {
                    ktxRunOnBgSingle.getSportDetailList().clear();
                    ktxRunOnBgSingle.getSportDetailList().addAll(listQuerySportPlus);
                    ktxRunOnBgSingle.calcSportTotal(listQuerySportPlus);
                }
            }
        });
    }

    @NotNull
    public final LiveData<DateUtil> getLastDate() {
        return this._lastDate;
    }

    @NotNull
    public final List<SportDetail> getSportDetailList() {
        return this.sportDetailList;
    }

    @NotNull
    public final LiveData<DaySportUI> getUiState() {
        return this._uiState;
    }

    public final void queryLastData() {
        this._lastDate.postValue(new DateUtil());
    }

    public final void setSportDetailList(@NotNull List<SportDetail> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.sportDetailList = list;
    }
}
