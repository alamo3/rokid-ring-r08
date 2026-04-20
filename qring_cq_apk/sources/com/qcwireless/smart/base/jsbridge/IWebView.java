package com.qcwireless.smart.base.jsbridge;

import android.content.Context;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public interface IWebView {
    Context getContext();

    WebView getWebView();

    void loadUrl(String str);
}
