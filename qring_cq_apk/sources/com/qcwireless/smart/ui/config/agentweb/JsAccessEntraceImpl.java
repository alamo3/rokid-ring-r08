package com.qcwireless.smart.ui.config.agentweb;

import android.os.Handler;
import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class JsAccessEntraceImpl extends BaseJsAccessEntrace {
    public WebView b;
    public Handler c;

    private JsAccessEntraceImpl(WebView webView) {
        super(webView);
        this.c = new Handler(Looper.getMainLooper());
        this.b = webView;
    }

    public static JsAccessEntraceImpl getInstance(WebView webView) {
        return new JsAccessEntraceImpl(webView);
    }

    private void safeCallJs(final String str, final ValueCallback valueCallback) {
        this.c.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.JsAccessEntraceImpl.1
            @Override // java.lang.Runnable
            public void run() {
                JsAccessEntraceImpl.this.callJs(str, valueCallback);
            }
        });
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.BaseJsAccessEntrace, com.qcwireless.smart.ui.config.agentweb.JsAccessEntrace
    public void callJs(String str, ValueCallback<String> valueCallback) {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            safeCallJs(str, valueCallback);
        } else {
            super.callJs(str, valueCallback);
        }
    }
}
