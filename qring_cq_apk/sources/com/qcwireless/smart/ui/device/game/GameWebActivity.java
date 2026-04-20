package com.qcwireless.smart.ui.device.game;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.load.Key;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.gson.Gson;
import com.oudmon.ble.base.communication.CommandHandle;
import com.oudmon.ble.base.communication.req.TouchControlReq;
import com.qcwireless.smart.R;
import com.qcwireless.smart.base.event.MessageEvent;
import com.qcwireless.smart.base.event.RingGameDataEvent;
import com.qcwireless.smart.base.event.StartGameHintEvent;
import com.qcwireless.smart.base.jsbridge.CustomWebView;
import com.qcwireless.smart.base.jsbridge.OnBridgeCallback;
import com.qcwireless.smart.base.view.GlobalKt;
import com.qcwireless.smart.databinding.ActivityWebGameBinding;
import com.qcwireless.smart.ui.base.BaseActivity;
import com.qcwireless.smart.ui.device.game.GameWebActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0016\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lcom/qcwireless/smart/ui/device/game/GameWebActivity;", "Lcom/qcwireless/smart/ui/base/BaseActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "setupViews", "Lcom/qcwireless/smart/base/event/MessageEvent;", "messageEvent", "onMessageEvent", "(Lcom/qcwireless/smart/base/event/MessageEvent;)V", "onDestroy", "Lcom/qcwireless/smart/databinding/ActivityWebGameBinding;", "a", "Lcom/qcwireless/smart/databinding/ActivityWebGameBinding;", "binding", "", "b", "Ljava/lang/String;", ImagesContract.URL, "", "c", "I", "appType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GameWebActivity extends BaseActivity {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ActivityWebGameBinding binding;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String url = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int appType;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$0(GameWebActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityWebGameBinding activityWebGameBinding = this$0.binding;
        if (activityWebGameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding = null;
        }
        activityWebGameBinding.e.evaluateJavascript("handleTap(100, 150);", new ValueCallback<String>() { // from class: com.qcwireless.smart.ui.device.game.GameWebActivity$setupViews$2$1
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(@Nullable String value) {
                Log.d("MyApp", "JavaScript executed successfully.");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupViews$lambda$1(GameWebActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String string = this$0.getString(R.string.qc_muslim_89);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        GlobalKt.showToast$default(string, 0, 1, null);
    }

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

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        CommandHandle.getInstance().executeReqCmdNoCallback(TouchControlReq.getWriteInstance(this.appType, false, 1, 0));
    }

    @Override // com.qcwireless.smart.ui.base.BaseThemeActivity
    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(@NotNull MessageEvent messageEvent) {
        Intrinsics.checkNotNullParameter(messageEvent, "messageEvent");
        super.onMessageEvent(messageEvent);
        ActivityWebGameBinding activityWebGameBinding = null;
        if (messageEvent instanceof RingGameDataEvent) {
            ActivityWebGameBinding activityWebGameBinding2 = this.binding;
            if (activityWebGameBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWebGameBinding = activityWebGameBinding2;
            }
            activityWebGameBinding.b.performClick();
            return;
        }
        if (messageEvent instanceof StartGameHintEvent) {
            String string = getString(R.string.qc_muslim_89);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GlobalKt.showToast$default(string, 0, 1, null);
        }
    }

    @Override // com.qcwireless.smart.ui.base.BaseActivity
    public void setupViews() {
        super.setupViews();
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.getString("gameIndex");
        }
        Bundle extras2 = getIntent().getExtras();
        ActivityWebGameBinding activityWebGameBinding = null;
        Integer numValueOf = extras2 != null ? Integer.valueOf(extras2.getInt("appType")) : null;
        Intrinsics.checkNotNull(numValueOf);
        this.appType = numValueOf.intValue();
        Bundle extras3 = getIntent().getExtras();
        this.url = String.valueOf(extras3 != null ? extras3.getString("gameUrl") : null);
        ActivityWebGameBinding activityWebGameBinding2 = this.binding;
        if (activityWebGameBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding2 = null;
        }
        activityWebGameBinding2.e.getSettings().setDefaultTextEncodingName(Key.STRING_CHARSET_NAME);
        ActivityWebGameBinding activityWebGameBinding3 = this.binding;
        if (activityWebGameBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding3 = null;
        }
        activityWebGameBinding3.e.setWebViewClient(new WebViewClient() { // from class: com.qcwireless.smart.ui.device.game.GameWebActivity.setupViews.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(@Nullable WebView view, @Nullable String url) {
                super.onPageFinished(view, url);
                GameWebActivity.this.dismissLoadingDialog();
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(@Nullable WebView view, @Nullable String url, @Nullable Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                GameWebActivity.this.showLoadingDialog();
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
        ActivityWebGameBinding activityWebGameBinding4 = this.binding;
        if (activityWebGameBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding4 = null;
        }
        activityWebGameBinding4.e.getSettings().setUseWideViewPort(true);
        ActivityWebGameBinding activityWebGameBinding5 = this.binding;
        if (activityWebGameBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding5 = null;
        }
        activityWebGameBinding5.e.getSettings().setLoadWithOverviewMode(true);
        ActivityWebGameBinding activityWebGameBinding6 = this.binding;
        if (activityWebGameBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding6 = null;
        }
        activityWebGameBinding6.e.getSettings().setJavaScriptEnabled(true);
        ActivityWebGameBinding activityWebGameBinding7 = this.binding;
        if (activityWebGameBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding7 = null;
        }
        activityWebGameBinding7.e.getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        ActivityWebGameBinding activityWebGameBinding8 = this.binding;
        if (activityWebGameBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding8 = null;
        }
        activityWebGameBinding8.e.getSettings().setSupportZoom(true);
        ActivityWebGameBinding activityWebGameBinding9 = this.binding;
        if (activityWebGameBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding9 = null;
        }
        activityWebGameBinding9.e.getSettings().setDatabaseEnabled(true);
        ActivityWebGameBinding activityWebGameBinding10 = this.binding;
        if (activityWebGameBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding10 = null;
        }
        activityWebGameBinding10.e.getSettings().setDomStorageEnabled(true);
        ActivityWebGameBinding activityWebGameBinding11 = this.binding;
        if (activityWebGameBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding11 = null;
        }
        CustomWebView customWebView = activityWebGameBinding11.e;
        ActivityWebGameBinding activityWebGameBinding12 = this.binding;
        if (activityWebGameBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding12 = null;
        }
        Map<String, OnBridgeCallback> callbacks = activityWebGameBinding12.e.getCallbacks();
        ActivityWebGameBinding activityWebGameBinding13 = this.binding;
        if (activityWebGameBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding13 = null;
        }
        customWebView.addJavascriptInterface(new MainJavascriptInterface(callbacks, activityWebGameBinding13.e), "WebViewJavascriptBridge");
        ActivityWebGameBinding activityWebGameBinding14 = this.binding;
        if (activityWebGameBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding14 = null;
        }
        activityWebGameBinding14.e.setGson(new Gson());
        ActivityWebGameBinding activityWebGameBinding15 = this.binding;
        if (activityWebGameBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding15 = null;
        }
        activityWebGameBinding15.e.loadUrl(this.url);
        ActivityWebGameBinding activityWebGameBinding16 = this.binding;
        if (activityWebGameBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWebGameBinding16 = null;
        }
        activityWebGameBinding16.b.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q5.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameWebActivity.setupViews$lambda$0(this.a, view);
            }
        });
        ActivityWebGameBinding activityWebGameBinding17 = this.binding;
        if (activityWebGameBinding17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWebGameBinding = activityWebGameBinding17;
        }
        activityWebGameBinding.c.setOnClickListener(new View.OnClickListener() { // from class: com.realsil.sdk.bbpro.q5.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GameWebActivity.setupViews$lambda$1(this.a, view);
            }
        });
    }
}
