package com.qcwireless.smart.ui.home.sleep.day;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.google.gson.Gson;
import com.oudmon.ble.base.communication.rsp.SleepNewProtoResp;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.CalendarNotifyEvent;
import com.qcwireless.smart.base.event.GoalSettingEvent;
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.ShareEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.FileUtils;
import com.qcwireless.smart.base.utils.MoshiUtils;
import com.qcwireless.smart.base.utils.TypeToken;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentDaySleepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.bean.device.OneKeySupport;
import com.qcwireless.smart.ui.base.view.CircularProgressBar;
import com.qcwireless.smart.ui.base.view.QDateSwitchView;
import com.qcwireless.smart.ui.base.view.QHeartSleepDetailLineChartView;
import com.qcwireless.smart.ui.base.view.QSleepBarChart;
import com.qcwireless.smart.ui.base.view.QSleepBloodOxygenLineChartHomeView;
import com.qcwireless.smart.ui.base.view.RingSleepHrvChartHomeView;
import com.qcwireless.smart.ui.home.sleep.SleepActivity;
import com.qcwireless.smart.ui.home.sleep.SleepContinuityActivity;
import com.qcwireless.smart.ui.home.sleep.SleepDescActivity;
import com.qcwireless.smart.ui.home.sleep.adapter.LunchSleepAdapter;
import com.qcwireless.smart.ui.home.sleep.adapter.SleepWeekDaySelectAdapter;
import com.qcwireless.smart.ui.home.sleep.adapter.TargetCompletionAdapter;
import com.qcwireless.smart.ui.home.sleep.aigo.AlSleepUtil;
import com.qcwireless.smart.ui.home.sleep.bean.SleepLunchBean;
import com.qcwireless.smart.ui.home.sleep.bean.SleepViewBean;
import com.qcwireless.smart.ui.home.sleep.day.DaySleepFragmentViewModel;
import com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment;
import com.qcwireless.smart.ui.home.step.adapter.WeekDayAdapter;
import com.qcwireless.smart.ui.home.step.bean.WeekDayTag;
import com.qcwireless.smart.ui.home.step.day.RingDayStepFragment;
import com.squareup.moshi.JsonAdapter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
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
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0001AB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010(\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00107\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/widget/TextView;", "view", "", "textView", "(Landroid/widget/TextView;)V", "Landroidx/core/widget/NestedScrollView;", "nestedScrollView", "Landroid/graphics/Bitmap;", "takeScreenshot", "(Landroidx/core/widget/NestedScrollView;)Landroid/graphics/Bitmap;", "screenshot", "", "saveScreenshotToStorage", "(Landroid/graphics/Bitmap;)Ljava/lang/String;", "imagePath", "shareImage", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "onDestroy", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "", "minute", "formatText", "(I)Ljava/lang/String;", "Lcom/qcwireless/smart/databinding/FragmentDaySleepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentDaySleepBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/home/sleep/day/DaySleepFragmentViewModel;", "viewModel", "Lcom/oudmon/qc_utils/date/DateUtil;", "c", "Lcom/oudmon/qc_utils/date/DateUtil;", "date", "Lcom/qcwireless/smart/ui/home/sleep/adapter/SleepWeekDaySelectAdapter;", "d", "Lcom/qcwireless/smart/ui/home/sleep/adapter/SleepWeekDaySelectAdapter;", "tagAdapter", "Lcom/qcwireless/smart/ui/home/sleep/adapter/TargetCompletionAdapter;", "e", "Lcom/qcwireless/smart/ui/home/sleep/adapter/TargetCompletionAdapter;", "targetCompletionAdapter", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRingDaySleepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RingDaySleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtilsKt\n+ 4 MoshiUtils.kt\ncom/qcwireless/smart/base/utils/MoshiUtils\n+ 5 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,935:1\n54#2,3:936\n99#3:939\n99#3:942\n33#4:940\n85#4:941\n33#4:943\n85#4:944\n29#5,9:945\n38#5,2:955\n86#5,38:957\n40#5:995\n1#6:954\n*S KotlinDebug\n*F\n+ 1 RingDaySleepFragment.kt\ncom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment\n*L\n72#1:936,3\n677#1:939\n796#1:942\n677#1:940\n677#1:941\n796#1:943\n796#1:944\n641#1:945,9\n641#1:955,2\n641#1:957,38\n641#1:995\n641#1:954\n*E\n"})
public final class RingDaySleepFragment extends BaseFragment {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentDaySleepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public DateUtil date;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public SleepWeekDaySelectAdapter tagAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public TargetCompletionAdapter targetCompletionAdapter;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final RingDaySleepFragment newInstance() {
            return new RingDaySleepFragment();
        }

