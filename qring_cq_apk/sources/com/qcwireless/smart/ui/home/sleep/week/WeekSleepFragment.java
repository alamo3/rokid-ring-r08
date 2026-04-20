package com.qcwireless.smart.ui.home.sleep.week;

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
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.QcDateUtil;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentWeekSleepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateWeekSwitchView;
import com.qcwireless.smart.ui.base.view.QSleepWeekBarView;
import com.qcwireless.smart.ui.home.sleep.SleepActivity;
import com.qcwireless.smart.ui.home.sleep.aigo.AlSleepUtil;
import com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragment;
import java.util.Arrays;
import java.util.Iterator;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0006\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0003R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001c0*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/widget/TextView;", "view", "", "textView", "(Landroid/widget/TextView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "onResume", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "", "minute", "", "formatText", "(I)Ljava/lang/String;", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentWeekSleepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentWeekSleepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragmentViewModel;", "viewModel", "", "c", "[Ljava/lang/String;", "weeks", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWeekSleepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WeekSleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,555:1\n54#2,3:556\n*S KotlinDebug\n*F\n+ 1 WeekSleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment\n*L\n40#1:556,3\n*E\n"})
public final class WeekSleepFragment extends BaseFragment {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentWeekSleepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String[] weeks;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final WeekSleepFragment newInstance() {
            return new WeekSleepFragment();
        }

