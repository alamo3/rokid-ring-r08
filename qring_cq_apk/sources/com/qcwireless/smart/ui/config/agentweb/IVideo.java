package com.qcwireless.smart.ui.config.agentweb;

import android.view.View;
import android.webkit.WebChromeClient;

/* JADX INFO: loaded from: classes4.dex */
public interface IVideo {
    boolean isVideoState();

    void onHideCustomView();

    void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback);
}