        private Companion() {
        }
    }

    public RingDaySleepFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<DaySleepFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$special$$inlined$viewModel$default$1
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
    public static final void loadDataOnce$lambda$10(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$11(RingDaySleepFragment this$0, int i, boolean z) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        DateUtil dateUtil = this$0.getViewModel().getWeekTagList().get(i).getDateUtil();
        if (dateUtil.getUnixTimestamp() > new DateUtil().getUnixTimestamp()) {
            ThreadExtKt.ktxRunOnUi(this$0, new Function1<RingDaySleepFragment, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$loadDataOnce$9$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(RingDaySleepFragment ringDaySleepFragment) {
                    invoke2(ringDaySleepFragment);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull RingDaySleepFragment ktxRunOnUi) {
                    Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                    String string = ktxRunOnUi.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    GlobalKt.showToast$default(string, 0, 1, null);
                }
            });
            return;
        }
        Intrinsics.checkNotNull(dateUtil);
        this$0.date = dateUtil;
        Iterator<WeekDayTag> it = this$0.getViewModel().getWeekTagList().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            int i3 = i2 + 1;
            it.next().setCheck(i2 == i);
            i2 = i3;
        }
        SleepWeekDaySelectAdapter sleepWeekDaySelectAdapter = this$0.tagAdapter;
        FragmentDaySleepBinding fragmentDaySleepBinding = null;
        if (sleepWeekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            sleepWeekDaySelectAdapter = null;
        }
        sleepWeekDaySelectAdapter.notifyDataSetChanged();
        FragmentDaySleepBinding fragmentDaySleepBinding2 = this$0.binding;
        if (fragmentDaySleepBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDaySleepBinding = fragmentDaySleepBinding2;
        }
        fragmentDaySleepBinding.E.setDateUtil(this$0.date);
        XLog.i(this$0.date.getY_M_D());
        this$0.getViewModel().showDaySleepView(this$0.date);
        this$0.getViewModel().showDaySleepLunch(this$0.date);
        this$0.getViewModel().sleepTarget(this$0.date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$0(RingDaySleepFragment this$0, View view) {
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
    public static final void loadDataOnce$lambda$2$lambda$1(FragmentDaySleepBinding this_run, RingDaySleepFragment this$0, QSleepBarChart.SleepDataBean sleepDataBean) {
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (sleepDataBean == null) {
            this_run.M0.setText("");
            return;
        }
        DateUtil dateUtil = new DateUtil(sleepDataBean.getSleepStart(), true);
        DateUtil dateUtil2 = new DateUtil(sleepDataBean.getSleepEnd(), true);
        this_run.V0.setText(dateUtil.getHHmmDate() + "~" + dateUtil2.getHHmmDate());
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
    public static final void loadDataOnce$lambda$6(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$8(RingDaySleepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt("startTime", (int) this$0.date.getUnixTimestamp());
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) SleepContinuityActivity.class);
            intent.setFlags(1);
            intent.putExtras(bundle);
            for (Pair pair : arrayList) {
                if (pair != null) {
                    String str = (String) pair.getFirst();
                    Object second = pair.getSecond();
                    if (second instanceof Integer) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).intValue()), "putExtra(...)");
                    } else if (second instanceof Byte) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).byteValue()), "putExtra(...)");
                    } else if (second instanceof Character) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Character) second).charValue()), "putExtra(...)");
                    } else if (second instanceof Short) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).shortValue()), "putExtra(...)");
                    } else if (second instanceof Boolean) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Boolean) second).booleanValue()), "putExtra(...)");
                    } else if (second instanceof Long) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).longValue()), "putExtra(...)");
                    } else if (second instanceof Float) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).floatValue()), "putExtra(...)");
                    } else if (second instanceof Double) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, ((Number) second).doubleValue()), "putExtra(...)");
                    } else if (second instanceof String) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (String) second), "putExtra(...)");
                    } else if (second instanceof CharSequence) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (CharSequence) second), "putExtra(...)");
                    } else if (second instanceof Parcelable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                    } else if (second instanceof Object[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof ArrayList) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof Serializable) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Serializable) second), "putExtra(...)");
                    } else if (second instanceof boolean[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (boolean[]) second), "putExtra(...)");
                    } else if (second instanceof byte[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (byte[]) second), "putExtra(...)");
                    } else if (second instanceof short[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (short[]) second), "putExtra(...)");
                    } else if (second instanceof char[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (char[]) second), "putExtra(...)");
                    } else if (second instanceof int[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (int[]) second), "putExtra(...)");
                    } else if (second instanceof long[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (long[]) second), "putExtra(...)");
                    } else if (second instanceof float[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (float[]) second), "putExtra(...)");
                    } else if (second instanceof double[]) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (double[]) second), "putExtra(...)");
                    } else if (second instanceof Bundle) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Bundle) second), "putExtra(...)");
                    } else if (second instanceof Intent) {
                        Intrinsics.checkNotNullExpressionValue(intent.putExtra(str, (Parcelable) second), "putExtra(...)");
                    } else {
                        Unit unit = Unit.a;
                    }
                }
            }
            this$0.startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    private final String saveScreenshotToStorage(Bitmap screenshot) {
        FileUtils fileUtils = FileUtils.a;
        File file = new File(fileUtils.getGuideDirFile().getAbsoluteFile(), new DateUtil().getUnixTimestamp() + "screenshot.png");
        String absolutePath = fileUtils.getGuideDirFile().getAbsoluteFile().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        fileUtils.createDirs(absolutePath);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            screenshot.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String absolutePath2 = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
        return absolutePath2;
    }

    private final void shareImage(String imagePath) {
        Uri uriForFile = FileProvider.getUriForFile(getActivity(), getActivity().getPackageName() + ".imagePicker.provider", new File(imagePath));
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.putExtra("android.intent.extra.STREAM", uriForFile);
        startActivity(Intent.createChooser(intent, "分享截图到"));
    }

    private final Bitmap takeScreenshot(NestedScrollView nestedScrollView) {
        int childCount = nestedScrollView.getChildCount();
        int height = 0;
        for (int i = 0; i < childCount; i++) {
            height += nestedScrollView.getChildAt(i).getHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(nestedScrollView.getWidth(), height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Rect rect = new Rect(0, 0, nestedScrollView.getWidth(), height);
        Paint paint = new Paint();
        paint.setColor(SkinCompatResources.getColor(getActivity(), R.color.color_F9F9F9));
        canvas.drawRect(rect, paint);
        nestedScrollView.draw(canvas);
        return bitmapCreateBitmap;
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
        int whatDayRing = DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp());
        DaySleepFragmentViewModel viewModel = getViewModel();
        DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
        viewModel.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
        getViewModel().sleepTarget(this.date);
        this.tagAdapter = new SleepWeekDaySelectAdapter(getActivity(), getViewModel().getWeekTagList());
        this.targetCompletionAdapter = new TargetCompletionAdapter(getActivity(), getViewModel().getWeekSleepList());
        FragmentDaySleepBinding fragmentDaySleepBinding = this.binding;
        FragmentDaySleepBinding fragmentDaySleepBinding2 = null;
        if (fragmentDaySleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding = null;
        }
        RecyclerView recyclerView = fragmentDaySleepBinding.R;
        TargetCompletionAdapter targetCompletionAdapter = this.targetCompletionAdapter;
        if (targetCompletionAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("targetCompletionAdapter");
            targetCompletionAdapter = null;
        }
        recyclerView.setAdapter(targetCompletionAdapter);
        FragmentDaySleepBinding fragmentDaySleepBinding3 = this.binding;
        if (fragmentDaySleepBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding3 = null;
        }
        fragmentDaySleepBinding3.R.setLayoutManager(new GridLayoutManager(getActivity(), 7));
        FragmentDaySleepBinding fragmentDaySleepBinding4 = this.binding;
        if (fragmentDaySleepBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding4 = null;
        }
        TextView textView = fragmentDaySleepBinding4.i0;
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String string = getString(R.string.qc_text_8054);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"--"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        textView.setText(str);
        RingDayStepFragment.RecyclerViewSwipeListener recyclerViewSwipeListener = new RingDayStepFragment.RecyclerViewSwipeListener(getActivity(), new RingDayStepFragment.MyTouchListener() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$loadDataOnce$touch$1
            @Override // com.qcwireless.smart.ui.home.step.day.RingDayStepFragment.MyTouchListener
            public void touchDirection(int direction) {
                FragmentDaySleepBinding fragmentDaySleepBinding5 = null;
                if (DateUtil.firstDayOfWeekRing(this.a.date).getUnixTimestamp() + ((long) 604800) > new DateUtil().getUnixTimestamp() && direction == 2) {
                    String string2 = this.a.getString(R.string.qc_text_229);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    GlobalKt.showToast$default(string2, 0, 1, null);
                    return;
                }
                DateUtil dateUtil = this.a.date;
                if (direction == 1) {
                    dateUtil.addDay(-7);
                    this.a.getViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                } else {
                    dateUtil.addDay(7);
                    if (dateUtil.getZeroTime() > new DateUtil().getUnixTimestamp()) {
                        this.a.getViewModel().queryTagData(new DateUtil(), DateUtil.getWhatDayRing(new DateUtil().getUnixTimestamp()));
                        this.a.date = new DateUtil();
                        FragmentDaySleepBinding fragmentDaySleepBinding6 = this.a.binding;
                        if (fragmentDaySleepBinding6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentDaySleepBinding5 = fragmentDaySleepBinding6;
                        }
                        fragmentDaySleepBinding5.E.setDateUtil(this.a.date);
                        XLog.i(this.a.date.getY_M_D());
                        this.a.getViewModel().showDaySleepView(this.a.date);
                        this.a.getViewModel().showDaySleepLunch(this.a.date);
                        return;
                    }
                    this.a.getViewModel().queryTagData(dateUtil, DateUtil.getWhatDayRing(dateUtil.getUnixTimestamp()));
                }
                this.a.getViewModel().sleepTarget(dateUtil);
                this.a.date = dateUtil;
                FragmentDaySleepBinding fragmentDaySleepBinding7 = this.a.binding;
                if (fragmentDaySleepBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDaySleepBinding5 = fragmentDaySleepBinding7;
                }
                fragmentDaySleepBinding5.E.setDateUtil(dateUtil);
                XLog.i(dateUtil.getY_M_D());
                this.a.getViewModel().showDaySleepView(dateUtil);
                this.a.getViewModel().showDaySleepLunch(dateUtil);
            }
        });
        FragmentDaySleepBinding fragmentDaySleepBinding5 = this.binding;
        if (fragmentDaySleepBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding5 = null;
        }
        fragmentDaySleepBinding5.f1.addOnItemTouchListener(recyclerViewSwipeListener);
        final FragmentDaySleepBinding fragmentDaySleepBinding6 = this.binding;
        if (fragmentDaySleepBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding6 = null;
        }
        SleepWeekDaySelectAdapter sleepWeekDaySelectAdapter = this.tagAdapter;
        if (sleepWeekDaySelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            sleepWeekDaySelectAdapter = null;
        }
        sleepWeekDaySelectAdapter.setSelectMode(WeekDayAdapter.SelectMode.SINGLE_SELECT);
        RecyclerView recyclerView2 = fragmentDaySleepBinding6.f1;
        SleepWeekDaySelectAdapter sleepWeekDaySelectAdapter2 = this.tagAdapter;
        if (sleepWeekDaySelectAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            sleepWeekDaySelectAdapter2 = null;
        }
        recyclerView2.setAdapter(sleepWeekDaySelectAdapter2);
        fragmentDaySleepBinding6.f1.setLayoutManager(new GridLayoutManager(getActivity(), 7));
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getSupportRem()) {
            ViewKt.visible(fragmentDaySleepBinding6.N0);
            ViewKt.visible(fragmentDaySleepBinding6.m);
        } else {
            ViewKt.gone(fragmentDaySleepBinding6.N0);
            ViewKt.gone(fragmentDaySleepBinding6.m);
        }
        fragmentDaySleepBinding6.E.setDateUtil(new DateUtil());
        fragmentDaySleepBinding6.E.setDateListener(new QDateSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$loadDataOnce$1$1
            @Override // com.qcwireless.smart.ui.base.view.QDateSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                this.a.date = dateUtil;
                fragmentDaySleepBinding6.E.setDateUtil(dateUtil);
                this.a.getViewModel().showDaySleepView(dateUtil);
                this.a.getViewModel().showDaySleepLunch(dateUtil);
                int whatDayRing2 = DateUtil.getWhatDayRing(this.a.date.getUnixTimestamp());
                DaySleepFragmentViewModel viewModel2 = this.a.getViewModel();
                DateUtil dateUtilFirstDayOfWeekRing2 = DateUtil.firstDayOfWeekRing(this.a.date);
                Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing2, "firstDayOfWeekRing(...)");
                viewModel2.queryTagData(dateUtilFirstDayOfWeekRing2, whatDayRing2);
                this.a.getViewModel().sleepTarget(this.a.date);
            }
        });
        fragmentDaySleepBinding6.E.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.c7.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDaySleepFragment.loadDataOnce$lambda$2$lambda$0(this.a, view);
            }
        });
        TextView tvSleepType = fragmentDaySleepBinding6.X0;
        Intrinsics.checkNotNullExpressionValue(tvSleepType, "tvSleepType");
        textView(tvSleepType);
        TextView tvSleepRapid = fragmentDaySleepBinding6.N0;
        Intrinsics.checkNotNullExpressionValue(tvSleepRapid, "tvSleepRapid");
        textView(tvSleepRapid);
        fragmentDaySleepBinding6.l.setListener(new QSleepBarChart.OnSelectedListener() { // from class: com.realsil.sdk.bbpro.c7.g
            @Override // com.qcwireless.smart.ui.base.view.QSleepBarChart.OnSelectedListener
            public final void onSelected(QSleepBarChart.SleepDataBean sleepDataBean) {
                RingDaySleepFragment.loadDataOnce$lambda$2$lambda$1(fragmentDaySleepBinding6, this, sleepDataBean);
            }
        });
        if (companion.getInstance().getHrvSupport()) {
            ViewKt.visible(fragmentDaySleepBinding6.j);
        } else {
            ViewKt.gone(fragmentDaySleepBinding6.j);
        }
        if (companion.getInstance().getBloodOxygenSupport()) {
            ViewKt.visible(fragmentDaySleepBinding6.h);
        } else {
            ViewKt.gone(fragmentDaySleepBinding6.h);
        }
        if (companion.getInstance().getSupportSkinTemperature()) {
            FragmentDaySleepBinding fragmentDaySleepBinding7 = this.binding;
            if (fragmentDaySleepBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding7 = null;
            }
            fragmentDaySleepBinding7.Z0.setText(getString(R.string.ring_text_mine_78));
        } else {
            FragmentDaySleepBinding fragmentDaySleepBinding8 = this.binding;
            if (fragmentDaySleepBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding8 = null;
            }
            fragmentDaySleepBinding8.Z0.setText(getString(R.string.ring_text_mine_166));
        }
        LiveData<DateUtil> lastDate = getViewModel().getLastDate();
        final Function1<DateUtil, Unit> function1 = new Function1<DateUtil, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.2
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
                RingDaySleepFragment ringDaySleepFragment = RingDaySleepFragment.this;
                Intrinsics.checkNotNull(dateUtil);
                ringDaySleepFragment.date = dateUtil;
                FragmentDaySleepBinding fragmentDaySleepBinding9 = RingDaySleepFragment.this.binding;
                FragmentDaySleepBinding fragmentDaySleepBinding10 = null;
                if (fragmentDaySleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding9 = null;
                }
                fragmentDaySleepBinding9.E.setDateUtil(dateUtil);
                RingDaySleepFragment.this.getViewModel().showDaySleepView(dateUtil);
                RingDaySleepFragment.this.getViewModel().showDaySleepLunch(dateUtil);
                FragmentDaySleepBinding fragmentDaySleepBinding11 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding11 = null;
                }
                fragmentDaySleepBinding11.u.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.sleep_item_progress_7));
                FragmentDaySleepBinding fragmentDaySleepBinding12 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding12 = null;
                }
                fragmentDaySleepBinding12.w.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.sleep_item_progress_9));
                FragmentDaySleepBinding fragmentDaySleepBinding13 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding13 = null;
                }
                fragmentDaySleepBinding13.v.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.sleep_item_progress_10));
                FragmentDaySleepBinding fragmentDaySleepBinding14 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding14 = null;
                }
                fragmentDaySleepBinding14.x.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.sleep_item_progress_15));
                FragmentDaySleepBinding fragmentDaySleepBinding15 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding15 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding15 = null;
                }
                fragmentDaySleepBinding15.y.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding16 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding16 = null;
                }
                fragmentDaySleepBinding16.z.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding17 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding17 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding17 = null;
                }
                fragmentDaySleepBinding17.A.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding18 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding18 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding18 = null;
                }
                fragmentDaySleepBinding18.B.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                FragmentDaySleepBinding fragmentDaySleepBinding19 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding19 = null;
                }
                fragmentDaySleepBinding19.C.setBgColor(SkinCompatResources.getColor(RingDaySleepFragment.this.getActivity(), R.color.q_view_step_7));
                RingDaySleepFragment ringDaySleepFragment2 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding20 = ringDaySleepFragment2.binding;
                if (fragmentDaySleepBinding20 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding20 = null;
                }
                TextView tvSleepAwake1 = fragmentDaySleepBinding20.o0;
                Intrinsics.checkNotNullExpressionValue(tvSleepAwake1, "tvSleepAwake1");
                ringDaySleepFragment2.textView(tvSleepAwake1);
                RingDaySleepFragment ringDaySleepFragment3 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding21 = ringDaySleepFragment3.binding;
                if (fragmentDaySleepBinding21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding21 = null;
                }
                TextView tvSleepLight1 = fragmentDaySleepBinding21.F0;
                Intrinsics.checkNotNullExpressionValue(tvSleepLight1, "tvSleepLight1");
                ringDaySleepFragment3.textView(tvSleepLight1);
                RingDaySleepFragment ringDaySleepFragment4 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding22 = ringDaySleepFragment4.binding;
                if (fragmentDaySleepBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding22 = null;
                }
                TextView tvSleepDeep1 = fragmentDaySleepBinding22.t0;
                Intrinsics.checkNotNullExpressionValue(tvSleepDeep1, "tvSleepDeep1");
                ringDaySleepFragment4.textView(tvSleepDeep1);
                RingDaySleepFragment ringDaySleepFragment5 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding23 = ringDaySleepFragment5.binding;
                if (fragmentDaySleepBinding23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding23 = null;
                }
                TextView tvSleepScore2 = fragmentDaySleepBinding23.T0;
                Intrinsics.checkNotNullExpressionValue(tvSleepScore2, "tvSleepScore2");
                ringDaySleepFragment5.textView(tvSleepScore2);
                RingDaySleepFragment ringDaySleepFragment6 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding24 = ringDaySleepFragment6.binding;
                if (fragmentDaySleepBinding24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding24 = null;
                }
                TextView tvSleepRapid1 = fragmentDaySleepBinding24.O0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid1, "tvSleepRapid1");
                ringDaySleepFragment6.textView(tvSleepRapid1);
                RingDaySleepFragment ringDaySleepFragment7 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding25 = ringDaySleepFragment7.binding;
                if (fragmentDaySleepBinding25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding25 = null;
                }
                TextView tvSleepRapid12 = fragmentDaySleepBinding25.O0;
                Intrinsics.checkNotNullExpressionValue(tvSleepRapid12, "tvSleepRapid1");
                ringDaySleepFragment7.textView(tvSleepRapid12);
                RingDaySleepFragment ringDaySleepFragment8 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding26 = ringDaySleepFragment8.binding;
                if (fragmentDaySleepBinding26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding26 = null;
                }
                TextView tvTemp = fragmentDaySleepBinding26.Z0;
                Intrinsics.checkNotNullExpressionValue(tvTemp, "tvTemp");
                ringDaySleepFragment8.textView(tvTemp);
                RingDaySleepFragment ringDaySleepFragment9 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding27 = ringDaySleepFragment9.binding;
                if (fragmentDaySleepBinding27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding27 = null;
                }
                TextView tvSleep4 = fragmentDaySleepBinding27.h0;
                Intrinsics.checkNotNullExpressionValue(tvSleep4, "tvSleep4");
                ringDaySleepFragment9.textView(tvSleep4);
                RingDaySleepFragment ringDaySleepFragment10 = RingDaySleepFragment.this;
                FragmentDaySleepBinding fragmentDaySleepBinding28 = ringDaySleepFragment10.binding;
                if (fragmentDaySleepBinding28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDaySleepBinding10 = fragmentDaySleepBinding28;
                }
                TextView tvSleep41 = fragmentDaySleepBinding10.i0;
                Intrinsics.checkNotNullExpressionValue(tvSleep41, "tvSleep41");
                ringDaySleepFragment10.textView(tvSleep41);
            }
        };
        lastDate.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.h
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDaySleepFragment.loadDataOnce$lambda$3(function1, obj);
            }
        });
        LiveData<DaySleepFragmentViewModel.DayStepUI> uiOtherDataDetail = getViewModel().getUiOtherDataDetail();
        final Function1<DaySleepFragmentViewModel.DayStepUI, Unit> function12 = new Function1<DaySleepFragmentViewModel.DayStepUI, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.3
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
                FragmentDaySleepBinding fragmentDaySleepBinding9 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding9 = null;
                }
                RingDaySleepFragment ringDaySleepFragment = RingDaySleepFragment.this;
                if (dayStepUI.getHasSleep() <= 0) {
                    TextView textView2 = fragmentDaySleepBinding9.i0;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String string2 = ringDaySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                    fragmentDaySleepBinding9.A.setProgress(0);
                    fragmentDaySleepBinding9.k0.setText("--%");
                    fragmentDaySleepBinding9.B.setProgress(0);
                    fragmentDaySleepBinding9.m0.setText("--ms");
                    fragmentDaySleepBinding9.C.setProgress(0);
                    fragmentDaySleepBinding9.N.setData(0L, 0L, new ArrayList());
                    fragmentDaySleepBinding9.L.setData(0L, 0L, new ArrayList());
                    fragmentDaySleepBinding9.O.setData(0L, 0L, new ArrayList());
                    fragmentDaySleepBinding9.S.setData(new ArrayList(), 0L, 0L);
                    fragmentDaySleepBinding9.c1.setText("");
                    fragmentDaySleepBinding9.d1.setText("");
                    return;
                }
                if (dayStepUI.getHeart() > 0) {
                    TextView textView3 = fragmentDaySleepBinding9.i0;
                    StringCompanionObject stringCompanionObject3 = StringCompanionObject.a;
                    String string3 = ringDaySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{String.valueOf(dayStepUI.getHeart())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView3.setText(str3);
                    fragmentDaySleepBinding9.A.setProgress((dayStepUI.getHeart() * 100) / 80);
                    fragmentDaySleepBinding9.N.setData(dayStepUI.getStartSleep(), dayStepUI.getEndSleep(), dayStepUI.getSleepHeart());
                    int value = 0;
                    int min = 0;
                    for (QHeartSleepDetailLineChartView.HeartDataBean heartDataBean : dayStepUI.getSleepHeart()) {
                        min += heartDataBean.getMin();
                        value += heartDataBean.getValue();
                    }
                    XLog.i("sleep:" + value + ",tot:" + min);
                } else {
                    TextView textView4 = fragmentDaySleepBinding9.i0;
                    StringCompanionObject stringCompanionObject4 = StringCompanionObject.a;
                    String string4 = ringDaySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView4.setText(str4);
                    fragmentDaySleepBinding9.A.setProgress(0);
                    fragmentDaySleepBinding9.N.setData(0L, 0L, new ArrayList());
                }
                if (dayStepUI.getSpo2() > 0) {
                    fragmentDaySleepBinding9.k0.setText(dayStepUI.getSpo2() + "%");
                    fragmentDaySleepBinding9.B.setProgress(dayStepUI.getSpo2());
                    fragmentDaySleepBinding9.L.setData(dayStepUI.getStartSleep(), dayStepUI.getEndSleep(), dayStepUI.getBoList());
                } else {
                    fragmentDaySleepBinding9.L.setData(0L, 0L, new ArrayList());
                    fragmentDaySleepBinding9.k0.setText("--%");
                    fragmentDaySleepBinding9.B.setProgress(0);
                }
                if (dayStepUI.getHrv() > 0) {
                    fragmentDaySleepBinding9.m0.setText(dayStepUI.getHrv() + "ms");
                    fragmentDaySleepBinding9.C.setProgress((dayStepUI.getHrv() * 100) / 200);
                    fragmentDaySleepBinding9.O.setData(dayStepUI.getStartSleep(), dayStepUI.getEndSleep(), dayStepUI.getHrvList());
                } else {
                    fragmentDaySleepBinding9.m0.setText("--ms");
                    fragmentDaySleepBinding9.C.setProgress(0);
                    fragmentDaySleepBinding9.O.setData(0L, 0L, new ArrayList());
                }
                if (dayStepUI.getTempMax() <= 0.0f) {
                    fragmentDaySleepBinding9.S.setData(new ArrayList(), 0L, 0L);
                    return;
                }
                fragmentDaySleepBinding9.S.setData(dayStepUI.getTempList(), dayStepUI.getStartSleep(), dayStepUI.getEndSleep());
                if (!UserConfig.INSTANCE.getInstance().getTemperature()) {
                    fragmentDaySleepBinding9.c1.setText(dayStepUI.getTempMax() + ringDaySleepFragment.getString(R.string.qc_text_27));
                    fragmentDaySleepBinding9.d1.setText(dayStepUI.getTempMin() + ringDaySleepFragment.getString(R.string.qc_text_27));
                    return;
                }
                TextView textView5 = fragmentDaySleepBinding9.c1;
                float f = 32;
                String str5 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((dayStepUI.getTempMax() * 1.8f) + f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                textView5.setText(str5 + ringDaySleepFragment.getString(R.string.qc_text_28));
                TextView textView6 = fragmentDaySleepBinding9.d1;
                String str6 = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf((dayStepUI.getTempMin() * 1.8f) + f)}, 1));
                Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                textView6.setText(str6 + ringDaySleepFragment.getString(R.string.qc_text_28));
            }
        };
        uiOtherDataDetail.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.i
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDaySleepFragment.loadDataOnce$lambda$4(function12, obj);
            }
        });
        LiveData<SleepLunchBean> uiLunchState = getViewModel().getUiLunchState();
        final Function1<SleepLunchBean, Unit> function13 = new Function1<SleepLunchBean, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SleepLunchBean sleepLunchBean) {
                invoke2(sleepLunchBean);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SleepLunchBean sleepLunchBean) {
                FragmentDaySleepBinding fragmentDaySleepBinding9 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding9 = null;
                }
                RingDaySleepFragment ringDaySleepFragment = RingDaySleepFragment.this;
                XLog.i(new Gson().toJson(sleepLunchBean));
                if (sleepLunchBean.getList() != null) {
                    List<SleepNewProtoResp.LunchSleepBean> list = sleepLunchBean.getList();
                    Intrinsics.checkNotNull(list);
                    if (!list.isEmpty()) {
                        ViewKt.visible(fragmentDaySleepBinding9.b);
                        LunchSleepAdapter lunchSleepAdapter = new LunchSleepAdapter();
                        fragmentDaySleepBinding9.J.setLayoutManager(new LinearLayoutManager(ringDaySleepFragment.requireContext()));
                        fragmentDaySleepBinding9.J.setAdapter(lunchSleepAdapter);
                        lunchSleepAdapter.setList(sleepLunchBean.getList());
                        return;
                    }
                }
                ViewKt.gone(fragmentDaySleepBinding9.b);
            }
        };
        uiLunchState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.j
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDaySleepFragment.loadDataOnce$lambda$5(function13, obj);
            }
        });
        LiveData<SleepViewBean> uiState = getViewModel().getUiState();
        final Function1<SleepViewBean, Unit> function14 = new Function1<SleepViewBean, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.5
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
                FragmentDaySleepBinding fragmentDaySleepBinding9 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding9 = null;
                }
                RingDaySleepFragment ringDaySleepFragment = RingDaySleepFragment.this;
                int[] iArr = {0, 0, 0, 0, 0};
                if (UserConfig.INSTANCE.getInstance().getSupportRem()) {
                    FragmentDaySleepBinding fragmentDaySleepBinding10 = ringDaySleepFragment.binding;
                    if (fragmentDaySleepBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding10 = null;
                    }
                    ViewKt.visible(fragmentDaySleepBinding10.N0);
                    FragmentDaySleepBinding fragmentDaySleepBinding11 = ringDaySleepFragment.binding;
                    if (fragmentDaySleepBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding11 = null;
                    }
                    ViewKt.visible(fragmentDaySleepBinding11.m);
                } else {
                    FragmentDaySleepBinding fragmentDaySleepBinding12 = ringDaySleepFragment.binding;
                    if (fragmentDaySleepBinding12 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding12 = null;
                    }
                    ViewKt.gone(fragmentDaySleepBinding12.N0);
                    FragmentDaySleepBinding fragmentDaySleepBinding13 = ringDaySleepFragment.binding;
                    if (fragmentDaySleepBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding13 = null;
                    }
                    ViewKt.gone(fragmentDaySleepBinding13.m);
                }
                if ((sleepViewBean != null ? sleepViewBean.getData() : null) == null || sleepViewBean.getData().isEmpty() || sleepViewBean.getTotalSleep() <= 0) {
                    fragmentDaySleepBinding9.n.dataInit(iArr);
                    fragmentDaySleepBinding9.l.setData(1612886400L, 1612886400L, new ArrayList());
                    fragmentDaySleepBinding9.e1.setText("--");
                    ViewKt.invisible(fragmentDaySleepBinding9.l);
                    ViewKt.visible(fragmentDaySleepBinding9.P);
                    fragmentDaySleepBinding9.F.setTitleValue("--");
                    fragmentDaySleepBinding9.F.setValue2("--");
                    fragmentDaySleepBinding9.H.setTitleValue("--");
                    fragmentDaySleepBinding9.I.setTitleValue("--");
                    fragmentDaySleepBinding9.G.setTitleValue("--");
                    fragmentDaySleepBinding9.X0.setText("");
                    fragmentDaySleepBinding9.M0.setText("");
                    fragmentDaySleepBinding9.L0.setText("--");
                    fragmentDaySleepBinding9.F.setStatusNull("");
                    fragmentDaySleepBinding9.G.setStatusNull("");
                    fragmentDaySleepBinding9.H.setStatusNull("");
                    fragmentDaySleepBinding9.I.setStatusNull("");
                    fragmentDaySleepBinding9.V0.setText("");
                    fragmentDaySleepBinding9.B0.setText("--");
                    fragmentDaySleepBinding9.I0.setText("--");
                    fragmentDaySleepBinding9.r0.setText("--");
                    fragmentDaySleepBinding9.R0.setText("--");
                    fragmentDaySleepBinding9.T0.setText("--");
                    TextView textView2 = fragmentDaySleepBinding9.e0;
                    StringCompanionObject stringCompanionObject2 = StringCompanionObject.a;
                    String string2 = ringDaySleepFragment.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView2.setText(str2);
                    TextView textView3 = fragmentDaySleepBinding9.g0;
                    String string3 = ringDaySleepFragment.getString(R.string.qc_text_8078);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String str3 = String.format(string3, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    textView3.setText(str3);
                    TextView textView4 = fragmentDaySleepBinding9.i0;
                    String string4 = ringDaySleepFragment.getString(R.string.qc_text_8054);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    String str4 = String.format(string4, Arrays.copyOf(new Object[]{"--"}, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView4.setText(str4);
                    fragmentDaySleepBinding9.y.setProgress(0);
                    fragmentDaySleepBinding9.z.setProgress(0);
                    fragmentDaySleepBinding9.u.setProgress(5);
                    fragmentDaySleepBinding9.w.setProgress(5);
                    fragmentDaySleepBinding9.v.setProgress(5);
                    fragmentDaySleepBinding9.x.setProgress(5);
                    fragmentDaySleepBinding9.q0.setText("--");
                    fragmentDaySleepBinding9.p0.setText("");
                    fragmentDaySleepBinding9.H0.setText("--");
                    fragmentDaySleepBinding9.Q0.setText("--");
                    fragmentDaySleepBinding9.G0.setText("");
                    fragmentDaySleepBinding9.P0.setText("");
                    fragmentDaySleepBinding9.v0.setText("--");
                    fragmentDaySleepBinding9.u0.setText("");
                    fragmentDaySleepBinding9.C0.setText("--");
                    fragmentDaySleepBinding9.J0.setText("--");
                    fragmentDaySleepBinding9.D.setProgress(0.0f);
                    fragmentDaySleepBinding9.a0.setText("--");
                    fragmentDaySleepBinding9.R0.setText("--");
                    fragmentDaySleepBinding9.T0.setText("--");
                    return;
                }
                ThreadExtKt.ktxRunOnUiDelay(fragmentDaySleepBinding9, 100L, new Function1<FragmentDaySleepBinding, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$loadDataOnce$5$1$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FragmentDaySleepBinding fragmentDaySleepBinding14) {
                        invoke2(fragmentDaySleepBinding14);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FragmentDaySleepBinding ktxRunOnUiDelay) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUiDelay, "$this$ktxRunOnUiDelay");
                        ktxRunOnUiDelay.l.setData(sleepViewBean.getStartTime(), sleepViewBean.getEndTime(), sleepViewBean.getData());
                        DateUtil dateUtil = new DateUtil(sleepViewBean.getStartTime(), true);
                        DateUtil dateUtil2 = new DateUtil(sleepViewBean.getEndTime(), true);
                        ktxRunOnUiDelay.e1.setText(dateUtil.getHHmmDate() + "-" + dateUtil2.getHHmmDate());
                    }
                });
                XLog.i(new Gson().toJson(sleepViewBean));
                fragmentDaySleepBinding9.F.setTitleValue(String.valueOf((sleepViewBean.getTotalSleep() / 60) / 60));
                fragmentDaySleepBinding9.F.setValue2(String.valueOf((sleepViewBean.getTotalSleep() / 60) % 60));
                float deepSleep = ((sleepViewBean.getDeepSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                float awakeSleep = ((sleepViewBean.getAwakeSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                float lightSleep = ((sleepViewBean.getLightSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                float rapidSleep = ((sleepViewBean.getRapidSleep() * 100) * 1.0f) / sleepViewBean.getTotalSleep();
                int iCalcSleepScore = AlSleepUtil.calcSleepScore(sleepViewBean.getTotalSleep(), sleepViewBean.getDeepSleep(), sleepViewBean.getLightSleep(), 0);
                if (sleepViewBean.getAwakeSleep() / 60 == 0) {
                    fragmentDaySleepBinding9.q0.setText("--");
                    fragmentDaySleepBinding9.p0.setText("");
                } else {
                    fragmentDaySleepBinding9.q0.setText(ringDaySleepFragment.formatText(sleepViewBean.getAwakeSleep() / 60));
                    fragmentDaySleepBinding9.p0.setText((((100 - MathKt.roundToInt(deepSleep)) - MathKt.roundToInt(lightSleep)) - MathKt.roundToInt(rapidSleep)) + "%");
                }
                fragmentDaySleepBinding9.H0.setText(ringDaySleepFragment.formatText(sleepViewBean.getLightSleep() / 60));
                fragmentDaySleepBinding9.v0.setText(ringDaySleepFragment.formatText(sleepViewBean.getDeepSleep() / 60));
                fragmentDaySleepBinding9.Q0.setText(ringDaySleepFragment.formatText(sleepViewBean.getRapidSleep() / 60));
                fragmentDaySleepBinding9.G0.setText(MathKt.roundToInt(lightSleep) + "%");
                fragmentDaySleepBinding9.u0.setText(MathKt.roundToInt(deepSleep) + "%");
                fragmentDaySleepBinding9.P0.setText(MathKt.roundToInt(rapidSleep) + "%");
                fragmentDaySleepBinding9.e0.setText(ringDaySleepFragment.formatText((sleepViewBean.getTotalSleep() - sleepViewBean.getAwakeSleep()) / 60));
                QSleepBarChart.SleepDataBean sleepDataBean = sleepViewBean.getData().get(0);
                int sleepEnd = (((int) (sleepDataBean.getSleepEnd() - sleepDataBean.getSleepStart())) / 60) % 20;
                if (sleepViewBean.getTotalSleep() > 0 && sleepEnd == 0) {
                    sleepEnd = 20;
                }
                fragmentDaySleepBinding9.g0.setText(ringDaySleepFragment.formatText(sleepEnd));
                fragmentDaySleepBinding9.z.setProgress((sleepEnd * 100) / 20);
                if (awakeSleep <= 0.0f) {
                    fragmentDaySleepBinding9.u.setProgress(5);
                } else {
                    fragmentDaySleepBinding9.u.setProgress(MathKt.roundToInt(awakeSleep));
                }
                fragmentDaySleepBinding9.w.setProgress(MathKt.roundToInt(lightSleep));
                fragmentDaySleepBinding9.v.setProgress(MathKt.roundToInt(deepSleep));
                fragmentDaySleepBinding9.x.setProgress(MathKt.roundToInt(rapidSleep));
                fragmentDaySleepBinding9.y.setProgress(MathKt.roundToInt((((sleepViewBean.getTotalSleep() * 1.0f) / 60) * 100) / 480));
                fragmentDaySleepBinding9.C0.setText(String.valueOf(((sleepViewBean.getTotalSleep() - sleepViewBean.getAwakeSleep()) / 60) / 60));
                fragmentDaySleepBinding9.J0.setText(String.valueOf(((sleepViewBean.getTotalSleep() - sleepViewBean.getAwakeSleep()) / 60) % 60));
                fragmentDaySleepBinding9.a0.setText(String.valueOf(iCalcSleepScore));
                fragmentDaySleepBinding9.D.setProgress(iCalcSleepScore);
                if (iCalcSleepScore < 60) {
                    fragmentDaySleepBinding9.T0.setText(ringDaySleepFragment.getString(R.string.qc_text_8016));
                } else if (60 <= iCalcSleepScore && iCalcSleepScore < 75) {
                    fragmentDaySleepBinding9.T0.setText(ringDaySleepFragment.getString(R.string.qc_text_8015));
                } else if (75 > iCalcSleepScore || iCalcSleepScore >= 90) {
                    fragmentDaySleepBinding9.T0.setText(ringDaySleepFragment.getString(R.string.qc_text_8013));
                } else {
                    fragmentDaySleepBinding9.T0.setText(ringDaySleepFragment.getString(R.string.qc_text_8014));
                }
                if (iCalcSleepScore < 60) {
                    fragmentDaySleepBinding9.R0.setText("80%");
                } else if (60 <= iCalcSleepScore && iCalcSleepScore < 70) {
                    fragmentDaySleepBinding9.R0.setText("82%");
                } else if (70 <= iCalcSleepScore && iCalcSleepScore < 80) {
                    fragmentDaySleepBinding9.R0.setText("85%");
                } else if (80 <= iCalcSleepScore && iCalcSleepScore < 85) {
                    fragmentDaySleepBinding9.R0.setText("90%");
                } else if (85 <= iCalcSleepScore && iCalcSleepScore < 90) {
                    fragmentDaySleepBinding9.R0.setText("95%");
                } else if (90 > iCalcSleepScore || iCalcSleepScore >= 95) {
                    fragmentDaySleepBinding9.R0.setText("100%");
                } else {
                    fragmentDaySleepBinding9.R0.setText("99%");
                }
                iArr[0] = sleepViewBean.getDeepSleep() / 60;
                iArr[1] = sleepViewBean.getLightSleep() / 60;
                iArr[2] = sleepViewBean.getAwakeSleep() / 60;
                fragmentDaySleepBinding9.n.dataInit(iArr);
                ViewKt.visible(fragmentDaySleepBinding9.l);
                ViewKt.gone(fragmentDaySleepBinding9.P);
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.k
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDaySleepFragment.loadDataOnce$lambda$6(function14, obj);
            }
        });
        FragmentDaySleepBinding fragmentDaySleepBinding9 = this.binding;
        if (fragmentDaySleepBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding9 = null;
        }
        fragmentDaySleepBinding9.X.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.c7.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RingDaySleepFragment.loadDataOnce$lambda$8(this.a, view);
            }
        });
        LiveData<Integer> tagState = getViewModel().getTagState();
        final Function1<Integer, Unit> function15 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.7
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                SleepWeekDaySelectAdapter sleepWeekDaySelectAdapter3 = RingDaySleepFragment.this.tagAdapter;
                if (sleepWeekDaySelectAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
                    sleepWeekDaySelectAdapter3 = null;
                }
                sleepWeekDaySelectAdapter3.notifyDataSetChanged();
            }
        };
        tagState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.m
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDaySleepFragment.loadDataOnce$lambda$9(function15, obj);
            }
        });
        LiveData<Integer> targetState = getViewModel().getTargetState();
        final Function1<Integer, Unit> function16 = new Function1<Integer, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke2(num);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num) {
                FragmentDaySleepBinding fragmentDaySleepBinding10 = RingDaySleepFragment.this.binding;
                TargetCompletionAdapter targetCompletionAdapter2 = null;
                if (fragmentDaySleepBinding10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding10 = null;
                }
                fragmentDaySleepBinding10.Y.setText(String.format(RingDaySleepFragment.this.getString(R.string.ring_text_mine_66), String.valueOf(num)));
                TargetCompletionAdapter targetCompletionAdapter3 = RingDaySleepFragment.this.targetCompletionAdapter;
                if (targetCompletionAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("targetCompletionAdapter");
                } else {
                    targetCompletionAdapter2 = targetCompletionAdapter3;
                }
                targetCompletionAdapter2.notifyDataSetChanged();
            }
        };
        targetState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.c7.n
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                RingDaySleepFragment.loadDataOnce$lambda$10(function16, obj);
            }
        });
        SleepWeekDaySelectAdapter sleepWeekDaySelectAdapter3 = this.tagAdapter;
        if (sleepWeekDaySelectAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tagAdapter");
            sleepWeekDaySelectAdapter3 = null;
        }
        sleepWeekDaySelectAdapter3.setOnItemSingleSelectListener(new WeekDayAdapter.OnItemSingleSelectListener() { // from class: com.realsil.sdk.bbpro.c7.o
            @Override // com.qcwireless.smart.ui.home.step.adapter.WeekDayAdapter.OnItemSingleSelectListener
            public final void onSelected(int i, boolean z) {
                RingDaySleepFragment.loadDataOnce$lambda$11(this.a, i, z);
            }
        });
        try {
            String oneKeySupport = companion.getInstance().getOneKeySupport();
            if (oneKeySupport.length() > 0) {
                JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<OneKeySupport>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$loadDataOnce$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                OneKeySupport oneKeySupport2 = (OneKeySupport) jsonAdapterAdapter.fromJson(oneKeySupport);
                if (oneKeySupport2 != null) {
                    if (oneKeySupport2.getSupportTemp()) {
                        FragmentDaySleepBinding fragmentDaySleepBinding10 = this.binding;
                        if (fragmentDaySleepBinding10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentDaySleepBinding10 = null;
                        }
                        ViewKt.visible(fragmentDaySleepBinding10.f);
                    } else {
                        FragmentDaySleepBinding fragmentDaySleepBinding11 = this.binding;
                        if (fragmentDaySleepBinding11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentDaySleepBinding11 = null;
                        }
                        ViewKt.gone(fragmentDaySleepBinding11.f);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        FragmentDaySleepBinding fragmentDaySleepBinding12 = this.binding;
        if (fragmentDaySleepBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding12 = null;
        }
        TextView textView2 = fragmentDaySleepBinding12.W0;
        FragmentDaySleepBinding fragmentDaySleepBinding13 = this.binding;
        if (fragmentDaySleepBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding13 = null;
        }
        TextView textView3 = fragmentDaySleepBinding13.C0;
        FragmentDaySleepBinding fragmentDaySleepBinding14 = this.binding;
        if (fragmentDaySleepBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding14 = null;
        }
        TextView textView4 = fragmentDaySleepBinding14.J0;
        FragmentDaySleepBinding fragmentDaySleepBinding15 = this.binding;
        if (fragmentDaySleepBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding15 = null;
        }
        ConstraintLayout constraintLayout = fragmentDaySleepBinding15.c;
        FragmentDaySleepBinding fragmentDaySleepBinding16 = this.binding;
        if (fragmentDaySleepBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding16 = null;
        }
        CircularProgressBar circularProgressBar = fragmentDaySleepBinding16.D;
        FragmentDaySleepBinding fragmentDaySleepBinding17 = this.binding;
        if (fragmentDaySleepBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding17 = null;
        }
        ConstraintLayout constraintLayout2 = fragmentDaySleepBinding17.d;
        FragmentDaySleepBinding fragmentDaySleepBinding18 = this.binding;
        if (fragmentDaySleepBinding18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding18 = null;
        }
        QHeartSleepDetailLineChartView qHeartSleepDetailLineChartView = fragmentDaySleepBinding18.N;
        FragmentDaySleepBinding fragmentDaySleepBinding19 = this.binding;
        if (fragmentDaySleepBinding19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding19 = null;
        }
        QSleepBloodOxygenLineChartHomeView qSleepBloodOxygenLineChartHomeView = fragmentDaySleepBinding19.L;
        FragmentDaySleepBinding fragmentDaySleepBinding20 = this.binding;
        if (fragmentDaySleepBinding20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding20 = null;
        }
        RingSleepHrvChartHomeView ringSleepHrvChartHomeView = fragmentDaySleepBinding20.O;
        FragmentDaySleepBinding fragmentDaySleepBinding21 = this.binding;
        if (fragmentDaySleepBinding21 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDaySleepBinding2 = fragmentDaySleepBinding21;
        }
        GlobalKt.setOnClickListener(new View[]{textView2, textView3, textView4, constraintLayout, circularProgressBar, constraintLayout2, qHeartSleepDetailLineChartView, qSleepBloodOxygenLineChartHomeView, ringSleepHrvChartHomeView, fragmentDaySleepBinding2.S}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment.loadDataOnce.10
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                invoke2(view);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull View setOnClickListener) {
                boolean zAreEqual;
                boolean zAreEqual2;
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                FragmentDaySleepBinding fragmentDaySleepBinding22 = RingDaySleepFragment.this.binding;
                FragmentDaySleepBinding fragmentDaySleepBinding23 = null;
                if (fragmentDaySleepBinding22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding22 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding22.W0)) {
                    zAreEqual = true;
                } else {
                    FragmentDaySleepBinding fragmentDaySleepBinding24 = RingDaySleepFragment.this.binding;
                    if (fragmentDaySleepBinding24 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding24 = null;
                    }
                    zAreEqual = Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding24.C0);
                }
                if (zAreEqual) {
                    zAreEqual2 = true;
                } else {
                    FragmentDaySleepBinding fragmentDaySleepBinding25 = RingDaySleepFragment.this.binding;
                    if (fragmentDaySleepBinding25 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentDaySleepBinding25 = null;
                    }
                    zAreEqual2 = Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding25.J0);
                }
                if (zAreEqual2) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("descType", 1);
                    RingDaySleepFragment ringDaySleepFragment = RingDaySleepFragment.this;
                    FragmentActivity activity = ringDaySleepFragment.getActivity();
                    if (activity != null) {
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent = new Intent(activity, (Class<?>) SleepDescActivity.class);
                        intent.setFlags(1);
                        intent.putExtras(bundle);
                        for (Pair pair : arrayList) {
                            if (pair != null) {
                                String str2 = (String) pair.getFirst();
                                Object second = pair.getSecond();
                                if (second instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).intValue()), "putExtra(...)");
                                } else if (second instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).byteValue()), "putExtra(...)");
                                } else if (second instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Character) second).charValue()), "putExtra(...)");
                                } else if (second instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).shortValue()), "putExtra(...)");
                                } else if (second instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Boolean) second).booleanValue()), "putExtra(...)");
                                } else if (second instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).longValue()), "putExtra(...)");
                                } else if (second instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).floatValue()), "putExtra(...)");
                                } else if (second instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, ((Number) second).doubleValue()), "putExtra(...)");
                                } else if (second instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (String) second), "putExtra(...)");
                                } else if (second instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (CharSequence) second), "putExtra(...)");
                                } else if (second instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                                } else if (second instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Serializable) second), "putExtra(...)");
                                } else if (second instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (boolean[]) second), "putExtra(...)");
                                } else if (second instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (byte[]) second), "putExtra(...)");
                                } else if (second instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (short[]) second), "putExtra(...)");
                                } else if (second instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (char[]) second), "putExtra(...)");
                                } else if (second instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (int[]) second), "putExtra(...)");
                                } else if (second instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (long[]) second), "putExtra(...)");
                                } else if (second instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (float[]) second), "putExtra(...)");
                                } else if (second instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (double[]) second), "putExtra(...)");
                                } else if (second instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Bundle) second), "putExtra(...)");
                                } else if (second instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent.putExtra(str2, (Parcelable) second), "putExtra(...)");
                                } else {
                                    Unit unit = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment.startActivity(intent);
                        Unit unit2 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding26 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding26 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding26.c)) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("descType", 4);
                    RingDaySleepFragment ringDaySleepFragment2 = RingDaySleepFragment.this;
                    FragmentActivity activity2 = ringDaySleepFragment2.getActivity();
                    if (activity2 != null) {
                        ArrayList<Pair> arrayList2 = new ArrayList();
                        Intent intent2 = new Intent(activity2, (Class<?>) SleepDescActivity.class);
                        intent2.setFlags(1);
                        intent2.putExtras(bundle2);
                        for (Pair pair2 : arrayList2) {
                            if (pair2 != null) {
                                String str3 = (String) pair2.getFirst();
                                Object second2 = pair2.getSecond();
                                if (second2 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).intValue()), "putExtra(...)");
                                } else if (second2 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).byteValue()), "putExtra(...)");
                                } else if (second2 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Character) second2).charValue()), "putExtra(...)");
                                } else if (second2 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).shortValue()), "putExtra(...)");
                                } else if (second2 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Boolean) second2).booleanValue()), "putExtra(...)");
                                } else if (second2 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).longValue()), "putExtra(...)");
                                } else if (second2 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).floatValue()), "putExtra(...)");
                                } else if (second2 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, ((Number) second2).doubleValue()), "putExtra(...)");
                                } else if (second2 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (String) second2), "putExtra(...)");
                                } else if (second2 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (CharSequence) second2), "putExtra(...)");
                                } else if (second2 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Parcelable) second2), "putExtra(...)");
                                } else if (second2 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Serializable) second2), "putExtra(...)");
                                } else if (second2 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (boolean[]) second2), "putExtra(...)");
                                } else if (second2 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (byte[]) second2), "putExtra(...)");
                                } else if (second2 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (short[]) second2), "putExtra(...)");
                                } else if (second2 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (char[]) second2), "putExtra(...)");
                                } else if (second2 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (int[]) second2), "putExtra(...)");
                                } else if (second2 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (long[]) second2), "putExtra(...)");
                                } else if (second2 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (float[]) second2), "putExtra(...)");
                                } else if (second2 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (double[]) second2), "putExtra(...)");
                                } else if (second2 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Bundle) second2), "putExtra(...)");
                                } else if (second2 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str3, (Parcelable) second2), "putExtra(...)");
                                } else {
                                    Unit unit3 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment2.startActivity(intent2);
                        Unit unit4 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding27 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding27 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding27 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding27.d)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt("descType", 3);
                    RingDaySleepFragment ringDaySleepFragment3 = RingDaySleepFragment.this;
                    FragmentActivity activity3 = ringDaySleepFragment3.getActivity();
                    if (activity3 != null) {
                        ArrayList<Pair> arrayList3 = new ArrayList();
                        Intent intent3 = new Intent(activity3, (Class<?>) SleepDescActivity.class);
                        intent3.setFlags(1);
                        intent3.putExtras(bundle3);
                        for (Pair pair3 : arrayList3) {
                            if (pair3 != null) {
                                String str4 = (String) pair3.getFirst();
                                Object second3 = pair3.getSecond();
                                if (second3 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).intValue()), "putExtra(...)");
                                } else if (second3 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).byteValue()), "putExtra(...)");
                                } else if (second3 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Character) second3).charValue()), "putExtra(...)");
                                } else if (second3 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).shortValue()), "putExtra(...)");
                                } else if (second3 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Boolean) second3).booleanValue()), "putExtra(...)");
                                } else if (second3 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).longValue()), "putExtra(...)");
                                } else if (second3 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).floatValue()), "putExtra(...)");
                                } else if (second3 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, ((Number) second3).doubleValue()), "putExtra(...)");
                                } else if (second3 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (String) second3), "putExtra(...)");
                                } else if (second3 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (CharSequence) second3), "putExtra(...)");
                                } else if (second3 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Parcelable) second3), "putExtra(...)");
                                } else if (second3 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Serializable) second3), "putExtra(...)");
                                } else if (second3 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Serializable) second3), "putExtra(...)");
                                } else if (second3 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Serializable) second3), "putExtra(...)");
                                } else if (second3 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (boolean[]) second3), "putExtra(...)");
                                } else if (second3 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (byte[]) second3), "putExtra(...)");
                                } else if (second3 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (short[]) second3), "putExtra(...)");
                                } else if (second3 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (char[]) second3), "putExtra(...)");
                                } else if (second3 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (int[]) second3), "putExtra(...)");
                                } else if (second3 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (long[]) second3), "putExtra(...)");
                                } else if (second3 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (float[]) second3), "putExtra(...)");
                                } else if (second3 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (double[]) second3), "putExtra(...)");
                                } else if (second3 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Bundle) second3), "putExtra(...)");
                                } else if (second3 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent3.putExtra(str4, (Parcelable) second3), "putExtra(...)");
                                } else {
                                    Unit unit5 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment3.startActivity(intent3);
                        Unit unit6 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding28 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding28 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding28.D)) {
                    Bundle bundle4 = new Bundle();
                    bundle4.putInt("descType", 2);
                    RingDaySleepFragment ringDaySleepFragment4 = RingDaySleepFragment.this;
                    FragmentActivity activity4 = ringDaySleepFragment4.getActivity();
                    if (activity4 != null) {
                        ArrayList<Pair> arrayList4 = new ArrayList();
                        Intent intent4 = new Intent(activity4, (Class<?>) SleepDescActivity.class);
                        intent4.setFlags(1);
                        intent4.putExtras(bundle4);
                        for (Pair pair4 : arrayList4) {
                            if (pair4 != null) {
                                String str5 = (String) pair4.getFirst();
                                Object second4 = pair4.getSecond();
                                if (second4 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).intValue()), "putExtra(...)");
                                } else if (second4 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).byteValue()), "putExtra(...)");
                                } else if (second4 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Character) second4).charValue()), "putExtra(...)");
                                } else if (second4 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).shortValue()), "putExtra(...)");
                                } else if (second4 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Boolean) second4).booleanValue()), "putExtra(...)");
                                } else if (second4 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).longValue()), "putExtra(...)");
                                } else if (second4 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).floatValue()), "putExtra(...)");
                                } else if (second4 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, ((Number) second4).doubleValue()), "putExtra(...)");
                                } else if (second4 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (String) second4), "putExtra(...)");
                                } else if (second4 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (CharSequence) second4), "putExtra(...)");
                                } else if (second4 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Parcelable) second4), "putExtra(...)");
                                } else if (second4 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Serializable) second4), "putExtra(...)");
                                } else if (second4 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Serializable) second4), "putExtra(...)");
                                } else if (second4 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Serializable) second4), "putExtra(...)");
                                } else if (second4 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (boolean[]) second4), "putExtra(...)");
                                } else if (second4 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (byte[]) second4), "putExtra(...)");
                                } else if (second4 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (short[]) second4), "putExtra(...)");
                                } else if (second4 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (char[]) second4), "putExtra(...)");
                                } else if (second4 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (int[]) second4), "putExtra(...)");
                                } else if (second4 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (long[]) second4), "putExtra(...)");
                                } else if (second4 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (float[]) second4), "putExtra(...)");
                                } else if (second4 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (double[]) second4), "putExtra(...)");
                                } else if (second4 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Bundle) second4), "putExtra(...)");
                                } else if (second4 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent4.putExtra(str5, (Parcelable) second4), "putExtra(...)");
                                } else {
                                    Unit unit7 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment4.startActivity(intent4);
                        Unit unit8 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding29 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding29 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding29 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding29.N)) {
                    Bundle bundle5 = new Bundle();
                    bundle5.putInt("descType", 5);
                    RingDaySleepFragment ringDaySleepFragment5 = RingDaySleepFragment.this;
                    FragmentActivity activity5 = ringDaySleepFragment5.getActivity();
                    if (activity5 != null) {
                        ArrayList<Pair> arrayList5 = new ArrayList();
                        Intent intent5 = new Intent(activity5, (Class<?>) SleepDescActivity.class);
                        intent5.setFlags(1);
                        intent5.putExtras(bundle5);
                        for (Pair pair5 : arrayList5) {
                            if (pair5 != null) {
                                String str6 = (String) pair5.getFirst();
                                Object second5 = pair5.getSecond();
                                if (second5 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).intValue()), "putExtra(...)");
                                } else if (second5 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).byteValue()), "putExtra(...)");
                                } else if (second5 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Character) second5).charValue()), "putExtra(...)");
                                } else if (second5 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).shortValue()), "putExtra(...)");
                                } else if (second5 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Boolean) second5).booleanValue()), "putExtra(...)");
                                } else if (second5 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).longValue()), "putExtra(...)");
                                } else if (second5 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).floatValue()), "putExtra(...)");
                                } else if (second5 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, ((Number) second5).doubleValue()), "putExtra(...)");
                                } else if (second5 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (String) second5), "putExtra(...)");
                                } else if (second5 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (CharSequence) second5), "putExtra(...)");
                                } else if (second5 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Parcelable) second5), "putExtra(...)");
                                } else if (second5 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Serializable) second5), "putExtra(...)");
                                } else if (second5 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Serializable) second5), "putExtra(...)");
                                } else if (second5 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Serializable) second5), "putExtra(...)");
                                } else if (second5 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (boolean[]) second5), "putExtra(...)");
                                } else if (second5 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (byte[]) second5), "putExtra(...)");
                                } else if (second5 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (short[]) second5), "putExtra(...)");
                                } else if (second5 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (char[]) second5), "putExtra(...)");
                                } else if (second5 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (int[]) second5), "putExtra(...)");
                                } else if (second5 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (long[]) second5), "putExtra(...)");
                                } else if (second5 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (float[]) second5), "putExtra(...)");
                                } else if (second5 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (double[]) second5), "putExtra(...)");
                                } else if (second5 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Bundle) second5), "putExtra(...)");
                                } else if (second5 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent5.putExtra(str6, (Parcelable) second5), "putExtra(...)");
                                } else {
                                    Unit unit9 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment5.startActivity(intent5);
                        Unit unit10 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding30 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding30 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding30.L)) {
                    Bundle bundle6 = new Bundle();
                    bundle6.putInt("descType", 6);
                    RingDaySleepFragment ringDaySleepFragment6 = RingDaySleepFragment.this;
                    FragmentActivity activity6 = ringDaySleepFragment6.getActivity();
                    if (activity6 != null) {
                        ArrayList<Pair> arrayList6 = new ArrayList();
                        Intent intent6 = new Intent(activity6, (Class<?>) SleepDescActivity.class);
                        intent6.setFlags(1);
                        intent6.putExtras(bundle6);
                        for (Pair pair6 : arrayList6) {
                            if (pair6 != null) {
                                String str7 = (String) pair6.getFirst();
                                Object second6 = pair6.getSecond();
                                if (second6 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).intValue()), "putExtra(...)");
                                } else if (second6 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).byteValue()), "putExtra(...)");
                                } else if (second6 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Character) second6).charValue()), "putExtra(...)");
                                } else if (second6 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).shortValue()), "putExtra(...)");
                                } else if (second6 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Boolean) second6).booleanValue()), "putExtra(...)");
                                } else if (second6 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).longValue()), "putExtra(...)");
                                } else if (second6 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).floatValue()), "putExtra(...)");
                                } else if (second6 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, ((Number) second6).doubleValue()), "putExtra(...)");
                                } else if (second6 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (String) second6), "putExtra(...)");
                                } else if (second6 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (CharSequence) second6), "putExtra(...)");
                                } else if (second6 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Parcelable) second6), "putExtra(...)");
                                } else if (second6 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Serializable) second6), "putExtra(...)");
                                } else if (second6 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Serializable) second6), "putExtra(...)");
                                } else if (second6 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Serializable) second6), "putExtra(...)");
                                } else if (second6 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (boolean[]) second6), "putExtra(...)");
                                } else if (second6 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (byte[]) second6), "putExtra(...)");
                                } else if (second6 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (short[]) second6), "putExtra(...)");
                                } else if (second6 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (char[]) second6), "putExtra(...)");
                                } else if (second6 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (int[]) second6), "putExtra(...)");
                                } else if (second6 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (long[]) second6), "putExtra(...)");
                                } else if (second6 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (float[]) second6), "putExtra(...)");
                                } else if (second6 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (double[]) second6), "putExtra(...)");
                                } else if (second6 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Bundle) second6), "putExtra(...)");
                                } else if (second6 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent6.putExtra(str7, (Parcelable) second6), "putExtra(...)");
                                } else {
                                    Unit unit11 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment6.startActivity(intent6);
                        Unit unit12 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding31 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentDaySleepBinding31 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding31.O)) {
                    Bundle bundle7 = new Bundle();
                    bundle7.putInt("descType", 7);
                    RingDaySleepFragment ringDaySleepFragment7 = RingDaySleepFragment.this;
                    FragmentActivity activity7 = ringDaySleepFragment7.getActivity();
                    if (activity7 != null) {
                        ArrayList<Pair> arrayList7 = new ArrayList();
                        Intent intent7 = new Intent(activity7, (Class<?>) SleepDescActivity.class);
                        intent7.setFlags(1);
                        intent7.putExtras(bundle7);
                        for (Pair pair7 : arrayList7) {
                            if (pair7 != null) {
                                String str8 = (String) pair7.getFirst();
                                Object second7 = pair7.getSecond();
                                if (second7 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).intValue()), "putExtra(...)");
                                } else if (second7 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).byteValue()), "putExtra(...)");
                                } else if (second7 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Character) second7).charValue()), "putExtra(...)");
                                } else if (second7 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).shortValue()), "putExtra(...)");
                                } else if (second7 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Boolean) second7).booleanValue()), "putExtra(...)");
                                } else if (second7 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).longValue()), "putExtra(...)");
                                } else if (second7 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).floatValue()), "putExtra(...)");
                                } else if (second7 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, ((Number) second7).doubleValue()), "putExtra(...)");
                                } else if (second7 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (String) second7), "putExtra(...)");
                                } else if (second7 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (CharSequence) second7), "putExtra(...)");
                                } else if (second7 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Parcelable) second7), "putExtra(...)");
                                } else if (second7 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Serializable) second7), "putExtra(...)");
                                } else if (second7 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Serializable) second7), "putExtra(...)");
                                } else if (second7 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Serializable) second7), "putExtra(...)");
                                } else if (second7 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (boolean[]) second7), "putExtra(...)");
                                } else if (second7 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (byte[]) second7), "putExtra(...)");
                                } else if (second7 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (short[]) second7), "putExtra(...)");
                                } else if (second7 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (char[]) second7), "putExtra(...)");
                                } else if (second7 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (int[]) second7), "putExtra(...)");
                                } else if (second7 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (long[]) second7), "putExtra(...)");
                                } else if (second7 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (float[]) second7), "putExtra(...)");
                                } else if (second7 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (double[]) second7), "putExtra(...)");
                                } else if (second7 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Bundle) second7), "putExtra(...)");
                                } else if (second7 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent7.putExtra(str8, (Parcelable) second7), "putExtra(...)");
                                } else {
                                    Unit unit13 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment7.startActivity(intent7);
                        Unit unit14 = Unit.a;
                        return;
                    }
                    return;
                }
                FragmentDaySleepBinding fragmentDaySleepBinding32 = RingDaySleepFragment.this.binding;
                if (fragmentDaySleepBinding32 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    fragmentDaySleepBinding23 = fragmentDaySleepBinding32;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentDaySleepBinding23.S)) {
                    Bundle bundle8 = new Bundle();
                    bundle8.putInt("descType", 8);
                    RingDaySleepFragment ringDaySleepFragment8 = RingDaySleepFragment.this;
                    FragmentActivity activity8 = ringDaySleepFragment8.getActivity();
                    if (activity8 != null) {
                        ArrayList<Pair> arrayList8 = new ArrayList();
                        Intent intent8 = new Intent(activity8, (Class<?>) SleepDescActivity.class);
                        intent8.setFlags(1);
                        intent8.putExtras(bundle8);
                        for (Pair pair8 : arrayList8) {
                            if (pair8 != null) {
                                String str9 = (String) pair8.getFirst();
                                Object second8 = pair8.getSecond();
                                if (second8 instanceof Integer) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).intValue()), "putExtra(...)");
                                } else if (second8 instanceof Byte) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).byteValue()), "putExtra(...)");
                                } else if (second8 instanceof Character) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Character) second8).charValue()), "putExtra(...)");
                                } else if (second8 instanceof Short) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).shortValue()), "putExtra(...)");
                                } else if (second8 instanceof Boolean) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Boolean) second8).booleanValue()), "putExtra(...)");
                                } else if (second8 instanceof Long) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).longValue()), "putExtra(...)");
                                } else if (second8 instanceof Float) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).floatValue()), "putExtra(...)");
                                } else if (second8 instanceof Double) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, ((Number) second8).doubleValue()), "putExtra(...)");
                                } else if (second8 instanceof String) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (String) second8), "putExtra(...)");
                                } else if (second8 instanceof CharSequence) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (CharSequence) second8), "putExtra(...)");
                                } else if (second8 instanceof Parcelable) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Parcelable) second8), "putExtra(...)");
                                } else if (second8 instanceof Object[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Serializable) second8), "putExtra(...)");
                                } else if (second8 instanceof ArrayList) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Serializable) second8), "putExtra(...)");
                                } else if (second8 instanceof Serializable) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Serializable) second8), "putExtra(...)");
                                } else if (second8 instanceof boolean[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (boolean[]) second8), "putExtra(...)");
                                } else if (second8 instanceof byte[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (byte[]) second8), "putExtra(...)");
                                } else if (second8 instanceof short[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (short[]) second8), "putExtra(...)");
                                } else if (second8 instanceof char[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (char[]) second8), "putExtra(...)");
                                } else if (second8 instanceof int[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (int[]) second8), "putExtra(...)");
                                } else if (second8 instanceof long[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (long[]) second8), "putExtra(...)");
                                } else if (second8 instanceof float[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (float[]) second8), "putExtra(...)");
                                } else if (second8 instanceof double[]) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (double[]) second8), "putExtra(...)");
                                } else if (second8 instanceof Bundle) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Bundle) second8), "putExtra(...)");
                                } else if (second8 instanceof Intent) {
                                    Intrinsics.checkNotNullExpressionValue(intent8.putExtra(str9, (Parcelable) second8), "putExtra(...)");
                                } else {
                                    Unit unit15 = Unit.a;
                                }
                            }
                        }
                        ringDaySleepFragment8.startActivity(intent8);
                        Unit unit16 = Unit.a;
                    }
                }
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
                getViewModel().showDaySleepLunch(date);
                int whatDayRing = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
                DaySleepFragmentViewModel viewModel = getViewModel();
                DateUtil dateUtilFirstDayOfWeekRing = DateUtil.firstDayOfWeekRing(this.date);
                Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing, "firstDayOfWeekRing(...)");
                viewModel.queryTagData(dateUtilFirstDayOfWeekRing, whatDayRing);
                getViewModel().sleepTarget(this.date);
                return;
            }
            if (messageEvent instanceof ShareEvent) {
                if (((ShareEvent) messageEvent).getType() == 2) {
                    FragmentDaySleepBinding fragmentDaySleepBinding3 = this.binding;
                    if (fragmentDaySleepBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDaySleepBinding = fragmentDaySleepBinding3;
                    }
                    NestedScrollView shareView = fragmentDaySleepBinding.K;
                    Intrinsics.checkNotNullExpressionValue(shareView, "shareView");
                    shareImage(saveScreenshotToStorage(takeScreenshot(shareView)));
                    return;
                }
                return;
            }
            if (messageEvent instanceof GoalSettingEvent) {
                try {
                    int whatDayRing2 = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
                    DaySleepFragmentViewModel viewModel2 = getViewModel();
                    DateUtil dateUtilFirstDayOfWeekRing2 = DateUtil.firstDayOfWeekRing(this.date);
                    Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing2, "firstDayOfWeekRing(...)");
                    viewModel2.queryTagData(dateUtilFirstDayOfWeekRing2, whatDayRing2);
                    getViewModel().sleepTarget(this.date);
                    Activity activity = getActivity();
                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.sleep.SleepActivity");
                    ((SleepActivity) activity).calcCalendar();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            return;
        }
        XLog.i("-----HomeStepRefreshEvent");
        getViewModel().showDaySleepView(this.date);
        getViewModel().showDaySleepLunch(this.date);
        int whatDayRing3 = DateUtil.getWhatDayRing(this.date.getUnixTimestamp());
        DaySleepFragmentViewModel viewModel3 = getViewModel();
        DateUtil dateUtilFirstDayOfWeekRing3 = DateUtil.firstDayOfWeekRing(this.date);
        Intrinsics.checkNotNullExpressionValue(dateUtilFirstDayOfWeekRing3, "firstDayOfWeekRing(...)");
        viewModel3.queryTagData(dateUtilFirstDayOfWeekRing3, whatDayRing3);
        getViewModel().sleepTarget(this.date);
        FragmentDaySleepBinding fragmentDaySleepBinding4 = this.binding;
        if (fragmentDaySleepBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDaySleepBinding4 = null;
        }
        fragmentDaySleepBinding4.E.setDateUtil(this.date);
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (companion.getInstance().getSupportRem()) {
            FragmentDaySleepBinding fragmentDaySleepBinding5 = this.binding;
            if (fragmentDaySleepBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding5 = null;
            }
            ViewKt.visible(fragmentDaySleepBinding5.N0);
            FragmentDaySleepBinding fragmentDaySleepBinding6 = this.binding;
            if (fragmentDaySleepBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding6 = null;
            }
            ViewKt.visible(fragmentDaySleepBinding6.m);
        } else {
            FragmentDaySleepBinding fragmentDaySleepBinding7 = this.binding;
            if (fragmentDaySleepBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding7 = null;
            }
            ViewKt.gone(fragmentDaySleepBinding7.N0);
            FragmentDaySleepBinding fragmentDaySleepBinding8 = this.binding;
            if (fragmentDaySleepBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                fragmentDaySleepBinding8 = null;
            }
            ViewKt.gone(fragmentDaySleepBinding8.m);
        }
        try {
            String oneKeySupport = companion.getInstance().getOneKeySupport();
            if (oneKeySupport.length() > 0) {
                JsonAdapter jsonAdapterAdapter = MoshiUtils.a.getMoshiBuild().adapter(new TypeToken<OneKeySupport>() { // from class: com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment$onMessageEvent$$inlined$fromJson$1
                }.getType());
                Intrinsics.checkNotNullExpressionValue(jsonAdapterAdapter, "adapter(...)");
                OneKeySupport oneKeySupport2 = (OneKeySupport) jsonAdapterAdapter.fromJson(oneKeySupport);
                if (oneKeySupport2 != null) {
                    if (oneKeySupport2.getSupportTemp()) {
                        FragmentDaySleepBinding fragmentDaySleepBinding9 = this.binding;
                        if (fragmentDaySleepBinding9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentDaySleepBinding = fragmentDaySleepBinding9;
                        }
                        ViewKt.visible(fragmentDaySleepBinding.f);
                        return;
                    }
                    FragmentDaySleepBinding fragmentDaySleepBinding10 = this.binding;
                    if (fragmentDaySleepBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentDaySleepBinding = fragmentDaySleepBinding10;
                    }
                    ViewKt.gone(fragmentDaySleepBinding.f);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
