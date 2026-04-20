package com.qcwireless.smart.ui.home.sleep;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.ShareEvent;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentSleepBinding;
import com.qcwireless.smart.ui.activity.MainActivity;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QSwitchButtonView;
import com.qcwireless.smart.ui.base.view.pop.WPopup;
import com.qcwireless.smart.ui.base.view.pop.WPopupModel;
import com.qcwireless.smart.ui.home.sleep.SleepFragment;
import com.qcwireless.smart.ui.home.sleep.day.RingDaySleepFragment;
import com.qcwireless.smart.ui.home.sleep.month.MonthSleepFragment;
import com.qcwireless.smart.ui.home.sleep.week.WeekSleepFragment;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 /2\u00020\u0001:\u00010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010*\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/View;", "view", "", "showPopWindow", "(Landroid/view/View;)V", "Landroidx/fragment/app/FragmentTransaction;", "transaction", "hideFragments", "(Landroidx/fragment/app/FragmentTransaction;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "loadDataOnce", "Lcom/qcwireless/smart/databinding/FragmentSleepBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentSleepBinding;", "binding", "", "", "b", "[Ljava/lang/String;", "titleList", "Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment;", "c", "Lcom/qcwireless/smart/ui/home/sleep/day/RingDaySleepFragment;", "daySleepFragment", "Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment;", "d", "Lcom/qcwireless/smart/ui/home/sleep/week/WeekSleepFragment;", "weekSleepFragment", "Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment;", "e", "Lcom/qcwireless/smart/ui/home/sleep/month/MonthSleepFragment;", "monthSleepFragment", "Landroidx/fragment/app/FragmentManager;", "f", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "g", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SleepFragment extends BaseFragment {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentSleepBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String[] titleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public RingDaySleepFragment daySleepFragment;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public WeekSleepFragment weekSleepFragment;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public MonthSleepFragment monthSleepFragment;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public FragmentManager fragmentManager;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sleep/SleepFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/sleep/SleepFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SleepFragment newInstance() {
            return new SleepFragment();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideFragments(FragmentTransaction transaction) {
        RingDaySleepFragment ringDaySleepFragment = this.daySleepFragment;
        if (ringDaySleepFragment != null) {
            Intrinsics.checkNotNull(ringDaySleepFragment);
            transaction.hide(ringDaySleepFragment);
        }
        WeekSleepFragment weekSleepFragment = this.weekSleepFragment;
        if (weekSleepFragment != null) {
            Intrinsics.checkNotNull(weekSleepFragment);
            transaction.hide(weekSleepFragment);
        }
        MonthSleepFragment monthSleepFragment = this.monthSleepFragment;
        if (monthSleepFragment != null) {
            Intrinsics.checkNotNull(monthSleepFragment);
            transaction.hide(monthSleepFragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$0(SleepFragment this$0, FragmentSleepBinding this_run, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(this_run, "$this_run");
        TextView tvRightText = this_run.d.g;
        Intrinsics.checkNotNullExpressionValue(tvRightText, "tvRightText");
        this$0.showPopWindow(tvRightText);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2$lambda$1(View view) {
        EventBus.getDefault().post(new ShareEvent(2));
    }

    private final void showPopWindow(View view) {
        String string = getString(R.string.ring_text_heart_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        WPopupModel wPopupModel = new WPopupModel(string, 0, 2, null);
        String string2 = getString(R.string.ring_text_mine_68);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        new WPopup.Builder(getActivity()).setData(CollectionsKt.mutableListOf(wPopupModel, new WPopupModel(string2, 0, 2, null))).setCancelable(true).setPopupOrientation("VERTICAL").setDividerColor(SkinCompatResources.getColor(getActivity(), R.color.heart_common_1)).setPopupBgColor(ContextCompat.getColor(getActivity(), R.color.heart_pup_bg)).setOnItemClickListener(new WPopup.Builder.OnItemClickListener() { // from class: com.qcwireless.smart.ui.home.sleep.SleepFragment$showPopWindow$pop$1
            @Override // com.qcwireless.smart.ui.base.view.pop.WPopup.Builder.OnItemClickListener
            public void onItemClick(@NotNull View view2, int position) {
                SleepFragment sleepFragment;
                FragmentActivity activity;
                Intrinsics.checkNotNullParameter(view2, "view");
                if (position != 0) {
                    if (position == 1 && (activity = (sleepFragment = this.a).getActivity()) != null) {
                        ArrayList<Pair> arrayList = new ArrayList();
                        Intent intent = new Intent(activity, (Class<?>) SleepTargetActivity.class);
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
                        sleepFragment.startActivity(intent);
                        return;
                    }
                    return;
                }
                SleepFragment sleepFragment2 = this.a;
                FragmentActivity activity2 = sleepFragment2.getActivity();
                if (activity2 != null) {
                    ArrayList<Pair> arrayList2 = new ArrayList();
                    Intent intent2 = new Intent(activity2, (Class<?>) SleepGuideActivity.class);
                    for (Pair pair2 : arrayList2) {
                        if (pair2 != null) {
                            String str2 = (String) pair2.getFirst();
                            Object second2 = pair2.getSecond();
                            if (second2 instanceof Integer) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).intValue()), "putExtra(...)");
                            } else if (second2 instanceof Byte) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).byteValue()), "putExtra(...)");
                            } else if (second2 instanceof Character) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Character) second2).charValue()), "putExtra(...)");
                            } else if (second2 instanceof Short) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).shortValue()), "putExtra(...)");
                            } else if (second2 instanceof Boolean) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Boolean) second2).booleanValue()), "putExtra(...)");
                            } else if (second2 instanceof Long) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).longValue()), "putExtra(...)");
                            } else if (second2 instanceof Float) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).floatValue()), "putExtra(...)");
                            } else if (second2 instanceof Double) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, ((Number) second2).doubleValue()), "putExtra(...)");
                            } else if (second2 instanceof String) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (String) second2), "putExtra(...)");
                            } else if (second2 instanceof CharSequence) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (CharSequence) second2), "putExtra(...)");
                            } else if (second2 instanceof Parcelable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                            } else if (second2 instanceof Object[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof ArrayList) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof Serializable) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Serializable) second2), "putExtra(...)");
                            } else if (second2 instanceof boolean[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (boolean[]) second2), "putExtra(...)");
                            } else if (second2 instanceof byte[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (byte[]) second2), "putExtra(...)");
                            } else if (second2 instanceof short[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (short[]) second2), "putExtra(...)");
                            } else if (second2 instanceof char[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (char[]) second2), "putExtra(...)");
                            } else if (second2 instanceof int[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (int[]) second2), "putExtra(...)");
                            } else if (second2 instanceof long[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (long[]) second2), "putExtra(...)");
                            } else if (second2 instanceof float[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (float[]) second2), "putExtra(...)");
                            } else if (second2 instanceof double[]) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (double[]) second2), "putExtra(...)");
                            } else if (second2 instanceof Bundle) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Bundle) second2), "putExtra(...)");
                            } else if (second2 instanceof Intent) {
                                Intrinsics.checkNotNullExpressionValue(intent2.putExtra(str2, (Parcelable) second2), "putExtra(...)");
                            } else {
                                Unit unit2 = Unit.a;
                            }
                        }
                    }
                    sleepFragment2.startActivity(intent2);
                }
            }
        }).create().showAtView(view);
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
        final FragmentSleepBinding fragmentSleepBinding = this.binding;
        String[] strArr = null;
        if (fragmentSleepBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSleepBinding = null;
        }
        fragmentSleepBinding.d.h.setText(getString(R.string.qc_text_84));
        ViewKt.gone(fragmentSleepBinding.d.b);
        ViewKt.invisible(fragmentSleepBinding.d.d);
        QSwitchButtonView qSwitchButtonView = fragmentSleepBinding.c;
        String[] strArr2 = this.titleList;
        if (strArr2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleList");
        } else {
            strArr = strArr2;
        }
        qSwitchButtonView.setTitle(strArr);
        ViewKt.visible(fragmentSleepBinding.d.g);
        fragmentSleepBinding.d.g.setBackgroundResource(R.mipmap.title_bar_more);
        fragmentSleepBinding.d.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.b7.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepFragment.loadDataOnce$lambda$2$lambda$0(this.a, fragmentSleepBinding, view);
            }
        });
        ViewKt.visible(fragmentSleepBinding.d.c);
        fragmentSleepBinding.d.c.setBackgroundResource(R.mipmap.app_share);
        fragmentSleepBinding.d.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.b7.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SleepFragment.loadDataOnce$lambda$2$lambda$1(view);
            }
        });
        QSwitchButtonView qSwitchButtonView2 = fragmentSleepBinding.c;
        Activity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.activity.MainActivity");
        qSwitchButtonView2.setActivity((MainActivity) activity);
        fragmentSleepBinding.c.select(0, true);
        fragmentSleepBinding.c.setOnTabSelectedListener(new QSwitchButtonView.OnTabSelectedListener() { // from class: com.qcwireless.smart.ui.home.sleep.SleepFragment$loadDataOnce$1$3
            @Override // com.qcwireless.smart.ui.base.view.QSwitchButtonView.OnTabSelectedListener
            public void onTabSelected(int index) {
                FragmentManager fragmentManager = this.a.fragmentManager;
                Intrinsics.checkNotNull(fragmentManager);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                SleepFragment sleepFragment = this.a;
                Intrinsics.checkNotNull(fragmentTransactionBeginTransaction);
                sleepFragment.hideFragments(fragmentTransactionBeginTransaction);
                if (index != 0) {
                    if (index != 1) {
                        if (index == 2) {
                            if (sleepFragment.monthSleepFragment == null) {
                                sleepFragment.monthSleepFragment = MonthSleepFragment.INSTANCE.newInstance();
                                int i = R.id.sleepContainer;
                                MonthSleepFragment monthSleepFragment = sleepFragment.monthSleepFragment;
                                Intrinsics.checkNotNull(monthSleepFragment);
                                fragmentTransactionBeginTransaction.add(i, monthSleepFragment);
                            } else {
                                MonthSleepFragment monthSleepFragment2 = sleepFragment.monthSleepFragment;
                                Intrinsics.checkNotNull(monthSleepFragment2);
                                fragmentTransactionBeginTransaction.show(monthSleepFragment2);
                            }
                        }
                    } else if (sleepFragment.weekSleepFragment == null) {
                        sleepFragment.weekSleepFragment = WeekSleepFragment.INSTANCE.newInstance();
                        int i2 = R.id.sleepContainer;
                        WeekSleepFragment weekSleepFragment = sleepFragment.weekSleepFragment;
                        Intrinsics.checkNotNull(weekSleepFragment);
                        fragmentTransactionBeginTransaction.add(i2, weekSleepFragment);
                    } else {
                        WeekSleepFragment weekSleepFragment2 = sleepFragment.weekSleepFragment;
                        Intrinsics.checkNotNull(weekSleepFragment2);
                        fragmentTransactionBeginTransaction.show(weekSleepFragment2);
                    }
                } else if (sleepFragment.daySleepFragment == null) {
                    sleepFragment.daySleepFragment = RingDaySleepFragment.INSTANCE.newInstance();
                    int i3 = R.id.sleepContainer;
                    RingDaySleepFragment ringDaySleepFragment = sleepFragment.daySleepFragment;
                    Intrinsics.checkNotNull(ringDaySleepFragment);
                    fragmentTransactionBeginTransaction.add(i3, ringDaySleepFragment);
                } else {
                    RingDaySleepFragment ringDaySleepFragment2 = sleepFragment.daySleepFragment;
                    Intrinsics.checkNotNull(ringDaySleepFragment2);
                    fragmentTransactionBeginTransaction.show(ringDaySleepFragment2);
                }
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentSleepBinding fragmentSleepBindingInflate = FragmentSleepBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentSleepBindingInflate, "inflate(...)");
        this.binding = fragmentSleepBindingInflate;
        if (fragmentSleepBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentSleepBindingInflate = null;
        }
        return fragmentSleepBindingInflate.getRoot();
    }
}
