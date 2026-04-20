package com.qcwireless.smart.ui.activity;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.Key;
import com.elvishew.xlog.XLog;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.jsbridge.CustomWebView;
import com.qcwireless.smart.base.jsbridge.OnBridgeCallback;
import com.qcwireless.smart.databinding.ActivityWebGameBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.game.MainJavascriptInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003R\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/activity/ShowWebActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/databinding/ActivityWebGameBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityWebGameBinding;", "binding", "", "b", "Ljava/lang/String;", ImagesContract.URL, "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ShowWebActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityWebGameBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String url = "";

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWebGameBinding activityWebGameBindingInflate = ActivityWebGameBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(activityWebGameBindingInflate, "inflate(...)");
        this.binding = activityWebGameBindingInflate;
        if (activityWebGameBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBindingInflate = null;
        }
        ConstraintLayout root = activityWebGameBindingInflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        setContentView(root);
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        ActivityWebGameBinding activityWebGameBinding = this.binding;
        ActivityWebGameBinding activityWebGameBinding2 = null;
        if (activityWebGameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding = null;
        }
        activityWebGameBinding.d.h.setText(getString(R.string.ring_text_mine_181));
        Bundle extras = getIntent().getExtras();
        String strValueOf = String.valueOf(extras != null ? extras.getString("showUrl") : null);
        this.url = strValueOf;
        XLog.i(strValueOf);
        ActivityWebGameBinding activityWebGameBinding3 = this.binding;
        if (activityWebGameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding3 = null;
        }
        activityWebGameBinding3.e.getSettings().setDefaultTextEncodingName(Key.STRING_CHARSET_NAME);
        ActivityWebGameBinding activityWebGameBinding4 = this.binding;
        if (activityWebGameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding4 = null;
        }
        activityWebGameBinding4.e.setWebViewClient(new WebViewClient() { // from class: com.qcwireless.smart.ui.activity.ShowWebActivity.setupViews.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(@Nullable WebView view, @Nullable String url) {
                super.onPageFinished(view, url);
                ShowWebActivity.this.dismissLoadingDialog();
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(@Nullable WebView view, @Nullable String url, @Nullable Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                ShowWebActivity.this.showLoadingDialog();
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(@Nullable WebView view, @Nullable WebResourceRequest request, @Nullable WebResourceError error) {
                super.onReceivedError(view, request, error);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(@Nullable WebView view, @Nullable WebResourceRequest request) {
                String.valueOf(request != null ? request.getUrl() : null);
                return true;
            }
        });
        ActivityWebGameBinding activityWebGameBinding5 = this.binding;
        if (activityWebGameBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding5 = null;
        }
        activityWebGameBinding5.e.getSettings().setUseWideViewPort(true);
        ActivityWebGameBinding activityWebGameBinding6 = this.binding;
        if (activityWebGameBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding6 = null;
        }
        activityWebGameBinding6.e.getSettings().setLoadWithOverviewMode(true);
        ActivityWebGameBinding activityWebGameBinding7 = this.binding;
        if (activityWebGameBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding7 = null;
        }
        activityWebGameBinding7.e.getSettings().setJavaScriptEnabled(true);
        ActivityWebGameBinding activityWebGameBinding8 = this.binding;
        if (activityWebGameBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding8 = null;
        }
        activityWebGameBinding8.e.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        ActivityWebGameBinding activityWebGameBinding9 = this.binding;
        if (activityWebGameBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding9 = null;
        }
        activityWebGameBinding9.e.getSettings().setSupportZoom(true);
        ActivityWebGameBinding activityWebGameBinding10 = this.binding;
        if (activityWebGameBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding10 = null;
        }
        activityWebGameBinding10.e.getSettings().setDatabaseEnabled(true);
        ActivityWebGameBinding activityWebGameBinding11 = this.binding;
        if (activityWebGameBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding11 = null;
        }
        activityWebGameBinding11.e.getSettings().setDomStorageEnabled(true);
        ActivityWebGameBinding activityWebGameBinding12 = this.binding;
        if (activityWebGameBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding12 = null;
        }
        CustomWebView customWebView = activityWebGameBinding12.e;
        ActivityWebGameBinding activityWebGameBinding13 = this.binding;
        if (activityWebGameBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding13 = null;
        }
        Map<String, OnBridgeCallback> callbacks = activityWebGameBinding13.e.getCallbacks();
        ActivityWebGameBinding activityWebGameBinding14 = this.binding;
        if (activityWebGameBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding14 = null;
        }
        customWebView.addJavascriptInterface(new MainJavascriptInterface(callbacks, activityWebGameBinding14.e), "WebViewJavascriptBridge");
        ActivityWebGameBinding activityWebGameBinding15 = this.binding;
        if (activityWebGameBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding15 = null;
        }
        activityWebGameBinding15.e.setGson(new Gson());
        ActivityWebGameBinding activityWebGameBinding16 = this.binding;
        if (activityWebGameBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWebGameBinding2 = activityWebGameBinding16;
        }
        activityWebGameBinding2.e.loadUrl(this.url);
    }
}
