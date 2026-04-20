package com.qcwireless.smart.ui.mine.guide;

import android.os.Bundle;
import android.webkit.WebSettings;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qcwireless.smart.databinding.ActivityGuideBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/qcwireless/smart/ui/mine/guide/GuideActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityGuideBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityGuideBinding;", "binding", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GuideActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityGuideBinding binding;

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGuideBinding activityGuideBindingInflate = ActivityGuideBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityGuideBindingInflate, "inflate(...)");
        this.binding = activityGuideBindingInflate;
        if (activityGuideBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuideBindingInflate = null;
        }
        ConstraintLayout root = activityGuideBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        ActivityGuideBinding activityGuideBinding = this.binding;
        ActivityGuideBinding activityGuideBinding2 = null;
        if (activityGuideBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGuideBinding = null;
        }
        WebSettings settings = activityGuideBinding.b.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings, "getSettings(...)");
        settings.setAllowFileAccess(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setSupportMultipleWindows(false);
        settings.setDatabaseEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setDatabasePath(getDir("databases", 0).getPath());
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            String language = Locale.getDefault().getLanguage();
            if (StringsKt.equals("de", language, true)) {
                ActivityGuideBinding activityGuideBinding3 = this.binding;
                if (activityGuideBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGuideBinding3 = null;
                }
                activityGuideBinding3.b.loadUrl("file:///android_asset/dist/index.html#/home/de");
                return;
            }
            if (StringsKt.equals("fr", language, true)) {
                ActivityGuideBinding activityGuideBinding4 = this.binding;
                if (activityGuideBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGuideBinding4 = null;
                }
                activityGuideBinding4.b.loadUrl("file:///android_asset/dist/index.html#/home/fr");
                return;
            }
            Intrinsics.checkNotNull(language);
            if (StringsKt.startsWith$default(language, "zh", false, 2, (Object) null)) {
                ActivityGuideBinding activityGuideBinding5 = this.binding;
                if (activityGuideBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGuideBinding5 = null;
                }
                activityGuideBinding5.b.loadUrl("file:///android_asset/dist/index.html#/home/zh");
                return;
            }
            if (StringsKt.equals("es", language, true)) {
                ActivityGuideBinding activityGuideBinding6 = this.binding;
                if (activityGuideBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGuideBinding6 = null;
                }
                activityGuideBinding6.b.loadUrl("file:///android_asset/dist/index.html#/home/es");
                return;
            }
            if (StringsKt.equals("ja", language, true)) {
                ActivityGuideBinding activityGuideBinding7 = this.binding;
                if (activityGuideBinding7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGuideBinding7 = null;
                }
                activityGuideBinding7.b.loadUrl("file:///android_asset/dist/index.html#/home/ja");
                return;
            }
            if (StringsKt.equals("it", language, true)) {
                ActivityGuideBinding activityGuideBinding8 = this.binding;
                if (activityGuideBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGuideBinding8 = null;
                }
                activityGuideBinding8.b.loadUrl("file:///android_asset/dist/index.html#/home/it");
                return;
            }
            ActivityGuideBinding activityGuideBinding9 = this.binding;
            if (activityGuideBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityGuideBinding9 = null;
            }
            activityGuideBinding9.b.loadUrl("file:///android_asset/dist/index.html#/home/en");
        } catch (Exception e) {
            e.printStackTrace();
            ActivityGuideBinding activityGuideBinding10 = this.binding;
            if (activityGuideBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityGuideBinding2 = activityGuideBinding10;
            }
            activityGuideBinding2.b.loadUrl("file:///android_asset/dist/index.html#/home/en");
        }
    }
}
