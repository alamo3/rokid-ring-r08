package com.qcwireless.smart.ui.home.muslim.month;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.communication.rsp.MuslimRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MuslimDataDeleteEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.databinding.FragmentMonthMuslimBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult;
import com.qcwireless.smart.ui.base.repository.healthy.MuslimRepository;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QMuslimMonthHistoryBarChart;
import com.qcwireless.smart.ui.home.muslim.MuslimActivity;
import com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment;
import com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragmentViewModel;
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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010 R\u0016\u0010%\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010 R\u0016\u0010'\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010 R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentMonthMuslimBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentMonthMuslimBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragmentViewModel;", "viewModel", "", "c", "I", "totalPressure", "d", "minPressure", "e", "maxPressure", "f", "totalIndex", "Lcom/oudmon/qc_utils/date/DateUtil;", "g", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "h", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthMuslimFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthMuslimFragment.kt\ncom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,160:1\n54#2,3:161\n*S KotlinDebug\n*F\n+ 1 MonthMuslimFragment.kt\ncom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment\n*L\n32#1:161,3\n*E\n"})
public final class MonthMuslimFragment extends BaseFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentMonthMuslimBinding binding;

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

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/muslim/month/MonthMuslimFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MonthMuslimFragment newInstance() {
            return new MonthMuslimFragment();
        }

        private Companion() {
        }
    }

    public MonthMuslimFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MonthMuslimFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MonthMuslimFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MonthMuslimFragmentViewModel.class), qualifier, b);
            }
        });
        this.minPressure = 10000;
        this.maxPressure = 1;
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MonthMuslimFragmentViewModel getViewModel() {
        return (MonthMuslimFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$0(MonthMuslimFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimActivity");
        ((MuslimActivity) activity).doCalendar(new DateUtil());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$2(MonthMuslimFragment this$0, QMuslimMonthHistoryBarChart.MuslimDataBean muslimDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (muslimDataBean != null) {
            FragmentMonthMuslimBinding fragmentMonthMuslimBinding = this$0.binding;
            if (fragmentMonthMuslimBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthMuslimBinding = null;
            }
            try {
                fragmentMonthMuslimBinding.j.setText(String.valueOf(muslimDataBean.getNumber()));
                fragmentMonthMuslimBinding.p.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(muslimDataBean.getTimeStamp(), true)));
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
        MonthMuslimFragmentViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(lastDayOfMonth);
        viewModel.queryHistoryPressureByDate(firstDayOfMonth, lastDayOfMonth);
        FragmentMonthMuslimBinding fragmentMonthMuslimBinding = this.binding;
        if (fragmentMonthMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthMuslimBinding = null;
        }
        fragmentMonthMuslimBinding.e.setMonth(new DateUtil());
        fragmentMonthMuslimBinding.e.setDateListener(new QDateMonthSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                DateUtil firstDayOfMonth2 = DateUtil.getFirstDayOfMonth(dateUtil);
                DateUtil lastDayOfMonth2 = DateUtil.getLastDayOfMonth(dateUtil);
                MonthMuslimFragmentViewModel viewModel2 = this.a.getViewModel();
                Intrinsics.checkNotNull(firstDayOfMonth2);
                Intrinsics.checkNotNull(lastDayOfMonth2);
                viewModel2.queryHistoryPressureByDate(firstDayOfMonth2, lastDayOfMonth2);
            }
        });
        fragmentMonthMuslimBinding.e.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.v6.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthMuslimFragment.loadDataOnce$lambda$3$lambda$0(this.a, view);
            }
        });
        fragmentMonthMuslimBinding.f.setListener(new QMuslimMonthHistoryBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.v6.b
            @Override // com.qcwireless.smart.ui.base.view.QMuslimMonthHistoryBarChart.OnSelectedListener
            public final void onSelected(QMuslimMonthHistoryBarChart.MuslimDataBean muslimDataBean) {
                MonthMuslimFragment.loadDataOnce$lambda$3$lambda$2(this.a, muslimDataBean);
            }
        });
        LiveData<MonthMuslimFragmentViewModel.MonthPressureUI> uiState = getViewModel().getUiState();
        final Function1<MonthMuslimFragmentViewModel.MonthPressureUI, Unit> function1 = new Function1<MonthMuslimFragmentViewModel.MonthPressureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthMuslimFragmentViewModel.MonthPressureUI monthPressureUI) {
                invoke2(monthPressureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MonthMuslimFragmentViewModel.MonthPressureUI monthPressureUI) {
                XLog.i(new Gson().toJson(monthPressureUI));
                if (monthPressureUI != null) {
                    FragmentMonthMuslimBinding fragmentMonthMuslimBinding2 = MonthMuslimFragment.this.binding;
                    FragmentMonthMuslimBinding fragmentMonthMuslimBinding3 = null;
                    if (fragmentMonthMuslimBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthMuslimBinding2 = null;
                    }
                    fragmentMonthMuslimBinding2.f.setData(monthPressureUI.getData());
                    MonthMuslimFragment.this.totalIndex = 0;
                    MonthMuslimFragment.this.totalPressure = 0;
                    MonthMuslimFragment.this.minPressure = 10000;
                    MonthMuslimFragment.this.maxPressure = 0;
                    List<QMuslimMonthHistoryBarChart.MuslimDataBean> data = monthPressureUI.getData();
                    MonthMuslimFragment monthMuslimFragment = MonthMuslimFragment.this;
                    for (QMuslimMonthHistoryBarChart.MuslimDataBean muslimDataBean : data) {
                        int i = monthMuslimFragment.minPressure;
                        int number = muslimDataBean.getNumber();
                        if (1 <= number && number < i) {
                            monthMuslimFragment.minPressure = muslimDataBean.getNumber();
                        }
                        if (muslimDataBean.getNumber() > monthMuslimFragment.maxPressure) {
                            monthMuslimFragment.maxPressure = muslimDataBean.getNumber();
                        }
                        monthMuslimFragment.totalPressure += muslimDataBean.getNumber();
                        if (muslimDataBean.getNumber() > 0) {
                            monthMuslimFragment.totalIndex++;
                        }
                    }
                    if (monthPressureUI.getData().isEmpty()) {
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding4 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthMuslimBinding4 = null;
                        }
                        fragmentMonthMuslimBinding4.f.setData(new ArrayList());
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding5 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthMuslimBinding5 = null;
                        }
                        fragmentMonthMuslimBinding5.i.setText("--");
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding6 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthMuslimBinding6 = null;
                        }
                        fragmentMonthMuslimBinding6.o.setText("--");
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding7 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentMonthMuslimBinding3 = fragmentMonthMuslimBinding7;
                        }
                        fragmentMonthMuslimBinding3.m.setText("--");
                        return;
                    }
                    if (MonthMuslimFragment.this.totalIndex > 0) {
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding8 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthMuslimBinding8 = null;
                        }
                        fragmentMonthMuslimBinding8.i.setText(String.valueOf(MathKt.roundToInt((MonthMuslimFragment.this.totalPressure * 1.0f) / MonthMuslimFragment.this.totalIndex)));
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding9 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentMonthMuslimBinding9 = null;
                        }
                        fragmentMonthMuslimBinding9.o.setText(String.valueOf(MonthMuslimFragment.this.minPressure));
                        FragmentMonthMuslimBinding fragmentMonthMuslimBinding10 = MonthMuslimFragment.this.binding;
                        if (fragmentMonthMuslimBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentMonthMuslimBinding3 = fragmentMonthMuslimBinding10;
                        }
                        fragmentMonthMuslimBinding3.m.setText(String.valueOf(MonthMuslimFragment.this.maxPressure));
                        return;
                    }
                    FragmentMonthMuslimBinding fragmentMonthMuslimBinding11 = MonthMuslimFragment.this.binding;
                    if (fragmentMonthMuslimBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthMuslimBinding11 = null;
                    }
                    fragmentMonthMuslimBinding11.i.setText("--");
                    FragmentMonthMuslimBinding fragmentMonthMuslimBinding12 = MonthMuslimFragment.this.binding;
                    if (fragmentMonthMuslimBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthMuslimBinding12 = null;
                    }
                    fragmentMonthMuslimBinding12.o.setText("--");
                    FragmentMonthMuslimBinding fragmentMonthMuslimBinding13 = MonthMuslimFragment.this.binding;
                    if (fragmentMonthMuslimBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentMonthMuslimBinding3 = fragmentMonthMuslimBinding13;
                    }
                    fragmentMonthMuslimBinding3.m.setText("--");
                }
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.v6.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthMuslimFragment.loadDataOnce$lambda$4(function1, obj);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentMonthMuslimBinding fragmentMonthMuslimBindingInflate = FragmentMonthMuslimBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMonthMuslimBindingInflate, "inflate(...)");
        this.binding = fragmentMonthMuslimBindingInflate;
        EventBus.getDefault().register(this);
        FragmentMonthMuslimBinding fragmentMonthMuslimBinding = this.binding;
        if (fragmentMonthMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthMuslimBinding = null;
        }
        return fragmentMonthMuslimBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof MuslimDataDeleteEvent) {
            MuslimRepository.INSTANCE.getGetInstance().syncTodayMuslim(new BaseDeviceResult<MuslimRsp>() { // from class: com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment.onMessageEvent.1
                @Override // com.qcwireless.smart.ui.base.repository.base.BaseDeviceResult
                public void result(int errorCode, @NotNull MuslimRsp t) {
                    Intrinsics.checkNotNullParameter(t, "t");
                    final MonthMuslimFragment monthMuslimFragment = MonthMuslimFragment.this;
                    ThreadExtKt.ktxRunOnUi(this, new Function1<AnonymousClass1, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.month.MonthMuslimFragment$onMessageEvent$1$result$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(MonthMuslimFragment.AnonymousClass1 anonymousClass1) {
                            invoke2(anonymousClass1);
                            return Unit.a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull MonthMuslimFragment.AnonymousClass1 ktxRunOnUi) {
                            Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                            DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(new DateUtil());
                            DateUtil lastDayOfMonth = DateUtil.getLastDayOfMonth(new DateUtil());
                            MonthMuslimFragment monthMuslimFragment2 = monthMuslimFragment;
                            Intrinsics.checkNotNull(firstDayOfMonth);
                            monthMuslimFragment2.date = firstDayOfMonth;
                            MonthMuslimFragmentViewModel viewModel = monthMuslimFragment.getViewModel();
                            Intrinsics.checkNotNull(lastDayOfMonth);
                            viewModel.queryHistoryPressureByDate(firstDayOfMonth, lastDayOfMonth);
                        }
                    });
                }
            });
        }
    }
}
