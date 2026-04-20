package com.qcwireless.smart.ui.config.agentweb;

import android.view.KeyEvent;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class EventHandlerImpl implements IEventHandler {
    public WebView a;
    public EventInterceptor b;

    public EventHandlerImpl(WebView webView, EventInterceptor eventInterceptor) {
        this.a = webView;
        this.b = eventInterceptor;
    }

    public static final EventHandlerImpl getInstantce(WebView webView, EventInterceptor eventInterceptor) {
        return new EventHandlerImpl(webView, eventInterceptor);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IEventHandler
    public boolean back() {
        EventInterceptor eventInterceptor = this.b;
        if (eventInterceptor != null && eventInterceptor.event()) {
            return true;
        }
        WebView webView = this.a;
        if (webView == null || !webView.canGoBack()) {
            return false;
        }
        this.a.goBack();
        return true;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IEventHandler
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            return back();
        }
        return false;
    }
}
