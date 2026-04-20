package com.qcwireless.smart.ui.home.step.week;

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
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.MetricUtilsKt;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.databinding.FragmentWeekStepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateWeekSwitchView;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import com.qcwireless.smart.ui.base.view.QStepWeekHistoryBarChart;
import com.qcwireless.smart.ui.home.step.StepActivity;
import com.qcwireless.smart.ui.home.step.week.WeekStepFragment;
import com.qcwireless.smart.ui.home.step.week.WeekStepFragmentViewModel;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentWeekStepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentWeekStepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragmentViewModel;", "viewModel", "Ljava/text/DecimalFormat;", "c", "Ljava/text/DecimalFormat;", "df", "", "", "d", "[Ljava/lang/String;", "weeks", "Lcom/oudmon/qc_utils/date/DateUtil;", "e", "Lcom/oudmon/qc_utils/date/DateUtil;", "firstDay", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekStepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekStepFragment.kt\ncom/qcwireless/smart/ui/home/step/week/WeekStepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,171:1\n54#2,3:172\n*S KotlinDebug\n*F\n+ 1 WeekStepFragment.kt\ncom/qcwireless/smart/ui/home/step/week/WeekStepFragment\n*L\n40#1:172,3\n*E\n"})
public final class WeekStepFragment extends BaseFragment {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentWeekStepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DecimalFormat df;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public String[] weeks;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DateUtil firstDay;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WeekStepFragment newInstance() {
            return new WeekStepFragment();
        }

