package com.qcwireless.smart.ui.home.pressure.week;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.databinding.FragmentWeekPressureBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateWeekSwitchView;
import com.qcwireless.smart.ui.base.view.QPressureWeekHistoryBarChart;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import com.qcwireless.smart.ui.home.pressure.RingPressureActivity;
import com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragment;
import com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragmentViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010&R\u0016\u0010+\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010&R\u0016\u0010-\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010&¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/databinding/FragmentWeekPressureBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentWeekPressureBinding;", "binding", "Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragmentViewModel;", "viewModel", "", "", "c", "[Ljava/lang/String;", "weeks", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "firstDay", "", "e", "I", "totalPressure", "f", "minPressure", "g", "maxPressure", "h", "totalIndex", "i", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekPressureFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekPressureFragment.kt\ncom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,214:1\n54#2,3:215\n*S KotlinDebug\n*F\n+ 1 WeekPressureFragment.kt\ncom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment\n*L\n19#1:215,3\n*E\n"})
public final class WeekPressureFragment extends BaseFragment {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentWeekPressureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String[] weeks;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil firstDay;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int totalPressure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int minPressure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int maxPressure;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public int totalIndex;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/pressure/week/WeekPressureFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WeekPressureFragment newInstance() {
            return new WeekPressureFragment();
        }

