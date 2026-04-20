package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;
import androidx.collection.ArrayMap;
import com.qcwireless.smart.ui.config.agentweb.AgentWeb;

/* JADX INFO: loaded from: classes4.dex */
public interface WebSecurityCheckLogic {
    void dealHoneyComb(WebView webView);

    void dealJsInterface(ArrayMap<String, Object> arrayMap, AgentWeb.SecurityType securityType);
}
