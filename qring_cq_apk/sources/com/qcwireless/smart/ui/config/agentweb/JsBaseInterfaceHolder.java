package com.qcwireless.smart.ui.config.agentweb;

import android.webkit.JavascriptInterface;
import com.qcwireless.smart.ui.config.agentweb.AgentWeb;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class JsBaseInterfaceHolder implements JsInterfaceHolder {
    public AgentWeb.SecurityType a;
    public WebCreator b;

    public JsBaseInterfaceHolder(WebCreator webCreator, AgentWeb.SecurityType securityType) {
        this.a = securityType;
        this.b = webCreator;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.JsInterfaceHolder
    public abstract /* synthetic */ JsInterfaceHolder addJavaObject(String str, Object obj);

    @Override // com.qcwireless.smart.ui.config.agentweb.JsInterfaceHolder
    public abstract /* synthetic */ JsInterfaceHolder addJavaObjects(Map map);

    @Override // com.qcwireless.smart.ui.config.agentweb.JsInterfaceHolder
    public boolean checkObject(Object obj) {
        if (this.b.getWebViewType() == 2) {
            return true;
        }
        boolean z = false;
        for (Method method : obj.getClass().getMethods()) {
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (annotations[i] instanceof JavascriptInterface) {
                    z = true;
                    break;
                }
                i++;
            }
            if (z) {
                break;
            }
        }
        return z;
    }

    public boolean checkSecurity() {
        if (this.a != AgentWeb.SecurityType.STRICT_CHECK) {
            return true;
        }
        this.b.getWebViewType();
        return true;
    }
}
