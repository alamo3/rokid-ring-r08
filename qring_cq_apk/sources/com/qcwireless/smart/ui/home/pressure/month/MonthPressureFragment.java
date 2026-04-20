package com.qcwireless.smart.ui.home.pressure.month;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.databinding.FragmentMonthPressureBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QPressureMonthHistoryBarChart;
import com.qcwireless.smart.ui.base.view.QStepComponentView;
import com.qcwireless.smart.ui.home.pressure.RingPressureActivity;
import com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragment;
import com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragmentViewModel;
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
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 )2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010$\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006+"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/databinding/FragmentMonthPressureBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentMonthPressureBinding;", "binding", "Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragmentViewModel;", "viewModel", "", "c", "I", "totalPressure", "d", "minPressure", "e", "maxPressure", "f", "totalIndex", "Lcom/oudmon/qc_utils/date/DateUtil;", "g", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "h", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthPressureFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthPressureFragment.kt\ncom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,205:1\n54#2,3:206\n*S KotlinDebug\n*F\n+ 1 MonthPressureFragment.kt\ncom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment\n*L\n18#1:206,3\n*E\n"})
public final class MonthPressureFragment extends BaseFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentMonthPressureBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int totalPressure;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int minPressure;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int maxPressure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int totalIndex;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public DateUtil date;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/pressure/month/MonthPressureFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MonthPressureFragment newInstance() {
            return new MonthPressureFragment();
        }

        private Companion() {
        }
    }

    public MonthPressureFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MonthPressureFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MonthPressureFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MonthPressureFragmentViewModel.class), qualifier, b);
            }
        });
        this.minPressure = 100;
        this.maxPressure = 1;
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MonthPressureFragmentViewModel getViewModel() {
        return (MonthPressureFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$0(MonthPressureFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.pressure.RingPressureActivity");
        ((RingPressureActivity) activity).doCalendar(new DateUtil());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$2(MonthPressureFragment this$0, QPressureMonthHistoryBarChart.StepDataBean stepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (stepDataBean != null) {
            FragmentMonthPressureBinding fragmentMonthPressureBinding = this$0.binding;
            FragmentMonthPressureBinding fragmentMonthPressureBinding2 = null;
            if (fragmentMonthPressureBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthPressureBinding = null;
            }
            try {
                fragmentMonthPressureBinding.w.setText(String.valueOf(stepDataBean.getSteps()));
                fragmentMonthPressureBinding.C.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(stepDataBean.getTimeStamp(), true)));
                if (stepDataBean.getSteps() > 0) {
                    FragmentMonthPressureBinding fragmentMonthPressureBinding3 = this$0.binding;
                    if (fragmentMonthPressureBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding3 = null;
                    }
                    fragmentMonthPressureBinding3.w.setText(String.valueOf(stepDataBean.getSteps()));
                    FragmentMonthPressureBinding fragmentMonthPressureBinding4 = this$0.binding;
                    if (fragmentMonthPressureBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMonthPressureBinding2 = fragmentMonthPressureBinding4;
                    }
                    fragmentMonthPressureBinding2.x.setText(this$0.getString(R.string.qc_text_6666562));
                    return;
                }
                FragmentMonthPressureBinding fragmentMonthPressureBinding5 = this$0.binding;
                if (fragmentMonthPressureBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthPressureBinding5 = null;
                }
                fragmentMonthPressureBinding5.w.setText("--");
                FragmentMonthPressureBinding fragmentMonthPressureBinding6 = this$0.binding;
                if (fragmentMonthPressureBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentMonthPressureBinding2 = fragmentMonthPressureBinding6;
                }
                fragmentMonthPressureBinding2.x.setText("");
            } catch (Exception unused) {
            }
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
        DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(new DateUtil());
        DateUtil lastDayOfMonth = DateUtil.getLastDayOfMonth(new DateUtil());
        Intrinsics.checkNotNull(firstDayOfMonth);
        this.date = firstDayOfMonth;
        MonthPressureFragmentViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(lastDayOfMonth);
        viewModel.queryHistoryPressureByDate(firstDayOfMonth, lastDayOfMonth);
        FragmentMonthPressureBinding fragmentMonthPressureBinding = this.binding;
        if (fragmentMonthPressureBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthPressureBinding = null;
        }
        fragmentMonthPressureBinding.i.setMonth(new DateUtil());
        fragmentMonthPressureBinding.i.setDateListener(new QDateMonthSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                DateUtil firstDayOfMonth2 = DateUtil.getFirstDayOfMonth(dateUtil);
                DateUtil lastDayOfMonth2 = DateUtil.getLastDayOfMonth(dateUtil);
                MonthPressureFragmentViewModel viewModel2 = this.a.getViewModel();
                Intrinsics.checkNotNull(firstDayOfMonth2);
                Intrinsics.checkNotNull(lastDayOfMonth2);
                viewModel2.queryHistoryPressureByDate(firstDayOfMonth2, lastDayOfMonth2);
            }
        });
        fragmentMonthPressureBinding.i.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.z6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthPressureFragment.loadDataOnce$lambda$3$lambda$0(this.a, view);
            }
        });
        fragmentMonthPressureBinding.j.setListener(new QPressureMonthHistoryBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.z6.b
            @Override // com.qcwireless.smart.ui.base.view.QPressureMonthHistoryBarChart.OnSelectedListener
            public final void onSelected(QPressureMonthHistoryBarChart.StepDataBean stepDataBean) {
                MonthPressureFragment.loadDataOnce$lambda$3$lambda$2(this.a, stepDataBean);
            }
        });
        LiveData<MonthPressureFragmentViewModel.MonthPressureUI> uiState = getViewModel().getUiState();
        final Function1<MonthPressureFragmentViewModel.MonthPressureUI, Unit> function1 = new Function1<MonthPressureFragmentViewModel.MonthPressureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.pressure.month.MonthPressureFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthPressureFragmentViewModel.MonthPressureUI monthPressureUI) {
                invoke2(monthPressureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MonthPressureFragmentViewModel.MonthPressureUI monthPressureUI) {
                if (monthPressureUI != null) {
                    FragmentMonthPressureBinding fragmentMonthPressureBinding2 = MonthPressureFragment.this.binding;
                    FragmentMonthPressureBinding fragmentMonthPressureBinding3 = null;
                    if (fragmentMonthPressureBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding2 = null;
                    }
                    fragmentMonthPressureBinding2.j.setData(monthPressureUI.getData());
                    int i = 0;
                    MonthPressureFragment.this.totalIndex = 0;
                    MonthPressureFragment.this.totalPressure = 0;
                    MonthPressureFragment.this.minPressure = 100;
                    MonthPressureFragment.this.maxPressure = 0;
                    List<QPressureMonthHistoryBarChart.StepDataBean> data = monthPressureUI.getData();
                    MonthPressureFragment monthPressureFragment = MonthPressureFragment.this;
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    int i5 = 0;
                    for (QPressureMonthHistoryBarChart.StepDataBean stepDataBean : data) {
                        int i6 = monthPressureFragment.minPressure;
                        int steps = stepDataBean.getSteps();
                        if (1 <= steps && steps < i6) {
                            monthPressureFragment.minPressure = stepDataBean.getSteps();
                        }
                        if (stepDataBean.getSteps() > monthPressureFragment.maxPressure) {
                            monthPressureFragment.maxPressure = stepDataBean.getSteps();
                        }
                        monthPressureFragment.totalPressure += stepDataBean.getSteps();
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
                            monthPressureFragment.totalIndex++;
                        }
                    }
                    if (monthPressureUI.getData().isEmpty()) {
                        int[] iArr = {0, 0, 0, 0, 0};
                        FragmentMonthPressureBinding fragmentMonthPressureBinding4 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding4 = null;
                        }
                        fragmentMonthPressureBinding4.f.dataPressureInit(iArr);
                        FragmentMonthPressureBinding fragmentMonthPressureBinding5 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding5 = null;
                        }
                        fragmentMonthPressureBinding5.j.setData(new ArrayList());
                        FragmentMonthPressureBinding fragmentMonthPressureBinding6 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding6 = null;
                        }
                        fragmentMonthPressureBinding6.D.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding7 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding7 = null;
                        }
                        fragmentMonthPressureBinding7.E.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding8 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding8 = null;
                        }
                        fragmentMonthPressureBinding8.G.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding9 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding9 = null;
                        }
                        fragmentMonthPressureBinding9.H.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding10 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding10 = null;
                        }
                        fragmentMonthPressureBinding10.v.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding11 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding11 = null;
                        }
                        fragmentMonthPressureBinding11.B.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding12 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding12 = null;
                        }
                        fragmentMonthPressureBinding12.z.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding13 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding13 = null;
                        }
                        fragmentMonthPressureBinding13.h.setTitleValue("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding14 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding14 = null;
                        }
                        fragmentMonthPressureBinding14.h.setTitleUnit("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding15 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding15 = null;
                        }
                        fragmentMonthPressureBinding15.g.setTitleValue("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding16 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentMonthPressureBinding3 = fragmentMonthPressureBinding16;
                        }
                        fragmentMonthPressureBinding3.g.setTitleUnit("--");
                        return;
                    }
                    if (MonthPressureFragment.this.totalIndex > 0) {
                        FragmentMonthPressureBinding fragmentMonthPressureBinding17 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding17 = null;
                        }
                        fragmentMonthPressureBinding17.v.setText(String.valueOf(MathKt.roundToInt((MonthPressureFragment.this.totalPressure * 1.0f) / MonthPressureFragment.this.totalIndex)));
                        FragmentMonthPressureBinding fragmentMonthPressureBinding18 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding18 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding18 = null;
                        }
                        fragmentMonthPressureBinding18.B.setText(String.valueOf(MonthPressureFragment.this.minPressure));
                        FragmentMonthPressureBinding fragmentMonthPressureBinding19 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding19 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding19 = null;
                        }
                        fragmentMonthPressureBinding19.z.setText(String.valueOf(MonthPressureFragment.this.maxPressure));
                    } else {
                        FragmentMonthPressureBinding fragmentMonthPressureBinding20 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding20 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding20 = null;
                        }
                        fragmentMonthPressureBinding20.v.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding21 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding21 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding21 = null;
                        }
                        fragmentMonthPressureBinding21.B.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding22 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding22 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding22 = null;
                        }
                        fragmentMonthPressureBinding22.z.setText("--");
                    }
                    FragmentMonthPressureBinding fragmentMonthPressureBinding23 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding23 = null;
                    }
                    QStepComponentView qStepComponentView = fragmentMonthPressureBinding23.h;
                    String string = MonthPressureFragment.this.getString(R.string.qc_text_6666562);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    qStepComponentView.setTitleUnit(string);
                    FragmentMonthPressureBinding fragmentMonthPressureBinding24 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding24 = null;
                    }
                    QStepComponentView qStepComponentView2 = fragmentMonthPressureBinding24.g;
                    String string2 = MonthPressureFragment.this.getString(R.string.qc_text_6666562);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    qStepComponentView2.setTitleUnit(string2);
                    int[] iArr2 = {0, 0, 0, 0, 0};
                    iArr2[0] = i4;
                    iArr2[1] = i5;
                    iArr2[2] = i3;
                    iArr2[3] = i2;
                    int i7 = i4 + i5 + i3 + i2;
                    if (i7 <= 0) {
                        int[] iArr3 = {0, 0, 0, 0, 0};
                        FragmentMonthPressureBinding fragmentMonthPressureBinding25 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding25 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding25 = null;
                        }
                        fragmentMonthPressureBinding25.f.dataPressureInit(iArr3);
                        FragmentMonthPressureBinding fragmentMonthPressureBinding26 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding26 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding26 = null;
                        }
                        fragmentMonthPressureBinding26.D.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding27 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding27 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding27 = null;
                        }
                        fragmentMonthPressureBinding27.E.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding28 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding28 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding28 = null;
                        }
                        fragmentMonthPressureBinding28.G.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding29 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding29 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding29 = null;
                        }
                        fragmentMonthPressureBinding29.H.setText("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding30 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding30 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding30 = null;
                        }
                        fragmentMonthPressureBinding30.h.setTitleValue("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding31 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding31 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding31 = null;
                        }
                        fragmentMonthPressureBinding31.h.setTitleUnit("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding32 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding32 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthPressureBinding32 = null;
                        }
                        fragmentMonthPressureBinding32.g.setTitleValue("--");
                        FragmentMonthPressureBinding fragmentMonthPressureBinding33 = MonthPressureFragment.this.binding;
                        if (fragmentMonthPressureBinding33 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentMonthPressureBinding3 = fragmentMonthPressureBinding33;
                        }
                        fragmentMonthPressureBinding3.g.setTitleUnit("--");
                        return;
                    }
                    FragmentMonthPressureBinding fragmentMonthPressureBinding34 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding34 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding34 = null;
                    }
                    fragmentMonthPressureBinding34.f.dataPressureInit(iArr2);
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
                    FragmentMonthPressureBinding fragmentMonthPressureBinding35 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding35 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding35 = null;
                    }
                    fragmentMonthPressureBinding35.D.setText(i8 + "%");
                    FragmentMonthPressureBinding fragmentMonthPressureBinding36 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding36 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding36 = null;
                    }
                    fragmentMonthPressureBinding36.E.setText(i9 + "%");
                    FragmentMonthPressureBinding fragmentMonthPressureBinding37 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding37 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthPressureBinding37 = null;
                    }
                    fragmentMonthPressureBinding37.G.setText(i10 + "%");
                    FragmentMonthPressureBinding fragmentMonthPressureBinding38 = MonthPressureFragment.this.binding;
                    if (fragmentMonthPressureBinding38 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMonthPressureBinding3 = fragmentMonthPressureBinding38;
                    }
                    fragmentMonthPressureBinding3.H.setText(i + "%");
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.z6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthPressureFragment.loadDataOnce$lambda$4(function1, obj);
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
        FragmentMonthPressureBinding fragmentMonthPressureBindingInflate = FragmentMonthPressureBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMonthPressureBindingInflate, "inflate(...)");
        this.binding = fragmentMonthPressureBindingInflate;
        if (fragmentMonthPressureBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthPressureBindingInflate = null;
        }
        return fragmentMonthPressureBindingInflate.getRoot();
    }
}
