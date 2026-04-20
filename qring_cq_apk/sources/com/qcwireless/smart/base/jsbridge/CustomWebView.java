package com.qcwireless.smart.base.jsbridge;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.gson.Gson;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class CustomWebView extends WebView implements WebViewJavascriptBridge, IWebView {
    public BridgeHelper a;
    public Gson b;

    public CustomWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    private void init() {
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setJavaScriptEnabled(true);
        WebView.setWebContentsDebuggingEnabled(true);
        this.a = new BridgeHelper(this);
        setWebViewClient(new WebViewClient() { // from class: com.qcwireless.smart.base.jsbridge.CustomWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) throws Throwable {
                CustomWebView.this.a.onPageFinished();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return CustomWebView.this.a.shouldOverrideUrlLoading(str);
            }
        });
    }

    public void callHandler(String str, String str2, OnBridgeCallback onBridgeCallback) {
        this.a.callHandler(str, str2, onBridgeCallback);
    }

    public Map<String, OnBridgeCallback> getCallbacks() {
        return this.a.getCallbacks();
    }

    @Override // com.qcwireless.smart.base.jsbridge.IWebView
    public WebView getWebView() {
        return this;
    }

    public void registerHandler(String str, BridgeHandler bridgeHandler) {
        this.a.registerHandler(str, bridgeHandler);
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void responseFromWeb(String str, String str2) {
        this.a.responseFromWeb(str, str2);
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str) {
        sendToWeb(str, (OnBridgeCallback) null);
    }

    public void setDefaultHandler(BridgeHandler bridgeHandler) {
        this.a.setDefaultHandler(bridgeHandler);
    }

    public void setGson(Gson gson) {
        this.b = gson;
    }

    public void unregisterHandler(String str) {
        this.a.unregisterHandler(str);
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str, OnBridgeCallback onBridgeCallback) {
        this.a.sendToWeb(str, onBridgeCallback);
    }

    public CustomWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str, Object... objArr) {
        this.a.sendToWeb(str, objArr);
    }

    public CustomWebView(Context context) {
        super(context);
        init();
    }
}
