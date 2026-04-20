package com.qcwireless.smart.ui.mine.ucenter;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.baidu.location.LocationConst;
import com.oudmon.ble.base.communication.LargeDataHandler;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.FinishFirstSettingEvent;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.ktx.ThreadExtKt;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivityFirstProfileBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.base.view.ucenter.NoScrollViewPager;
import com.qcwireless.smart.ui.mine.goal.GoalSettingActivity;
import com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity;
import com.qcwireless.smart.ui.mine.ucenter.adapter.TabPageAdapter;
import com.qcwireless.smart.ui.mine.ucenter.fragment.BirthdayFragment;
import com.qcwireless.smart.ui.mine.ucenter.fragment.GenderFragment;
import com.qcwireless.smart.ui.mine.ucenter.fragment.HeightFragment;
import com.qcwireless.smart.ui.mine.ucenter.fragment.NickNameFragment;
import com.qcwireless.smart.ui.mine.ucenter.fragment.WeightFragment;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001b\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010'\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006)"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/FirstProfileActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "", "position", "setCurrItem", "(I)V", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "Lcom/qcwireless/smart/databinding/ActivityFirstProfileBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityFirstProfileBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/ucenter/FirstProfileViewModel;", "b", "Lkotlin/Lazy;", "getViewModel", "()Lcom/qcwireless/smart/ui/mine/ucenter/FirstProfileViewModel;", "viewModel", "", "Landroidx/fragment/app/Fragment;", "c", "Ljava/util/List;", "fragments", "Lcom/qcwireless/smart/ui/mine/ucenter/adapter/TabPageAdapter;", "d", "Lcom/qcwireless/smart/ui/mine/ucenter/adapter/TabPageAdapter;", "adapter", "e", "I", "currItem", "MyOnPageChangeListener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFirstProfileActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FirstProfileActivity.kt\ncom/qcwireless/smart/ui/mine/ucenter/FirstProfileActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n+ 3 ActivityExt.kt\ncom/qcwireless/smart/base/ktx/ActivityExtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n54#2,3:148\n16#3,9:151\n25#3,2:161\n86#3,38:163\n27#3:201\n1#4:160\n*S KotlinDebug\n*F\n+ 1 FirstProfileActivity.kt\ncom/qcwireless/smart/ui/mine/ucenter/FirstProfileActivity\n*L\n31#1:148,3\n86#1:151,9\n86#1:161,2\n86#1:163,38\n86#1:201\n86#1:160\n*E\n"})
public final class FirstProfileActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityFirstProfileBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List fragments;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public TabPageAdapter adapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int currItem;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006H\u0016¨\u0006\r"}, d2 = {"Lcom/qcwireless/smart/ui/mine/ucenter/FirstProfileActivity$MyOnPageChangeListener;", "Landroidx/viewpager/widget/ViewPager$OnPageChangeListener;", "(Lcom/qcwireless/smart/ui/mine/ucenter/FirstProfileActivity;)V", "onPageScrollStateChanged", "", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class MyOnPageChangeListener implements ViewPager.OnPageChangeListener {
        public MyOnPageChangeListener() {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            FirstProfileActivity.this.currItem = position;
            if (position == 0) {
                final FirstProfileActivity firstProfileActivity = FirstProfileActivity.this;
                ThreadExtKt.ktxRunOnUi(this, new Function1<MyOnPageChangeListener, Unit>() { // from class: com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity$MyOnPageChangeListener$onPageSelected$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(FirstProfileActivity.MyOnPageChangeListener myOnPageChangeListener) {
                        invoke2(myOnPageChangeListener);
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull FirstProfileActivity.MyOnPageChangeListener ktxRunOnUi) {
                        Intrinsics.checkNotNullParameter(ktxRunOnUi, "$this$ktxRunOnUi");
                        ActivityFirstProfileBinding activityFirstProfileBinding = firstProfileActivity.binding;
                        ActivityFirstProfileBinding activityFirstProfileBinding2 = null;
                        if (activityFirstProfileBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            activityFirstProfileBinding = null;
                        }
                        ViewKt.invisible(activityFirstProfileBinding.c.d);
                        ActivityFirstProfileBinding activityFirstProfileBinding3 = firstProfileActivity.binding;
                        if (activityFirstProfileBinding3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                        } else {
                            activityFirstProfileBinding2 = activityFirstProfileBinding3;
                        }
                        activityFirstProfileBinding2.b.setProgress(20);
                    }
                });
                return;
            }
            ActivityFirstProfileBinding activityFirstProfileBinding = null;
            if (position == 1) {
                ActivityFirstProfileBinding activityFirstProfileBinding2 = FirstProfileActivity.this.binding;
                if (activityFirstProfileBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFirstProfileBinding = activityFirstProfileBinding2;
                }
                activityFirstProfileBinding.b.setProgress(40);
                return;
            }
            if (position == 2) {
                ActivityFirstProfileBinding activityFirstProfileBinding3 = FirstProfileActivity.this.binding;
                if (activityFirstProfileBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFirstProfileBinding = activityFirstProfileBinding3;
                }
                activityFirstProfileBinding.b.setProgress(60);
                return;
            }
            if (position == 3) {
                ActivityFirstProfileBinding activityFirstProfileBinding4 = FirstProfileActivity.this.binding;
                if (activityFirstProfileBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityFirstProfileBinding = activityFirstProfileBinding4;
                }
                activityFirstProfileBinding.b.setProgress(80);
                return;
            }
            if (position != 4) {
                return;
            }
            ActivityFirstProfileBinding activityFirstProfileBinding5 = FirstProfileActivity.this.binding;
            if (activityFirstProfileBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityFirstProfileBinding = activityFirstProfileBinding5;
            }
            activityFirstProfileBinding.b.setProgress(100);
        }
    }

    public FirstProfileActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.viewModel = LazyKt.lazy(new Function0<FirstProfileViewModel>() { // from class: com.qcwireless.smart.ui.mine.ucenter.FirstProfileActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.ucenter.FirstProfileViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final FirstProfileViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(FirstProfileViewModel.class), qualifier, b);
            }
        });
        this.fragments = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(FirstProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        int i = this$0.currItem;
        TabPageAdapter tabPageAdapter = null;
        if (i == 1) {
            ActivityFirstProfileBinding activityFirstProfileBinding = this$0.binding;
            if (activityFirstProfileBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFirstProfileBinding = null;
            }
            activityFirstProfileBinding.d.setCurrentItem(0);
        } else if (i == 2) {
            ActivityFirstProfileBinding activityFirstProfileBinding2 = this$0.binding;
            if (activityFirstProfileBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFirstProfileBinding2 = null;
            }
            activityFirstProfileBinding2.d.setCurrentItem(1);
        } else if (i == 3) {
            ActivityFirstProfileBinding activityFirstProfileBinding3 = this$0.binding;
            if (activityFirstProfileBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFirstProfileBinding3 = null;
            }
            activityFirstProfileBinding3.d.setCurrentItem(2);
        } else if (i == 4) {
            ActivityFirstProfileBinding activityFirstProfileBinding4 = this$0.binding;
            if (activityFirstProfileBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFirstProfileBinding4 = null;
            }
            activityFirstProfileBinding4.d.setCurrentItem(3);
        }
        TabPageAdapter tabPageAdapter2 = this$0.adapter;
        if (tabPageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            tabPageAdapter = tabPageAdapter2;
        }
        tabPageAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$3$lambda$2(FirstProfileActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Bundle bundle = new Bundle();
        bundle.putInt("firstOrNot", 1);
        this$0.getViewModel().execUserInfoToDevice(0, 26, 175, 60);
        LargeDataHandler.getInstance().setDeviceNickName("");
        ArrayList<Pair> arrayList = new ArrayList();
        Intent intent = new Intent(this$0, (Class<?>) GoalSettingActivity.class);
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

    @NotNull
    public final FirstProfileViewModel getViewModel() {
        return (FirstProfileViewModel) this.viewModel.getValue();
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFirstProfileBinding activityFirstProfileBindingInflate = ActivityFirstProfileBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityFirstProfileBindingInflate, "inflate(...)");
        this.binding = activityFirstProfileBindingInflate;
        if (activityFirstProfileBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBindingInflate = null;
        }
        ConstraintLayout root = activityFirstProfileBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        if (messageEvent instanceof FinishFirstSettingEvent) {
            finish();
        }
    }

    public final void setCurrItem(int position) {
        ActivityFirstProfileBinding activityFirstProfileBinding = this.binding;
        TabPageAdapter tabPageAdapter = null;
        if (activityFirstProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding = null;
        }
        activityFirstProfileBinding.d.setCurrentItem(position);
        TabPageAdapter tabPageAdapter2 = this.adapter;
        if (tabPageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            tabPageAdapter = tabPageAdapter2;
        }
        tabPageAdapter.notifyDataSetChanged();
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        getViewModel().initNotLoginUserEntity();
        this.fragments.add(new NickNameFragment());
        this.fragments.add(new GenderFragment());
        this.fragments.add(new BirthdayFragment());
        this.fragments.add(new HeightFragment());
        this.fragments.add(new WeightFragment());
        ActivityFirstProfileBinding activityFirstProfileBinding = this.binding;
        ActivityFirstProfileBinding activityFirstProfileBinding2 = null;
        if (activityFirstProfileBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding = null;
        }
        activityFirstProfileBinding.b.setMax(100);
        ActivityFirstProfileBinding activityFirstProfileBinding3 = this.binding;
        if (activityFirstProfileBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding3 = null;
        }
        activityFirstProfileBinding3.b.setProgress(20);
        this.adapter = new TabPageAdapter(getSupportFragmentManager(), this.fragments);
        ActivityFirstProfileBinding activityFirstProfileBinding4 = this.binding;
        if (activityFirstProfileBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding4 = null;
        }
        NoScrollViewPager noScrollViewPager = activityFirstProfileBinding4.d;
        TabPageAdapter tabPageAdapter = this.adapter;
        if (tabPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            tabPageAdapter = null;
        }
        noScrollViewPager.setAdapter(tabPageAdapter);
        ActivityFirstProfileBinding activityFirstProfileBinding5 = this.binding;
        if (activityFirstProfileBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding5 = null;
        }
        activityFirstProfileBinding5.d.addOnPageChangeListener(new MyOnPageChangeListener());
        ActivityFirstProfileBinding activityFirstProfileBinding6 = this.binding;
        if (activityFirstProfileBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding6 = null;
        }
        activityFirstProfileBinding6.d.setCurrentItem(0);
        ActivityFirstProfileBinding activityFirstProfileBinding7 = this.binding;
        if (activityFirstProfileBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding7 = null;
        }
        ViewKt.gone(activityFirstProfileBinding7.c.d);
        ActivityFirstProfileBinding activityFirstProfileBinding8 = this.binding;
        if (activityFirstProfileBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstProfileBinding8 = null;
        }
        activityFirstProfileBinding8.c.d.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstProfileActivity.setupViews$lambda$0(this.a, view);
            }
        });
        ActivityFirstProfileBinding activityFirstProfileBinding9 = this.binding;
        if (activityFirstProfileBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFirstProfileBinding2 = activityFirstProfileBinding9;
        }
        ViewKt.gone(activityFirstProfileBinding2.c.d);
        ViewKt.gone(activityFirstProfileBinding2.c.g);
        activityFirstProfileBinding2.c.g.setText(getString(R.string.qc_text_511));
        activityFirstProfileBinding2.c.h.setText("");
        activityFirstProfileBinding2.c.g.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.d8.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstProfileActivity.setupViews$lambda$3$lambda$2(this.a, view);
            }
        });
    }
}
