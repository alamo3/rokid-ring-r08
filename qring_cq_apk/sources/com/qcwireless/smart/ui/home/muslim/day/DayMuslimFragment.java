package com.qcwireless.smart.ui.home.muslim.day;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.ICommandResponse;
import com.oudmon.ble.base.communication.req.MuslimTargetReq;
import com.oudmon.ble.base.communication.rsp.BaseRspCmd;
import com.oudmon.ble.base.communication.rsp.MuslimTargetRsp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.MuslimDataDeleteEvent;
import com.qcwireless.smart.base.event.MuslimDataEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.databinding.FragmentDayMuslimBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QMuslimBarChart;
import com.qcwireless.smart.ui.home.muslim.MuslimActivity;
import com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragment;
import com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragmentViewModel;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0003R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010&\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010*\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010%R\u0016\u0010,\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentDayMuslimBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDayMuslimBinding;", "binding", "Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragmentViewModel;", "viewModel", "Lcom/oudmon/qc_utils/date/DateUtil;", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "", "d", "I", "totalPressure", "e", "minPressure", "f", "maxPressure", "g", "totalIndex", "h", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDayMuslimFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DayMuslimFragment.kt\ncom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,214:1\n54#2,3:215\n*S KotlinDebug\n*F\n+ 1 DayMuslimFragment.kt\ncom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment\n*L\n35#1:215,3\n*E\n"})
public final class DayMuslimFragment extends BaseFragment {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDayMuslimBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int totalPressure;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int minPressure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int maxPressure;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int totalIndex;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/muslim/day/DayMuslimFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DayMuslimFragment newInstance() {
            return new DayMuslimFragment();
        }

