package com.qcwireless.smart.ui.config.agentweb;

/* JADX INFO: loaded from: classes4.dex */
public class MiddlewareWebClientBase extends WebViewClientDelegate {
    public MiddlewareWebClientBase b;

    public MiddlewareWebClientBase(MiddlewareWebClientBase middlewareWebClientBase) {
        super(middlewareWebClientBase);
        this.b = middlewareWebClientBase;
    }

    public final MiddlewareWebClientBase enq(MiddlewareWebClientBase middlewareWebClientBase) {
        setDelegate(middlewareWebClientBase);
        this.b = middlewareWebClientBase;
        return middlewareWebClientBase;
    }

    public final MiddlewareWebClientBase next() {
        return this.b;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate
    public final void setDelegate(android.webkit.WebViewClient webViewClient) {
        super.setDelegate(webViewClient);
    }

    public MiddlewareWebClientBase(android.webkit.WebViewClient webViewClient) {
        super(webViewClient);
    }

    public MiddlewareWebClientBase() {
        super(null);
    }
}
