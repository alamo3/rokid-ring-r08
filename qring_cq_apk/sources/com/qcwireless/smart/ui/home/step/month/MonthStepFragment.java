package com.qcwireless.smart.ui.home.step.month;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.qcwireless.smart.databinding.FragmentMonthStepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import com.qcwireless.smart.ui.base.view.QStepMonthHistoryBarChart;
import com.qcwireless.smart.ui.home.step.StepActivity;
import com.qcwireless.smart.ui.home.step.month.MonthStepFragment;
import com.qcwireless.smart.ui.home.step.month.MonthStepFragmentViewModel;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentMonthStepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentMonthStepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragmentViewModel;", "viewModel", "Ljava/text/DecimalFormat;", "c", "Ljava/text/DecimalFormat;", "df", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "e", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthStepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthStepFragment.kt\ncom/qcwireless/smart/ui/home/step/month/MonthStepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,165:1\n54#2,3:166\n*S KotlinDebug\n*F\n+ 1 MonthStepFragment.kt\ncom/qcwireless/smart/ui/home/step/month/MonthStepFragment\n*L\n38#1:166,3\n*E\n"})
public final class MonthStepFragment extends BaseFragment {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentMonthStepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DecimalFormat df;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil date;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MonthStepFragment newInstance() {
            return new MonthStepFragment();
        }

