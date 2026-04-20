package com.qcwireless.smart.ui.config.agentweb;

/* JADX INFO: loaded from: classes4.dex */
public class MiddlewareWebChromeBase extends WebChromeClientDelegate {
    public MiddlewareWebChromeBase b;

    public MiddlewareWebChromeBase(android.webkit.WebChromeClient webChromeClient) {
        super(webChromeClient);
    }

    public final MiddlewareWebChromeBase enq(MiddlewareWebChromeBase middlewareWebChromeBase) {
        setDelegate(middlewareWebChromeBase);
        this.b = middlewareWebChromeBase;
        return middlewareWebChromeBase;
    }

    public final MiddlewareWebChromeBase next() {
        return this.b;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate
    public final void setDelegate(android.webkit.WebChromeClient webChromeClient) {
        super.setDelegate(webChromeClient);
    }

    public MiddlewareWebChromeBase() {
        super(null);
    }
}