        private Companion() {
        }
    }

    public DayMuslimFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DayMuslimFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DayMuslimFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DayMuslimFragmentViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
        this.minPressure = 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DayMuslimFragmentViewModel getViewModel() {
        return (DayMuslimFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$0(MuslimTargetRsp muslimTargetRsp) {
        XLog.i(muslimTargetRsp);
        if (muslimTargetRsp.getMuslimTarget() == 0) {
            UserConfig.Companion companion = UserConfig.INSTANCE;
            companion.getInstance().setMuslimCustomTarget(3000);
            companion.getInstance().setMuslimDefaultTarget(3000);
            companion.getInstance().save();
            return;
        }
        UserConfig.Companion companion2 = UserConfig.INSTANCE;
        companion2.getInstance().setMuslimCustomTarget(muslimTargetRsp.getMuslimTarget());
        companion2.getInstance().setMuslimDefaultTarget(muslimTargetRsp.getMuslimTarget());
        companion2.getInstance().save();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$1(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4$lambda$2(DayMuslimFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimActivity");
        ((MuslimActivity) activity).doCalendar(this$0.date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4$lambda$3(DayMuslimFragment this$0, QMuslimBarChart.MuslimDataBean muslimDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentDayMuslimBinding fragmentDayMuslimBinding = null;
        if (muslimDataBean == null) {
            FragmentDayMuslimBinding fragmentDayMuslimBinding2 = this$0.binding;
            if (fragmentDayMuslimBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayMuslimBinding2 = null;
            }
            TextView textView = fragmentDayMuslimBinding2.p;
            String strDayMinToStr = DateUtil.dayMinToStr(new DateUtil().getTodayMin());
            Intrinsics.checkNotNullExpressionValue(strDayMinToStr, "dayMinToStr(...)");
            textView.setText(String.valueOf(Integer.parseInt(strDayMinToStr)));
            FragmentDayMuslimBinding fragmentDayMuslimBinding3 = this$0.binding;
            if (fragmentDayMuslimBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayMuslimBinding = fragmentDayMuslimBinding3;
            }
            fragmentDayMuslimBinding.p.setText("");
            return;
        }
        if (muslimDataBean.getNumber() > 0) {
            FragmentDayMuslimBinding fragmentDayMuslimBinding4 = this$0.binding;
            if (fragmentDayMuslimBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDayMuslimBinding4 = null;
            }
            fragmentDayMuslimBinding4.p.setText(DateUtil.dayMinToStr((int) (muslimDataBean.getTimeStamp() / ((long) 60))));
            FragmentDayMuslimBinding fragmentDayMuslimBinding5 = this$0.binding;
            if (fragmentDayMuslimBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDayMuslimBinding = fragmentDayMuslimBinding5;
            }
            fragmentDayMuslimBinding.j.setText(String.valueOf(muslimDataBean.getNumber()));
            return;
        }
        FragmentDayMuslimBinding fragmentDayMuslimBinding6 = this$0.binding;
        if (fragmentDayMuslimBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayMuslimBinding6 = null;
        }
        fragmentDayMuslimBinding6.j.setText("0");
        FragmentDayMuslimBinding fragmentDayMuslimBinding7 = this$0.binding;
        if (fragmentDayMuslimBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDayMuslimBinding = fragmentDayMuslimBinding7;
        }
        fragmentDayMuslimBinding.p.setText(DateUtil.dayMinToStr((int) (muslimDataBean.getTimeStamp() / ((long) 60))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        CommandHandle.getInstance().executeReqCmd(new MuslimTargetReq(), new ICommandResponse() { // from class: com.realsil.sdk.bbpro.t6.a
            @Override // com.oudmon.ble.base.communication.ICommandResponse
            public final void onDataResponse(BaseRspCmd baseRspCmd) {
                DayMuslimFragment.loadDataOnce$lambda$0((MuslimTargetRsp) baseRspCmd);
            }
        });
        LiveData<DayMuslimFragmentViewModel.DayPressureUI> uiState = getViewModel().getUiState();
        final Function1<DayMuslimFragmentViewModel.DayPressureUI, Unit> function1 = new Function1<DayMuslimFragmentViewModel.DayPressureUI, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DayMuslimFragmentViewModel.DayPressureUI dayPressureUI) {
                invoke2(dayPressureUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DayMuslimFragmentViewModel.DayPressureUI dayPressureUI) {
                FragmentDayMuslimBinding fragmentDayMuslimBinding = DayMuslimFragment.this.binding;
                FragmentDayMuslimBinding fragmentDayMuslimBinding2 = null;
                if (fragmentDayMuslimBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayMuslimBinding = null;
                }
                fragmentDayMuslimBinding.f.setData(dayPressureUI.getData());
                DayMuslimFragment.this.totalIndex = 0;
                DayMuslimFragment.this.totalPressure = 0;
                DayMuslimFragment.this.minPressure = 1000;
                DayMuslimFragment.this.maxPressure = 0;
                List<QMuslimBarChart.MuslimDataBean> data = dayPressureUI.getData();
                DayMuslimFragment dayMuslimFragment = DayMuslimFragment.this;
                for (QMuslimBarChart.MuslimDataBean muslimDataBean : data) {
                    if (muslimDataBean.getNumber() > 0) {
                        muslimDataBean.getTimeStamp();
                    }
                    if (muslimDataBean.getNumber() < dayMuslimFragment.minPressure) {
                        dayMuslimFragment.minPressure = muslimDataBean.getNumber();
                    }
                    if (muslimDataBean.getNumber() > dayMuslimFragment.maxPressure) {
                        dayMuslimFragment.maxPressure = muslimDataBean.getNumber();
                    }
                    dayMuslimFragment.totalPressure += muslimDataBean.getNumber();
                    if (muslimDataBean.getNumber() > 0) {
                        dayMuslimFragment.totalIndex++;
                    }
                }
                if (dayPressureUI.getData().isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < 24; i++) {
                        arrayList.add(new QMuslimBarChart.MuslimDataBean(i * 3600, 0));
                    }
                    FragmentDayMuslimBinding fragmentDayMuslimBinding3 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding3 = null;
                    }
                    fragmentDayMuslimBinding3.f.setData(arrayList);
                    FragmentDayMuslimBinding fragmentDayMuslimBinding4 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding4 = null;
                    }
                    fragmentDayMuslimBinding4.i.setText("0");
                    FragmentDayMuslimBinding fragmentDayMuslimBinding5 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding5 = null;
                    }
                    fragmentDayMuslimBinding5.o.setText("0");
                    FragmentDayMuslimBinding fragmentDayMuslimBinding6 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding6 = null;
                    }
                    fragmentDayMuslimBinding6.m.setText("0");
                    if (DayMuslimFragment.this.date.isToday()) {
                        Activity activity = DayMuslimFragment.this.getActivity();
                        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimActivity");
                        ((MuslimActivity) activity).updateTotal("0");
                    }
                    FragmentDayMuslimBinding fragmentDayMuslimBinding7 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding7 = null;
                    }
                    fragmentDayMuslimBinding7.p.setText(DateUtil.dayMinToStr(new DateUtil().getHour() * 60));
                    FragmentDayMuslimBinding fragmentDayMuslimBinding8 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayMuslimBinding2 = fragmentDayMuslimBinding8;
                    }
                    fragmentDayMuslimBinding2.j.setText("--");
                    return;
                }
                XLog.i(DayMuslimFragment.this.date.getY_M_D());
                if (DayMuslimFragment.this.date.isToday()) {
                    Activity activity2 = DayMuslimFragment.this.getActivity();
                    Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimActivity");
                    ((MuslimActivity) activity2).updateTotal(String.valueOf(DayMuslimFragment.this.totalPressure));
                }
                if (DayMuslimFragment.this.totalIndex <= 0) {
                    FragmentDayMuslimBinding fragmentDayMuslimBinding9 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding9 = null;
                    }
                    fragmentDayMuslimBinding9.i.setText("0");
                    FragmentDayMuslimBinding fragmentDayMuslimBinding10 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDayMuslimBinding10 = null;
                    }
                    fragmentDayMuslimBinding10.o.setText("0");
                    FragmentDayMuslimBinding fragmentDayMuslimBinding11 = DayMuslimFragment.this.binding;
                    if (fragmentDayMuslimBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDayMuslimBinding2 = fragmentDayMuslimBinding11;
                    }
                    fragmentDayMuslimBinding2.m.setText("0");
                    return;
                }
                XLog.i(DayMuslimFragment.this.totalPressure + "----" + DayMuslimFragment.this.totalIndex);
                FragmentDayMuslimBinding fragmentDayMuslimBinding12 = DayMuslimFragment.this.binding;
                if (fragmentDayMuslimBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayMuslimBinding12 = null;
                }
                fragmentDayMuslimBinding12.i.setText(String.valueOf(MathKt.roundToInt((DayMuslimFragment.this.totalPressure * 1.0f) / DayMuslimFragment.this.totalIndex)));
                FragmentDayMuslimBinding fragmentDayMuslimBinding13 = DayMuslimFragment.this.binding;
                if (fragmentDayMuslimBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayMuslimBinding13 = null;
                }
                fragmentDayMuslimBinding13.o.setText(String.valueOf(DayMuslimFragment.this.minPressure));
                FragmentDayMuslimBinding fragmentDayMuslimBinding14 = DayMuslimFragment.this.binding;
                if (fragmentDayMuslimBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDayMuslimBinding2 = fragmentDayMuslimBinding14;
                }
                fragmentDayMuslimBinding2.m.setText(String.valueOf(DayMuslimFragment.this.maxPressure));
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t6.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DayMuslimFragment.loadDataOnce$lambda$1(function1, obj);
            }
        });
        getViewModel().queryLastData();
        final FragmentDayMuslimBinding fragmentDayMuslimBinding = this.binding;
        if (fragmentDayMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayMuslimBinding = null;
        }
        fragmentDayMuslimBinding.e.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragment$loadDataOnce$3$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                fragmentDayMuslimBinding.e.setDateUtil(dateUtil);
                this.getViewModel().queryPressureByDate(dateUtil);
                this.getViewModel().syncTodayDataOnly();
                this.date = dateUtil;
                Activity activity = this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.muslim.MuslimActivity");
                ((MuslimActivity) activity).clickDate(this.date);
            }
        });
        fragmentDayMuslimBinding.e.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.t6.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DayMuslimFragment.loadDataOnce$lambda$4$lambda$2(this.a, view);
            }
        });
        fragmentDayMuslimBinding.f.setListener(new QMuslimBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.t6.d
            @Override // com.qcwireless.smart.ui.base.view.QMuslimBarChart.OnSelectedListener
            public final void onSelected(QMuslimBarChart.MuslimDataBean muslimDataBean) {
                DayMuslimFragment.loadDataOnce$lambda$4$lambda$3(this.a, muslimDataBean);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function12 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.muslim.day.DayMuslimFragment.loadDataOnce.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DateUtil dateUtil) {
                invoke2(dateUtil);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DateUtil dateUtil) {
                FragmentDayMuslimBinding fragmentDayMuslimBinding2 = DayMuslimFragment.this.binding;
                if (fragmentDayMuslimBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDayMuslimBinding2 = null;
                }
                QDateSwitchView qDateSwitchView = fragmentDayMuslimBinding2.e;
                Intrinsics.checkNotNull(dateUtil);
                qDateSwitchView.setDateUtil(dateUtil);
                DayMuslimFragment.this.getViewModel().queryPressureByDate(dateUtil);
                DayMuslimFragment.this.date = dateUtil;
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.t6.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DayMuslimFragment.loadDataOnce$lambda$5(function12, obj);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentDayMuslimBinding fragmentDayMuslimBindingInflate = FragmentDayMuslimBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDayMuslimBindingInflate, "inflate(...)");
        this.binding = fragmentDayMuslimBindingInflate;
        EventBus.getDefault().register(this);
        FragmentDayMuslimBinding fragmentDayMuslimBinding = this.binding;
        if (fragmentDayMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayMuslimBinding = null;
        }
        return fragmentDayMuslimBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (!(messageEvent instanceof CalendarNotifyEvent)) {
            if (messageEvent instanceof MuslimDataEvent) {
                if (((MuslimDataEvent) messageEvent).getTab()) {
                    getViewModel().syncTodayData(this.date);
                    return;
                }
                return;
            } else {
                if (messageEvent instanceof MuslimDataDeleteEvent) {
                    getViewModel().syncTodayData(this.date);
                    return;
                }
                return;
            }
        }
        DateUtil date = ((CalendarNotifyEvent) messageEvent).getDate();
        this.date = date;
        FragmentDayMuslimBinding fragmentDayMuslimBinding = this.binding;
        if (fragmentDayMuslimBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDayMuslimBinding = null;
        }
        fragmentDayMuslimBinding.e.setDateUtil(date);
        XLog.i(this.date.getY_M_D());
        getViewModel().queryPressureByDate(this.date);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getViewModel().syncTodayData(this.date);
    }
}
