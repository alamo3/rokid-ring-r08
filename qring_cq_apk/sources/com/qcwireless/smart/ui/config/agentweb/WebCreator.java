package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public interface WebCreator extends IWebIndicator {
    WebCreator create();

    FrameLayout getWebParentLayout();

    WebView getWebView();

    int getWebViewType();

    @Override // com.qcwireless.smart.ui.config.agentweb.IWebIndicator
    /* synthetic */ BaseIndicatorSpec offer();
}
