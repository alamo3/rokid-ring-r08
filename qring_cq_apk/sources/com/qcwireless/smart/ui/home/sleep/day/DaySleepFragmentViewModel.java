package com.qcwireless.smart.ui.home.sleep.day;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.ui.base.BaseViewModel;
import com.qcwireless.smart.ui.base.repository.entity.SleepDetail;
import com.qcwireless.smart.ui.base.repository.entity.SleepTotalHistory;
import com.qcwireless.smart.ui.base.repository.entity.TargetEntity;
import com.qcwireless.smart.ui.base.repository.healthy.BloodOxygenRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HRVRepository;
import com.qcwireless.smart.ui.base.repository.healthy.HeartRateDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.SleepDetailRepository;
import com.qcwireless.smart.ui.base.repository.healthy.TemperatureRepository;
import com.qcwireless.smart.ui.base.repository.mine.UserProfileRepository;
import com.qcwireless.smart.ui.base.view.QBloodOxygenLineChartView;
import com.qcwireless.smart.ui.base.view.QHeartLineChartView;
import com.qcwireless.smart.ui.base.view.QHeartSleepDetailLineChartView;
import com.qcwireless.smart.ui.base.view.QHrvLineChartView;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import com.qcwireless.smart.ui.base.view.QSleepBloodOxygenLineChartHomeView;
import com.qcwireless.smart.ui.base.view.QTemperatureLineChartView;
import com.qcwireless.smart.ui.base.view.RingSleepHrvChartHomeView;
import com.qcwireless.smart.ui.base.view.RingSleepTemperatureLineChartView;
import com.qcwireless.smart.ui.home.sleep.bean.SleepLunchBean;
import com.qcwireless.smart.ui.home.sleep.bean.SleepTargetBean;
import com.qcwireless.smart.ui.home.sleep.bean.SleepViewBean;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import java.util.ArrayList;
import java.util.Iterator;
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
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0002KLB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\nJ\u001d\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020#0\u001c8\u0006¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010!R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020(0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020,0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010*R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00060'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010*R\u001a\u00103\u001a\b\u0012\u0004\u0012\u0002010'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010*R\u001c\u00108\u001a\b\u0012\u0004\u0012\u000205048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000e0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010*R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000e0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010*R\u0017\u0010@\u001a\b\u0012\u0004\u0012\u00020(0=8F¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020,0=8F¢\u0006\u0006\u001a\u0004\bA\u0010?R\u0017\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060=8F¢\u0006\u0006\u001a\u0004\bC\u0010?R\u0017\u0010F\u001a\b\u0012\u0004\u0012\u0002010=8F¢\u0006\u0006\u001a\u0004\bE\u0010?R\u0017\u0010H\u001a\b\u0012\u0004\u0012\u00020\u000e0=8F¢\u0006\u0006\u001a\u0004\bG\u0010?R\u0017\u0010J\u001a\b\u0012\u0004\u0012\u00020\u000e0=8F¢\u0006\u0006\u001a\u0004\bI\u0010?¨\u0006M"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel;", "Lcom/qcwireless/smart/ui/base/BaseViewModel;", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "sleepDetailRepository", "<init>", "(Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;)V", "Lcom/oudmon/qc_utils/date/DateUtil;", "dateUtil", "", "showDaySleepLunch", "(Lcom/oudmon/qc_utils/date/DateUtil;)V", "showDaySleepView", "date", "sleepTarget", "", "click", "queryTagData", "(Lcom/oudmon/qc_utils/date/DateUtil;I)V", "dateStr", "", "startTime", "endTime", "queryOtherSleepData", "(Lcom/oudmon/qc_utils/date/DateUtil;JJ)V", "queryLastData", "()V", "a", "Lcom/qcwireless/smart/ui/base/repository/healthy/SleepDetailRepository;", "", "Lcom/qcwireless/smart/ui/home/step/bean/WeekDayTag;", "b", "Ljava/util/List;", "getWeekTagList", "()Ljava/util/List;", "weekTagList", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepTargetBean;", "c", "getWeekSleepList", "weekSleepList", "Landroidx/lifecycle/MutableLiveData;", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepViewBean;", "d", "Landroidx/lifecycle/MutableLiveData;", "_uiState", "Lcom/qcwireless/smart/ui/home/sleep/bean/SleepLunchBean;", "e", "_uiLunchState", "f", "_lastDate", "Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel$DayStepUI;", "g", "_uiOtherDataDetail", "", "", "h", "[Ljava/lang/String;", "weeks", "i", "_tagState", "j", "_targetState", "Landroidx/lifecycle/LiveData;", "getUiState", "()Landroidx/lifecycle/LiveData;", "uiState", "getUiLunchState", "uiLunchState", "getLastDate", "lastDate", "getUiOtherDataDetail", "uiOtherDataDetail", "getTagState", "tagState", "getTargetState", "targetState", "DaySleepLunch", "DayStepUI", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class DaySleepFragmentViewModel extends BaseViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SleepDetailRepository sleepDetailRepository;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final List weekTagList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List weekSleepList;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final MutableLiveData _uiState;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final MutableLiveData _uiLunchState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MutableLiveData _lastDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final MutableLiveData _uiOtherDataDetail;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public String[] weeks;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final MutableLiveData _tagState;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final MutableLiveData _targetState;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel$DaySleepLunch;", "", "", "lunchStart", "lunchEnd", "<init>", "(JJ)V", "component1", "()J", "component2", "copy", "(JJ)Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel$DaySleepLunch;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getLunchStart", "setLunchStart", "(J)V", "b", "getLunchEnd", "setLunchEnd", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DaySleepLunch {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long lunchStart;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long lunchEnd;

        public DaySleepLunch(long j, long j2) {
            this.lunchStart = j;
            this.lunchEnd = j2;
        }

        public static /* synthetic */ DaySleepLunch copy$default(DaySleepLunch daySleepLunch, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = daySleepLunch.lunchStart;
            }
            if ((i & 2) != 0) {
                j2 = daySleepLunch.lunchEnd;
            }
            return daySleepLunch.copy(j, j2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getLunchStart() {
            return this.lunchStart;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getLunchEnd() {
            return this.lunchEnd;
        }

        @NotNull
        public final DaySleepLunch copy(long lunchStart, long lunchEnd) {
            return new DaySleepLunch(lunchStart, lunchEnd);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DaySleepLunch)) {
                return false;
            }
            DaySleepLunch daySleepLunch = (DaySleepLunch) other;
            return this.lunchStart == daySleepLunch.lunchStart && this.lunchEnd == daySleepLunch.lunchEnd;
        }

        public final long getLunchEnd() {
            return this.lunchEnd;
        }

        public final long getLunchStart() {
            return this.lunchStart;
        }

        public int hashCode() {
            return (Long.hashCode(this.lunchStart) * 31) + Long.hashCode(this.lunchEnd);
        }

        public final void setLunchEnd(long j) {
            this.lunchEnd = j;
        }

        public final void setLunchStart(long j) {
            this.lunchStart = j;
        }

        @NotNull
        public String toString() {
            return "DaySleepLunch(lunchStart=" + this.lunchStart + ", lunchEnd=" + this.lunchEnd + ")";
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b7\b\u0086\b\u0018\u00002\u00020\u0001B\u008f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010!J\u0010\u0010#\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b#\u0010!J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010!J\u0010\u0010%\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010!J\u0016\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\rHÆ\u0003¢\u0006\u0004\b(\u0010'J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\rHÆ\u0003¢\u0006\u0004\b)\u0010'J\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00140\rHÆ\u0003¢\u0006\u0004\b*\u0010'J\u0010\u0010+\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b-\u0010,J´\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u0016HÆ\u0001¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b0\u0010\u001fJ\u0010\u00101\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b1\u0010!J\u001a\u00104\u001a\u0002032\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b4\u00105R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u0010\u001c\"\u0004\b9\u0010:R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u00107\u001a\u0004\b<\u0010\u001c\"\u0004\b=\u0010:R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010\u001f\"\u0004\bA\u0010BR\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010!\"\u0004\bF\u0010GR\"\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010D\u001a\u0004\bI\u0010!\"\u0004\bJ\u0010GR\"\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010D\u001a\u0004\bL\u0010!\"\u0004\bM\u0010GR\"\u0010\u000b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010D\u001a\u0004\bO\u0010!\"\u0004\bP\u0010GR\"\u0010\f\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010D\u001a\u0004\bR\u0010!\"\u0004\bS\u0010GR(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010'\"\u0004\bW\u0010XR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010U\u001a\u0004\bZ\u0010'\"\u0004\b[\u0010XR(\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010U\u001a\u0004\b]\u0010'\"\u0004\b^\u0010XR(\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010U\u001a\u0004\b`\u0010'\"\u0004\ba\u0010XR\"\u0010\u0017\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010,\"\u0004\be\u0010fR\"\u0010\u0018\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010c\u001a\u0004\bh\u0010,\"\u0004\bi\u0010f¨\u0006j"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel$DayStepUI;", "", "", "startSleep", "endSleep", "", "dateStr", "", "heart", "spo2", "hrv", "bedTime", "hasSleep", "", "Lcom/qcwireless/smart/ui/base/view/QHeartSleepDetailLineChartView$HeartDataBean;", "sleepHeart", "Lcom/qcwireless/smart/ui/base/view/QSleepBloodOxygenLineChartHomeView$DataBean;", "boList", "Lcom/qcwireless/smart/ui/base/view/RingSleepHrvChartHomeView$BpDataBean;", "hrvList", "Lcom/qcwireless/smart/ui/base/view/RingSleepTemperatureLineChartView$TemperatureDataBean;", "tempList", "", "tempMin", "tempMax", "<init>", "(JJLjava/lang/String;IIIIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;FF)V", "component1", "()J", "component2", "component3", "()Ljava/lang/String;", "component4", "()I", "component5", "component6", "component7", "component8", "component9", "()Ljava/util/List;", "component10", "component11", "component12", "component13", "()F", "component14", "copy", "(JJLjava/lang/String;IIIIILjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;FF)Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel$DayStepUI;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getStartSleep", "setStartSleep", "(J)V", "b", "getEndSleep", "setEndSleep", "c", "Ljava/lang/String;", "getDateStr", "setDateStr", "(Ljava/lang/String;)V", "d", "I", "getHeart", "setHeart", "(I)V", "e", "getSpo2", "setSpo2", "f", "getHrv", "setHrv", "g", "getBedTime", "setBedTime", "h", "getHasSleep", "setHasSleep", "i", "Ljava/util/List;", "getSleepHeart", "setSleepHeart", "(Ljava/util/List;)V", "j", "getBoList", "setBoList", "k", "getHrvList", "setHrvList", "l", "getTempList", "setTempList", "m", "F", "getTempMin", "setTempMin", "(F)V", "n", "getTempMax", "setTempMax", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class DayStepUI {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long startSleep;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long endSleep;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public String dateStr;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public int heart;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public int spo2;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public int hrv;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public int bedTime;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public int hasSleep;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public List sleepHeart;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public List boList;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public List hrvList;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        public List tempList;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        public float tempMin;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        public float tempMax;

        public DayStepUI(long j, long j2, @NotNull String dateStr, int i, int i2, int i3, int i4, int i5, @NotNull List<QHeartSleepDetailLineChartView.HeartDataBean> sleepHeart, @NotNull List<QSleepBloodOxygenLineChartHomeView.DataBean> boList, @NotNull List<RingSleepHrvChartHomeView.BpDataBean> hrvList, @NotNull List<RingSleepTemperatureLineChartView.TemperatureDataBean> tempList, float f, float f2) {
            Intrinsics.checkNotNullParameter(dateStr, "dateStr");
            Intrinsics.checkNotNullParameter(sleepHeart, "sleepHeart");
            Intrinsics.checkNotNullParameter(boList, "boList");
            Intrinsics.checkNotNullParameter(hrvList, "hrvList");
            Intrinsics.checkNotNullParameter(tempList, "tempList");
            this.startSleep = j;
            this.endSleep = j2;
            this.dateStr = dateStr;
            this.heart = i;
            this.spo2 = i2;
            this.hrv = i3;
            this.bedTime = i4;
            this.hasSleep = i5;
            this.sleepHeart = sleepHeart;
            this.boList = boList;
            this.hrvList = hrvList;
            this.tempList = tempList;
            this.tempMin = f;
            this.tempMax = f2;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getStartSleep() {
            return this.startSleep;
        }

        @NotNull
        public final List<QSleepBloodOxygenLineChartHomeView.DataBean> component10() {
            return this.boList;
        }

        @NotNull
        public final List<RingSleepHrvChartHomeView.BpDataBean> component11() {
            return this.hrvList;
        }

        @NotNull
        public final List<RingSleepTemperatureLineChartView.TemperatureDataBean> component12() {
            return this.tempList;
        }

        /* JADX INFO: renamed from: component13, reason: from getter */
        public final float getTempMin() {
            return this.tempMin;
        }

        /* JADX INFO: renamed from: component14, reason: from getter */
        public final float getTempMax() {
            return this.tempMax;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final long getEndSleep() {
            return this.endSleep;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getDateStr() {
            return this.dateStr;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeart() {
            return this.heart;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final int getSpo2() {
            return this.spo2;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getHrv() {
            return this.hrv;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getBedTime() {
            return this.bedTime;
        }

        /* JADX INFO: renamed from: component8, reason: from getter */
        public final int getHasSleep() {
            return this.hasSleep;
        }

        @NotNull
        public final List<QHeartSleepDetailLineChartView.HeartDataBean> component9() {
            return this.sleepHeart;
        }

        @NotNull
        public final DayStepUI copy(long startSleep, long endSleep, @NotNull String dateStr, int heart, int spo2, int hrv, int bedTime, int hasSleep, @NotNull List<QHeartSleepDetailLineChartView.HeartDataBean> sleepHeart, @NotNull List<QSleepBloodOxygenLineChartHomeView.DataBean> boList, @NotNull List<RingSleepHrvChartHomeView.BpDataBean> hrvList, @NotNull List<RingSleepTemperatureLineChartView.TemperatureDataBean> tempList, float tempMin, float tempMax) {
            Intrinsics.checkNotNullParameter(dateStr, "dateStr");
            Intrinsics.checkNotNullParameter(sleepHeart, "sleepHeart");
            Intrinsics.checkNotNullParameter(boList, "boList");
            Intrinsics.checkNotNullParameter(hrvList, "hrvList");
            Intrinsics.checkNotNullParameter(tempList, "tempList");
            return new DayStepUI(startSleep, endSleep, dateStr, heart, spo2, hrv, bedTime, hasSleep, sleepHeart, boList, hrvList, tempList, tempMin, tempMax);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DayStepUI)) {
                return false;
            }
            DayStepUI dayStepUI = (DayStepUI) other;
            return this.startSleep == dayStepUI.startSleep && this.endSleep == dayStepUI.endSleep && Intrinsics.areEqual(this.dateStr, dayStepUI.dateStr) && this.heart == dayStepUI.heart && this.spo2 == dayStepUI.spo2 && this.hrv == dayStepUI.hrv && this.bedTime == dayStepUI.bedTime && this.hasSleep == dayStepUI.hasSleep && Intrinsics.areEqual(this.sleepHeart, dayStepUI.sleepHeart) && Intrinsics.areEqual(this.boList, dayStepUI.boList) && Intrinsics.areEqual(this.hrvList, dayStepUI.hrvList) && Intrinsics.areEqual(this.tempList, dayStepUI.tempList) && Float.compare(this.tempMin, dayStepUI.tempMin) == 0 && Float.compare(this.tempMax, dayStepUI.tempMax) == 0;
        }

        public final int getBedTime() {
            return this.bedTime;
        }

        @NotNull
        public final List<QSleepBloodOxygenLineChartHomeView.DataBean> getBoList() {
            return this.boList;
        }

        @NotNull
        public final String getDateStr() {
            return this.dateStr;
        }

        public final long getEndSleep() {
            return this.endSleep;
        }

        public final int getHasSleep() {
            return this.hasSleep;
        }

        public final int getHeart() {
            return this.heart;
        }

        public final int getHrv() {
            return this.hrv;
        }

        @NotNull
        public final List<RingSleepHrvChartHomeView.BpDataBean> getHrvList() {
            return this.hrvList;
        }

        @NotNull
        public final List<QHeartSleepDetailLineChartView.HeartDataBean> getSleepHeart() {
            return this.sleepHeart;
        }

        public final int getSpo2() {
            return this.spo2;
        }

        public final long getStartSleep() {
            return this.startSleep;
        }

        @NotNull
        public final List<RingSleepTemperatureLineChartView.TemperatureDataBean> getTempList() {
            return this.tempList;
        }

        public final float getTempMax() {
            return this.tempMax;
        }

        public final float getTempMin() {
            return this.tempMin;
        }

        public int hashCode() {
            return (((((((((((((((((((((((((Long.hashCode(this.startSleep) * 31) + Long.hashCode(this.endSleep)) * 31) + this.dateStr.hashCode()) * 31) + Integer.hashCode(this.heart)) * 31) + Integer.hashCode(this.spo2)) * 31) + Integer.hashCode(this.hrv)) * 31) + Integer.hashCode(this.bedTime)) * 31) + Integer.hashCode(this.hasSleep)) * 31) + this.sleepHeart.hashCode()) * 31) + this.boList.hashCode()) * 31) + this.hrvList.hashCode()) * 31) + this.tempList.hashCode()) * 31) + Float.hashCode(this.tempMin)) * 31) + Float.hashCode(this.tempMax);
        }

        public final void setBedTime(int i) {
            this.bedTime = i;
        }

        public final void setBoList(@NotNull List<QSleepBloodOxygenLineChartHomeView.DataBean> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.boList = list;
        }

        public final void setDateStr(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.dateStr = str;
        }

        public final void setEndSleep(long j) {
            this.endSleep = j;
        }

        public final void setHasSleep(int i) {
            this.hasSleep = i;
        }

        public final void setHeart(int i) {
            this.heart = i;
        }

        public final void setHrv(int i) {
            this.hrv = i;
        }

        public final void setHrvList(@NotNull List<RingSleepHrvChartHomeView.BpDataBean> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.hrvList = list;
        }

        public final void setSleepHeart(@NotNull List<QHeartSleepDetailLineChartView.HeartDataBean> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.sleepHeart = list;
        }

        public final void setSpo2(int i) {
            this.spo2 = i;
        }

        public final void setStartSleep(long j) {
            this.startSleep = j;
        }

        public final void setTempList(@NotNull List<RingSleepTemperatureLineChartView.TemperatureDataBean> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.tempList = list;
        }

        public final void setTempMax(float f) {
            this.tempMax = f;
        }

        public final void setTempMin(float f) {
            this.tempMin = f;
        }

        @NotNull
        public String toString() {
            return "DayStepUI(startSleep=" + this.startSleep + ", endSleep=" + this.endSleep + ", dateStr=" + this.dateStr + ", heart=" + this.heart + ", spo2=" + this.spo2 + ", hrv=" + this.hrv + ", bedTime=" + this.bedTime + ", hasSleep=" + this.hasSleep + ", sleepHeart=" + this.sleepHeart + ", boList=" + this.boList + ", hrvList=" + this.hrvList + ", tempList=" + this.tempList + ", tempMin=" + this.tempMin + ", tempMax=" + this.tempMax + ")";
        }
    }

    /* JADX INFO: renamed from: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel$queryLastData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel$queryLastData$1", f = "DaySleepFragmentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return DaySleepFragmentViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DaySleepFragmentViewModel.this._lastDate.postValue(new DateUtil());
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    public DaySleepFragmentViewModel(@NotNull SleepDetailRepository sleepDetailRepository) {
        Intrinsics.checkNotNullParameter(sleepDetailRepository, "sleepDetailRepository");
        this.sleepDetailRepository = sleepDetailRepository;
        this.weekTagList = new ArrayList();
        this.weekSleepList = new ArrayList();
        this._uiState = new MutableLiveData();
        this._uiLunchState = new MutableLiveData();
        this._lastDate = new MutableLiveData();
        this._uiOtherDataDetail = new MutableLiveData();
        this._tagState = new MutableLiveData();
        this._targetState = new MutableLiveData();
    }

    @NotNull
    public final LiveData<DateUtil> getLastDate() {
        return this._lastDate;
    }

    @NotNull
    public final LiveData<Integer> getTagState() {
        return this._tagState;
    }

    @NotNull
    public final LiveData<Integer> getTargetState() {
        return this._targetState;
    }

    @NotNull
    public final LiveData<SleepLunchBean> getUiLunchState() {
        return this._uiLunchState;
    }

    @NotNull
    public final LiveData<DayStepUI> getUiOtherDataDetail() {
        return this._uiOtherDataDetail;
    }

    @NotNull
    public final LiveData<SleepViewBean> getUiState() {
        return this._uiState;
    }

    @NotNull
    public final List<SleepTargetBean> getWeekSleepList() {
        return this.weekSleepList;
    }

    @NotNull
    public final List<WeekDayTag> getWeekTagList() {
        return this.weekTagList;
    }

    public final void queryLastData() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.a, null, null, new AnonymousClass1(null), 3, null);
    }

    public final void queryOtherSleepData(@NotNull final DateUtil dateStr, final long startTime, final long endTime) {
        Intrinsics.checkNotNullParameter(dateStr, "dateStr");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DaySleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel.queryOtherSleepData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySleepFragmentViewModel daySleepFragmentViewModel) {
                invoke2(daySleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DaySleepFragmentViewModel ktxRunOnBgSingle) {
                int value;
                int i;
                ArrayList arrayList;
                int maxValue;
                int i2;
                int i3;
                ArrayList arrayList2;
                int value2;
                ArrayList arrayList3;
                DayStepUI dayStepUI;
                String str;
                Iterator it;
                Iterator it2;
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                long j = startTime;
                long j2 = endTime;
                String y_m_d = dateStr.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                String str2 = "getY_M_D(...)";
                DayStepUI dayStepUI2 = new DayStepUI(j, j2, y_m_d, 0, 0, 0, 0, (int) endTime, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), 0.0f, 0.0f);
                int todayMin = new DateUtil(endTime, true).getTodayMin();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                DateUtil dateUtil = new DateUtil(startTime, true);
                DateUtil dateUtil2 = new DateUtil(endTime, true);
                if (Intrinsics.areEqual(dateUtil.getY_M_D(), dateUtil2.getY_M_D())) {
                    value = 0;
                    i = 0;
                } else {
                    Iterator it3 = HeartRateDetailRepository.INSTANCE.getGetInstance().queryHeartDetail(dateUtil).iterator();
                    value = 0;
                    i = 0;
                    while (it3.hasNext()) {
                        QHeartLineChartView.HeartDataBean heartDataBean = (QHeartLineChartView.HeartDataBean) it3.next();
                        if (heartDataBean.getMin() >= dateUtil.getTodayMin()) {
                            if (heartDataBean.getValue() > 0) {
                                value += heartDataBean.getValue();
                                i++;
                            }
                            it2 = it3;
                            arrayList4.add(new QHeartSleepDetailLineChartView.HeartDataBean(heartDataBean.getMin(), heartDataBean.getValue(), heartDataBean.isBegin()));
                        } else {
                            it2 = it3;
                        }
                        it3 = it2;
                    }
                }
                Iterator it4 = HeartRateDetailRepository.INSTANCE.getGetInstance().queryHeartDetail(dateUtil2).iterator();
                while (it4.hasNext()) {
                    QHeartLineChartView.HeartDataBean heartDataBean2 = (QHeartLineChartView.HeartDataBean) it4.next();
                    if (!dateUtil.getY_M_D().equals(dateUtil2.getY_M_D())) {
                        it = it4;
                        if (heartDataBean2.getMin() <= dateUtil2.getTodayMin()) {
                            if (heartDataBean2.getValue() > 0) {
                                value += heartDataBean2.getValue();
                                i++;
                            }
                            arrayList4.add(new QHeartSleepDetailLineChartView.HeartDataBean(heartDataBean2.getMin(), heartDataBean2.getValue(), heartDataBean2.isBegin()));
                        }
                    } else if (heartDataBean2.getMin() < dateUtil.getTodayMin() || heartDataBean2.getMin() > dateUtil2.getTodayMin()) {
                        it = it4;
                    } else {
                        if (heartDataBean2.getValue() > 0) {
                            value += heartDataBean2.getValue();
                            i++;
                        }
                        it = it4;
                        arrayList4.add(new QHeartSleepDetailLineChartView.HeartDataBean(heartDataBean2.getMin(), heartDataBean2.getValue(), heartDataBean2.isBegin()));
                    }
                    it4 = it;
                }
                dayStepUI2.setStartSleep(startTime);
                dayStepUI2.setEndSleep(endTime);
                dayStepUI2.setSleepHeart(arrayList4);
                if (value > 0) {
                    dayStepUI2.setHeart(MathKt.roundToInt((value * 1.0f) / i));
                }
                if (Intrinsics.areEqual(dateUtil.getY_M_D(), dateUtil2.getY_M_D())) {
                    arrayList = arrayList6;
                    maxValue = 0;
                    i2 = 0;
                } else {
                    List<QBloodOxygenLineChartView.DataBean> listQueryBloodOxygenByDate = BloodOxygenRepository.INSTANCE.getGetInstance().queryBloodOxygenByDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateUtil);
                    long j3 = startTime;
                    Iterator it5 = listQueryBloodOxygenByDate.iterator();
                    maxValue = 0;
                    i2 = 0;
                    while (it5.hasNext()) {
                        QBloodOxygenLineChartView.DataBean dataBean = (QBloodOxygenLineChartView.DataBean) it5.next();
                        Iterator it6 = it5;
                        ArrayList arrayList8 = arrayList6;
                        if (dataBean.getSeconds() + 1920 >= j3 - dateUtil.getZeroTime()) {
                            if (dataBean.getMaxValue() > 0) {
                                maxValue += dataBean.getMaxValue();
                                i2++;
                            }
                            arrayList5.add(new QSleepBloodOxygenLineChartHomeView.DataBean(dataBean.getSeconds(), dataBean.getMinValue(), dataBean.getMaxValue(), ((long) (dataBean.getSeconds() + 1920)) + dateUtil.getZeroTime()));
                        }
                        arrayList6 = arrayList8;
                        it5 = it6;
                    }
                    arrayList = arrayList6;
                }
                List<QBloodOxygenLineChartView.DataBean> listQueryBloodOxygenByDate2 = BloodOxygenRepository.INSTANCE.getGetInstance().queryBloodOxygenByDate(UserConfig.INSTANCE.getInstance().getDeviceAddressNoClear(), dateUtil2);
                long j4 = startTime;
                for (QBloodOxygenLineChartView.DataBean dataBean2 : listQueryBloodOxygenByDate2) {
                    if (!Intrinsics.areEqual(dateUtil.getY_M_D(), dateUtil2.getY_M_D())) {
                        dayStepUI = dayStepUI2;
                        str = str2;
                        if (dataBean2.getSeconds() + 1920 <= todayMin * 60) {
                            if (dataBean2.getMaxValue() > 0) {
                                maxValue += dataBean2.getMaxValue();
                                i2++;
                            }
                            arrayList5.add(new QSleepBloodOxygenLineChartHomeView.DataBean(dataBean2.getSeconds(), dataBean2.getMinValue(), dataBean2.getMaxValue(), ((long) (dataBean2.getSeconds() + 1920)) + dateUtil2.getZeroTime()));
                        }
                    } else if (dataBean2.getSeconds() + 1920 <= todayMin * 60) {
                        dayStepUI = dayStepUI2;
                        str = str2;
                        if (dataBean2.getSeconds() + 1920 >= j4 - dateUtil.getZeroTime()) {
                            if (dataBean2.getMaxValue() > 0) {
                                maxValue += dataBean2.getMaxValue();
                                i2++;
                            }
                            arrayList5.add(new QSleepBloodOxygenLineChartHomeView.DataBean(dataBean2.getSeconds(), dataBean2.getMinValue(), dataBean2.getMaxValue(), ((long) (dataBean2.getSeconds() + 1920)) + dateUtil.getZeroTime()));
                        }
                    } else {
                        dayStepUI = dayStepUI2;
                        str = str2;
                    }
                    dayStepUI2 = dayStepUI;
                    str2 = str;
                }
                DayStepUI dayStepUI3 = dayStepUI2;
                String str3 = str2;
                float value3 = 0.0f;
                float value4 = 46.0f;
                if (!Intrinsics.areEqual(dateUtil.getY_M_D(), dateUtil2.getY_M_D())) {
                    for (QTemperatureLineChartView.TemperatureDataBean temperatureDataBean : TemperatureRepository.INSTANCE.getGetInstance().queryTemperatureByDate(dateUtil)) {
                        if (temperatureDataBean.getMin() >= dateUtil.getTodayMin()) {
                            if (temperatureDataBean.getValue() > value3) {
                                value3 = temperatureDataBean.getValue();
                            }
                            if (temperatureDataBean.getValue() < value4) {
                                value4 = temperatureDataBean.getValue();
                            }
                            arrayList7.add(new RingSleepTemperatureLineChartView.TemperatureDataBean(temperatureDataBean.getMin(), temperatureDataBean.getValue(), false));
                        }
                    }
                }
                for (QTemperatureLineChartView.TemperatureDataBean temperatureDataBean2 : TemperatureRepository.INSTANCE.getGetInstance().queryTemperatureByDate(dateStr)) {
                    if (dateUtil.getY_M_D().equals(dateUtil2.getY_M_D())) {
                        if (temperatureDataBean2.getMin() >= dateUtil.getTodayMin() && temperatureDataBean2.getMin() <= todayMin) {
                            if (temperatureDataBean2.getValue() > value3) {
                                value3 = temperatureDataBean2.getValue();
                            }
                            if (temperatureDataBean2.getValue() < value4) {
                                value4 = temperatureDataBean2.getValue();
                            }
                            arrayList7.add(new RingSleepTemperatureLineChartView.TemperatureDataBean(temperatureDataBean2.getMin(), temperatureDataBean2.getValue(), false));
                        }
                    } else if (temperatureDataBean2.getMin() <= todayMin) {
                        if (temperatureDataBean2.getValue() > value3) {
                            value3 = temperatureDataBean2.getValue();
                        }
                        if (temperatureDataBean2.getValue() < value4) {
                            value4 = temperatureDataBean2.getValue();
                        }
                        arrayList7.add(new RingSleepTemperatureLineChartView.TemperatureDataBean(temperatureDataBean2.getMin(), temperatureDataBean2.getValue(), false));
                    }
                }
                dayStepUI3.setTempMax(value3);
                dayStepUI3.setTempMin(value4);
                dayStepUI3.setTempList(arrayList7);
                if (maxValue > 0) {
                    dayStepUI3.setSpo2(MathKt.roundToInt((maxValue * 1.0f) / i2));
                    dayStepUI3.setBoList(arrayList5);
                }
                SleepViewBean sleepViewBeanQuerySleepNewProtocol = SleepDetailRepository.INSTANCE.getGetInstance().querySleepNewProtocol(dateStr);
                if (sleepViewBeanQuerySleepNewProtocol.getData().isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    QSleepBarChart.SleepDataBean sleepDataBean = sleepViewBeanQuerySleepNewProtocol.getData().get(0);
                    dayStepUI3.setBedTime((((int) (sleepDataBean.getSleepEnd() - sleepDataBean.getSleepStart())) / 60) % 20);
                }
                if (Intrinsics.areEqual(dateUtil.getY_M_D(), dateUtil2.getY_M_D())) {
                    arrayList2 = arrayList;
                    value2 = i3;
                } else {
                    value2 = i3;
                    for (QHrvLineChartView.HeartDataBean heartDataBean3 : HRVRepository.INSTANCE.getGetInstance().queryHrvByDateDetailRespAsc(dateUtil)) {
                        if (heartDataBean3.getMin() >= dateUtil.getTodayMin()) {
                            if (heartDataBean3.getValue() > 0) {
                                value2 += heartDataBean3.getValue();
                                i3++;
                            }
                            RingSleepHrvChartHomeView.BpDataBean bpDataBean = new RingSleepHrvChartHomeView.BpDataBean(heartDataBean3.getMin(), heartDataBean3.getValue());
                            arrayList3 = arrayList;
                            arrayList3.add(bpDataBean);
                        } else {
                            arrayList3 = arrayList;
                        }
                        arrayList = arrayList3;
                    }
                    arrayList2 = arrayList;
                }
                for (QHrvLineChartView.HeartDataBean heartDataBean4 : HRVRepository.INSTANCE.getGetInstance().queryHrvByDateDetailRespAsc(dateStr)) {
                    if (dateUtil.getY_M_D().equals(dateUtil2.getY_M_D())) {
                        if (heartDataBean4.getMin() >= dateUtil.getTodayMin() && heartDataBean4.getMin() <= todayMin) {
                            if (heartDataBean4.getValue() > 0) {
                                value2 += heartDataBean4.getValue();
                                i3++;
                            }
                            arrayList2.add(new RingSleepHrvChartHomeView.BpDataBean(heartDataBean4.getMin(), heartDataBean4.getValue()));
                        }
                    } else if (heartDataBean4.getMin() <= todayMin) {
                        if (heartDataBean4.getValue() > 0) {
                            value2 += heartDataBean4.getValue();
                            i3++;
                        }
                        arrayList2.add(new RingSleepHrvChartHomeView.BpDataBean(heartDataBean4.getMin(), heartDataBean4.getValue()));
                    }
                }
                if (value2 > 0) {
                    dayStepUI3.setHrvList(arrayList2);
                    dayStepUI3.setHrv(MathKt.roundToInt((value2 * 1.0f) / i3));
                }
                SleepDetailRepository getInstance = SleepDetailRepository.INSTANCE.getGetInstance();
                String y_m_d2 = dateStr.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, str3);
                getInstance.updateSleepTotal(y_m_d2, dayStepUI3.getBedTime(), dayStepUI3.getHeart(), dayStepUI3.getSpo2(), dayStepUI3.getHrv());
                ktxRunOnBgSingle._uiOtherDataDetail.postValue(dayStepUI3);
            }
        });
    }

    public final void queryTagData(@NotNull final DateUtil date, final int click) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<DaySleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel.queryTagData.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySleepFragmentViewModel daySleepFragmentViewModel) {
                invoke2(daySleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DaySleepFragmentViewModel ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ktxRunOnBgSingleAnother.weeks = new String[]{GlobalKt.getString(R.string.qc_text_6202), GlobalKt.getString(R.string.qc_text_6203), GlobalKt.getString(R.string.qc_text_6204), GlobalKt.getString(R.string.qc_text_6205), GlobalKt.getString(R.string.qc_text_6206), GlobalKt.getString(R.string.qc_text_6207), GlobalKt.getString(R.string.qc_text_6208)};
                TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                if (targetEntityQueryTarget == null) {
                    targetEntityQueryTarget = TargetEntity.INSTANCE.getDeFault();
                }
                ktxRunOnBgSingleAnother.getWeekTagList().clear();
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
                    SleepDetailRepository sleepDetailRepository = ktxRunOnBgSingleAnother.sleepDetailRepository;
                    String y_m_d = dateUtilFirstDayOfWeekRing.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    SleepTotalHistory sleepTotalHistoryQuerySleepTotalByDate = sleepDetailRepository.querySleepTotalByDate(y_m_d);
                    weekDayTag.setDateUtil(new DateUtil(dateUtilFirstDayOfWeekRing.getZeroTime(), true));
                    if (sleepTotalHistoryQuerySleepTotalByDate != null) {
                        weekDayTag.setStep((sleepTotalHistoryQuerySleepTotalByDate.getEndTime() - sleepTotalHistoryQuerySleepTotalByDate.getStartTime()) / 60);
                        weekDayTag.setTargetStep(targetEntityQueryTarget.getSleepDuration());
                    } else {
                        weekDayTag.setStep(0);
                        weekDayTag.setTargetStep(10000);
                    }
                    ktxRunOnBgSingleAnother.getWeekTagList().add(weekDayTag);
                    i++;
                }
                ktxRunOnBgSingleAnother._tagState.postValue(1);
            }
        });
    }

    public final void showDaySleepLunch(@NotNull final DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DaySleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel.showDaySleepLunch.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySleepFragmentViewModel daySleepFragmentViewModel) {
                invoke2(daySleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DaySleepFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                ktxRunOnBgSingle._uiLunchState.postValue(ktxRunOnBgSingle.sleepDetailRepository.querySleepLunchProtocol(dateUtil));
            }
        });
    }

    public final void showDaySleepView(@NotNull final DateUtil dateUtil) {
        Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
        ThreadExtKt.ktxRunOnBgSingle(this, new Function1<DaySleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel.showDaySleepView.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySleepFragmentViewModel daySleepFragmentViewModel) {
                invoke2(daySleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DaySleepFragmentViewModel ktxRunOnBgSingle) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingle, "$this$ktxRunOnBgSingle");
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getNewSleepProtocol()) {
                    SleepViewBean sleepViewBeanQuerySleepNewProtocol = ktxRunOnBgSingle.sleepDetailRepository.querySleepNewProtocol(dateUtil);
                    ktxRunOnBgSingle.queryOtherSleepData(dateUtil, sleepViewBeanQuerySleepNewProtocol.getStartTime(), sleepViewBeanQuerySleepNewProtocol.getEndTime());
                    ktxRunOnBgSingle._uiState.postValue(sleepViewBeanQuerySleepNewProtocol);
                    return;
                }
                SleepDetailRepository sleepDetailRepository = ktxRunOnBgSingle.sleepDetailRepository;
                String y_m_d = dateUtil.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate = sleepDetailRepository.querySleepByDate(y_m_d);
                XLog.i(dateUtil.getY_M_D());
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                dateUtil2.addDay(-1);
                SleepDetailRepository sleepDetailRepository2 = ktxRunOnBgSingle.sleepDetailRepository;
                String y_m_d2 = dateUtil2.getY_M_D();
                Intrinsics.checkNotNullExpressionValue(y_m_d2, "getY_M_D(...)");
                SleepDetail sleepDetailQuerySleepByDate2 = sleepDetailRepository2.querySleepByDate(y_m_d2);
                if (sleepDetailQuerySleepByDate == null) {
                    ktxRunOnBgSingle._uiState.postValue(new SleepViewBean(null, 0, 0, 0, 0, 0, 0L, 0L, 0, 0, 1023, null));
                }
                if (sleepDetailQuerySleepByDate2 == null) {
                    sleepDetailQuerySleepByDate2 = new SleepDetail(companion.getInstance().getDeviceAddressNoClear(), "", 900, "", "", false, new DateUtil().getUnixTimestamp());
                }
                if (sleepDetailQuerySleepByDate != null) {
                    ktxRunOnBgSingle._uiState.postValue(ktxRunOnBgSingle.sleepDetailRepository.calcSleepViewData(sleepDetailQuerySleepByDate, sleepDetailQuerySleepByDate2));
                }
            }
        });
    }

    public final void sleepTarget(@NotNull final DateUtil date) {
        Intrinsics.checkNotNullParameter(date, "date");
        ThreadExtKt.ktxRunOnBgSingleAnother(this, new Function1<DaySleepFragmentViewModel, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel.sleepTarget.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySleepFragmentViewModel daySleepFragmentViewModel) {
                invoke2(daySleepFragmentViewModel);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull DaySleepFragmentViewModel ktxRunOnBgSingleAnother) {
                Intrinsics.checkNotNullParameter(ktxRunOnBgSingleAnother, "$this$ktxRunOnBgSingleAnother");
                ktxRunOnBgSingleAnother.getWeekSleepList().clear();
                TargetEntity targetEntityQueryTarget = UserProfileRepository.INSTANCE.getGetInstance().queryTarget();
                if (targetEntityQueryTarget == null) {
                    targetEntityQueryTarget = TargetEntity.INSTANCE.getDeFault();
                }
                int i = 0;
                for (int i2 = 6; -1 < i2; i2--) {
                    DateUtil dateUtil = new DateUtil(date.getUnixTimestamp(), true);
                    dateUtil.addDay(-i2);
                    String strFetchToDay = new DateUtil().fetchToDay(dateUtil.getDay());
                    Intrinsics.checkNotNullExpressionValue(strFetchToDay, "fetchToDay(...)");
                    SleepTargetBean sleepTargetBean = new SleepTargetBean(false, false, strFetchToDay);
                    SleepDetailRepository sleepDetailRepository = ktxRunOnBgSingleAnother.sleepDetailRepository;
                    String y_m_d = dateUtil.getY_M_D();
                    Intrinsics.checkNotNullExpressionValue(y_m_d, "getY_M_D(...)");
                    if (sleepDetailRepository.querySleepTotalByDate(y_m_d) != null) {
                        if (targetEntityQueryTarget.getSleepStart() < 1080) {
                            if (new DateUtil(r6.getStartTime(), true).getTodayMin() >= 1080 || new DateUtil(r6.getStartTime(), true).getTodayMin() < targetEntityQueryTarget.getSleepStart()) {
                                sleepTargetBean.setStartFinish(true);
                            }
                        } else if (new DateUtil(r6.getStartTime(), true).getTodayMin() >= 1080 && new DateUtil(r6.getStartTime(), true).getTodayMin() < targetEntityQueryTarget.getSleepStart()) {
                            sleepTargetBean.setStartFinish(true);
                        }
                        if (new DateUtil(r6.getEndTime(), true).getTodayMin() >= targetEntityQueryTarget.getSleepEnd()) {
                            sleepTargetBean.setEndFinish(true);
                        }
                        String strFetchToDay2 = new DateUtil().fetchToDay(dateUtil.getDay());
                        Intrinsics.checkNotNullExpressionValue(strFetchToDay2, "fetchToDay(...)");
                        sleepTargetBean.setDateStr(strFetchToDay2);
                        if (sleepTargetBean.getStartFinish() && sleepTargetBean.getEndFinish()) {
                            i++;
                        }
                    }
                    ktxRunOnBgSingleAnother.getWeekSleepList().add(sleepTargetBean);
                }
                ktxRunOnBgSingleAnother._targetState.postValue(Integer.valueOf(i));
            }
        });
    }
}
