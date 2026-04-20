package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultWebCreator implements WebCreator {
    public static final String p = "DefaultWebCreator";
    public Activity a;
    public ViewGroup b;
    public boolean c;
    public int d;
    public BaseIndicatorView e;
    public ViewGroup.LayoutParams f;
    public int g;
    public int h;
    public boolean i;
    public IWebLayout j;
    public BaseIndicatorSpec k;
    public WebView l;
    public FrameLayout m;
    public View n;
    public int o;

    public DefaultWebCreator(@NonNull Activity activity, @Nullable ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i, int i2, int i3, WebView webView, IWebLayout iWebLayout) {
        this.i = false;
        this.m = null;
        this.o = 1;
        this.a = activity;
        this.b = viewGroup;
        this.c = true;
        this.d = i;
        this.g = i2;
        this.f = layoutParams;
        this.h = i3;
        this.l = webView;
        this.j = iWebLayout;
    }

    private ViewGroup createLayout() {
        WebView webViewWebLayout;
        BaseIndicatorView baseIndicatorView;
        Activity activity = this.a;
        WebParentLayout webParentLayout = new WebParentLayout(activity);
        webParentLayout.setBackgroundColor(-1);
        if (this.j == null) {
            WebView webViewCreateWebView = createWebView();
            this.l = webViewCreateWebView;
            webViewWebLayout = webViewCreateWebView;
        } else {
            webViewWebLayout = webLayout();
        }
        webParentLayout.addView(webViewWebLayout, new FrameLayout.LayoutParams(-1, -1));
        webParentLayout.bindWebView(this.l);
        LogUtils.i(p, "  instanceof  AgentWebView:" + (this.l instanceof AgentWebView));
        if (this.l instanceof AgentWebView) {
            this.o = 2;
        }
        webParentLayout.addView(new ViewStub(activity), new FrameLayout.LayoutParams(-1, -1));
        boolean z = this.c;
        if (z) {
            WebIndicator webIndicator = new WebIndicator(activity);
            FrameLayout.LayoutParams layoutParams = this.h > 0 ? new FrameLayout.LayoutParams(-2, AgentWebUtils.dp2px(activity, this.h)) : webIndicator.offerLayoutParams();
            int i = this.g;
            if (i != -1) {
                webIndicator.setColor(i);
            }
            layoutParams.gravity = 48;
            this.k = webIndicator;
            webParentLayout.addView(webIndicator, layoutParams);
            webIndicator.setVisibility(8);
        } else if (!z && (baseIndicatorView = this.e) != null) {
            this.k = baseIndicatorView;
            webParentLayout.addView(baseIndicatorView, baseIndicatorView.offerLayoutParams());
            this.e.setVisibility(8);
        }
        return webParentLayout;
    }

    private WebView createWebView() {
        WebView webView = this.l;
        if (webView != null) {
            this.o = 3;
            return webView;
        }
        if (AgentWebConfig.d) {
            AgentWebView agentWebView = new AgentWebView(this.a);
            this.o = 2;
            return agentWebView;
        }
        LollipopFixedWebView lollipopFixedWebView = new LollipopFixedWebView(this.a);
        this.o = 1;
        return lollipopFixedWebView;
    }

    private View webLayout() {
        WebView webView = this.j.getWebView();
        if (webView == null) {
            webView = createWebView();
            this.j.getLayout().addView(webView, -1, -1);
            LogUtils.i(p, "add webview");
        } else {
            this.o = 3;
        }
        this.l = webView;
        return this.j.getLayout();
    }

    public FrameLayout getFrameLayout() {
        return this.m;
    }

    public View getTargetProgress() {
        return this.n;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebCreator
    public FrameLayout getWebParentLayout() {
        return this.m;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebCreator
    public WebView getWebView() {
        return this.l;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebCreator
    public int getWebViewType() {
        return this.o;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebCreator, com.qcwireless.smart.ui.config.agentweb.IWebIndicator
    public BaseIndicatorSpec offer() {
        return this.k;
    }

    public void setTargetProgress(View view) {
        this.n = view;
    }

    public void setWebView(WebView webView) {
        this.l = webView;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebCreator
    public DefaultWebCreator create() {
        if (this.i) {
            return this;
        }
        this.i = true;
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            FrameLayout frameLayout = (FrameLayout) createLayout();
            this.m = frameLayout;
            this.a.setContentView(frameLayout);
        } else if (this.d == -1) {
            FrameLayout frameLayout2 = (FrameLayout) createLayout();
            this.m = frameLayout2;
            viewGroup.addView(frameLayout2, this.f);
        } else {
            FrameLayout frameLayout3 = (FrameLayout) createLayout();
            this.m = frameLayout3;
            viewGroup.addView(frameLayout3, this.d, this.f);
        }
        return this;
    }

    public DefaultWebCreator(@NonNull Activity activity, @Nullable ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i, @Nullable WebView webView, IWebLayout iWebLayout) {
        this.g = -1;
        this.i = false;
        this.m = null;
        this.o = 1;
        this.a = activity;
        this.b = viewGroup;
        this.c = false;
        this.d = i;
        this.f = layoutParams;
        this.l = webView;
        this.j = iWebLayout;
    }

    public DefaultWebCreator(@NonNull Activity activity, @Nullable ViewGroup viewGroup, ViewGroup.LayoutParams layoutParams, int i, BaseIndicatorView baseIndicatorView, WebView webView, IWebLayout iWebLayout) {
        this.g = -1;
        this.i = false;
        this.m = null;
        this.o = 1;
        this.a = activity;
        this.b = viewGroup;
        this.c = false;
        this.d = i;
        this.f = layoutParams;
        this.e = baseIndicatorView;
        this.l = webView;
        this.j = iWebLayout;
    }
}
