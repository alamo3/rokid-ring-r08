package com.qcwireless.smart.ui.mine.skin;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.gyf.immersionbar.ImmersionBar;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.OnThemeEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.view.ViewKt;
import com.qcwireless.smart.databinding.ActivitySkinSelectBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.mine.skin.SkinSelectActivity;
import com.qcwireless.smart.ui.mine.skin.adapter.SkinSelectAdapter;
import com.qcwireless.smart.ui.mine.skin.util.SkinType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.androidx.viewmodel.ext.android.LifecycleOwnerExtKt;
import org.koin.core.qualifier.Qualifier;
import skin.support.SkinCompatManager;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001f\u001a\u00060\u001cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/qcwireless/smart/ui/mine/skin/SkinSelectActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "", "type", "", "checkSkin", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivitySkinSelectBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivitySkinSelectBinding;", "binding", "Lcom/qcwireless/smart/ui/mine/skin/SkinSelectViewModel;", "b", "Lkotlin/Lazy;", "getSkinSelectViewModel", "()Lcom/qcwireless/smart/ui/mine/skin/SkinSelectViewModel;", "skinSelectViewModel", "Lcom/qcwireless/smart/ui/mine/skin/adapter/SkinSelectAdapter;", "c", "Lcom/qcwireless/smart/ui/mine/skin/adapter/SkinSelectAdapter;", "skinSelectAdapter", "Lcom/qcwireless/smart/ui/mine/skin/SkinSelectActivity$Listener;", "d", "Lcom/qcwireless/smart/ui/mine/skin/SkinSelectActivity$Listener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Listener", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSkinSelectActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SkinSelectActivity.kt\ncom/qcwireless/smart/ui/mine/skin/SkinSelectActivity\n+ 2 LifecycleOwnerExt.kt\norg/koin/androidx/viewmodel/ext/android/LifecycleOwnerExtKt\n*L\n1#1,118:1\n54#2,3:119\n*S KotlinDebug\n*F\n+ 1 SkinSelectActivity.kt\ncom/qcwireless/smart/ui/mine/skin/SkinSelectActivity\n*L\n29#1:119,3\n*E\n"})
public final class SkinSelectActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivitySkinSelectBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy skinSelectViewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public SkinSelectAdapter skinSelectAdapter;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Listener listener;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/mine/skin/SkinSelectActivity$Listener;", "Lskin/support/SkinCompatManager$SkinLoaderListener;", "(Lcom/qcwireless/smart/ui/mine/skin/SkinSelectActivity;)V", "onFailed", "", "errMsg", "", "onStart", "onSuccess", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class Listener implements SkinCompatManager.SkinLoaderListener {
        public Listener() {
        }

        @Override // skin.support.SkinCompatManager.SkinLoaderListener
        public void onFailed(@Nullable String errMsg) {
            XLog.e("切换失败:" + errMsg);
            SkinCompatManager.getInstance().restoreDefaultTheme();
            UserConfig.INSTANCE.getInstance().setSkinType(SkinType.INSTANCE.getSkin_Default());
            SkinSelectActivity.this.getSkinSelectViewModel().initData();
        }

        @Override // skin.support.SkinCompatManager.SkinLoaderListener
        public void onStart() {
        }

        @Override // skin.support.SkinCompatManager.SkinLoaderListener
        public void onSuccess() {
            XLog.i("切换成功");
        }
    }

    public SkinSelectActivity() {
        final Qualifier qualifier = null;
        final byte b = 0 == true ? 1 : 0;
        this.skinSelectViewModel = LazyKt.lazy(new Function0<SkinSelectViewModel>() { // from class: com.qcwireless.smart.ui.mine.skin.SkinSelectActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v1, types: [androidx.lifecycle.ViewModel, com.qcwireless.smart.ui.mine.skin.SkinSelectViewModel] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final SkinSelectViewModel invoke() {
                return LifecycleOwnerExtKt.getViewModel(this, Reflection.getOrCreateKotlinClass(SkinSelectViewModel.class), qualifier, b);
            }
        });
        this.listener = new Listener();
    }

    private final void checkSkin(int type) {
        UserConfig.Companion companion = UserConfig.INSTANCE;
        if (type == companion.getInstance().getSkinType()) {
            return;
        }
        companion.getInstance().setSkinType(type);
        companion.getInstance().save();
        getSkinSelectViewModel().initData();
        SkinSelectAdapter skinSelectAdapter = this.skinSelectAdapter;
        if (skinSelectAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skinSelectAdapter");
            skinSelectAdapter = null;
        }
        skinSelectAdapter.notifyDataSetChanged();
        int skinType = companion.getInstance().getSkinType();
        SkinType.Companion companion2 = SkinType.INSTANCE;
        if (skinType == companion2.getSkin_Default()) {
            ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().init();
        } else {
            ImmersionBar.with(this).statusBarDarkFont(true).transparentStatusBar().init();
        }
        EventBus.getDefault().post(new OnThemeEvent(type));
        if (type == companion2.getSkin_Pink()) {
            SkinCompatManager.getInstance().loadSkin("pink.skin", this.listener, 0);
        } else {
            if (type == companion2.getSkin_Blue() || type != companion2.getSkin_Default()) {
                return;
            }
            SkinCompatManager.getInstance().restoreDefaultTheme();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SkinSelectViewModel getSkinSelectViewModel() {
        return (SkinSelectViewModel) this.skinSelectViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(SkinSelectActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "<anonymous parameter 1>");
        this$0.checkSkin(this$0.getSkinSelectViewModel().getSkinList().get(i).getType());
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySkinSelectBinding activitySkinSelectBindingInflate = ActivitySkinSelectBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activitySkinSelectBindingInflate, "inflate(...)");
        this.binding = activitySkinSelectBindingInflate;
        if (activitySkinSelectBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySkinSelectBindingInflate = null;
        }
        ConstraintLayout root = activitySkinSelectBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        getSkinSelectViewModel().initData();
        SkinSelectAdapter skinSelectAdapter = new SkinSelectAdapter();
        this.skinSelectAdapter = skinSelectAdapter;
        skinSelectAdapter.setData$com_github_CymChad_brvah(getSkinSelectViewModel().getSkinList());
        ActivitySkinSelectBinding activitySkinSelectBinding = this.binding;
        SkinSelectAdapter skinSelectAdapter2 = null;
        if (activitySkinSelectBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySkinSelectBinding = null;
        }
        activitySkinSelectBinding.c.h.setText(getString(R.string.qc_text_297));
        ViewKt.gone(activitySkinSelectBinding.c.b);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getActivity(), 2);
        RecyclerView recyclerView = activitySkinSelectBinding.b;
        SkinSelectAdapter skinSelectAdapter3 = this.skinSelectAdapter;
        if (skinSelectAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skinSelectAdapter");
            skinSelectAdapter3 = null;
        }
        recyclerView.setAdapter(skinSelectAdapter3);
        activitySkinSelectBinding.b.setLayoutManager(gridLayoutManager);
        RecyclerView.ItemAnimator itemAnimator = activitySkinSelectBinding.b.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        SkinSelectAdapter skinSelectAdapter4 = this.skinSelectAdapter;
        if (skinSelectAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("skinSelectAdapter");
        } else {
            skinSelectAdapter2 = skinSelectAdapter4;
        }
        skinSelectAdapter2.setOnItemClickListener(new OnItemClickListener() { // from class: com.realsil.sdk.bbpro.b8.a
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SkinSelectActivity.setupViews$lambda$1(this.a, baseQuickAdapter, view, i);
            }
        });
    }
}
