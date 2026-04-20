package com.qcwireless.smart.ui.home.sleep.day;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentDaySleepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import com.qcwireless.smart.ui.home.sleep.SleepActivity;
import com.qcwireless.smart.ui.home.sleep.aigo.AlSleepUtil;
import com.qcwireless.smart.ui.home.sleep.bean.SleepViewBean;
import com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment;
import com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel;
import java.util.ArrayList;
import java.util.Arrays;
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
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.math.MathKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 -2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006/"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/widget/TextView;", "view", "", "textView", "(Landroid/widget/TextView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "onDestroy", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "", "minute", "", "formatText", "(I)Ljava/lang/String;", "Lcom/qcwireless/smart/databinding/FragmentDaySleepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDaySleepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel;", "viewModel", "Lcom/oudmon/qc_utils/date/DateUtil;", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDaySleepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DaySleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/day/DaySleepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,572:1\n54#2,3:573\n*S KotlinDebug\n*F\n+ 1 DaySleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/day/DaySleepFragment\n*L\n65#1:573,3\n*E\n"})
public final class DaySleepFragment extends BaseFragment {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDaySleepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil date;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final DaySleepFragment newInstance() {
            return new DaySleepFragment();
        }

        private Companion() {
        }
    }

    public DaySleepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DaySleepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final DaySleepFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(DaySleepFragmentViewModel.class), qualifier, b);
            }
        });
        this.date = new DateUtil();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DaySleepFragmentViewModel getViewModel() {
        return (DaySleepFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$0(DaySleepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getActivity() instanceof MainActivity) {
            Activity activity = this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
            ((MainActivity) activity).doCalendar(2, this$0.date);
        } else if (this$0.getActivity() instanceof SleepActivity) {
            Activity activity2 = this$0.getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.sleep.SleepActivity");
            ((SleepActivity) activity2).doCalendar(this$0.date);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$1(FragmentDaySleepBinding this_run, DaySleepFragment this$0, QSleepBarChart.SleepDataBean sleepDataBean) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (sleepDataBean == null) {
            this_run.M0.setText("");
            return;
        }
        DateUtil dateUtil = new DateUtil(sleepDataBean.getSleepStart(), true);
        DateUtil dateUtil2 = new DateUtil(sleepDataBean.getSleepEnd(), true);
        this_run.M0.setText(dateUtil.getHHmmDate() + "~" + dateUtil2.getHHmmDate());
        this_run.L0.setText(String.valueOf((sleepDataBean.getSleepEnd() - sleepDataBean.getSleepStart()) / ((long) 60)));
        int type = sleepDataBean.getType();
        if (type == 1) {
            this_run.X0.setText(this$0.getString(R.string.qc_text_114));
            this_run.L0.setTextColor(SkinCompatResources.getColor(this$0.getActivity(), R.color.sleep_common_1));
            return;
        }
        if (type == 2) {
            this_run.X0.setText(this$0.getString(R.string.qc_text_115));
            this_run.L0.setTextColor(SkinCompatResources.getColor(this$0.getActivity(), R.color.sleep_common_1));
            return;
        }
        if (type == 3) {
            this_run.X0.setText(this$0.getString(R.string.qc_text_116));
            this_run.L0.setTextColor(SkinCompatResources.getColor(this$0.getActivity(), R.color.sleep_common_1));
        } else if (type == 4) {
            this_run.X0.setText("");
        } else {
            if (type != 5) {
                return;
            }
            this_run.X0.setText(this$0.getString(R.string.qc_text_80103));
            this_run.L0.setTextColor(SkinCompatResources.getColor(this$0.getActivity(), R.color.sleep_common_1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void textView(TextView view) {
        view.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        view.setSingleLine();
        view.setSelected(true);
        view.setFocusable(true);
        view.setFocusableInTouchMode(true);
    }

    @NotNull
    public final String formatText(int minute) {
        String string;
        String string2;
        String string3;
        int i = minute / 60;
        int i2 = minute % 60;
        if (i == 0) {
            if (i2 < 10) {
                string3 = "0" + i2;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(i2);
                string3 = sb.toString();
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string4 = getString(R.string.qc_text_8053);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String str = String.format(string4, Arrays.copyOf(new Object[]{string3}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        if (i < 10) {
            string = "0" + i;
        } else {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i);
            string = sb2.toString();
        }
        if (i2 < 10) {
            string2 = "0" + i2;
        } else {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(i2);
            string2 = sb3.toString();
        }
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
        String string5 = getString(R.string.qc_text_8052);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        String str2 = String.format(string5, Arrays.copyOf(new Object[]{string, string2}, 2));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        EventBus.getDefault().register(this);
        getViewModel().queryLastData();
        final FragmentDaySleepBinding fragmentDaySleepBinding = this.binding;
        if (fragmentDaySleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding = null;
        }
        if (UserConfig.INSTANCE.getInstance().getSupportRem()) {
            ViewKt.visible(fragmentDaySleepBinding.N0);
            ViewKt.visible(fragmentDaySleepBinding.m);
        } else {
            ViewKt.gone(fragmentDaySleepBinding.N0);
            ViewKt.gone(fragmentDaySleepBinding.m);
        }
        fragmentDaySleepBinding.E.setDateUtil(new DateUtil());
        fragmentDaySleepBinding.E.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                this.a.date = dateUtil;
                fragmentDaySleepBinding.E.setDateUtil(dateUtil);
                this.a.getViewModel().showDaySleepView(dateUtil);
            }
        });
        fragmentDaySleepBinding.E.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.c7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DaySleepFragment.loadDataOnce$lambda$2$lambda$0(this.a, view);
            }
        });
        TextView tvSleepType = fragmentDaySleepBinding.X0;
        Intrinsics.checkNotNullExpressionValue(tvSleepType, "tvSleepType");
        textView(tvSleepType);
        TextView tvSleepRapid = fragmentDaySleepBinding.N0;
        Intrinsics.checkNotNullExpressionValue(tvSleepRapid, "tvSleepRapid");
        textView(tvSleepRapid);
        fragmentDaySleepBinding.l.setListener(new QSleepBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.c7.b
            @Override // com.qcwireless.smart.ui.base.view.QSleepBarChart.OnSelectedListener
            public final void onSelected(QSleepBarChart.SleepDataBean sleepDataBean) {
                DaySleepFragment.loadDataOnce$lambda$2$lambda$1(fragmentDaySleepBinding, this, sleepDataBean);
            }
        });
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function1 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment.loadDataOnce.2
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
                DaySleepFragment daySleepFragment = DaySleepFragment.this;
                Intrinsics.checkNotNull(dateUtil);
                daySleepFragment.date = dateUtil;
                FragmentDaySleepBinding fragmentDaySleepBinding2 = DaySleepFragment.this.binding;
                FragmentDaySleepBinding fragmentDaySleepBinding3 = null;
                if (fragmentDaySleepBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding2 = null;
                }
                fragmentDaySleepBinding2.E.setDateUtil(dateUtil);
                DaySleepFragment.this.getViewModel().showDaySleepView(dateUtil);
                FragmentDaySleepBinding fragmentDaySleepBinding4 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding4 = null;
                }
                fragmentDaySleepBinding4.u.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.sleep_item_progress_7));
                FragmentDaySleepBinding fragmentDaySleepBinding5 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding5 = null;
                }
                fragmentDaySleepBinding5.w.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.sleep_item_progress_9));
                FragmentDaySleepBinding fragmentDaySleepBinding6 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding6 = null;
                }
                fragmentDaySleepBinding6.v.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.sleep_item_progress_10));
                FragmentDaySleepBinding fragmentDaySleepBinding7 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding7 = null;
                }
                fragmentDaySleepBinding7.x.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.sleep_item_progress_15));
                FragmentDaySleepBinding fragmentDaySleepBinding8 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding8 = null;
                }
                fragmentDaySleepBinding8.y.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding9 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding9 = null;
                }
                fragmentDaySleepBinding9.z.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding10 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding10 = null;
                }
                fragmentDaySleepBinding10.A.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding11 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding11 = null;
                }
                fragmentDaySleepBinding11.B.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding12 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding12 = null;
                }
                fragmentDaySleepBinding12.C.setBgColor(SkinCompatResources.getColor(DaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                DaySleepFragment daySleepFragment2 = DaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding13 = daySleepFragment2.binding;
                if (fragmentDaySleepBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding13 = null;
                }
                TextView tvSleepAwake1 = fragmentDaySleepBinding13.o0;
                Intrinsics.checkNotNullExpressionValue(tvSleepAwake1, "tvSleepAwake1");
                daySleepFragment2.textView(tvSleepAwake1);
                DaySleepFragment daySleepFragment3 = DaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding14 = daySleepFragment3.binding;
                if (fragmentDaySleepBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding14 = null;
                }
                TextView tvSleepLight1 = fragmentDaySleepBinding14.F0;
                Intrinsics.checkNotNullExpressionValue(tvSleepLight1, "tvSleepLight1");
                daySleepFragment3.textView(tvSleepLight1);
                DaySleepFragment daySleepFragment4 = DaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding15 = daySleepFragment4.binding;
                if (fragmentDaySleepBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding15 = null;
                }
                TextView tvSleepDeep1 = fragmentDaySleepBinding15.t0;
                Intrinsics.checkNotNullExpressionValue(tvSleepDeep1, "tvSleepDeep1");
                daySleepFragment4.textView(tvSleepDeep1);
                DaySleepFragment daySleepFragment5 = DaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding16 = daySleepFragment5.binding;
                if (fragmentDaySleepBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding16 = null;
                }
                TextView tvSleepScore2 = fragmentDaySleepBinding16.T0;
                Intrinsics.checkNotNullExpressionValue(tvSleepScore2, "tvSleepScore2");
                daySleepFragment5.textView(tvSleepScore2);
                DaySleepFragment daySleepFragment6 = DaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding17 = daySleepFragment6.binding;
                if (fragmentDaySleepBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDaySleepBinding3 = fragmentDaySleepBinding17;
                }
                TextView tvSleepRapid1 = fragmentDaySleepBinding3.O0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid1, "tvSleepRapid1");
                daySleepFragment6.textView(tvSleepRapid1);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DaySleepFragment.loadDataOnce$lambda$3(function1, obj);
            }
        });
        LiveData<DaySleepFragmentViewModel.DayStepUI> uiOtherDataDetail = getViewModel().getUiOtherDataDetail();
        final Function1<DaySleepFragmentViewModel.DayStepUI, Unit> function12 = new Function1<DaySleepFragmentViewModel.DayStepUI, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment.loadDataOnce.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DaySleepFragmentViewModel.DayStepUI dayStepUI) {
                invoke2(dayStepUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(DaySleepFragmentViewModel.DayStepUI dayStepUI) {
                FragmentDaySleepBinding fragmentDaySleepBinding2 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding2 = null;
                }
                DaySleepFragment daySleepFragment = DaySleepFragment.this;
                if (dayStepUI.getHasSleep() <= 0) {
                    TextView textView = fragmentDaySleepBinding2.i0;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String string = daySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                    fragmentDaySleepBinding2.A.setProgress(0);
                    fragmentDaySleepBinding2.k0.setText("--%");
                    fragmentDaySleepBinding2.B.setProgress(0);
                    fragmentDaySleepBinding2.m0.setText("--ms");
                    fragmentDaySleepBinding2.C.setProgress(0);
                    return;
                }
                if (dayStepUI.getHeart() > 0) {
                    TextView textView2 = fragmentDaySleepBinding2.i0;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String string2 = daySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{String.valueOf(dayStepUI.getHeart())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                    fragmentDaySleepBinding2.A.setProgress((dayStepUI.getHeart() * 100) / 80);
                } else {
                    TextView textView3 = fragmentDaySleepBinding2.i0;
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.a;
                    String string3 = daySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView3.setText(str3);
                    fragmentDaySleepBinding2.A.setProgress(0);
                }
                if (dayStepUI.getSpo2() > 0) {
                    fragmentDaySleepBinding2.k0.setText(dayStepUI.getSpo2() + "%");
                    fragmentDaySleepBinding2.B.setProgress(dayStepUI.getSpo2());
                } else {
                    fragmentDaySleepBinding2.k0.setText("--%");
                    fragmentDaySleepBinding2.B.setProgress(0);
                }
                if (dayStepUI.getHrv() <= 0) {
                    fragmentDaySleepBinding2.m0.setText("--ms");
                    fragmentDaySleepBinding2.C.setProgress(0);
                    return;
                }
                fragmentDaySleepBinding2.m0.setText(dayStepUI.getHrv() + "ms");
                fragmentDaySleepBinding2.C.setProgress((dayStepUI.getHrv() * 100) / 200);
            }
        };
        uiOtherDataDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DaySleepFragment.loadDataOnce$lambda$4(function12, obj);
            }
        });
        LiveData<SleepViewBean> uiState = getViewModel().getUiState();
        final Function1<SleepViewBean, Unit> function13 = new Function1<SleepViewBean, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment.loadDataOnce.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepViewBean sleepViewBean) {
                invoke2(sleepViewBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(final SleepViewBean sleepViewBean) {
                FragmentDaySleepBinding fragmentDaySleepBinding2 = DaySleepFragment.this.binding;
                if (fragmentDaySleepBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding2 = null;
                }
                DaySleepFragment daySleepFragment = DaySleepFragment.this;
                int[] iArr = {0, 0, 0, 0, 0};
                if (UserConfig.INSTANCE.getInstance().getSupportRem()) {
                    FragmentDaySleepBinding fragmentDaySleepBinding3 = daySleepFragment.binding;
                    if (fragmentDaySleepBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding3 = null;
                    }
                    ViewKt.visible(fragmentDaySleepBinding3.N0);
                    FragmentDaySleepBinding fragmentDaySleepBinding4 = daySleepFragment.binding;
                    if (fragmentDaySleepBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding4 = null;
                    }
                    ViewKt.visible(fragmentDaySleepBinding4.m);
                } else {
                    FragmentDaySleepBinding fragmentDaySleepBinding5 = daySleepFragment.binding;
                    if (fragmentDaySleepBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding5 = null;
                    }
                    ViewKt.gone(fragmentDaySleepBinding5.N0);
                    FragmentDaySleepBinding fragmentDaySleepBinding6 = daySleepFragment.binding;
                    if (fragmentDaySleepBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding6 = null;
                    }
                    ViewKt.gone(fragmentDaySleepBinding6.m);
                }
                if ((sleepViewBean != null ? sleepViewBean.getData() : null) == null || sleepViewBean.getData().isEmpty() || sleepViewBean.getTotalSleep() <= 0) {
                    fragmentDaySleepBinding2.n.dataInit(iArr);
                    fragmentDaySleepBinding2.l.setData(1612886400L, 1612886400L, new ArrayList());
                    ViewKt.invisible(fragmentDaySleepBinding2.l);
                    ViewKt.visible(fragmentDaySleepBinding2.P);
                    fragmentDaySleepBinding2.F.setTitleValue("--");
                    fragmentDaySleepBinding2.F.setValue2("--");
                    fragmentDaySleepBinding2.H.setTitleValue("--");
                    fragmentDaySleepBinding2.I.setTitleValue("--");
                    fragmentDaySleepBinding2.G.setTitleValue("--");
                    fragmentDaySleepBinding2.X0.setText("");
                    fragmentDaySleepBinding2.M0.setText("");
                    fragmentDaySleepBinding2.L0.setText("--");
                    fragmentDaySleepBinding2.F.setStatusNull("");
                    fragmentDaySleepBinding2.G.setStatusNull("");
                    fragmentDaySleepBinding2.H.setStatusNull("");
                    fragmentDaySleepBinding2.I.setStatusNull("");
                    fragmentDaySleepBinding2.V0.setText("");
                    fragmentDaySleepBinding2.B0.setText("--");
                    fragmentDaySleepBinding2.I0.setText("--");
                    fragmentDaySleepBinding2.r0.setText("--");
                    fragmentDaySleepBinding2.R0.setText("--");
                    fragmentDaySleepBinding2.T0.setText("--");
                    TextView textView = fragmentDaySleepBinding2.e0;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String string = daySleepFragment.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(string, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    textView.setText(str);
                    TextView textView2 = fragmentDaySleepBinding2.g0;
                    String string2 = daySleepFragment.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                    TextView textView3 = fragmentDaySleepBinding2.i0;
                    String string3 = daySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView3.setText(str3);
                    fragmentDaySleepBinding2.y.setProgress(0);
                    fragmentDaySleepBinding2.z.setProgress(0);
                    fragmentDaySleepBinding2.u.setProgress(5);
                    fragmentDaySleepBinding2.w.setProgress(5);
                    fragmentDaySleepBinding2.v.setProgress(5);
                    fragmentDaySleepBinding2.x.setProgress(5);
                    fragmentDaySleepBinding2.q0.setText("--");
                    fragmentDaySleepBinding2.p0.setText("");
                    fragmentDaySleepBinding2.H0.setText("--");
                    fragmentDaySleepBinding2.Q0.setText("--");
                    fragmentDaySleepBinding2.G0.setText("");
                    fragmentDaySleepBinding2.P0.setText("");
                    fragmentDaySleepBinding2.v0.setText("--");
                    fragmentDaySleepBinding2.u0.setText("");
                    fragmentDaySleepBinding2.C0.setText("--");
                    fragmentDaySleepBinding2.J0.setText("--");
                    fragmentDaySleepBinding2.D.setProgress(0.0f);
                    fragmentDaySleepBinding2.a0.setText("--");
                    fragmentDaySleepBinding2.R0.setText("--");
                    fragmentDaySleepBinding2.T0.setText("--");
                    return;
                }
                ThreadExtKt.ktxRunOnUiDelay(fragmentDaySleepBinding2, 100L, new Function1<FragmentDaySleepBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.DaySleepFragment$loadDataOnce$4$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FragmentDaySleepBinding fragmentDaySleepBinding7) {
                        invoke2(fragmentDaySleepBinding7);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FragmentDaySleepBinding ktxRunOnUiDelay) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                        ktxRunOnUiDelay.l.setData(sleepViewBean.getStartTime(), sleepViewBean.getEndTime(), sleepViewBean.getData());
                    }
                });
                XLog.i(new Gson().toJson(sleepViewBean));
                fragmentDaySleepBinding2.F.setTitleValue(String.valueOf((sleepViewBean.getTotalSleep() / 60) / 60));
                fragmentDaySleepBinding2.F.setValue2(String.valueOf((sleepViewBean.getTotalSleep() / 60) % 60));
                float deepSleep = ((sleepViewBean.getDeepSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                float awakeSleep = ((sleepViewBean.getAwakeSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                float lightSleep = ((sleepViewBean.getLightSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                float rapidSleep = ((sleepViewBean.getRapidSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                int iCalcSleepScore = AlSleepUtil.calcSleepScore(sleepViewBean.getTotalSleep(), sleepViewBean.getDeepSleep(), sleepViewBean.getLightSleep(), 0);
                if (sleepViewBean.getAwakeSleep() / 60 == 0) {
                    fragmentDaySleepBinding2.q0.setText("--");
                    fragmentDaySleepBinding2.p0.setText("");
                } else {
                    fragmentDaySleepBinding2.q0.setText(daySleepFragment.formatText(sleepViewBean.getAwakeSleep() / 60));
                    fragmentDaySleepBinding2.p0.setText((((100 - MathKt.roundToInt(deepSleep)) - MathKt.roundToInt(lightSleep)) - MathKt.roundToInt(rapidSleep)) + "%");
                }
                fragmentDaySleepBinding2.H0.setText(daySleepFragment.formatText(sleepViewBean.getLightSleep() / 60));
                fragmentDaySleepBinding2.v0.setText(daySleepFragment.formatText(sleepViewBean.getDeepSleep() / 60));
                fragmentDaySleepBinding2.Q0.setText(daySleepFragment.formatText(sleepViewBean.getRapidSleep() / 60));
                fragmentDaySleepBinding2.G0.setText(MathKt.roundToInt(lightSleep) + "%");
                fragmentDaySleepBinding2.u0.setText(MathKt.roundToInt(deepSleep) + "%");
                fragmentDaySleepBinding2.P0.setText(MathKt.roundToInt(rapidSleep) + "%");
                fragmentDaySleepBinding2.e0.setText(daySleepFragment.formatText(sleepViewBean.getTotalSleep() / 60));
                QSleepBarChart.SleepDataBean sleepDataBean = sleepViewBean.getData().get(0);
                int sleepEnd = (((int) (sleepDataBean.getSleepEnd() - sleepDataBean.getSleepStart())) / 60) % 20;
                if (sleepViewBean.getTotalSleep() > 0 && sleepEnd == 0) {
                    sleepEnd = 20;
                }
                fragmentDaySleepBinding2.g0.setText(daySleepFragment.formatText(sleepEnd));
                fragmentDaySleepBinding2.z.setProgress((sleepEnd * 100) / 20);
                if (awakeSleep <= 0.0f) {
                    fragmentDaySleepBinding2.u.setProgress(5);
                } else {
                    fragmentDaySleepBinding2.u.setProgress(MathKt.roundToInt(awakeSleep));
                }
                fragmentDaySleepBinding2.w.setProgress(MathKt.roundToInt(lightSleep));
                fragmentDaySleepBinding2.v.setProgress(MathKt.roundToInt(deepSleep));
                fragmentDaySleepBinding2.x.setProgress(MathKt.roundToInt(rapidSleep));
                fragmentDaySleepBinding2.y.setProgress(MathKt.roundToInt((((sleepViewBean.getTotalSleep() * 1.0f) / 60) * 100) / 480));
                fragmentDaySleepBinding2.V0.setText(new DateUtil(sleepViewBean.getStartTime(), true).getHHmmDate() + "-" + new DateUtil(sleepViewBean.getEndTime(), true).getHHmmDate());
                fragmentDaySleepBinding2.C0.setText(String.valueOf((sleepViewBean.getTotalSleep() / 60) / 60));
                fragmentDaySleepBinding2.J0.setText(String.valueOf((sleepViewBean.getTotalSleep() / 60) % 60));
                fragmentDaySleepBinding2.a0.setText(String.valueOf(iCalcSleepScore));
                fragmentDaySleepBinding2.D.setProgress((float) iCalcSleepScore);
                if (iCalcSleepScore < 60) {
                    fragmentDaySleepBinding2.T0.setText(daySleepFragment.getString(R.string.qc_text_8016));
                } else if (60 <= iCalcSleepScore && iCalcSleepScore < 75) {
                    fragmentDaySleepBinding2.T0.setText(daySleepFragment.getString(R.string.qc_text_8015));
                } else if (75 > iCalcSleepScore || iCalcSleepScore >= 90) {
                    fragmentDaySleepBinding2.T0.setText(daySleepFragment.getString(R.string.qc_text_8013));
                } else {
                    fragmentDaySleepBinding2.T0.setText(daySleepFragment.getString(R.string.qc_text_8014));
                }
                if (iCalcSleepScore < 60) {
                    fragmentDaySleepBinding2.R0.setText("80%");
                } else if (60 <= iCalcSleepScore && iCalcSleepScore < 70) {
                    fragmentDaySleepBinding2.R0.setText("82%");
                } else if (70 <= iCalcSleepScore && iCalcSleepScore < 80) {
                    fragmentDaySleepBinding2.R0.setText("85%");
                } else if (80 <= iCalcSleepScore && iCalcSleepScore < 85) {
                    fragmentDaySleepBinding2.R0.setText("90%");
                } else if (85 <= iCalcSleepScore && iCalcSleepScore < 90) {
                    fragmentDaySleepBinding2.R0.setText("95%");
                } else if (90 > iCalcSleepScore || iCalcSleepScore >= 95) {
                    fragmentDaySleepBinding2.R0.setText("100%");
                } else {
                    fragmentDaySleepBinding2.R0.setText("99%");
                }
                iArr[0] = sleepViewBean.getDeepSleep() / 60;
                iArr[1] = sleepViewBean.getLightSleep() / 60;
                iArr[2] = sleepViewBean.getAwakeSleep() / 60;
                fragmentDaySleepBinding2.n.dataInit(iArr);
                ViewKt.visible(fragmentDaySleepBinding2.l);
                ViewKt.gone(fragmentDaySleepBinding2.P);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DaySleepFragment.loadDataOnce$lambda$5(function13, obj);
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
        FragmentDaySleepBinding fragmentDaySleepBindingInflate = FragmentDaySleepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentDaySleepBindingInflate, "inflate(...)");
        this.binding = fragmentDaySleepBindingInflate;
        if (fragmentDaySleepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBindingInflate = null;
        }
        return fragmentDaySleepBindingInflate.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        FragmentDaySleepBinding fragmentDaySleepBinding = null;
        if (!(messageEvent instanceof HomeStepRefreshEvent)) {
            if (messageEvent instanceof CalendarNotifyEvent) {
                DateUtil date = ((CalendarNotifyEvent) messageEvent).getDate();
                this.date = date;
                FragmentDaySleepBinding fragmentDaySleepBinding2 = this.binding;
                if (fragmentDaySleepBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDaySleepBinding = fragmentDaySleepBinding2;
                }
                fragmentDaySleepBinding.E.setDateUtil(date);
                XLog.i(date.getY_M_D());
                getViewModel().showDaySleepView(date);
                return;
            }
            return;
        }
        XLog.i("-----HomeStepRefreshEvent");
        getViewModel().queryLastData();
        if (UserConfig.INSTANCE.getInstance().getSupportRem()) {
            FragmentDaySleepBinding fragmentDaySleepBinding3 = this.binding;
            if (fragmentDaySleepBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding3 = null;
            }
            ViewKt.visible(fragmentDaySleepBinding3.N0);
            FragmentDaySleepBinding fragmentDaySleepBinding4 = this.binding;
            if (fragmentDaySleepBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentDaySleepBinding = fragmentDaySleepBinding4;
            }
            ViewKt.visible(fragmentDaySleepBinding.m);
            return;
        }
        FragmentDaySleepBinding fragmentDaySleepBinding5 = this.binding;
        if (fragmentDaySleepBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding5 = null;
        }
        ViewKt.gone(fragmentDaySleepBinding5.N0);
        FragmentDaySleepBinding fragmentDaySleepBinding6 = this.binding;
        if (fragmentDaySleepBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDaySleepBinding = fragmentDaySleepBinding6;
        }
        ViewKt.gone(fragmentDaySleepBinding.m);
    }
}