        private Companion() {
        }
    }

    public WeekPressureFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<WeekPressureFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeekPressureFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(WeekPressureFragmentViewModel.class), qualifier, b);
            }
        });
        this.minPressure = 100;
        this.maxPressure = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeekPressureFragmentViewModel getViewModel() {
        return (WeekPressureFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$0(WeekPressureFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.pressure.RingPressureActivity");
        ((RingPressureActivity) activity).doCalendar(new DateUtil());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$1(WeekPressureFragment this$0, QPressureWeekHistoryBarChart.StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (stepDataBean != null) {
            try {
                FragmentWeekPressureBinding fragmentWeekPressureBinding = this$0.binding;
                FragmentWeekPressureBinding fragmentWeekPressureBinding2 = null;
                if (fragmentWeekPressureBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding = null;
                }
                fragmentWeekPressureBinding.w.setText(String.valueOf(stepDataBean.getSteps()));
                int whatDay = DateUtil.getWhatDay(stepDataBean.getTimeStamp());
                FragmentWeekPressureBinding fragmentWeekPressureBinding3 = this$0.binding;
                if (fragmentWeekPressureBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding3 = null;
                }
                TextView textView = fragmentWeekPressureBinding3.C;
                String strLocalDateFormat = QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(stepDataBean.getTimeStamp(), true));
                String[] strArr = this$0.weeks;
                if (strArr == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("weeks");
                    strArr = null;
                }
                textView.setText(strLocalDateFormat + " " + strArr[whatDay]);
                if (stepDataBean.getSteps() > 0) {
                    FragmentWeekPressureBinding fragmentWeekPressureBinding4 = this$0.binding;
                    if (fragmentWeekPressureBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding4 = null;
                    }
                    fragmentWeekPressureBinding4.w.setText(String.valueOf(stepDataBean.getSteps()));
                    FragmentWeekPressureBinding fragmentWeekPressureBinding5 = this$0.binding;
                    if (fragmentWeekPressureBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentWeekPressureBinding2 = fragmentWeekPressureBinding5;
                    }
                    fragmentWeekPressureBinding2.x.setText(this$0.getString(R.string.qc_text_6666562));
                    return;
                }
                FragmentWeekPressureBinding fragmentWeekPressureBinding6 = this$0.binding;
                if (fragmentWeekPressureBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding6 = null;
                }
                fragmentWeekPressureBinding6.w.setText("--");
                FragmentWeekPressureBinding fragmentWeekPressureBinding7 = this$0.binding;
                if (fragmentWeekPressureBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentWeekPressureBinding2 = fragmentWeekPressureBinding7;
                }
                fragmentWeekPressureBinding2.x.setText("");
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        String string = getString(R.string.qc_text_6208);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_text_6202);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.qc_text_6203);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String string4 = getString(R.string.qc_text_6204);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        String string5 = getString(R.string.qc_text_6205);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String string6 = getString(R.string.qc_text_6206);
        Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
        String string7 = getString(R.string.qc_text_6207);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        this.weeks = new String[]{string, string2, string3, string4, string5, string6, string7};
        DateUtil dateUtilFirstDayOfWeek = DateUtil.firstDayOfWeek();
        dateUtilFirstDayOfWeek.addDay(7);
        WeekPressureFragmentViewModel viewModel = getViewModel();
        DateUtil dateUtilFirstDayOfWeek2 = DateUtil.firstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek2, "firstDayOfWeek(...)");
        Intrinsics.checkNotNull(dateUtilFirstDayOfWeek);
        viewModel.queryHistoryPressureByDate(dateUtilFirstDayOfWeek2, dateUtilFirstDayOfWeek);
        FragmentWeekPressureBinding fragmentWeekPressureBinding = this.binding;
        if (fragmentWeekPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekPressureBinding = null;
        }
        QDateWeekSwitchView qDateWeekSwitchView = fragmentWeekPressureBinding.i;
        DateUtil dateUtilFirstDayOfWeek3 = DateUtil.firstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek3, "firstDayOfWeek(...)");
        qDateWeekSwitchView.setWeekDayStart(dateUtilFirstDayOfWeek3);
        fragmentWeekPressureBinding.i.setDateListener(new QDateWeekSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateWeekSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                dateUtil2.addDay(7);
                this.a.getViewModel().queryHistoryPressureByDate(dateUtil, dateUtil2);
                this.a.firstDay = dateUtil;
            }
        });
        fragmentWeekPressureBinding.i.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.a7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeekPressureFragment.loadDataOnce$lambda$2$lambda$0(this.a, view);
            }
        });
        fragmentWeekPressureBinding.j.setListener(new QPressureWeekHistoryBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.a7.b
            @Override // com.qcwireless.smart.ui.base.view.QPressureWeekHistoryBarChart.OnSelectedListener
            public final void onSelected(QPressureWeekHistoryBarChart.StepDataBean stepDataBean) {
                WeekPressureFragment.loadDataOnce$lambda$2$lambda$1(this.a, stepDataBean);
            }
        });
        LiveData<WeekPressureFragmentViewModel.WeekPressureUI> uiState = getViewModel().getUiState();
        final Function1<WeekPressureFragmentViewModel.WeekPressureUI, Unit> function1 = new Function1<WeekPressureFragmentViewModel.WeekPressureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.week.WeekPressureFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WeekPressureFragmentViewModel.WeekPressureUI weekPressureUI) {
                invoke2(weekPressureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WeekPressureFragmentViewModel.WeekPressureUI weekPressureUI) {
                XLog.i(Integer.valueOf(weekPressureUI.getData().size()));
                FragmentWeekPressureBinding fragmentWeekPressureBinding2 = WeekPressureFragment.this.binding;
                FragmentWeekPressureBinding fragmentWeekPressureBinding3 = null;
                if (fragmentWeekPressureBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding2 = null;
                }
                fragmentWeekPressureBinding2.j.setData(weekPressureUI.getData());
                int i = 0;
                WeekPressureFragment.this.totalIndex = 0;
                WeekPressureFragment.this.totalPressure = 0;
                WeekPressureFragment.this.minPressure = 100;
                WeekPressureFragment.this.maxPressure = 0;
                List<QPressureWeekHistoryBarChart.StepDataBean> data = weekPressureUI.getData();
                WeekPressureFragment weekPressureFragment = WeekPressureFragment.this;
                int i2 = 0;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                for (QPressureWeekHistoryBarChart.StepDataBean stepDataBean : data) {
                    int i6 = weekPressureFragment.minPressure;
                    int steps = stepDataBean.getSteps();
                    if (1 <= steps && steps < i6) {
                        weekPressureFragment.minPressure = stepDataBean.getSteps();
                    }
                    if (stepDataBean.getSteps() > weekPressureFragment.maxPressure) {
                        weekPressureFragment.maxPressure = stepDataBean.getSteps();
                    }
                    weekPressureFragment.totalPressure += stepDataBean.getSteps();
                    if (stepDataBean.getSteps() >= 80) {
                        i2++;
                    } else {
                        int steps2 = stepDataBean.getSteps();
                        if (60 > steps2 || steps2 >= 80) {
                            int steps3 = stepDataBean.getSteps();
                            if (30 > steps3 || steps3 >= 60) {
                                int steps4 = stepDataBean.getSteps();
                                if (1 <= steps4 && steps4 < 30) {
                                    i4++;
                                }
                            } else {
                                i5++;
                            }
                        } else {
                            i3++;
                        }
                    }
                    if (stepDataBean.getSteps() > 0) {
                        weekPressureFragment.totalIndex++;
                    }
                }
                if (weekPressureUI.getData().isEmpty()) {
                    int[] iArr = {0, 0, 0, 0, 0};
                    FragmentWeekPressureBinding fragmentWeekPressureBinding4 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding4 = null;
                    }
                    fragmentWeekPressureBinding4.f.dataPressureInit(iArr);
                    FragmentWeekPressureBinding fragmentWeekPressureBinding5 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding5 = null;
                    }
                    fragmentWeekPressureBinding5.j.setData(new ArrayList());
                    FragmentWeekPressureBinding fragmentWeekPressureBinding6 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding6 = null;
                    }
                    fragmentWeekPressureBinding6.D.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding7 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding7 = null;
                    }
                    fragmentWeekPressureBinding7.E.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding8 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding8 = null;
                    }
                    fragmentWeekPressureBinding8.G.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding9 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding9 = null;
                    }
                    fragmentWeekPressureBinding9.H.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding10 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding10 = null;
                    }
                    fragmentWeekPressureBinding10.v.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding11 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding11 = null;
                    }
                    fragmentWeekPressureBinding11.B.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding12 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding12 = null;
                    }
                    fragmentWeekPressureBinding12.z.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding13 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding13 = null;
                    }
                    fragmentWeekPressureBinding13.h.setTitleValue("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding14 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding14 = null;
                    }
                    fragmentWeekPressureBinding14.h.setTitleUnit("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding15 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding15 = null;
                    }
                    fragmentWeekPressureBinding15.g.setTitleValue("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding16 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentWeekPressureBinding3 = fragmentWeekPressureBinding16;
                    }
                    fragmentWeekPressureBinding3.g.setTitleUnit("--");
                    return;
                }
                if (WeekPressureFragment.this.totalIndex > 0) {
                    FragmentWeekPressureBinding fragmentWeekPressureBinding17 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding17 = null;
                    }
                    fragmentWeekPressureBinding17.v.setText(String.valueOf(MathKt.roundToInt((WeekPressureFragment.this.totalPressure * 1.0f) / WeekPressureFragment.this.totalIndex)));
                    FragmentWeekPressureBinding fragmentWeekPressureBinding18 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding18 = null;
                    }
                    fragmentWeekPressureBinding18.B.setText(String.valueOf(WeekPressureFragment.this.minPressure));
                    FragmentWeekPressureBinding fragmentWeekPressureBinding19 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding19 = null;
                    }
                    fragmentWeekPressureBinding19.z.setText(String.valueOf(WeekPressureFragment.this.maxPressure));
                } else {
                    FragmentWeekPressureBinding fragmentWeekPressureBinding20 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding20 = null;
                    }
                    fragmentWeekPressureBinding20.v.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding21 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding21 = null;
                    }
                    fragmentWeekPressureBinding21.B.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding22 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding22 = null;
                    }
                    fragmentWeekPressureBinding22.z.setText("--");
                }
                FragmentWeekPressureBinding fragmentWeekPressureBinding23 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding23 = null;
                }
                QStepComponentView qStepComponentView = fragmentWeekPressureBinding23.h;
                String string8 = WeekPressureFragment.this.getString(R.string.qc_text_6666562);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                qStepComponentView.setTitleUnit(string8);
                FragmentWeekPressureBinding fragmentWeekPressureBinding24 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding24 = null;
                }
                QStepComponentView qStepComponentView2 = fragmentWeekPressureBinding24.g;
                String string9 = WeekPressureFragment.this.getString(R.string.qc_text_6666562);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                qStepComponentView2.setTitleUnit(string9);
                int[] iArr2 = {0, 0, 0, 0, 0};
                iArr2[0] = i4;
                iArr2[1] = i5;
                iArr2[2] = i3;
                iArr2[3] = i2;
                int i7 = i4 + i5 + i3 + i2;
                if (i7 <= 0) {
                    int[] iArr3 = {0, 0, 0, 0, 0};
                    FragmentWeekPressureBinding fragmentWeekPressureBinding25 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding25 = null;
                    }
                    fragmentWeekPressureBinding25.f.dataPressureInit(iArr3);
                    FragmentWeekPressureBinding fragmentWeekPressureBinding26 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding26 = null;
                    }
                    fragmentWeekPressureBinding26.D.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding27 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding27 = null;
                    }
                    fragmentWeekPressureBinding27.E.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding28 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding28 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding28 = null;
                    }
                    fragmentWeekPressureBinding28.G.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding29 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding29 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding29 = null;
                    }
                    fragmentWeekPressureBinding29.H.setText("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding30 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding30 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding30 = null;
                    }
                    fragmentWeekPressureBinding30.h.setTitleValue("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding31 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding31 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding31 = null;
                    }
                    fragmentWeekPressureBinding31.h.setTitleUnit("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding32 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding32 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekPressureBinding32 = null;
                    }
                    fragmentWeekPressureBinding32.g.setTitleValue("--");
                    FragmentWeekPressureBinding fragmentWeekPressureBinding33 = WeekPressureFragment.this.binding;
                    if (fragmentWeekPressureBinding33 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentWeekPressureBinding3 = fragmentWeekPressureBinding33;
                    }
                    fragmentWeekPressureBinding3.g.setTitleUnit("--");
                    return;
                }
                FragmentWeekPressureBinding fragmentWeekPressureBinding34 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding34 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding34 = null;
                }
                fragmentWeekPressureBinding34.f.dataPressureInit(iArr2);
                float f = i7;
                float f2 = (i3 * 1.0f) / f;
                float f3 = 100;
                int i8 = (int) (((i4 * 1.0f) / f) * f3);
                int i9 = (int) (((i5 * 1.0f) / f) * f3);
                int i10 = (int) (f2 * f3);
                int i11 = ((100 - i8) - i9) - i10;
                if (i11 >= 0) {
                    i = i11;
                } else if (i8 >= i9 && i8 >= i10) {
                    i8 += i11;
                } else if (i9 >= i10) {
                    i9 += i11;
                } else {
                    i10 += i11;
                }
                FragmentWeekPressureBinding fragmentWeekPressureBinding35 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding35 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding35 = null;
                }
                fragmentWeekPressureBinding35.D.setText(i8 + "%");
                FragmentWeekPressureBinding fragmentWeekPressureBinding36 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding36 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding36 = null;
                }
                fragmentWeekPressureBinding36.E.setText(i9 + "%");
                FragmentWeekPressureBinding fragmentWeekPressureBinding37 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding37 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekPressureBinding37 = null;
                }
                fragmentWeekPressureBinding37.G.setText(i10 + "%");
                FragmentWeekPressureBinding fragmentWeekPressureBinding38 = WeekPressureFragment.this.binding;
                if (fragmentWeekPressureBinding38 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentWeekPressureBinding3 = fragmentWeekPressureBinding38;
                }
                fragmentWeekPressureBinding3.H.setText(i + "%");
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.a7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WeekPressureFragment.loadDataOnce$lambda$3(function1, obj);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentWeekPressureBinding fragmentWeekPressureBindingInflate = FragmentWeekPressureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentWeekPressureBindingInflate, "inflate(...)");
        this.binding = fragmentWeekPressureBindingInflate;
        if (fragmentWeekPressureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekPressureBindingInflate = null;
        }
        return fragmentWeekPressureBindingInflate.getRoot();
    }
}
