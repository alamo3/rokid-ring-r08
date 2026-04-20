package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultWebLifeCycleImpl implements WebLifeCycle {
    public WebView a;

    public DefaultWebLifeCycleImpl(WebView webView) {
        this.a = webView;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebLifeCycle
    public void onDestroy() {
        WebView webView = this.a;
        if (webView != null) {
            webView.resumeTimers();
        }
        AgentWebUtils.clearWebView(this.a);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebLifeCycle
    public void onPause() {
        WebView webView = this.a;
        if (webView != null) {
            webView.onPause();
            this.a.pauseTimers();
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebLifeCycle
    public void onResume() {
        WebView webView = this.a;
        if (webView != null) {
            webView.onResume();
            this.a.resumeTimers();
        }
    }
}
