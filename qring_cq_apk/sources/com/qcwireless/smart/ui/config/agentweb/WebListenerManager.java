package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.DownloadListener;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public interface WebListenerManager {
    WebListenerManager setDownloader(WebView webView, DownloadListener downloadListener);

    WebListenerManager setWebChromeClient(WebView webView, android.webkit.WebChromeClient webChromeClient);

    WebListenerManager setWebViewClient(WebView webView, android.webkit.WebViewClient webViewClient);
}
