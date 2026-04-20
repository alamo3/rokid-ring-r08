package com.qcwireless.smart.ui.config.agentweb;

import android.annotation.TargetApi;
import android.webkit.WebView;
import androidx.collection.ArrayMap;
import com.qcwireless.smart.ui.config.agentweb.AgentWeb;

/* JADX INFO: loaded from: classes4.dex */
public class WebSecurityLogicImpl implements WebSecurityCheckLogic {
    public String a = getClass().getSimpleName();
    public int b;

    public WebSecurityLogicImpl(int i) {
        this.b = i;
    }

    public static WebSecurityLogicImpl getInstance(int i) {
        return new WebSecurityLogicImpl(i);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebSecurityCheckLogic
    @TargetApi(11)
    public void dealHoneyComb(WebView webView) {
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebSecurityCheckLogic
    public void dealJsInterface(ArrayMap<String, Object> arrayMap, AgentWeb.SecurityType securityType) {
        AgentWeb.SecurityType securityType2 = AgentWeb.SecurityType.DEFAULT_CHECK;
    }
}
