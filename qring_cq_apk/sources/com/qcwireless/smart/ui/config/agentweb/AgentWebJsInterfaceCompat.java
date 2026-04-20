package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.os.Handler;
import android.os.Message;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class AgentWebJsInterfaceCompat {
    public WeakReference a;
    public WeakReference b;
    public String c = getClass().getSimpleName();

    public AgentWebJsInterfaceCompat(AgentWeb agentWeb, Activity activity) {
        this.a = null;
        this.b = null;
        this.a = new WeakReference(agentWeb);
        this.b = new WeakReference(activity);
    }

    @JavascriptInterface
    public void uploadFile() {
        uploadFile("*/*");
    }

    @JavascriptInterface
    public void uploadFile(String str) {
        LogUtils.i(this.c, str + "  " + this.b.get() + "  " + this.a.get());
        if (this.b.get() == null || this.a.get() == null) {
            return;
        }
        AgentWebUtils.showFileChooserCompat((Activity) this.b.get(), ((AgentWeb) this.a.get()).getWebCreator().getWebView(), null, null, ((AgentWeb) this.a.get()).getPermissionInterceptor(), null, str, new Handler.Callback() { // from class: com.qcwireless.smart.ui.config.agentweb.AgentWebJsInterfaceCompat.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (AgentWebJsInterfaceCompat.this.a.get() == null) {
                    return true;
                }
                JsAccessEntrace jsAccessEntrace = ((AgentWeb) AgentWebJsInterfaceCompat.this.a.get()).getJsAccessEntrace();
                Object obj = message.obj;
                jsAccessEntrace.quickCallJs("uploadFileResult", obj instanceof String ? (String) obj : null);
                return true;
            }
        });
    }
}
