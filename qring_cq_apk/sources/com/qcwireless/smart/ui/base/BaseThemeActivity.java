package com.qcwireless.smart.ui.base;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.ColorRes;
import androidx.annotation.LayoutRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bumptech.glide.request.target.Target;
import com.gyf.immersionbar.ImmersionBar;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.pref.UserConfig;
import com.qcwireless.smart.base.utils.ActivityCollector;
import com.qcwireless.smart.ui.base.BaseThemeActivity;
import com.qcwireless.smart.ui.base.util.AppToolsKt;
import com.qcwireless.smart.ui.mine.skin.util.SkinType;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import skin.support.content.res.SkinCompatResources;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0014J\u0010\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0018H\u0017J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u000eH\u0016J\u0012\u0010\u0019\u001a\u00020\u00122\b\b\u0001\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00122\b\b\u0001\u0010\u001e\u001a\u00020\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/qcwireless/smart/ui/base/BaseThemeActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "setActivity", "(Landroid/app/Activity;)V", "activityWR", "Ljava/lang/ref/WeakReference;", "mFrameLayoutContent", "Landroid/widget/FrameLayout;", "mViewStatusBarPlace", "Landroid/view/View;", "isFullScreen", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onMessageEvent", "messageEvent", "Lcom/qcwireless/smart/base/event/MessageEvent;", "setContentView", "view", "layoutResID", "", "setStatusBarBackground", "statusBarColor", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBaseThemeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseThemeActivity.kt\ncom/qcwireless/smart/ui/base/BaseThemeActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,120:1\n162#2,8:121\n*S KotlinDebug\n*F\n+ 1 BaseThemeActivity.kt\ncom/qcwireless/smart/ui/base/BaseThemeActivity\n*L\n61#1:121,8\n*E\n"})
public class BaseThemeActivity extends AppCompatActivity {

    @Nullable
    private Activity activity;

    @Nullable
    private WeakReference<Activity> activityWR;

    @Nullable
    private FrameLayout mFrameLayoutContent;

    @Nullable
    private View mViewStatusBarPlace;

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat onCreate$lambda$1$lambda$0(View view, WindowInsetsCompat windowInsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars());
        Intrinsics.checkNotNullExpressionValue(insets, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets.d);
        return WindowInsetsCompat.b;
    }

    @Nullable
    public final Activity getActivity() {
        return this.activity;
    }

    public boolean isFullScreen() {
        return false;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        super.setContentView(R.layout.activity_status_bar);
        this.mViewStatusBarPlace = findViewById(R.id.view_status_bar_place);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.frame_layout_content_place);
        this.mFrameLayoutContent = frameLayout;
        if (frameLayout != null) {
            ViewCompat.setOnApplyWindowInsetsListener(frameLayout, new OnApplyWindowInsetsListener() { // from class: com.realsil.sdk.bbpro.u4.g
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return BaseThemeActivity.onCreate$lambda$1$lambda$0(view, windowInsetsCompat);
                }
            });
        }
        try {
            View view = this.mViewStatusBarPlace;
            Intrinsics.checkNotNull(view);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = AppToolsKt.getStatusBarHeight(this);
            View view2 = this.mViewStatusBarPlace;
            Intrinsics.checkNotNull(view2);
            view2.setLayoutParams(layoutParams);
            if (UserConfig.INSTANCE.getInstance().getSkinType() == SkinType.INSTANCE.getSkin_Default()) {
                ImmersionBar.with(this).statusBarDarkFont(false).transparentStatusBar().init();
            } else {
                ImmersionBar.with(this).statusBarDarkFont(true).transparentStatusBar().init();
            }
        } catch (Exception unused) {
        }
        getWindow().addFlags(Target.SIZE_ORIGINAL);
        getWindow().setNavigationBarColor(SkinCompatResources.getColor(this, R.color.navigation_bar));
        this.activity = this;
        Activity activity = this.activity;
        Intrinsics.checkNotNull(activity);
        WeakReference<Activity> weakReference = new WeakReference<>(activity);
        this.activityWR = weakReference;
        ActivityCollector.a.pushTask(weakReference);
        EventBus.getDefault().register(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.activity = null;
        ActivityCollector.a.removeTask(this.activityWR);
        EventBus.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
    }

    public final void setActivity(@Nullable Activity activity) {
        this.activity = activity;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(@LayoutRes int layoutResID) {
        View viewInflate = LayoutInflater.from(this).inflate(layoutResID, (ViewGroup) this.mFrameLayoutContent, false);
        FrameLayout frameLayout = this.mFrameLayoutContent;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.addView(viewInflate);
    }

    public final void setStatusBarBackground(@ColorRes int statusBarColor) {
        View view = this.mViewStatusBarPlace;
        Intrinsics.checkNotNull(view);
        view.setBackgroundResource(statusBarColor);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout = this.mFrameLayoutContent;
        Intrinsics.checkNotNull(frameLayout);
        frameLayout.addView(view);
    }
}
