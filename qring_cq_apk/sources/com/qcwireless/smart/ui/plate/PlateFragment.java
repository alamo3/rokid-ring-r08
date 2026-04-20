package com.qcwireless.smart.ui.plate;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RefreshEvent;
import com.qcwireless.smart.base.event.WatchFaceDownloadEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.FragmentPlateBinding;
import com.qcwireless.smart.ui.base.BaseFragment;
import com.qcwireless.smart.ui.plate.adapter.MyFragmentStateAdapter;
import com.qcwireless.smart.ui.plate.diy.WatchFaceDiyFragment;
import com.qcwireless.smart.ui.plate.market.WatchMarketFragment;
import com.qcwireless.smart.ui.plate.util.ViewPagerUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0003R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006#"}, d2 = {"Lcom/qcwireless/smart/ui/plate/PlateFragment;", "Lcom/qcwireless/smart/ui/base/BaseFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "loadDataOnce", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/FragmentPlateBinding;", "a", "Lcom/qcwireless/smart/databinding/FragmentPlateBinding;", "binding", "", "Landroidx/fragment/app/Fragment;", "b", "Ljava/util/List;", "fragmentList", "Lcom/qcwireless/smart/ui/plate/adapter/MyFragmentStateAdapter;", "c", "Lcom/qcwireless/smart/ui/plate/adapter/MyFragmentStateAdapter;", "adapter", "d", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlateFragment extends BaseFragment {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public FragmentPlateBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public List fragmentList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public MyFragmentStateAdapter adapter;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/qcwireless/smart/ui/plate/PlateFragment$Companion;", "", "()V", "newInstance", "Lcom/qcwireless/smart/ui/plate/PlateFragment;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlateFragment newInstance() {
            return new PlateFragment();
        }

        private Companion() {
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment
    public void loadDataOnce() {
        super.loadDataOnce();
        ArrayList arrayList = new ArrayList();
        this.fragmentList = arrayList;
        Intrinsics.checkNotNull(arrayList);
        arrayList.add(WatchMarketFragment.INSTANCE.newInstance());
        List list = this.fragmentList;
        Intrinsics.checkNotNull(list);
        list.add(WatchFaceDiyFragment.INSTANCE.newInstance());
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        List list2 = this.fragmentList;
        Intrinsics.checkNotNull(list2);
        this.adapter = new MyFragmentStateAdapter(fragmentActivityRequireActivity, list2);
        FragmentPlateBinding fragmentPlateBinding = this.binding;
        FragmentPlateBinding fragmentPlateBinding2 = null;
        if (fragmentPlateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPlateBinding = null;
        }
        ViewPagerUtils.setSupportsChangeAnimations(fragmentPlateBinding.f, false);
        FragmentPlateBinding fragmentPlateBinding3 = this.binding;
        if (fragmentPlateBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPlateBinding3 = null;
        }
        TextView textView = fragmentPlateBinding3.d;
        FragmentPlateBinding fragmentPlateBinding4 = this.binding;
        if (fragmentPlateBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPlateBinding4 = null;
        }
        GlobalKt.setOnClickListener(new View[]{textView, fragmentPlateBinding4.e}, new Function1<View, Unit>() { // from class: com.qcwireless.smart.ui.plate.PlateFragment.loadDataOnce.1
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
                Intrinsics.checkNotNullParameter(setOnClickListener, "$this$setOnClickListener");
                FragmentPlateBinding fragmentPlateBinding5 = PlateFragment.this.binding;
                FragmentPlateBinding fragmentPlateBinding6 = null;
                if (fragmentPlateBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPlateBinding5 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentPlateBinding5.d)) {
                    FragmentPlateBinding fragmentPlateBinding7 = PlateFragment.this.binding;
                    if (fragmentPlateBinding7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding7 = null;
                    }
                    ViewKt.gone(fragmentPlateBinding7.c);
                    FragmentPlateBinding fragmentPlateBinding8 = PlateFragment.this.binding;
                    if (fragmentPlateBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding8 = null;
                    }
                    ViewKt.visible(fragmentPlateBinding8.b);
                    FragmentPlateBinding fragmentPlateBinding9 = PlateFragment.this.binding;
                    if (fragmentPlateBinding9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding9 = null;
                    }
                    fragmentPlateBinding9.d.setSelected(true);
                    FragmentPlateBinding fragmentPlateBinding10 = PlateFragment.this.binding;
                    if (fragmentPlateBinding10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding10 = null;
                    }
                    fragmentPlateBinding10.e.setSelected(false);
                    FragmentPlateBinding fragmentPlateBinding11 = PlateFragment.this.binding;
                    if (fragmentPlateBinding11 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentPlateBinding6 = fragmentPlateBinding11;
                    }
                    fragmentPlateBinding6.f.setCurrentItem(0, false);
                    EventBus.getDefault().post(new RefreshEvent(WatchMarketFragment.class));
                    return;
                }
                FragmentPlateBinding fragmentPlateBinding12 = PlateFragment.this.binding;
                if (fragmentPlateBinding12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPlateBinding12 = null;
                }
                if (Intrinsics.areEqual(setOnClickListener, fragmentPlateBinding12.e)) {
                    FragmentPlateBinding fragmentPlateBinding13 = PlateFragment.this.binding;
                    if (fragmentPlateBinding13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding13 = null;
                    }
                    ViewKt.gone(fragmentPlateBinding13.b);
                    FragmentPlateBinding fragmentPlateBinding14 = PlateFragment.this.binding;
                    if (fragmentPlateBinding14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding14 = null;
                    }
                    ViewKt.visible(fragmentPlateBinding14.c);
                    FragmentPlateBinding fragmentPlateBinding15 = PlateFragment.this.binding;
                    if (fragmentPlateBinding15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding15 = null;
                    }
                    fragmentPlateBinding15.d.setSelected(false);
                    FragmentPlateBinding fragmentPlateBinding16 = PlateFragment.this.binding;
                    if (fragmentPlateBinding16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding16 = null;
                    }
                    fragmentPlateBinding16.e.setSelected(true);
                    FragmentPlateBinding fragmentPlateBinding17 = PlateFragment.this.binding;
                    if (fragmentPlateBinding17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentPlateBinding6 = fragmentPlateBinding17;
                    }
                    fragmentPlateBinding6.f.setCurrentItem(1, false);
                    EventBus.getDefault().post(new RefreshEvent(WatchFaceDiyFragment.class));
                }
            }
        });
        FragmentPlateBinding fragmentPlateBinding5 = this.binding;
        if (fragmentPlateBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPlateBinding5 = null;
        }
        ViewPager2 viewPager2 = fragmentPlateBinding5.f;
        MyFragmentStateAdapter myFragmentStateAdapter = this.adapter;
        if (myFragmentStateAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            myFragmentStateAdapter = null;
        }
        viewPager2.setAdapter(myFragmentStateAdapter);
        fragmentPlateBinding5.f.setUserInputEnabled(false);
        FragmentPlateBinding fragmentPlateBinding6 = this.binding;
        if (fragmentPlateBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentPlateBinding2 = fragmentPlateBinding6;
        }
        fragmentPlateBinding2.d.performClick();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentPlateBinding fragmentPlateBindingInflate = FragmentPlateBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(fragmentPlateBindingInflate, "inflate(...)");
        this.binding = fragmentPlateBindingInflate;
        EventBus.getDefault().register(this);
        FragmentPlateBinding fragmentPlateBinding = this.binding;
        if (fragmentPlateBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentPlateBinding = null;
        }
        return fragmentPlateBinding.getRoot();
    }

    @Override // com.qcwireless.smart.ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if ((messageEvent instanceof RefreshEvent) && Intrinsics.areEqual(PlateFragment.class, ((RefreshEvent) messageEvent).getActivityClass())) {
            try {
                FragmentPlateBinding fragmentPlateBinding = this.binding;
                FragmentPlateBinding fragmentPlateBinding2 = null;
                if (fragmentPlateBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    fragmentPlateBinding = null;
                }
                if (fragmentPlateBinding.f.getCurrentItem() == 0) {
                    FragmentPlateBinding fragmentPlateBinding3 = this.binding;
                    if (fragmentPlateBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        fragmentPlateBinding2 = fragmentPlateBinding3;
                    }
                    fragmentPlateBinding2.d.performClick();
                } else {
                    FragmentPlateBinding fragmentPlateBinding4 = this.binding;
                    if (fragmentPlateBinding4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        fragmentPlateBinding4 = null;
                    }
                    if (fragmentPlateBinding4.f.getCurrentItem() == 1) {
                        FragmentPlateBinding fragmentPlateBinding5 = this.binding;
                        if (fragmentPlateBinding5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            fragmentPlateBinding2 = fragmentPlateBinding5;
                        }
                        fragmentPlateBinding2.e.performClick();
                    }
                }
                EventBus.getDefault().post(new WatchFaceDownloadEvent(UserConfig.INSTANCE.getInstance().getHwVersion()));
            } catch (Exception unused) {
            }
        }
    }
}