        private Companion() {
        }
    }

    public MonthStepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MonthStepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.step.month.MonthStepFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.step.month.MonthStepFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MonthStepFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MonthStepFragmentViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MonthStepFragmentViewModel getViewModel() {
        return (MonthStepFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$1(MonthStepFragment this$0, QStepMonthHistoryBarChart.StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (stepDataBean != null) {
            FragmentMonthStepBinding fragmentMonthStepBinding = this$0.binding;
            if (fragmentMonthStepBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthStepBinding = null;
            }
            try {
                fragmentMonthStepBinding.i.setText(String.valueOf(stepDataBean.getSteps()));
                fragmentMonthStepBinding.k.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(stepDataBean.getTimeStamp(), true)));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$2(MonthStepFragment this$0, View view) {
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
    public static final void loadDataOnce$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        this.df = decimalFormat;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
        DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(new DateUtil());
        DateUtil lastDayOfMonth = DateUtil.getLastDayOfMonth(new DateUtil());
        Intrinsics.checkNotNull(firstDayOfMonth);
        this.date = firstDayOfMonth;
        MonthStepFragmentViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(lastDayOfMonth);
        viewModel.queryHistoryStepsByDate(firstDayOfMonth, lastDayOfMonth);
        final FragmentMonthStepBinding fragmentMonthStepBinding = this.binding;
        if (fragmentMonthStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthStepBinding = null;
        }
        fragmentMonthStepBinding.c.setMonth(this.date);
        fragmentMonthStepBinding.c.setDateListener(new QDateMonthSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.step.month.MonthStepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                this.a.date = dateUtil;
                fragmentMonthStepBinding.c.setMonth(this.a.date);
                DateUtil firstDayOfMonth2 = DateUtil.getFirstDayOfMonth(dateUtil);
                DateUtil lastDayOfMonth2 = DateUtil.getLastDayOfMonth(dateUtil);
                MonthStepFragmentViewModel viewModel2 = this.a.getViewModel();
                Intrinsics.checkNotNull(firstDayOfMonth2);
                Intrinsics.checkNotNull(lastDayOfMonth2);
                viewModel2.queryHistoryStepsByDate(firstDayOfMonth2, lastDayOfMonth2);
            }
        });
        fragmentMonthStepBinding.b.setListener(new QStepMonthHistoryBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.l7.a
            @Override // com.qcwireless.smart.ui.base.view.QStepMonthHistoryBarChart.OnSelectedListener
            public final void onSelected(QStepMonthHistoryBarChart.StepDataBean stepDataBean) {
                MonthStepFragment.loadDataOnce$lambda$3$lambda$1(this.a, stepDataBean);
            }
        });
        fragmentMonthStepBinding.c.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.l7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthStepFragment.loadDataOnce$lambda$3$lambda$2(this.a, view);
            }
        });
        LiveData<MonthStepFragmentViewModel.MonthStepUI> uiState = getViewModel().getUiState();
        final Function1<MonthStepFragmentViewModel.MonthStepUI, Unit> function1 = new Function1<MonthStepFragmentViewModel.MonthStepUI, Unit>() { // from class: com.qcwireless.smart.ui.home.step.month.MonthStepFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthStepFragmentViewModel.MonthStepUI monthStepUI) {
                invoke2(monthStepUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MonthStepFragmentViewModel.MonthStepUI monthStepUI) {
                if (monthStepUI != null) {
                    FragmentMonthStepBinding fragmentMonthStepBinding2 = MonthStepFragment.this.binding;
                    FragmentMonthStepBinding fragmentMonthStepBinding3 = null;
                    if (fragmentMonthStepBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthStepBinding2 = null;
                    }
                    fragmentMonthStepBinding2.b.setData(monthStepUI.getData());
                    int steps = 0;
                    int calorie = 0;
                    float fFloatValue = 0.0f;
                    int i = 0;
                    for (QStepMonthHistoryBarChart.StepDataBean stepDataBean : monthStepUI.getData()) {
                        if (stepDataBean.getSteps() > 0) {
                            i++;
                        }
                        steps += stepDataBean.getSteps();
                        fFloatValue += new BigDecimal(String.valueOf((stepDataBean.getDistance() * 1.0f) / 1000)).setScale(2, RoundingMode.HALF_UP).floatValue();
                        calorie += stepDataBean.getCalorie() / 1000;
                    }
                    FragmentMonthStepBinding fragmentMonthStepBinding4 = MonthStepFragment.this.binding;
                    if (fragmentMonthStepBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthStepBinding4 = null;
                    }
                    fragmentMonthStepBinding4.g.setTitleValue(String.valueOf(steps));
                    if (i > 0) {
                        FragmentMonthStepBinding fragmentMonthStepBinding5 = MonthStepFragment.this.binding;
                        if (fragmentMonthStepBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthStepBinding5 = null;
                        }
                        fragmentMonthStepBinding5.d.setTitleValue(String.valueOf(Math.round(steps / (i * 1.0f))));
                    } else {
                        FragmentMonthStepBinding fragmentMonthStepBinding6 = MonthStepFragment.this.binding;
                        if (fragmentMonthStepBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthStepBinding6 = null;
                        }
                        fragmentMonthStepBinding6.d.setTitleValue("0");
                    }
                    FragmentMonthStepBinding fragmentMonthStepBinding7 = MonthStepFragment.this.binding;
                    if (fragmentMonthStepBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthStepBinding7 = null;
                    }
                    fragmentMonthStepBinding7.e.setTitleValue(String.valueOf(calorie));
                    if (UserConfig.INSTANCE.getInstance().getMetric()) {
                        float fFloatValue2 = new BigDecimal(String.valueOf(fFloatValue)).setScale(2, RoundingMode.HALF_UP).floatValue();
                        FragmentMonthStepBinding fragmentMonthStepBinding8 = MonthStepFragment.this.binding;
                        if (fragmentMonthStepBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthStepBinding8 = null;
                        }
                        fragmentMonthStepBinding8.f.setTitleValue(String.valueOf(fFloatValue2));
                        FragmentMonthStepBinding fragmentMonthStepBinding9 = MonthStepFragment.this.binding;
                        if (fragmentMonthStepBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentMonthStepBinding3 = fragmentMonthStepBinding9;
                        }
                        QStepComponentView qStepComponentView = fragmentMonthStepBinding3.f;
                        String string = MonthStepFragment.this.getString(R.string.qc_text_88);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        qStepComponentView.setTitleUnit(string);
                        return;
                    }
                    float fFloatValue3 = new BigDecimal(String.valueOf(MetricUtilsKt.kmToIn(fFloatValue))).setScale(2, RoundingMode.HALF_UP).floatValue();
                    FragmentMonthStepBinding fragmentMonthStepBinding10 = MonthStepFragment.this.binding;
                    if (fragmentMonthStepBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthStepBinding10 = null;
                    }
                    fragmentMonthStepBinding10.f.setTitleValue(String.valueOf(fFloatValue3));
                    FragmentMonthStepBinding fragmentMonthStepBinding11 = MonthStepFragment.this.binding;
                    if (fragmentMonthStepBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMonthStepBinding3 = fragmentMonthStepBinding11;
                    }
                    QStepComponentView qStepComponentView2 = fragmentMonthStepBinding3.f;
                    String string2 = MonthStepFragment.this.getString(R.string.qc_text_358);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    qStepComponentView2.setTitleUnit(string2);
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.l7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthStepFragment.loadDataOnce$lambda$4(function1, obj);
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
        FragmentMonthStepBinding fragmentMonthStepBindingInflate = FragmentMonthStepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMonthStepBindingInflate, "inflate(...)");
        this.binding = fragmentMonthStepBindingInflate;
        EventBus.getDefault().register(this);
        FragmentMonthStepBinding fragmentMonthStepBinding = this.binding;
        if (fragmentMonthStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthStepBinding = null;
        }
        return fragmentMonthStepBinding.getRoot();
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
            try {
                DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(this.date);
                DateUtil lastDayOfMonth = DateUtil.getLastDayOfMonth(this.date);
                FragmentMonthStepBinding fragmentMonthStepBinding = this.binding;
                if (fragmentMonthStepBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthStepBinding = null;
                }
                fragmentMonthStepBinding.c.setMonth(this.date);
                XLog.i(this.date.getY_M_D());
                MonthStepFragmentViewModel viewModel = getViewModel();
                Intrinsics.checkNotNull(firstDayOfMonth);
                Intrinsics.checkNotNull(lastDayOfMonth);
                viewModel.queryHistoryStepsByDate(firstDayOfMonth, lastDayOfMonth);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
