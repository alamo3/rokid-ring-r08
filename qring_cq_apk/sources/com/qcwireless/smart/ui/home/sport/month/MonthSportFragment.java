package com.qcwireless.smart.ui.home.sport.month;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.elvishew.xlog.XLog;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.base.event.ManualRefreshEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentMonthSportBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.base.view.QDateMonthSwitchView;
import com.qcwireless.smart.ui.home.sport.SportActivity;
import com.qcwireless.smart.ui.home.sport.SportDetailCalorieActivity;
import com.qcwireless.smart.ui.home.sport.SportDetailDistanceActivity;
import com.qcwireless.smart.ui.home.sport.adapter.ExpandableRecyclerViewAdapter;
import com.qcwireless.smart.ui.home.sport.bean.SportDetail;
import com.qcwireless.smart.ui.home.sport.month.MonthSportFragment;
import com.qcwireless.smart.ui.home.sport.month.MonthSportFragmentViewModel;
import java.io.Serializable;
import java.util.ArrayList;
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
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 (2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010'\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010$¨\u0006*"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/month/MonthSportFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentMonthSportBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentMonthSportBinding;", "binding", "Lcom/qcwireless/smart/ui/home/sport/month/MonthSportFragmentViewModel;", "b", "Lkotlin/Lazy;", "getMonthViewModel", "()Lcom/qcwireless/smart/ui/home/sport/month/MonthSportFragmentViewModel;", "monthViewModel", "Lcom/qcwireless/smart/ui/home/sport/adapter/ExpandableRecyclerViewAdapter;", "c", "Lcom/qcwireless/smart/ui/home/sport/adapter/ExpandableRecyclerViewAdapter;", "adapter", "Lcom/oudmon/qc_utils/date/DateUtil;", "d", "Lcom/oudmon/qc_utils/date/DateUtil;", "firstDate", "e", "lastDate", "f", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMonthSportFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MonthSportFragment.kt\ncom/qcwireless/smart/ui/home/sport/month/MonthSportFragment\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,135:1\n54#2,3:136\n29#3,9:139\n38#3,2:149\n86#3,38:151\n40#3:189\n29#3,9:190\n38#3,2:200\n86#3,38:202\n40#3:240\n1#4:148\n1#4:199\n*S KotlinDebug\n*F\n+ 1 MonthSportFragment.kt\ncom/qcwireless/smart/ui/home/sport/month/MonthSportFragment\n*L\n37#1:136,3\n67#1:139,9\n67#1:149,2\n67#1:151,38\n67#1:189\n73#1:190,9\n73#1:200,2\n73#1:202,38\n73#1:240\n67#1:148\n73#1:199\n*E\n"})
public final class MonthSportFragment extends BaseFragment {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentMonthSportBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy monthViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public ExpandableRecyclerViewAdapter adapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DateUtil firstDate;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DateUtil lastDate;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/home/sport/month/MonthSportFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/home/sport/month/MonthSportFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final MonthSportFragment newInstance() {
            return new MonthSportFragment();
        }

        private Companion() {
        }
    }

    public MonthSportFragment() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.monthViewModel = LazyKt.lazy(new Function0<MonthSportFragmentViewModel>() { // from class: com.qcwireless.smart.ui.home.sport.month.MonthSportFragment$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.home.sport.month.MonthSportFragmentViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MonthSportFragmentViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(MonthSportFragmentViewModel.class), qualifier, b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MonthSportFragmentViewModel getMonthViewModel() {
        return (MonthSportFragmentViewModel) this.monthViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$2(MonthSportFragment this$0, SportDetail sportDetail) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (((int) sportDetail.getDistance()) == 0) {
            Bundle bundle = new Bundle();
            bundle.putInt("sport_type", sportDetail.getSportType());
            bundle.putLong("start_time", sportDetail.getStartTime());
            FragmentActivity activity = this$0.getActivity();
            if (activity != null) {
                ArrayList<Pair> arrayList = new ArrayList();
                Intrinsics.checkNotNull(activity);
                Intent intent = new Intent(activity, (Class<?>) SportDetailCalorieActivity.class);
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
                return;
            }
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putInt("sport_type", sportDetail.getSportType());
        bundle2.putLong("start_time", sportDetail.getStartTime());
        FragmentActivity activity2 = this$0.getActivity();
        if (activity2 != null) {
            ArrayList<Pair> arrayList2 = new ArrayList();
            Intrinsics.checkNotNull(activity2);
            Intent intent2 = new Intent(activity2, (Class<?>) SportDetailDistanceActivity.class);
            intent2.setFlags(1);
            intent2.putExtras(bundle2);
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
            this$0.startActivity(intent2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$4$lambda$3(MonthSportFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Activity activity = this$0.getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.qcwireless.smart.ui.home.sport.SportActivity");
        ((SportActivity) activity).doCalendar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadDataOnce$lambda$5(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        DateUtil firstDayOfMonth = DateUtil.getFirstDayOfMonth(new DateUtil());
        Intrinsics.checkNotNullExpressionValue(firstDayOfMonth, "getFirstDayOfMonth(...)");
        this.firstDate = firstDayOfMonth;
        DateUtil lastDayOfMonth = DateUtil.getLastDayOfMonth(new DateUtil());
        Intrinsics.checkNotNullExpressionValue(lastDayOfMonth, "getLastDayOfMonth(...)");
        this.lastDate = lastDayOfMonth;
        MonthSportFragmentViewModel monthViewModel = getMonthViewModel();
        DateUtil firstDayOfMonth2 = DateUtil.getFirstDayOfMonth(new DateUtil());
        Intrinsics.checkNotNullExpressionValue(firstDayOfMonth2, "getFirstDayOfMonth(...)");
        DateUtil lastDayOfMonth2 = DateUtil.getLastDayOfMonth(new DateUtil());
        Intrinsics.checkNotNullExpressionValue(lastDayOfMonth2, "getLastDayOfMonth(...)");
        monthViewModel.showMonthData(firstDayOfMonth2, lastDayOfMonth2);
        ExpandableRecyclerViewAdapter expandableRecyclerViewAdapter = new ExpandableRecyclerViewAdapter(getActivity());
        this.adapter = expandableRecyclerViewAdapter;
        expandableRecyclerViewAdapter.setListener(new ExpandableRecyclerViewAdapter.SubItemListener() { // from class: com.realsil.sdk.bbpro.h7.a
            @Override // com.qcwireless.smart.ui.home.sport.adapter.ExpandableRecyclerViewAdapter.SubItemListener
            public final void itemClick(SportDetail sportDetail) {
                MonthSportFragment.loadDataOnce$lambda$2(this.a, sportDetail);
            }
        });
        FragmentMonthSportBinding fragmentMonthSportBinding = this.binding;
        if (fragmentMonthSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthSportBinding = null;
        }
        fragmentMonthSportBinding.e.setMonth(new DateUtil());
        fragmentMonthSportBinding.e.setDateListener(new QDateMonthSwitchView.QDateBefore() { // from class: com.qcwireless.smart.ui.home.sport.month.MonthSportFragment$loadDataOnce$2$1
            @Override // com.qcwireless.smart.ui.base.view.QDateMonthSwitchView.QDateBefore
            public void clickBefore(boolean z, @NotNull DateUtil dateUtil) {
                Intrinsics.checkNotNullParameter(dateUtil, "dateUtil");
                DateUtil firstDayOfMonth3 = DateUtil.getFirstDayOfMonth(dateUtil);
                DateUtil lastDayOfMonth3 = DateUtil.getLastDayOfMonth(dateUtil);
                MonthSportFragment monthSportFragment = this.a;
                Intrinsics.checkNotNull(firstDayOfMonth3);
                monthSportFragment.firstDate = firstDayOfMonth3;
                MonthSportFragment monthSportFragment2 = this.a;
                Intrinsics.checkNotNull(lastDayOfMonth3);
                monthSportFragment2.lastDate = lastDayOfMonth3;
                this.a.getMonthViewModel().showMonthData(firstDayOfMonth3, lastDayOfMonth3);
            }
        });
        fragmentMonthSportBinding.e.setCalendarClick(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.h7.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MonthSportFragment.loadDataOnce$lambda$4$lambda$3(this.a, view);
            }
        });
        LiveData<MonthSportFragmentViewModel.MonthSportUI> uiState = getMonthViewModel().getUiState();
        final Function1<MonthSportFragmentViewModel.MonthSportUI, Unit> function1 = new Function1<MonthSportFragmentViewModel.MonthSportUI, Unit>() { // from class: com.qcwireless.smart.ui.home.sport.month.MonthSportFragment.loadDataOnce.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MonthSportFragmentViewModel.MonthSportUI monthSportUI) {
                invoke2(monthSportUI);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(MonthSportFragmentViewModel.MonthSportUI monthSportUI) {
                FragmentMonthSportBinding fragmentMonthSportBinding2 = MonthSportFragment.this.binding;
                ExpandableRecyclerViewAdapter expandableRecyclerViewAdapter2 = null;
                if (fragmentMonthSportBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSportBinding2 = null;
                }
                MonthSportFragment monthSportFragment = MonthSportFragment.this;
                fragmentMonthSportBinding2.i.setText(monthSportUI.getSportTimes());
                fragmentMonthSportBinding2.h.setItemTitle(monthSportUI.getSportCounts());
                XLog.i(monthSportUI.getSportCalorie());
                fragmentMonthSportBinding2.f.setItemTitle(monthSportUI.getSportCalorie());
                fragmentMonthSportBinding2.g.setItemTitle(monthSportUI.getDays());
                FragmentMonthSportBinding fragmentMonthSportBinding3 = monthSportFragment.binding;
                if (fragmentMonthSportBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentMonthSportBinding3 = null;
                }
                fragmentMonthSportBinding3.b.setLayoutManager(new LinearLayoutManager(monthSportFragment.getActivity()));
                RecyclerView recyclerView = fragmentMonthSportBinding3.b;
                ExpandableRecyclerViewAdapter expandableRecyclerViewAdapter3 = monthSportFragment.adapter;
                if (expandableRecyclerViewAdapter3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    expandableRecyclerViewAdapter3 = null;
                }
                recyclerView.setAdapter(expandableRecyclerViewAdapter3);
                monthSportFragment.getMonthViewModel().getMDataListTreesBackup().clear();
                monthSportFragment.getMonthViewModel().getMDataListTreesBackup().addAll(monthSportFragment.getMonthViewModel().getMDataListTrees());
                ExpandableRecyclerViewAdapter expandableRecyclerViewAdapter4 = monthSportFragment.adapter;
                if (expandableRecyclerViewAdapter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    expandableRecyclerViewAdapter4 = null;
                }
                expandableRecyclerViewAdapter4.setData(monthSportFragment.getMonthViewModel().getMDataListTreesBackup(), UserConfig.INSTANCE.getInstance().getMetric());
                if (monthSportFragment.getMonthViewModel().getMDataListTrees().size() == 0) {
                    FragmentMonthSportBinding fragmentMonthSportBinding4 = monthSportFragment.binding;
                    if (fragmentMonthSportBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSportBinding4 = null;
                    }
                    ViewKt.visible(fragmentMonthSportBinding4.d);
                } else {
                    FragmentMonthSportBinding fragmentMonthSportBinding5 = monthSportFragment.binding;
                    if (fragmentMonthSportBinding5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentMonthSportBinding5 = null;
                    }
                    ViewKt.gone(fragmentMonthSportBinding5.d);
                }
                ExpandableRecyclerViewAdapter expandableRecyclerViewAdapter5 = monthSportFragment.adapter;
                if (expandableRecyclerViewAdapter5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                } else {
                    expandableRecyclerViewAdapter2 = expandableRecyclerViewAdapter5;
                }
                expandableRecyclerViewAdapter2.notifyDataSetChanged();
            }
        };
        uiState.observe(this, new Observer() { // from class: com.realsil.sdk.bbpro.h7.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MonthSportFragment.loadDataOnce$lambda$5(function1, obj);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentMonthSportBinding fragmentMonthSportBindingInflate = FragmentMonthSportBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(fragmentMonthSportBindingInflate, "inflate(...)");
        this.binding = fragmentMonthSportBindingInflate;
        EventBus.getDefault().register(this);
        FragmentMonthSportBinding fragmentMonthSportBinding = this.binding;
        if (fragmentMonthSportBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentMonthSportBinding = null;
        }
        return fragmentMonthSportBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof ManualRefreshEvent) {
            MonthSportFragmentViewModel monthViewModel = getMonthViewModel();
            DateUtil dateUtil = this.firstDate;
            DateUtil dateUtil2 = null;
            if (dateUtil == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstDate");
                dateUtil = null;
            }
            DateUtil dateUtil3 = this.lastDate;
            if (dateUtil3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastDate");
            } else {
                dateUtil2 = dateUtil3;
            }
            monthViewModel.showMonthData(dateUtil, dateUtil2);
        }
    }
}
