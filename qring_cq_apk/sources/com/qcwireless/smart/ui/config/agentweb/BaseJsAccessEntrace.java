package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.ValueCallback;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseJsAccessEntrace implements JsAccessEntrace {
    public WebView a;

    public BaseJsAccessEntrace(WebView webView) {
        this.a = webView;
    }

    private String concat(String... strArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (AgentWebUtils.isJson(str)) {
                sb.append(str);
            } else {
                sb.append("\"");
                sb.append(str);
                sb.append("\"");
            }
            if (i != strArr.length - 1) {
                sb.append(" , ");
            }
        }
        return sb.toString();
    }

    private void evaluateJs(String str, final ValueCallback<String> valueCallback) {
        this.a.evaluateJavascript(str, new ValueCallback<String>() { // from class: com.qcwireless.smart.ui.config.agentweb.BaseJsAccessEntrace.1
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str2) {
                ValueCallback valueCallback2 = valueCallback;
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(str2);
                }
            }
        });
    }

    private void loadJs(String str) {
        this.a.loadUrl(str);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsAccessEntrace
    public void callJs(String str, ValueCallback<String> valueCallback) {
        evaluateJs(str, valueCallback);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsAccessEntrace, com.qcwireless.smart.ui.config.agentweb.QuickCallJs
    public void quickCallJs(String str, ValueCallback<String> valueCallback, String... strArr) {
        StringBuilder sb = new StringBuilder();
        sb.append("javascript:" + str);
        if (strArr == null || strArr.length == 0) {
            sb.append("()");
        } else {
            sb.append("(");
            sb.append(concat(strArr));
            sb.append(")");
        }
        callJs(sb.toString(), valueCallback);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsAccessEntrace
    public void callJs(String str) {
        callJs(str, null);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsAccessEntrace, com.qcwireless.smart.ui.config.agentweb.QuickCallJs
    public void quickCallJs(String str, String... strArr) {
        quickCallJs(str, null, strArr);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsAccessEntrace, com.qcwireless.smart.ui.config.agentweb.QuickCallJs
    public void quickCallJs(String str) {
        quickCallJs(str, null);
    }
}
