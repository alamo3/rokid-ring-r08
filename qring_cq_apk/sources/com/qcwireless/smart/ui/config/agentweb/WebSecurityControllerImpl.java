package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;
import androidx.collection.ArrayMap;
import com.qcwireless.smart.ui.config.agentweb.AgentWeb;

/* JADX INFO: loaded from: classes4.dex */
public class WebSecurityControllerImpl implements WebSecurityController<WebSecurityCheckLogic> {
    public WebView a;
    public ArrayMap b;
    public AgentWeb.SecurityType c;

    public WebSecurityControllerImpl(WebView webView, ArrayMap<String, Object> arrayMap, AgentWeb.SecurityType securityType) {
        this.a = webView;
        this.b = arrayMap;
        this.c = securityType;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebSecurityController
    public void check(WebSecurityCheckLogic webSecurityCheckLogic) {
        webSecurityCheckLogic.dealHoneyComb(this.a);
        ArrayMap arrayMap = this.b;
        if (arrayMap == null || this.c != AgentWeb.SecurityType.STRICT_CHECK || arrayMap.isEmpty()) {
            return;
        }
        webSecurityCheckLogic.dealJsInterface(this.b, this.c);
    }
}