        private Companion() {
        }
    }

    public WeekSleepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<WeekSleepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final WeekSleepFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(WeekSleepFragmentViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WeekSleepFragmentViewModel getViewModel() {
        return (WeekSleepFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$0(WeekSleepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getActivity() instanceof MainActivity) {
            Activity activity = this$0.getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
            ((MainActivity) activity).doCalendar(2, new DateUtil());
        } else if (this$0.getActivity() instanceof SleepActivity) {
            Activity activity2 = this$0.getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.sleep.SleepActivity");
            ((SleepActivity) activity2).doCalendar(new DateUtil());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$2(WeekSleepFragment this$0, QSleepWeekBarView.SleepDataBean sleepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentWeekSleepBinding fragmentWeekSleepBinding = this$0.binding;
        String[] strArr = null;
        if (fragmentWeekSleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekSleepBinding = null;
        }
        int whatDay = DateUtil.getWhatDay(sleepDataBean.getUnixTime());
        DateUtil dateUtil = new DateUtil(sleepDataBean.getUnixTime(), true);
        TextView textView = fragmentWeekSleepBinding.p0;
        String strLocalDateFormat = QcDateUtil.INSTANCE.getGetInstance().localDateFormat(dateUtil);
        String[] strArr2 = this$0.weeks;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weeks");
        } else {
            strArr = strArr2;
        }
        textView.setText(strLocalDateFormat + " " + strArr[whatDay]);
        if (sleepDataBean.getTotalTime() > 0) {
            fragmentWeekSleepBinding.f0.setText(String.valueOf(sleepDataBean.getTotalTime() / 60));
            fragmentWeekSleepBinding.o0.setText(String.valueOf(sleepDataBean.getTotalTime() % 60));
        } else {
            fragmentWeekSleepBinding.f0.setText("--");
            fragmentWeekSleepBinding.o0.setText("--");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4(Function1 tmp0, Object obj) {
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
        WeekSleepFragmentViewModel viewModel = getViewModel();
        DateUtil dateUtilFirstDayOfWeek = DateUtil.firstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek, "firstDayOfWeek(...)");
        viewModel.queryWeekSleepHistory(dateUtilFirstDayOfWeek);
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
        FragmentWeekSleepBinding fragmentWeekSleepBinding = this.binding;
        FragmentWeekSleepBinding fragmentWeekSleepBinding2 = null;
        if (fragmentWeekSleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekSleepBinding = null;
        }
        TextView tvSleepTitle = fragmentWeekSleepBinding.E0;
        Intrinsics.checkNotNullExpressionValue(tvSleepTitle, "tvSleepTitle");
        textView(tvSleepTitle);
        FragmentWeekSleepBinding fragmentWeekSleepBinding3 = this.binding;
        if (fragmentWeekSleepBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentWeekSleepBinding2 = fragmentWeekSleepBinding3;
        }
        if (UserConfig.INSTANCE.getInstance().getSupportRem()) {
            ViewKt.visible(fragmentWeekSleepBinding2.q0);
            ViewKt.visible(fragmentWeekSleepBinding2.f);
        } else {
            ViewKt.gone(fragmentWeekSleepBinding2.q0);
            ViewKt.gone(fragmentWeekSleepBinding2.f);
        }
        QDateWeekSwitchView qDateWeekSwitchView = fragmentWeekSleepBinding2.u;
        DateUtil dateUtilFirstDayOfWeek2 = DateUtil.firstDayOfWeek();
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek2, "firstDayOfWeek(...)");
        qDateWeekSwitchView.setWeekDayStart(dateUtilFirstDayOfWeek2);
        fragmentWeekSleepBinding2.u.setDateListener(new QDateWeekSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateWeekSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                this.a.getViewModel().queryWeekSleepHistory(dateUtil);
            }
        });
        fragmentWeekSleepBinding2.u.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.e7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WeekSleepFragment.loadDataOnce$lambda$3$lambda$0(this.a, view);
            }
        });
        fragmentWeekSleepBinding2.H0.setListener(new QSleepWeekBarView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.e7.b
            @Override // com.qcwireless.smart.ui.base.view.QSleepWeekBarView.OnSelectedListener
            public final void onSelected(QSleepWeekBarView.SleepDataBean sleepDataBean) {
                WeekSleepFragment.loadDataOnce$lambda$3$lambda$2(this.a, sleepDataBean);
            }
        });
        LiveData<List<QSleepWeekBarView.SleepDataBean>> uiState = getViewModel().getUiState();
        final Function1<List<? extends QSleepWeekBarView.SleepDataBean>, Unit> function1 = new Function1<List<? extends QSleepWeekBarView.SleepDataBean>, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends QSleepWeekBarView.SleepDataBean> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends QSleepWeekBarView.SleepDataBean> list) {
                Iterator<? extends QSleepWeekBarView.SleepDataBean> it;
                int i = 1;
                FragmentWeekSleepBinding fragmentWeekSleepBinding4 = WeekSleepFragment.this.binding;
                String str = "binding";
                if (fragmentWeekSleepBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding4 = null;
                }
                fragmentWeekSleepBinding4.k.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.sleep_item_progress_7));
                FragmentWeekSleepBinding fragmentWeekSleepBinding5 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding5 = null;
                }
                fragmentWeekSleepBinding5.m.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.sleep_item_progress_9));
                FragmentWeekSleepBinding fragmentWeekSleepBinding6 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding6 = null;
                }
                fragmentWeekSleepBinding6.l.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.sleep_item_progress_10));
                FragmentWeekSleepBinding fragmentWeekSleepBinding7 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding7 = null;
                }
                fragmentWeekSleepBinding7.n.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.sleep_item_progress_15));
                FragmentWeekSleepBinding fragmentWeekSleepBinding8 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding8 = null;
                }
                fragmentWeekSleepBinding8.o.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentWeekSleepBinding fragmentWeekSleepBinding9 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding9 = null;
                }
                fragmentWeekSleepBinding9.p.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentWeekSleepBinding fragmentWeekSleepBinding10 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding10 = null;
                }
                fragmentWeekSleepBinding10.q.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentWeekSleepBinding fragmentWeekSleepBinding11 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding11 = null;
                }
                fragmentWeekSleepBinding11.r.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentWeekSleepBinding fragmentWeekSleepBinding12 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding12 = null;
                }
                fragmentWeekSleepBinding12.s.setBgColor(SkinCompatResources.getColor(WeekSleepFragment.this.getActivity(), R.color.q_view_step_7));
                WeekSleepFragment weekSleepFragment = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding13 = weekSleepFragment.binding;
                if (fragmentWeekSleepBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding13 = null;
                }
                TextView tvSleepAwake1 = fragmentWeekSleepBinding13.V;
                Intrinsics.checkNotNullExpressionValue(tvSleepAwake1, "tvSleepAwake1");
                weekSleepFragment.textView(tvSleepAwake1);
                WeekSleepFragment weekSleepFragment2 = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding14 = weekSleepFragment2.binding;
                if (fragmentWeekSleepBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding14 = null;
                }
                TextView tvSleepLight1 = fragmentWeekSleepBinding14.i0;
                Intrinsics.checkNotNullExpressionValue(tvSleepLight1, "tvSleepLight1");
                weekSleepFragment2.textView(tvSleepLight1);
                WeekSleepFragment weekSleepFragment3 = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding15 = weekSleepFragment3.binding;
                if (fragmentWeekSleepBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding15 = null;
                }
                TextView tvSleepDeep1 = fragmentWeekSleepBinding15.a0;
                Intrinsics.checkNotNullExpressionValue(tvSleepDeep1, "tvSleepDeep1");
                weekSleepFragment3.textView(tvSleepDeep1);
                WeekSleepFragment weekSleepFragment4 = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding16 = weekSleepFragment4.binding;
                if (fragmentWeekSleepBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding16 = null;
                }
                TextView tvSleepScore2 = fragmentWeekSleepBinding16.B0;
                Intrinsics.checkNotNullExpressionValue(tvSleepScore2, "tvSleepScore2");
                weekSleepFragment4.textView(tvSleepScore2);
                WeekSleepFragment weekSleepFragment5 = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding17 = weekSleepFragment5.binding;
                if (fragmentWeekSleepBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding17 = null;
                }
                TextView tvSleepRapid1 = fragmentWeekSleepBinding17.r0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid1, "tvSleepRapid1");
                weekSleepFragment5.textView(tvSleepRapid1);
                WeekSleepFragment weekSleepFragment6 = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding18 = weekSleepFragment6.binding;
                if (fragmentWeekSleepBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding18 = null;
                }
                TextView tvSleepRapid = fragmentWeekSleepBinding18.q0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid, "tvSleepRapid");
                weekSleepFragment6.textView(tvSleepRapid);
                WeekSleepFragment weekSleepFragment7 = WeekSleepFragment.this;
                FragmentWeekSleepBinding fragmentWeekSleepBinding19 = weekSleepFragment7.binding;
                if (fragmentWeekSleepBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding19 = null;
                }
                TextView tvSleepTitle2 = fragmentWeekSleepBinding19.E0;
                Intrinsics.checkNotNullExpressionValue(tvSleepTitle2, "tvSleepTitle");
                weekSleepFragment7.textView(tvSleepTitle2);
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getHrvSupport()) {
                    FragmentWeekSleepBinding fragmentWeekSleepBinding20 = WeekSleepFragment.this.binding;
                    if (fragmentWeekSleepBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekSleepBinding20 = null;
                    }
                    ViewKt.visible(fragmentWeekSleepBinding20.A);
                } else {
                    FragmentWeekSleepBinding fragmentWeekSleepBinding21 = WeekSleepFragment.this.binding;
                    if (fragmentWeekSleepBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekSleepBinding21 = null;
                    }
                    ViewKt.gone(fragmentWeekSleepBinding21.A);
                }
                if (companion.getInstance().getBloodOxygenSupport()) {
                    FragmentWeekSleepBinding fragmentWeekSleepBinding22 = WeekSleepFragment.this.binding;
                    if (fragmentWeekSleepBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekSleepBinding22 = null;
                    }
                    ViewKt.visible(fragmentWeekSleepBinding22.z);
                } else {
                    FragmentWeekSleepBinding fragmentWeekSleepBinding23 = WeekSleepFragment.this.binding;
                    if (fragmentWeekSleepBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekSleepBinding23 = null;
                    }
                    ViewKt.gone(fragmentWeekSleepBinding23.z);
                }
                String str2 = "--ms";
                if (list == null || list.isEmpty()) {
                    FragmentWeekSleepBinding fragmentWeekSleepBinding24 = WeekSleepFragment.this.binding;
                    if (fragmentWeekSleepBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentWeekSleepBinding24 = null;
                    }
                    WeekSleepFragment weekSleepFragment8 = WeekSleepFragment.this;
                    fragmentWeekSleepBinding24.D0.setText(fragmentWeekSleepBinding24.u.getTitleText());
                    fragmentWeekSleepBinding24.H0.setData(list);
                    fragmentWeekSleepBinding24.v.setTitleValue("--");
                    fragmentWeekSleepBinding24.v.setValue2("--");
                    fragmentWeekSleepBinding24.x.setTitleValue("--");
                    fragmentWeekSleepBinding24.y.setTitleValue("--");
                    fragmentWeekSleepBinding24.w.setTitleValue("--");
                    fragmentWeekSleepBinding24.f0.setText("--");
                    fragmentWeekSleepBinding24.o0.setText("--");
                    fragmentWeekSleepBinding24.u0.setText("--");
                    fragmentWeekSleepBinding24.B0.setText("--");
                    fragmentWeekSleepBinding24.N.setText("--");
                    fragmentWeekSleepBinding24.o.setProgress(0);
                    fragmentWeekSleepBinding24.p.setProgress(0);
                    fragmentWeekSleepBinding24.q.setProgress(0);
                    fragmentWeekSleepBinding24.r.setProgress(0);
                    fragmentWeekSleepBinding24.s.setProgress(0);
                    fragmentWeekSleepBinding24.k.setProgress(5);
                    fragmentWeekSleepBinding24.m.setProgress(5);
                    fragmentWeekSleepBinding24.l.setProgress(5);
                    fragmentWeekSleepBinding24.n.setProgress(5);
                    fragmentWeekSleepBinding24.d0.setText("--");
                    fragmentWeekSleepBinding24.l0.setText("--");
                    fragmentWeekSleepBinding24.Y.setText("--");
                    fragmentWeekSleepBinding24.X.setText("--");
                    fragmentWeekSleepBinding24.W.setText("");
                    fragmentWeekSleepBinding24.k0.setText("--");
                    fragmentWeekSleepBinding24.j0.setText("");
                    fragmentWeekSleepBinding24.c0.setText("--");
                    fragmentWeekSleepBinding24.b0.setText("");
                    fragmentWeekSleepBinding24.H.setText("--");
                    fragmentWeekSleepBinding24.t.setPercentage(0);
                    TextView textView = fragmentWeekSleepBinding24.L;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String string8 = weekSleepFragment8.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                    String str3 = String.format(string8, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView.setText(str3);
                    TextView textView2 = fragmentWeekSleepBinding24.N;
                    String string9 = weekSleepFragment8.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
                    String str4 = String.format(string9, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView2.setText(str4);
                    TextView textView3 = fragmentWeekSleepBinding24.P;
                    String string10 = weekSleepFragment8.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
                    String str5 = String.format(string10, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    textView3.setText(str5);
                    fragmentWeekSleepBinding24.P.setText("--bpm");
                    fragmentWeekSleepBinding24.R.setText("--%");
                    fragmentWeekSleepBinding24.T.setText("--ms");
                    fragmentWeekSleepBinding24.s.setProgress(0);
                    Unit unit = Unit.a;
                    return;
                }
                FragmentWeekSleepBinding fragmentWeekSleepBinding25 = WeekSleepFragment.this.binding;
                if (fragmentWeekSleepBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentWeekSleepBinding25 = null;
                }
                WeekSleepFragment weekSleepFragment9 = WeekSleepFragment.this;
                fragmentWeekSleepBinding25.H0.setData(list);
                Iterator<? extends QSleepWeekBarView.SleepDataBean> it2 = list.iterator();
                int i2 = 0;
                int totalTime = 0;
                int i3 = 0;
                int deepTime = 0;
                int awake = 0;
                int rapid = 0;
                int i4 = 0;
                int i5 = 0;
                int bedtime = 0;
                int heart = 0;
                int spo2 = 0;
                int hrv = 0;
                while (it2.hasNext()) {
                    QSleepWeekBarView.SleepDataBean next = it2.next();
                    if (next.getTotalTime() > 0) {
                        totalTime += next.getTotalTime();
                        deepTime += next.getDeepTime();
                        awake += next.getAwake();
                        rapid += next.getRapid();
                        next.getBedtime();
                        if (next.getHeart() > 0) {
                            i2 += i;
                        }
                        if (next.getHrv() > 0) {
                            it = it2;
                            i4++;
                        } else {
                            it = it2;
                        }
                        if (next.getSpo2() > 0) {
                            i5++;
                        }
                        bedtime += next.getBedtime();
                        heart += next.getHeart();
                        spo2 += next.getSpo2();
                        hrv += next.getHrv();
                        i = 1;
                        i3++;
                        it2 = it;
                    } else {
                        str = str;
                        str2 = str2;
                        i = 1;
                        i5 = i5;
                        i4 = i4;
                        it2 = it2;
                    }
                }
                int i6 = i4;
                int i7 = i5;
                int i8 = bedtime;
                int i9 = heart;
                String str6 = str2;
                String str7 = str;
                int i10 = spo2;
                int i11 = hrv;
                if (totalTime <= 0 || i3 <= 0) {
                    FragmentWeekSleepBinding fragmentWeekSleepBinding26 = weekSleepFragment9.binding;
                    if (fragmentWeekSleepBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str7);
                        fragmentWeekSleepBinding26 = null;
                    }
                    ViewKt.visible(fragmentWeekSleepBinding26.C);
                    fragmentWeekSleepBinding26.D0.setText(fragmentWeekSleepBinding26.u.getTitleText());
                    fragmentWeekSleepBinding26.H0.setData(list);
                    fragmentWeekSleepBinding26.v.setTitleValue("--");
                    fragmentWeekSleepBinding26.v.setValue2("--");
                    fragmentWeekSleepBinding26.x.setTitleValue("--");
                    fragmentWeekSleepBinding26.y.setTitleValue("--");
                    fragmentWeekSleepBinding26.w.setTitleValue("--");
                    fragmentWeekSleepBinding26.v.setStatusNull("");
                    fragmentWeekSleepBinding26.w.setStatusNull("");
                    fragmentWeekSleepBinding26.x.setStatusNull("");
                    fragmentWeekSleepBinding26.y.setStatusNull("");
                    fragmentWeekSleepBinding26.e0.setText("--");
                    fragmentWeekSleepBinding26.m0.setText("--");
                    fragmentWeekSleepBinding26.f0.setText("--");
                    fragmentWeekSleepBinding26.o0.setText("--");
                    fragmentWeekSleepBinding26.u0.setText("--");
                    fragmentWeekSleepBinding26.B0.setText("--");
                    fragmentWeekSleepBinding26.N.setText("--");
                    fragmentWeekSleepBinding26.o.setProgress(0);
                    fragmentWeekSleepBinding26.p.setProgress(0);
                    fragmentWeekSleepBinding26.q.setProgress(0);
                    fragmentWeekSleepBinding26.r.setProgress(0);
                    fragmentWeekSleepBinding26.s.setProgress(0);
                    fragmentWeekSleepBinding26.k.setProgress(5);
                    fragmentWeekSleepBinding26.m.setProgress(5);
                    fragmentWeekSleepBinding26.l.setProgress(5);
                    fragmentWeekSleepBinding26.n.setProgress(5);
                    fragmentWeekSleepBinding26.d0.setText("--");
                    fragmentWeekSleepBinding26.l0.setText("--");
                    fragmentWeekSleepBinding26.Y.setText("--");
                    fragmentWeekSleepBinding26.X.setText("--");
                    fragmentWeekSleepBinding26.t0.setText("--");
                    fragmentWeekSleepBinding26.W.setText("");
                    fragmentWeekSleepBinding26.s0.setText("");
                    fragmentWeekSleepBinding26.k0.setText("--");
                    fragmentWeekSleepBinding26.j0.setText("");
                    fragmentWeekSleepBinding26.c0.setText("--");
                    fragmentWeekSleepBinding26.b0.setText("--");
                    fragmentWeekSleepBinding26.H.setText("--");
                    fragmentWeekSleepBinding26.t.setPercentage(0);
                    TextView textView4 = fragmentWeekSleepBinding26.L;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String string11 = weekSleepFragment9.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
                    String str8 = String.format(string11, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    textView4.setText(str8);
                    TextView textView5 = fragmentWeekSleepBinding26.N;
                    String string12 = weekSleepFragment9.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
                    String str9 = String.format(string12, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    textView5.setText(str9);
                    TextView textView6 = fragmentWeekSleepBinding26.P;
                    String string13 = weekSleepFragment9.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
                    String str10 = String.format(string13, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                    textView6.setText(str10);
                    fragmentWeekSleepBinding26.R.setText("--%");
                    fragmentWeekSleepBinding26.T.setText(str6);
                    fragmentWeekSleepBinding26.s.setProgress(0);
                    Unit unit2 = Unit.a;
                } else {
                    int i12 = totalTime / i3;
                    fragmentWeekSleepBinding25.e0.setText(String.valueOf(i12 / 60));
                    fragmentWeekSleepBinding25.m0.setText(String.valueOf(i12 % 60));
                    int i13 = deepTime / i3;
                    float f = i12;
                    int iRoundToInt = MathKt.roundToInt(((i13 * 100) * 1.0f) / f);
                    int i14 = awake / i3;
                    int iRoundToInt2 = MathKt.roundToInt(((i14 * 100) * 1.0f) / f);
                    int i15 = rapid / i3;
                    int iRoundToInt3 = MathKt.roundToInt(((i15 * 100) * 1.0f) / f);
                    int i16 = totalTime - deepTime;
                    int i17 = (i16 - rapid) - awake;
                    int i18 = i2;
                    int iRoundToInt4 = MathKt.roundToInt(((i17 * 100) * 1.0f) / totalTime);
                    int iCalcSleepScore = AlSleepUtil.calcSleepScore(i12 * 60, i13 * 60, (((i16 - awake) - rapid) / i3) * 60, 0);
                    fragmentWeekSleepBinding25.L.setText(weekSleepFragment9.formatText(i12));
                    if (i14 == 0) {
                        fragmentWeekSleepBinding25.X.setText("--");
                        fragmentWeekSleepBinding25.W.setText("");
                    } else {
                        fragmentWeekSleepBinding25.X.setText(weekSleepFragment9.formatText(i14));
                        fragmentWeekSleepBinding25.W.setText((((100 - iRoundToInt) - iRoundToInt4) - iRoundToInt3) + "%");
                    }
                    fragmentWeekSleepBinding25.k0.setText(weekSleepFragment9.formatText(i17 / i3));
                    fragmentWeekSleepBinding25.c0.setText(weekSleepFragment9.formatText(i13));
                    fragmentWeekSleepBinding25.t0.setText(weekSleepFragment9.formatText(i15));
                    fragmentWeekSleepBinding25.j0.setText(iRoundToInt4 + "%");
                    fragmentWeekSleepBinding25.b0.setText(iRoundToInt + "%");
                    fragmentWeekSleepBinding25.s0.setText(iRoundToInt3 + "%");
                    if (iRoundToInt2 <= 0) {
                        fragmentWeekSleepBinding25.k.setProgress(5);
                    } else {
                        fragmentWeekSleepBinding25.k.setProgress(iRoundToInt2);
                    }
                    fragmentWeekSleepBinding25.m.setProgress(iRoundToInt4);
                    fragmentWeekSleepBinding25.l.setProgress(iRoundToInt);
                    fragmentWeekSleepBinding25.n.setProgress(iRoundToInt3);
                    int iRoundToInt5 = MathKt.roundToInt((i8 * 1.0f) / i3);
                    XLog.i(Integer.valueOf(i8));
                    fragmentWeekSleepBinding25.N.setText(weekSleepFragment9.formatText(iRoundToInt5));
                    fragmentWeekSleepBinding25.p.setProgress((iRoundToInt5 * 100) / 20);
                    fragmentWeekSleepBinding25.o.setProgress((i12 * 100) / 480);
                    fragmentWeekSleepBinding25.D0.setText(fragmentWeekSleepBinding25.u.getTitleText());
                    fragmentWeekSleepBinding25.H.setText(String.valueOf(iCalcSleepScore));
                    fragmentWeekSleepBinding25.t.setPercentage(iCalcSleepScore);
                    if (iCalcSleepScore < 60) {
                        fragmentWeekSleepBinding25.B0.setText(weekSleepFragment9.getString(R.string.qc_text_8016));
                    } else if (60 <= iCalcSleepScore && iCalcSleepScore < 75) {
                        fragmentWeekSleepBinding25.B0.setText(weekSleepFragment9.getString(R.string.qc_text_8015));
                    } else if (75 > iCalcSleepScore || iCalcSleepScore >= 90) {
                        fragmentWeekSleepBinding25.B0.setText(weekSleepFragment9.getString(R.string.qc_text_8013));
                    } else {
                        fragmentWeekSleepBinding25.B0.setText(weekSleepFragment9.getString(R.string.qc_text_8014));
                    }
                    if (iCalcSleepScore < 60) {
                        fragmentWeekSleepBinding25.u0.setText("80%");
                    } else if (60 <= iCalcSleepScore && iCalcSleepScore < 70) {
                        fragmentWeekSleepBinding25.u0.setText("82%");
                    } else if (70 <= iCalcSleepScore && iCalcSleepScore < 80) {
                        fragmentWeekSleepBinding25.u0.setText("85%");
                    } else if (80 <= iCalcSleepScore && iCalcSleepScore < 85) {
                        fragmentWeekSleepBinding25.u0.setText("90%");
                    } else if (85 <= iCalcSleepScore && iCalcSleepScore < 90) {
                        fragmentWeekSleepBinding25.u0.setText("95%");
                    } else if (90 > iCalcSleepScore || iCalcSleepScore >= 95) {
                        fragmentWeekSleepBinding25.u0.setText("100%");
                    } else {
                        fragmentWeekSleepBinding25.u0.setText("99%");
                    }
                    if (i18 > 0) {
                        TextView textView7 = fragmentWeekSleepBinding25.P;
                        StringCompanionObject stringCompanionObject3 = StringCompanionObject.a;
                        String string14 = weekSleepFragment9.getString(R.string.qc_text_8054);
                        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
                        String str11 = String.format(string14, Arrays.copyOf(new Object[]{String.valueOf(MathKt.roundToInt((i9 * 1.0f) / i18))}, 1));
                        Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                        textView7.setText(str11);
                        fragmentWeekSleepBinding25.q.setProgress(((i9 / i18) * 100) / 80);
                    } else {
                        TextView textView8 = fragmentWeekSleepBinding25.P;
                        StringCompanionObject stringCompanionObject4 = StringCompanionObject.a;
                        String string15 = weekSleepFragment9.getString(R.string.qc_text_8054);
                        Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                        String str12 = String.format(string15, Arrays.copyOf(new Object[]{"--"}, 1));
                        Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                        textView8.setText(str12);
                        fragmentWeekSleepBinding25.q.setProgress(0);
                    }
                    if (i7 > 0) {
                        fragmentWeekSleepBinding25.R.setText(MathKt.roundToInt((i10 * 1.0f) / i7) + "%");
                        fragmentWeekSleepBinding25.r.setProgress(i10 / i7);
                    } else {
                        fragmentWeekSleepBinding25.R.setText("--%");
                        fragmentWeekSleepBinding25.r.setProgress(0);
                    }
                    if (i6 > 0) {
                        fragmentWeekSleepBinding25.T.setText(MathKt.roundToInt((i11 * 1.0f) / i6) + "ms");
                        fragmentWeekSleepBinding25.s.setProgress(((i11 / i6) * 100) / 200);
                    } else {
                        fragmentWeekSleepBinding25.T.setText(str6);
                        fragmentWeekSleepBinding25.s.setProgress(0);
                    }
                    ViewKt.gone(fragmentWeekSleepBinding25.C);
                }
                Unit unit3 = Unit.a;
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.e7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                WeekSleepFragment.loadDataOnce$lambda$4(function1, obj);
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
        FragmentWeekSleepBinding fragmentWeekSleepBindingInflate = FragmentWeekSleepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentWeekSleepBindingInflate, "inflate(...)");
        this.binding = fragmentWeekSleepBindingInflate;
        if (fragmentWeekSleepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentWeekSleepBindingInflate = null;
        }
        return fragmentWeekSleepBindingInflate.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof HomeStepRefreshEvent) {
            XLog.i("-----HomeStepRefreshEvent");
            WeekSleepFragmentViewModel viewModel = getViewModel();
            DateUtil dateUtilFirstDayOfWeek = DateUtil.firstDayOfWeek();
            Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeek, "firstDayOfWeek(...)");
            viewModel.queryWeekSleepHistory(dateUtilFirstDayOfWeek);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        try {
            FragmentWeekSleepBinding fragmentWeekSleepBinding = this.binding;
            FragmentWeekSleepBinding fragmentWeekSleepBinding2 = null;
            if (fragmentWeekSleepBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding = null;
            }
            fragmentWeekSleepBinding.k.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
            FragmentWeekSleepBinding fragmentWeekSleepBinding3 = this.binding;
            if (fragmentWeekSleepBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding3 = null;
            }
            fragmentWeekSleepBinding3.m.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_9));
            FragmentWeekSleepBinding fragmentWeekSleepBinding4 = this.binding;
            if (fragmentWeekSleepBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding4 = null;
            }
            fragmentWeekSleepBinding4.l.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_10));
            FragmentWeekSleepBinding fragmentWeekSleepBinding5 = this.binding;
            if (fragmentWeekSleepBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding5 = null;
            }
            fragmentWeekSleepBinding5.o.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
            FragmentWeekSleepBinding fragmentWeekSleepBinding6 = this.binding;
            if (fragmentWeekSleepBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding6 = null;
            }
            fragmentWeekSleepBinding6.p.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
            FragmentWeekSleepBinding fragmentWeekSleepBinding7 = this.binding;
            if (fragmentWeekSleepBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding7 = null;
            }
            fragmentWeekSleepBinding7.q.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
            FragmentWeekSleepBinding fragmentWeekSleepBinding8 = this.binding;
            if (fragmentWeekSleepBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentWeekSleepBinding8 = null;
            }
            fragmentWeekSleepBinding8.r.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
            FragmentWeekSleepBinding fragmentWeekSleepBinding9 = this.binding;
            if (fragmentWeekSleepBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentWeekSleepBinding2 = fragmentWeekSleepBinding9;
            }
            fragmentWeekSleepBinding2.s.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
        } catch (Exception unused) {
        }
    }
}
