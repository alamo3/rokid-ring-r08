package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebSettings;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public interface IAgentWebSettings<T extends WebSettings> {
    T getWebSettings();

    IAgentWebSettings toSetting(WebView webView);
}
