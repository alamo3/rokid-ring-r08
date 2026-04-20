package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.WebView;
import com.qcwireless.smart.ui.config.agentweb.AgentWeb;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class JsInterfaceHolderImpl extends JsBaseInterfaceHolder {
    public static final String f = "JsInterfaceHolderImpl";
    public WebCreator c;
    public AgentWeb.SecurityType d;
    public WebView e;

    public JsInterfaceHolderImpl(WebCreator webCreator, AgentWeb.SecurityType securityType) {
        super(webCreator, securityType);
        this.c = webCreator;
        this.e = webCreator.getWebView();
        this.d = securityType;
    }

    private JsInterfaceHolder addJavaObjectDirect(String str, Object obj) {
        LogUtils.i(f, "k:" + str + "  v:" + obj);
        this.e.addJavascriptInterface(obj, str);
        return this;
    }

    public static JsInterfaceHolderImpl getJsInterfaceHolder(WebCreator webCreator, AgentWeb.SecurityType securityType) {
        return new JsInterfaceHolderImpl(webCreator, securityType);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsBaseInterfaceHolder, com.qcwireless.smart.ui.config.agentweb.JsInterfaceHolder
    public JsInterfaceHolder addJavaObject(String str, Object obj) {
        if (!checkSecurity()) {
            return this;
        }
        if (!checkObject(obj)) {
            throw new JsInterfaceObjectException("this object has not offer method javascript to call , please check addJavascriptInterface annotation was be added");
        }
        addJavaObjectDirect(str, obj);
        return this;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsBaseInterfaceHolder, com.qcwireless.smart.ui.config.agentweb.JsInterfaceHolder
    public JsInterfaceHolder addJavaObjects(Map<String, Object> map) {
        if (!checkSecurity()) {
            LogUtils.e(f, "The injected object is not safe, give up injection");
            return this;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (!checkObject(value)) {
                throw new JsInterfaceObjectException("This object has not offer method javascript to call ,please check addJavascriptInterface annotation was be added");
            }
            addJavaObjectDirect(entry.getKey(), value);
        }
        return this;
    }
}
