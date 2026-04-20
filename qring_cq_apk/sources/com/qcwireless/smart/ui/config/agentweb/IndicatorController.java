package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public interface IndicatorController {
    void finish();

    BaseIndicatorSpec offerIndicator();

    void progress(WebView webView, int i);

    void setProgress(int i);

    void showIndicator();
}
