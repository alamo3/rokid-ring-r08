package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.webkit.DownloadListener;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public class AgentWebSettingsImpl extends AbsAgentWebSettings {
    public AgentWeb d;

    private Activity getActivityByContext(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.AbsAgentWebSettings
    public void bindAgentWebSupport(AgentWeb agentWeb) {
        this.d = agentWeb;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.AbsAgentWebSettings, com.qcwireless.smart.ui.config.agentweb.WebListenerManager
    public WebListenerManager setDownloader(WebView webView, DownloadListener downloadListener) {
        if (downloadListener == null) {
            downloadListener = DefaultDownloadImpl.create(this.d.getActivity(), webView, this.d.getPermissionInterceptor());
        }
        return super.setDownloader(webView, downloadListener);
    }
}
