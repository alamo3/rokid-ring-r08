package com.qcwireless.smart.ui.home.sleep.month;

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
import com.qcwireless.smart.databinding.FragmentMonthSleepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.base.view.QSleepMonthBarView;
import com.qcwireless.smart.ui.home.sleep.SleepActivity;
import com.qcwireless.smart.ui.home.sleep.aigo.AlSleepUtil;
import com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragment;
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
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\u0003R\u0016\u0010#\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010)\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006,"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/widget/TextView;", "view", "", "textView", "(Landroid/widget/TextView;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "onResume", "", "minute", "", "formatText", "(I)Ljava/lang/String;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentMonthSleepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentMonthSleepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragmentViewModel;", "viewModel", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthSleepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthSleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,475:1\n54#2,3:476\n*S KotlinDebug\n*F\n+ 1 MonthSleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment\n*L\n40#1:476,3\n*E\n"})
public final class MonthSleepFragment extends BaseFragment {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentMonthSleepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MonthSleepFragment newInstance() {
            return new MonthSleepFragment();
        }

        private Companion() {
        }
    }

    public MonthSleepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<MonthSleepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MonthSleepFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MonthSleepFragmentViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MonthSleepFragmentViewModel getViewModel() {
        return (MonthSleepFragmentViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$3$lambda$0(MonthSleepFragment this$0, View view) {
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
    public static final void loadDataOnce$lambda$3$lambda$2(MonthSleepFragment this$0, QSleepMonthBarView.SleepDataBean sleepDataBean) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentMonthSleepBinding fragmentMonthSleepBinding = this$0.binding;
        if (fragmentMonthSleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthSleepBinding = null;
        }
        if (sleepDataBean == null) {
            fragmentMonthSleepBinding.p0.setText("--");
            fragmentMonthSleepBinding.o0.setText("--");
            return;
        }
        fragmentMonthSleepBinding.q0.setText(QcDateUtil.INSTANCE.getGetInstance().localDateFormat(new DateUtil(sleepDataBean.getUnixTime(), true)));
        if (sleepDataBean.getTotalTime() <= 0) {
            fragmentMonthSleepBinding.p0.setText("--");
            fragmentMonthSleepBinding.o0.setText("--");
            return;
        }
        fragmentMonthSleepBinding.p0.setText(String.valueOf(sleepDataBean.getTotalTime() / 60));
        fragmentMonthSleepBinding.o0.setText(String.valueOf(sleepDataBean.getTotalTime() % 60));
        String y_m_d = DateUtil.getFirstDayOfMonth(new DateUtil(sleepDataBean.getUnixTime(), true)).getY_M_D();
        String y_m_d2 = DateUtil.getLastDayOfMonth(new DateUtil(sleepDataBean.getUnixTime(), true)).getY_M_D();
        fragmentMonthSleepBinding.E0.setText(y_m_d + "~" + y_m_d2);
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
        MonthSleepFragmentViewModel viewModel = getViewModel();
        DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(new DateUtil());
        Intrinsics.checkNotNullExpressionValue(firstDayOfMonth, "getFirstDayOfMonth(...)");
        viewModel.queryWeekSleepHistory(firstDayOfMonth);
        final FragmentMonthSleepBinding fragmentMonthSleepBinding = this.binding;
        FragmentMonthSleepBinding fragmentMonthSleepBinding2 = null;
        if (fragmentMonthSleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthSleepBinding = null;
        }
        if (UserConfig.INSTANCE.getInstance().getSupportRem()) {
            ViewKt.visible(fragmentMonthSleepBinding.r0);
            ViewKt.visible(fragmentMonthSleepBinding.f);
        } else {
            ViewKt.gone(fragmentMonthSleepBinding.r0);
            ViewKt.gone(fragmentMonthSleepBinding.f);
        }
        fragmentMonthSleepBinding.v.setMonth(new DateUtil());
        fragmentMonthSleepBinding.v.setDateListener(new QDateMonthSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                MonthSleepFragmentViewModel viewModel2 = this.a.getViewModel();
                DateUtil firstDayOfMonth2 = DateUtil.getFirstDayOfMonth(dateUtil);
                Intrinsics.checkNotNullExpressionValue(firstDayOfMonth2, "getFirstDayOfMonth(...)");
                viewModel2.queryWeekSleepHistory(firstDayOfMonth2);
                String y_m_d = DateUtil.getFirstDayOfMonth(dateUtil).getY_M_D();
                String y_m_d2 = DateUtil.getLastDayOfMonth(dateUtil).getY_M_D();
                fragmentMonthSleepBinding.E0.setText(y_m_d + "~" + y_m_d2);
            }
        });
        FragmentMonthSleepBinding fragmentMonthSleepBinding3 = this.binding;
        if (fragmentMonthSleepBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentMonthSleepBinding2 = fragmentMonthSleepBinding3;
        }
        TextView tvSleepTitle = fragmentMonthSleepBinding2.F0;
        Intrinsics.checkNotNullExpressionValue(tvSleepTitle, "tvSleepTitle");
        textView(tvSleepTitle);
        fragmentMonthSleepBinding.v.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d7.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthSleepFragment.loadDataOnce$lambda$3$lambda$0(this.a, view);
            }
        });
        fragmentMonthSleepBinding.k.setListener(new QSleepMonthBarView.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.d7.b
            @Override // com.qcwireless.smart.ui.base.view.QSleepMonthBarView.OnSelectedListener
            public final void onSelected(QSleepMonthBarView.SleepDataBean sleepDataBean) {
                MonthSleepFragment.loadDataOnce$lambda$3$lambda$2(this.a, sleepDataBean);
            }
        });
        LiveData<List<QSleepMonthBarView.SleepDataBean>> uiState = getViewModel().getUiState();
        final Function1<List<? extends QSleepMonthBarView.SleepDataBean>, Unit> function1 = new Function1<List<? extends QSleepMonthBarView.SleepDataBean>, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragment.loadDataOnce.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends QSleepMonthBarView.SleepDataBean> list) {
                invoke2(list);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<? extends QSleepMonthBarView.SleepDataBean> list) {
                Iterator<? extends QSleepMonthBarView.SleepDataBean> it;
                int i = 1;
                FragmentMonthSleepBinding fragmentMonthSleepBinding4 = MonthSleepFragment.this.binding;
                String str = "binding";
                if (fragmentMonthSleepBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding4 = null;
                }
                fragmentMonthSleepBinding4.l.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.sleep_item_progress_7));
                FragmentMonthSleepBinding fragmentMonthSleepBinding5 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding5 = null;
                }
                fragmentMonthSleepBinding5.n.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.sleep_item_progress_9));
                FragmentMonthSleepBinding fragmentMonthSleepBinding6 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding6 = null;
                }
                fragmentMonthSleepBinding6.m.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.sleep_item_progress_10));
                FragmentMonthSleepBinding fragmentMonthSleepBinding7 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding7 = null;
                }
                fragmentMonthSleepBinding7.o.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.sleep_item_progress_15));
                FragmentMonthSleepBinding fragmentMonthSleepBinding8 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding8 = null;
                }
                fragmentMonthSleepBinding8.p.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentMonthSleepBinding fragmentMonthSleepBinding9 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding9 = null;
                }
                fragmentMonthSleepBinding9.q.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentMonthSleepBinding fragmentMonthSleepBinding10 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding10 = null;
                }
                fragmentMonthSleepBinding10.r.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentMonthSleepBinding fragmentMonthSleepBinding11 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding11 = null;
                }
                fragmentMonthSleepBinding11.s.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentMonthSleepBinding fragmentMonthSleepBinding12 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding12 = null;
                }
                fragmentMonthSleepBinding12.t.setBgColor(SkinCompatResources.getColor(MonthSleepFragment.this.getActivity(), R.color.q_view_step_7));
                MonthSleepFragment monthSleepFragment = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding13 = monthSleepFragment.binding;
                if (fragmentMonthSleepBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding13 = null;
                }
                TextView tvSleepAwake1 = fragmentMonthSleepBinding13.W;
                Intrinsics.checkNotNullExpressionValue(tvSleepAwake1, "tvSleepAwake1");
                monthSleepFragment.textView(tvSleepAwake1);
                MonthSleepFragment monthSleepFragment2 = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding14 = monthSleepFragment2.binding;
                if (fragmentMonthSleepBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding14 = null;
                }
                TextView tvSleepLight1 = fragmentMonthSleepBinding14.i0;
                Intrinsics.checkNotNullExpressionValue(tvSleepLight1, "tvSleepLight1");
                monthSleepFragment2.textView(tvSleepLight1);
                MonthSleepFragment monthSleepFragment3 = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding15 = monthSleepFragment3.binding;
                if (fragmentMonthSleepBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding15 = null;
                }
                TextView tvSleepDeep1 = fragmentMonthSleepBinding15.b0;
                Intrinsics.checkNotNullExpressionValue(tvSleepDeep1, "tvSleepDeep1");
                monthSleepFragment3.textView(tvSleepDeep1);
                MonthSleepFragment monthSleepFragment4 = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding16 = monthSleepFragment4.binding;
                if (fragmentMonthSleepBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding16 = null;
                }
                TextView tvSleepScore2 = fragmentMonthSleepBinding16.C0;
                Intrinsics.checkNotNullExpressionValue(tvSleepScore2, "tvSleepScore2");
                monthSleepFragment4.textView(tvSleepScore2);
                MonthSleepFragment monthSleepFragment5 = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding17 = monthSleepFragment5.binding;
                if (fragmentMonthSleepBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding17 = null;
                }
                TextView tvSleepRapid1 = fragmentMonthSleepBinding17.s0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid1, "tvSleepRapid1");
                monthSleepFragment5.textView(tvSleepRapid1);
                MonthSleepFragment monthSleepFragment6 = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding18 = monthSleepFragment6.binding;
                if (fragmentMonthSleepBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding18 = null;
                }
                TextView tvSleepRapid = fragmentMonthSleepBinding18.r0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid, "tvSleepRapid");
                monthSleepFragment6.textView(tvSleepRapid);
                MonthSleepFragment monthSleepFragment7 = MonthSleepFragment.this;
                FragmentMonthSleepBinding fragmentMonthSleepBinding19 = monthSleepFragment7.binding;
                if (fragmentMonthSleepBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding19 = null;
                }
                TextView tvSleepTitle2 = fragmentMonthSleepBinding19.F0;
                Intrinsics.checkNotNullExpressionValue(tvSleepTitle2, "tvSleepTitle");
                monthSleepFragment7.textView(tvSleepTitle2);
                UserConfig.Companion companion = UserConfig.INSTANCE;
                if (companion.getInstance().getHrvSupport()) {
                    FragmentMonthSleepBinding fragmentMonthSleepBinding20 = MonthSleepFragment.this.binding;
                    if (fragmentMonthSleepBinding20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSleepBinding20 = null;
                    }
                    ViewKt.visible(fragmentMonthSleepBinding20.B);
                } else {
                    FragmentMonthSleepBinding fragmentMonthSleepBinding21 = MonthSleepFragment.this.binding;
                    if (fragmentMonthSleepBinding21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSleepBinding21 = null;
                    }
                    ViewKt.gone(fragmentMonthSleepBinding21.B);
                }
                if (companion.getInstance().getBloodOxygenSupport()) {
                    FragmentMonthSleepBinding fragmentMonthSleepBinding22 = MonthSleepFragment.this.binding;
                    if (fragmentMonthSleepBinding22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSleepBinding22 = null;
                    }
                    ViewKt.visible(fragmentMonthSleepBinding22.A);
                } else {
                    FragmentMonthSleepBinding fragmentMonthSleepBinding23 = MonthSleepFragment.this.binding;
                    if (fragmentMonthSleepBinding23 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSleepBinding23 = null;
                    }
                    ViewKt.gone(fragmentMonthSleepBinding23.A);
                }
                String str2 = "--ms";
                if (list == null || list.isEmpty()) {
                    FragmentMonthSleepBinding fragmentMonthSleepBinding24 = MonthSleepFragment.this.binding;
                    if (fragmentMonthSleepBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSleepBinding24 = null;
                    }
                    MonthSleepFragment monthSleepFragment8 = MonthSleepFragment.this;
                    fragmentMonthSleepBinding24.k.setData(list);
                    fragmentMonthSleepBinding24.w.setTitleValue("--");
                    fragmentMonthSleepBinding24.w.setValue2("--");
                    fragmentMonthSleepBinding24.y.setTitleValue("--");
                    fragmentMonthSleepBinding24.z.setTitleValue("--");
                    fragmentMonthSleepBinding24.x.setTitleValue("--");
                    fragmentMonthSleepBinding24.w.setStatusNull("");
                    fragmentMonthSleepBinding24.x.setStatusNull("");
                    fragmentMonthSleepBinding24.y.setStatusNull("");
                    fragmentMonthSleepBinding24.z.setStatusNull("");
                    fragmentMonthSleepBinding24.f0.setText("--");
                    fragmentMonthSleepBinding24.m0.setText("--");
                    fragmentMonthSleepBinding24.v0.setText("--");
                    fragmentMonthSleepBinding24.C0.setText("--");
                    fragmentMonthSleepBinding24.O.setText("--");
                    fragmentMonthSleepBinding24.p.setProgress(0);
                    fragmentMonthSleepBinding24.q.setProgress(0);
                    fragmentMonthSleepBinding24.r.setProgress(0);
                    fragmentMonthSleepBinding24.s.setProgress(0);
                    fragmentMonthSleepBinding24.t.setProgress(0);
                    fragmentMonthSleepBinding24.l.setProgress(5);
                    fragmentMonthSleepBinding24.n.setProgress(5);
                    fragmentMonthSleepBinding24.m.setProgress(5);
                    fragmentMonthSleepBinding24.o.setProgress(5);
                    fragmentMonthSleepBinding24.e0.setText("--");
                    fragmentMonthSleepBinding24.l0.setText("--");
                    fragmentMonthSleepBinding24.Z.setText("--");
                    fragmentMonthSleepBinding24.Y.setText("--");
                    fragmentMonthSleepBinding24.X.setText("");
                    fragmentMonthSleepBinding24.k0.setText("--");
                    fragmentMonthSleepBinding24.j0.setText("");
                    fragmentMonthSleepBinding24.d0.setText("--");
                    fragmentMonthSleepBinding24.c0.setText("");
                    fragmentMonthSleepBinding24.I.setText("--");
                    fragmentMonthSleepBinding24.u.setPercentage(0);
                    TextView textView = fragmentMonthSleepBinding24.M;
                    StringCompanionObject stringCompanionObject = StringCompanionObject.a;
                    String string = monthSleepFragment8.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str3 = String.format(string, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView.setText(str3);
                    TextView textView2 = fragmentMonthSleepBinding24.O;
                    String string2 = monthSleepFragment8.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str4 = String.format(string2, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView2.setText(str4);
                    TextView textView3 = fragmentMonthSleepBinding24.Q;
                    String string3 = monthSleepFragment8.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str5 = String.format(string3, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    textView3.setText(str5);
                    fragmentMonthSleepBinding24.Q.setText("--bpm");
                    fragmentMonthSleepBinding24.S.setText("--%");
                    fragmentMonthSleepBinding24.U.setText("--ms");
                    fragmentMonthSleepBinding24.t.setProgress(0);
                    Unit unit = Unit.a;
                    return;
                }
                FragmentMonthSleepBinding fragmentMonthSleepBinding25 = MonthSleepFragment.this.binding;
                if (fragmentMonthSleepBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSleepBinding25 = null;
                }
                MonthSleepFragment monthSleepFragment9 = MonthSleepFragment.this;
                fragmentMonthSleepBinding25.k.setData(list);
                Iterator<? extends QSleepMonthBarView.SleepDataBean> it2 = list.iterator();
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
                    QSleepMonthBarView.SleepDataBean next = it2.next();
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
                int i9 = hrv;
                String str6 = str2;
                String str7 = str;
                int i10 = heart;
                int i11 = spo2;
                if (totalTime <= 0 || i3 <= 0) {
                    FragmentMonthSleepBinding fragmentMonthSleepBinding26 = monthSleepFragment9.binding;
                    if (fragmentMonthSleepBinding26 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException(str7);
                        fragmentMonthSleepBinding26 = null;
                    }
                    ViewKt.visible(fragmentMonthSleepBinding26.D);
                    fragmentMonthSleepBinding26.k.setData(list);
                    fragmentMonthSleepBinding26.w.setTitleValue("--");
                    fragmentMonthSleepBinding26.w.setValue2("--");
                    fragmentMonthSleepBinding26.y.setTitleValue("--");
                    fragmentMonthSleepBinding26.z.setTitleValue("--");
                    fragmentMonthSleepBinding26.x.setTitleValue("--");
                    fragmentMonthSleepBinding26.w.setStatusNull("");
                    fragmentMonthSleepBinding26.x.setStatusNull("");
                    fragmentMonthSleepBinding26.y.setStatusNull("");
                    fragmentMonthSleepBinding26.z.setStatusNull("");
                    fragmentMonthSleepBinding26.f0.setText("--");
                    fragmentMonthSleepBinding26.m0.setText("--");
                    fragmentMonthSleepBinding26.v0.setText("--");
                    fragmentMonthSleepBinding26.C0.setText("--");
                    fragmentMonthSleepBinding26.O.setText("--");
                    fragmentMonthSleepBinding26.p.setProgress(0);
                    fragmentMonthSleepBinding26.q.setProgress(0);
                    fragmentMonthSleepBinding26.r.setProgress(0);
                    fragmentMonthSleepBinding26.s.setProgress(0);
                    fragmentMonthSleepBinding26.t.setProgress(0);
                    fragmentMonthSleepBinding26.l.setProgress(5);
                    fragmentMonthSleepBinding26.n.setProgress(5);
                    fragmentMonthSleepBinding26.m.setProgress(5);
                    fragmentMonthSleepBinding26.o.setProgress(5);
                    fragmentMonthSleepBinding26.e0.setText("--");
                    fragmentMonthSleepBinding26.l0.setText("--");
                    fragmentMonthSleepBinding26.Z.setText("--");
                    fragmentMonthSleepBinding26.Y.setText("--");
                    fragmentMonthSleepBinding26.u0.setText("--");
                    fragmentMonthSleepBinding26.X.setText("");
                    fragmentMonthSleepBinding26.t0.setText("");
                    fragmentMonthSleepBinding26.k0.setText("--");
                    fragmentMonthSleepBinding26.j0.setText("");
                    fragmentMonthSleepBinding26.d0.setText("--");
                    fragmentMonthSleepBinding26.c0.setText("--");
                    fragmentMonthSleepBinding26.I.setText("--");
                    fragmentMonthSleepBinding26.u.setPercentage(0);
                    TextView textView4 = fragmentMonthSleepBinding26.M;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String string4 = monthSleepFragment9.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String str8 = String.format(string4, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str8, "format(...)");
                    textView4.setText(str8);
                    TextView textView5 = fragmentMonthSleepBinding26.O;
                    String string5 = monthSleepFragment9.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    String str9 = String.format(string5, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str9, "format(...)");
                    textView5.setText(str9);
                    TextView textView6 = fragmentMonthSleepBinding26.Q;
                    String string6 = monthSleepFragment9.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                    String str10 = String.format(string6, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str10, "format(...)");
                    textView6.setText(str10);
                    fragmentMonthSleepBinding26.S.setText("--%");
                    fragmentMonthSleepBinding26.U.setText(str6);
                    fragmentMonthSleepBinding26.t.setProgress(0);
                    Unit unit2 = Unit.a;
                } else {
                    int i12 = totalTime / i3;
                    fragmentMonthSleepBinding25.f0.setText(String.valueOf(i12 / 60));
                    fragmentMonthSleepBinding25.m0.setText(String.valueOf(i12 % 60));
                    int i13 = deepTime / i3;
                    float f = i12;
                    int iRoundToInt = MathKt.roundToInt(((i13 * 100) * 1.0f) / f);
                    int i14 = awake / i3;
                    int iRoundToInt2 = MathKt.roundToInt(((i14 * 100) * 1.0f) / f);
                    int i15 = rapid / i3;
                    int i16 = i2;
                    int iRoundToInt3 = MathKt.roundToInt(((i15 * 100) * 1.0f) / f);
                    int iRoundToInt4 = MathKt.roundToInt(((r3 * 100) * 1.0f) / totalTime);
                    int i17 = (((totalTime - deepTime) - awake) - rapid) / i3;
                    int i18 = i3;
                    int iCalcSleepScore = AlSleepUtil.calcSleepScore(i12 * 60, i13 * 60, i17 * 60, 0);
                    fragmentMonthSleepBinding25.M.setText(monthSleepFragment9.formatText(i12));
                    if (i14 == 0) {
                        fragmentMonthSleepBinding25.Y.setText("--");
                        fragmentMonthSleepBinding25.X.setText("");
                    } else {
                        fragmentMonthSleepBinding25.Y.setText(monthSleepFragment9.formatText(i14));
                        fragmentMonthSleepBinding25.X.setText((((100 - iRoundToInt) - iRoundToInt4) - iRoundToInt3) + "%");
                    }
                    fragmentMonthSleepBinding25.k0.setText(monthSleepFragment9.formatText(i17));
                    fragmentMonthSleepBinding25.d0.setText(monthSleepFragment9.formatText(i13));
                    fragmentMonthSleepBinding25.u0.setText(monthSleepFragment9.formatText(i15));
                    fragmentMonthSleepBinding25.j0.setText(iRoundToInt4 + "%");
                    fragmentMonthSleepBinding25.c0.setText(iRoundToInt + "%");
                    fragmentMonthSleepBinding25.t0.setText(iRoundToInt3 + "%");
                    if (iRoundToInt2 <= 0) {
                        fragmentMonthSleepBinding25.l.setProgress(5);
                    } else {
                        fragmentMonthSleepBinding25.l.setProgress(iRoundToInt2);
                    }
                    fragmentMonthSleepBinding25.n.setProgress(iRoundToInt4);
                    fragmentMonthSleepBinding25.m.setProgress(iRoundToInt);
                    fragmentMonthSleepBinding25.o.setProgress(iRoundToInt3);
                    int iRoundToInt5 = MathKt.roundToInt((i8 * 1.0f) / i18);
                    fragmentMonthSleepBinding25.O.setText(monthSleepFragment9.formatText(iRoundToInt5));
                    fragmentMonthSleepBinding25.q.setProgress((iRoundToInt5 * 100) / 20);
                    fragmentMonthSleepBinding25.p.setProgress((i12 * 100) / 480);
                    String y_m_d = DateUtil.getFirstDayOfMonth(new DateUtil(list.get(0).getUnixTime(), true)).getY_M_D();
                    String y_m_d2 = DateUtil.getLastDayOfMonth(new DateUtil(list.get(0).getUnixTime(), true)).getY_M_D();
                    fragmentMonthSleepBinding25.E0.setText(y_m_d + "~" + y_m_d2);
                    fragmentMonthSleepBinding25.I.setText(String.valueOf(iCalcSleepScore));
                    fragmentMonthSleepBinding25.u.setPercentage(iCalcSleepScore);
                    if (iCalcSleepScore < 60) {
                        fragmentMonthSleepBinding25.C0.setText(monthSleepFragment9.getString(R.string.qc_text_8016));
                    } else if (60 <= iCalcSleepScore && iCalcSleepScore < 75) {
                        fragmentMonthSleepBinding25.C0.setText(monthSleepFragment9.getString(R.string.qc_text_8015));
                    } else if (75 > iCalcSleepScore || iCalcSleepScore >= 90) {
                        fragmentMonthSleepBinding25.C0.setText(monthSleepFragment9.getString(R.string.qc_text_8013));
                    } else {
                        fragmentMonthSleepBinding25.C0.setText(monthSleepFragment9.getString(R.string.qc_text_8014));
                    }
                    if (iCalcSleepScore < 60) {
                        fragmentMonthSleepBinding25.v0.setText("80%");
                    } else if (60 <= iCalcSleepScore && iCalcSleepScore < 70) {
                        fragmentMonthSleepBinding25.v0.setText("82%");
                    } else if (70 <= iCalcSleepScore && iCalcSleepScore < 80) {
                        fragmentMonthSleepBinding25.v0.setText("85%");
                    } else if (80 <= iCalcSleepScore && iCalcSleepScore < 85) {
                        fragmentMonthSleepBinding25.v0.setText("90%");
                    } else if (85 <= iCalcSleepScore && iCalcSleepScore < 90) {
                        fragmentMonthSleepBinding25.v0.setText("95%");
                    } else if (90 > iCalcSleepScore || iCalcSleepScore >= 95) {
                        fragmentMonthSleepBinding25.v0.setText("100%");
                    } else {
                        fragmentMonthSleepBinding25.v0.setText("99%");
                    }
                    if (i16 > 0) {
                        TextView textView7 = fragmentMonthSleepBinding25.Q;
                        StringCompanionObject stringCompanionObject3 = StringCompanionObject.a;
                        String string7 = monthSleepFragment9.getString(R.string.qc_text_8054);
                        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
                        String str11 = String.format(string7, Arrays.copyOf(new Object[]{String.valueOf(MathKt.roundToInt((i10 * 1.0f) / i16))}, 1));
                        Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
                        textView7.setText(str11);
                        fragmentMonthSleepBinding25.r.setProgress(((i10 / i16) * 100) / 80);
                    } else {
                        TextView textView8 = fragmentMonthSleepBinding25.Q;
                        StringCompanionObject stringCompanionObject4 = StringCompanionObject.a;
                        String string8 = monthSleepFragment9.getString(R.string.qc_text_8054);
                        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                        String str12 = String.format(string8, Arrays.copyOf(new Object[]{"--"}, 1));
                        Intrinsics.checkNotNullExpressionValue(str12, "format(...)");
                        textView8.setText(str12);
                        fragmentMonthSleepBinding25.r.setProgress(0);
                    }
                    if (i7 > 0) {
                        fragmentMonthSleepBinding25.S.setText(MathKt.roundToInt((i11 * 1.0f) / i7) + "%");
                        fragmentMonthSleepBinding25.s.setProgress(i11 / i7);
                    } else {
                        fragmentMonthSleepBinding25.S.setText("--%");
                        fragmentMonthSleepBinding25.s.setProgress(0);
                    }
                    if (i6 > 0) {
                        fragmentMonthSleepBinding25.U.setText(MathKt.roundToInt((i9 * 1.0f) / i6) + "ms");
                        fragmentMonthSleepBinding25.t.setProgress(((i9 / i6) * 100) / 200);
                    } else {
                        fragmentMonthSleepBinding25.U.setText(str6);
                        fragmentMonthSleepBinding25.t.setProgress(0);
                    }
                    ViewKt.gone(fragmentMonthSleepBinding25.D);
                }
                Unit unit3 = Unit.a;
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.d7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthSleepFragment.loadDataOnce$lambda$4(function1, obj);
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
        FragmentMonthSleepBinding fragmentMonthSleepBindingInflate = FragmentMonthSleepBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentMonthSleepBindingInflate, "inflate(...)");
        this.binding = fragmentMonthSleepBindingInflate;
        if (fragmentMonthSleepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthSleepBindingInflate = null;
        }
        return fragmentMonthSleepBindingInflate.getRoot();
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
            MonthSleepFragmentViewModel viewModel = getViewModel();
            DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(new DateUtil());
            Intrinsics.checkNotNullExpressionValue(firstDayOfMonth, "getFirstDayOfMonth(...)");
            viewModel.queryWeekSleepHistory(firstDayOfMonth);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        try {
            FragmentMonthSleepBinding fragmentMonthSleepBinding = this.binding;
            FragmentMonthSleepBinding fragmentMonthSleepBinding2 = null;
            if (fragmentMonthSleepBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding = null;
            }
            fragmentMonthSleepBinding.l.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_7));
            FragmentMonthSleepBinding fragmentMonthSleepBinding3 = this.binding;
            if (fragmentMonthSleepBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding3 = null;
            }
            fragmentMonthSleepBinding3.n.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_9));
            FragmentMonthSleepBinding fragmentMonthSleepBinding4 = this.binding;
            if (fragmentMonthSleepBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding4 = null;
            }
            fragmentMonthSleepBinding4.m.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.sleep_item_progress_10));
            FragmentMonthSleepBinding fragmentMonthSleepBinding5 = this.binding;
            if (fragmentMonthSleepBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding5 = null;
            }
            fragmentMonthSleepBinding5.p.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.q_view_step_7));
            FragmentMonthSleepBinding fragmentMonthSleepBinding6 = this.binding;
            if (fragmentMonthSleepBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding6 = null;
            }
            fragmentMonthSleepBinding6.q.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.q_view_step_7));
            FragmentMonthSleepBinding fragmentMonthSleepBinding7 = this.binding;
            if (fragmentMonthSleepBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding7 = null;
            }
            fragmentMonthSleepBinding7.r.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.q_view_step_7));
            FragmentMonthSleepBinding fragmentMonthSleepBinding8 = this.binding;
            if (fragmentMonthSleepBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentMonthSleepBinding8 = null;
            }
            fragmentMonthSleepBinding8.s.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.q_view_step_7));
            FragmentMonthSleepBinding fragmentMonthSleepBinding9 = this.binding;
            if (fragmentMonthSleepBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                fragmentMonthSleepBinding2 = fragmentMonthSleepBinding9;
            }
            fragmentMonthSleepBinding2.t.setBgColor(SkinCompatResources.getColor(getActivity(), R.color.q_view_step_7));
        } catch (Exception unused) {
        }
    }
}