        private Companion() {
        }
    }

    public WeekStepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<WeekStepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.step.week.WeekStepFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.step.week.WeekStepFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeekStepFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(WeekStepFragmentViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeekStepFragmentViewModel getViewModel() {
        return (WeekStepFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$0(WeekStepFragment this$0, QStepWeekHistoryBarChart.StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (stepDataBean != null) {
            try {
                FragmentWeekStepBinding fragmentWeekStepBinding = this$0.binding;
                String[] strArr = null;
                if (fragmentWeekStepBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekStepBinding = null;
                }
                fragmentWeekStepBinding.h.setText(String.valueOf(stepDataBean.getSteps()));
                int whatDay = DateUtil.getWhatDay(stepDataBean.getTimeStamp());
                FragmentWeekStepBinding fragmentWeekStepBinding2 = this$0.binding;
                if (fragmentWeekStepBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekStepBinding2 = null;
                }
                TextView textView = fragmentWeekStepBinding2.j;
                String strLocalDateFormat = QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(stepDataBean.getTimeStamp(), true));
                String[] strArr2 = this$0.weeks;
                if (strArr2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("weeks");
                } else {
                    strArr = strArr2;
                }
                textView.setText(strLocalDateFormat + " " + strArr[whatDay]);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$1(WeekStepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getActivity() instanceof MainActivity) {
            Activity activity = this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
            ((MainActivity) activity).doCalendar(1, new DateUtil());
        } else if (this$0.getActivity() instanceof StepActivity) {
            Activity activity2 = this$0.getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.step.StepActivity");
            ((StepActivity) activity2).doCalendar(new DateUtil());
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
        EventBus.getDefault().register(this);
        DecimalFormat decimalFormat = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
        this.df = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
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
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek, "firstDayOfWeek(...)");
        this.firstDay = dateUtilFirstDayOfWeek;
        DateUtil dateUtilFirstDayOfWeek2 = DateUtil.firstDayOfWeek();
        dateUtilFirstDayOfWeek2.addDay(7);
        WeekStepFragmentViewModel viewModel = getViewModel();
        DateUtil dateUtilFirstDayOfWeek3 = DateUtil.firstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek3, "firstDayOfWeek(...)");
        Intrinsics.checkNotNull(dateUtilFirstDayOfWeek2);
        viewModel.queryHistoryStepsByDate(dateUtilFirstDayOfWeek3, dateUtilFirstDayOfWeek2);
        FragmentWeekStepBinding fragmentWeekStepBinding = this.binding;
        if (fragmentWeekStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekStepBinding = null;
        }
        QDateWeekSwitchView qDateWeekSwitchView = fragmentWeekStepBinding.b;
        DateUtil dateUtilFirstDayOfWeek4 = DateUtil.firstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek4, "firstDayOfWeek(...)");
        qDateWeekSwitchView.setWeekDayStart(dateUtilFirstDayOfWeek4);
        fragmentWeekStepBinding.b.setDateListener(new QDateWeekSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.step.week.WeekStepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateWeekSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                DateUtil dateUtil2 = new DateUtil(dateUtil.getUnixTimestamp(), true);
                dateUtil2.addDay(7);
                this.a.getViewModel().queryHistoryStepsByDate(dateUtil, dateUtil2);
                this.a.firstDay = dateUtil;
            }
        });
        fragmentWeekStepBinding.k.setListener(new QStepWeekHistoryBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.m7.a
            @Override // com.qcwireless.smart.ui.base.view.QStepWeekHistoryBarChart.OnSelectedListener
            public final void onSelected(QStepWeekHistoryBarChart.StepDataBean stepDataBean) {
                WeekStepFragment.loadDataOnce$lambda$2$lambda$0(this.a, stepDataBean);
            }
        });
        fragmentWeekStepBinding.b.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.m7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeekStepFragment.loadDataOnce$lambda$2$lambda$1(this.a, view);
            }
        });
        LiveData<WeekStepFragmentViewModel.WeekStepUI> uiState = getViewModel().getUiState();
        final Function1<WeekStepFragmentViewModel.WeekStepUI, Unit> function1 = new Function1<WeekStepFragmentViewModel.WeekStepUI, Unit>() { // from class: com.qcwireless.smart.ui.home.step.week.WeekStepFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WeekStepFragmentViewModel.WeekStepUI weekStepUI) {
                invoke2(weekStepUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WeekStepFragmentViewModel.WeekStepUI weekStepUI) {
                FragmentWeekStepBinding fragmentWeekStepBinding2 = WeekStepFragment.this.binding;
                FragmentWeekStepBinding fragmentWeekStepBinding3 = null;
                if (fragmentWeekStepBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekStepBinding2 = null;
                }
                fragmentWeekStepBinding2.k.setData(weekStepUI.getData());
                int steps = 0;
                int calorie = 0;
                float fFloatValue = 0.0f;
                int i = 0;
                for (QStepWeekHistoryBarChart.StepDataBean stepDataBean : weekStepUI.getData()) {
                    if (stepDataBean.getSteps() > 0) {
                        i++;
                    }
                    steps += stepDataBean.getSteps();
                    fFloatValue += new BigDecimal(String.valueOf((stepDataBean.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP).floatValue();
                    calorie += stepDataBean.getCalorie() / 1000;
                }
                FragmentWeekStepBinding fragmentWeekStepBinding4 = WeekStepFragment.this.binding;
                if (fragmentWeekStepBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekStepBinding4 = null;
                }
                fragmentWeekStepBinding4.f.setTitleValue(String.valueOf(steps));
                if (i > 0) {
                    FragmentWeekStepBinding fragmentWeekStepBinding5 = WeekStepFragment.this.binding;
                    if (fragmentWeekStepBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekStepBinding5 = null;
                    }
                    fragmentWeekStepBinding5.c.setTitleValue(String.valueOf(Math.round(steps / (i * 1.0f))));
                } else {
                    FragmentWeekStepBinding fragmentWeekStepBinding6 = WeekStepFragment.this.binding;
                    if (fragmentWeekStepBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekStepBinding6 = null;
                    }
                    fragmentWeekStepBinding6.c.setTitleValue("0");
                }
                FragmentWeekStepBinding fragmentWeekStepBinding7 = WeekStepFragment.this.binding;
                if (fragmentWeekStepBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekStepBinding7 = null;
                }
                fragmentWeekStepBinding7.d.setTitleValue(String.valueOf(calorie));
                if (UserConfig.INSTANCE.getInstance().getMetric()) {
                    float fFloatValue2 = new BigDecimal(String.valueOf(fFloatValue)).setScale(2, RoundingMode.HALF_UP).floatValue();
                    FragmentWeekStepBinding fragmentWeekStepBinding8 = WeekStepFragment.this.binding;
                    if (fragmentWeekStepBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekStepBinding8 = null;
                    }
                    fragmentWeekStepBinding8.e.setTitleValue(String.valueOf(fFloatValue2));
                    FragmentWeekStepBinding fragmentWeekStepBinding9 = WeekStepFragment.this.binding;
                    if (fragmentWeekStepBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentWeekStepBinding3 = fragmentWeekStepBinding9;
                    }
                    QStepComponentView qStepComponentView = fragmentWeekStepBinding3.e;
                    String string8 = WeekStepFragment.this.getString(R.string.qc_text_88);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    qStepComponentView.setTitleUnit(string8);
                    return;
                }
                float fFloatValue3 = new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn(fFloatValue)).toString()).setScale(2, RoundingMode.HALF_UP).floatValue();
                FragmentWeekStepBinding fragmentWeekStepBinding10 = WeekStepFragment.this.binding;
                if (fragmentWeekStepBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekStepBinding10 = null;
                }
                fragmentWeekStepBinding10.e.setTitleValue(String.valueOf(fFloatValue3));
                FragmentWeekStepBinding fragmentWeekStepBinding11 = WeekStepFragment.this.binding;
                if (fragmentWeekStepBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentWeekStepBinding3 = fragmentWeekStepBinding11;
                }
                QStepComponentView qStepComponentView2 = fragmentWeekStepBinding3.e;
                String string9 = WeekStepFragment.this.getString(R.string.qc_text_358);
                Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                qStepComponentView2.setTitleUnit(string9);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.m7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WeekStepFragment.loadDataOnce$lambda$3(function1, obj);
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
        FragmentWeekStepBinding fragmentWeekStepBindingInflate = FragmentWeekStepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentWeekStepBindingInflate, "inflate(...)");
        this.binding = fragmentWeekStepBindingInflate;
        if (fragmentWeekStepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekStepBindingInflate = null;
        }
        return fragmentWeekStepBindingInflate.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof ManualRefreshEvent ? true : messageEvent instanceof HomeStepRefreshEvent) {
            XLog.i("step week");
            DateUtil dateUtil = this.firstDay;
            DateUtil dateUtil2 = null;
            if (dateUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstDay");
                dateUtil = null;
            }
            DateUtil dateUtil3 = new DateUtil(dateUtil.getUnixTimestamp(), true);
            dateUtil3.addDay(7);
            WeekStepFragmentViewModel viewModel = getViewModel();
            DateUtil dateUtil4 = this.firstDay;
            if (dateUtil4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstDay");
            } else {
                dateUtil2 = dateUtil4;
            }
            viewModel.queryHistoryStepsByDate(dateUtil2, dateUtil3);
        }
    }
}
