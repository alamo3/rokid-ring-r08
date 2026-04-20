package com.qcwireless.smart.ui.home.step;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.HomeStepRefreshEvent;
import com.qcwireless.smart.base.event.ShareEvent;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentStepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.home.step.StepFragment;
import com.qcwireless.smart.ui.home.step.day.RingDayStepFragment;
import com.qcwireless.smart.ui.home.step.month.MonthStepFragment;
import com.qcwireless.smart.ui.home.step.week.WeekStepFragment;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006."}, d2 = {"Lcom/qcwireless/smart/ui/home/step/StepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/databinding/FragmentStepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentStepBinding;", "binding", "", "", "b", "[Ljava/lang/String;", "titleList", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;", "c", "Lcom/qcwireless/smart/ui/home/step/day/RingDayStepFragment;", "daySleepFragment", "Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment;", "d", "Lcom/qcwireless/smart/ui/home/step/week/WeekStepFragment;", "weekSleepFragment", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment;", "e", "Lcom/qcwireless/smart/ui/home/step/month/MonthStepFragment;", "monthSleepFragment", "Landroidx/fragment/app/FragmentManager;", "f", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "g", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStepFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StepFragment.kt\ncom/qcwireless/smart/ui/home/step/StepFragment\n+ 2 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,133:1\n29#2,9:134\n38#2,2:144\n86#2,38:146\n40#2:184\n1#3:143\n*S KotlinDebug\n*F\n+ 1 StepFragment.kt\ncom/qcwireless/smart/ui/home/step/StepFragment\n*L\n73#1:134,9\n73#1:144,2\n73#1:146,38\n73#1:184\n73#1:143\n*E\n"})
public final class StepFragment extends BaseFragment {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentStepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String[] titleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public RingDayStepFragment daySleepFragment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WeekStepFragment weekSleepFragment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MonthStepFragment monthSleepFragment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public FragmentManager fragmentManager;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/step/StepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/step/StepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final StepFragment newInstance() {
            return new StepFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFragments(FragmentTransaction transaction) {
        RingDayStepFragment ringDayStepFragment = this.daySleepFragment;
        if (ringDayStepFragment != null) {
            Intrinsics.checkNotNull(ringDayStepFragment);
            transaction.hide(ringDayStepFragment);
        }
        WeekStepFragment weekStepFragment = this.weekSleepFragment;
        if (weekStepFragment != null) {
            Intrinsics.checkNotNull(weekStepFragment);
            transaction.hide(weekStepFragment);
        }
        MonthStepFragment monthStepFragment = this.monthSleepFragment;
        if (monthStepFragment != null) {
            Intrinsics.checkNotNull(monthStepFragment);
            transaction.hide(monthStepFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$0(View view) {
        EventBus.getDefault().post(new ShareEvent(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$1(StepFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            ArrayList<Pair> arrayList = new ArrayList();
            Intent intent = new Intent(activity, (Class<?>) StepGuideActivity.class);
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

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        this.fragmentManager = getChildFragmentManager();
        String string = getString(R.string.qc_text_117);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.qc_text_105);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String string3 = getString(R.string.qc_text_106);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        this.titleList = new String[]{string, string2, string3};
        FragmentStepBinding fragmentStepBinding = this.binding;
        String[] strArr = null;
        if (fragmentStepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentStepBinding = null;
        }
        fragmentStepBinding.e.h.setText(getString(R.string.qc_text_6666066));
        ViewKt.gone(fragmentStepBinding.e.b);
        ViewKt.invisible(fragmentStepBinding.e.d);
        ViewKt.visible(fragmentStepBinding.e.g);
        fragmentStepBinding.e.g.setBackgroundResource(R.mipmap.app_desp);
        ViewKt.visible(fragmentStepBinding.e.c);
        fragmentStepBinding.e.c.setBackgroundResource(R.mipmap.app_share);
        fragmentStepBinding.e.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepFragment.loadDataOnce$lambda$2$lambda$0(view);
            }
        });
        fragmentStepBinding.e.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.j7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StepFragment.loadDataOnce$lambda$2$lambda$1(this.a, view);
            }
        });
        QSwitchButtonView qSwitchButtonView = fragmentStepBinding.d;
        String[] strArr2 = this.titleList;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        } else {
            strArr = strArr2;
        }
        qSwitchButtonView.setTitle(strArr);
        QSwitchButtonView qSwitchButtonView2 = fragmentStepBinding.d;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
        qSwitchButtonView2.setActivity((MainActivity) activity);
        fragmentStepBinding.d.select(0, true);
        fragmentStepBinding.d.setOnTabSelectedListener(new QSwitchButtonView.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.step.StepFragment$loadDataOnce$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSwitchButtonView.OnTabSelectedListener
            public void onTabSelected(int index) {
                FragmentManager fragmentManager = this.a.fragmentManager;
                Intrinsics.checkNotNull(fragmentManager);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                StepFragment stepFragment = this.a;
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                stepFragment.hideFragments(fragmentTransactionBeginTransaction);
                if (index == 0) {
                    if (stepFragment.daySleepFragment == null) {
                        stepFragment.daySleepFragment = RingDayStepFragment.INSTANCE.newInstance();
                        int i = R.id.stepContainer;
                        RingDayStepFragment ringDayStepFragment = stepFragment.daySleepFragment;
                        Intrinsics.checkNotNull(ringDayStepFragment);
                        fragmentTransactionBeginTransaction.add(i, ringDayStepFragment);
                    } else {
                        RingDayStepFragment ringDayStepFragment2 = stepFragment.daySleepFragment;
                        Intrinsics.checkNotNull(ringDayStepFragment2);
                        fragmentTransactionBeginTransaction.show(ringDayStepFragment2);
                    }
                    EventBus.getDefault().post(new HomeStepRefreshEvent());
                } else if (index == 1) {
                    if (stepFragment.weekSleepFragment == null) {
                        stepFragment.weekSleepFragment = WeekStepFragment.INSTANCE.newInstance();
                        int i2 = R.id.stepContainer;
                        WeekStepFragment weekStepFragment = stepFragment.weekSleepFragment;
                        Intrinsics.checkNotNull(weekStepFragment);
                        fragmentTransactionBeginTransaction.add(i2, weekStepFragment);
                    } else {
                        WeekStepFragment weekStepFragment2 = stepFragment.weekSleepFragment;
                        Intrinsics.checkNotNull(weekStepFragment2);
                        fragmentTransactionBeginTransaction.show(weekStepFragment2);
                    }
                    EventBus.getDefault().post(new HomeStepRefreshEvent());
                } else if (index == 2) {
                    if (stepFragment.monthSleepFragment == null) {
                        stepFragment.monthSleepFragment = MonthStepFragment.INSTANCE.newInstance();
                        int i3 = R.id.stepContainer;
                        MonthStepFragment monthStepFragment = stepFragment.monthSleepFragment;
                        Intrinsics.checkNotNull(monthStepFragment);
                        fragmentTransactionBeginTransaction.add(i3, monthStepFragment);
                    } else {
                        MonthStepFragment monthStepFragment2 = stepFragment.monthSleepFragment;
                        Intrinsics.checkNotNull(monthStepFragment2);
                        fragmentTransactionBeginTransaction.show(monthStepFragment2);
                    }
                    EventBus.getDefault().post(new HomeStepRefreshEvent());
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentStepBinding fragmentStepBindingInflate = FragmentStepBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentStepBindingInflate, "inflate(...)");
        this.binding = fragmentStepBindingInflate;
        if (fragmentStepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentStepBindingInflate = null;
        }
        return fragmentStepBindingInflate.getRoot();
    }
}
