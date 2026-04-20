package com.qcwireless.smart.ui.config.agentweb;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class UrlLoaderImpl implements IUrlLoader {
    public static final String d = "UrlLoaderImpl";
    public Handler a;
    public WebView b;
    public HttpHeaders c;

    public UrlLoaderImpl(WebView webView, HttpHeaders httpHeaders) {
        this.a = null;
        this.b = webView;
        this.c = httpHeaders;
        if (httpHeaders == null) {
            this.c = HttpHeaders.create();
        }
        this.a = new Handler(Looper.getMainLooper());
    }

    private void safeLoadUrl(final String str) {
        this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.1
            @Override // java.lang.Runnable
            public void run() {
                UrlLoaderImpl.this.loadUrl(str);
            }
        });
    }

    private void safeReload() {
        this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.2
            @Override // java.lang.Runnable
            public void run() {
                UrlLoaderImpl.this.reload();
            }
        });
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public HttpHeaders getHttpHeaders() {
        HttpHeaders httpHeaders = this.c;
        if (httpHeaders != null) {
            return httpHeaders;
        }
        HttpHeaders httpHeadersCreate = HttpHeaders.create();
        this.c = httpHeadersCreate;
        return httpHeadersCreate;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void loadData(final String str, final String str2, final String str3) {
        if (AgentWebUtils.isUIThread()) {
            this.b.loadData(str, str2, str3);
        } else {
            this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.5
                @Override // java.lang.Runnable
                public void run() {
                    UrlLoaderImpl.this.loadData(str, str2, str3);
                }
            });
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void loadDataWithBaseURL(final String str, final String str2, final String str3, final String str4, final String str5) {
        if (AgentWebUtils.isUIThread()) {
            this.b.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    UrlLoaderImpl.this.loadDataWithBaseURL(str, str2, str3, str4, str5);
                }
            });
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void loadUrl(String str) {
        loadUrl(str, this.c.getHeaders(str));
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void postUrl(final String str, final byte[] bArr) {
        if (AgentWebUtils.isUIThread()) {
            this.b.postUrl(str, bArr);
        } else {
            this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.8
                @Override // java.lang.Runnable
                public void run() {
                    UrlLoaderImpl.this.postUrl(str, bArr);
                }
            });
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void reload() {
        if (AgentWebUtils.isUIThread()) {
            this.b.reload();
        } else {
            this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    UrlLoaderImpl.this.reload();
                }
            });
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void stopLoading() {
        if (AgentWebUtils.isUIThread()) {
            this.b.stopLoading();
        } else {
            this.a.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.6
                @Override // java.lang.Runnable
                public void run() {
                    UrlLoaderImpl.this.stopLoading();
                }
            });
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.IUrlLoader
    public void loadUrl(final String str, final Map<String, String> map) {
        if (!AgentWebUtils.isUIThread()) {
            AgentWebUtils.runInUiThread(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.UrlLoaderImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    UrlLoaderImpl.this.loadUrl(str, map);
                }
            });
            return;
        }
        LogUtils.i(d, "loadUrl:" + str + " headers:" + map);
        if (map == null || map.isEmpty()) {
            this.b.loadUrl(str);
        } else {
            this.b.loadUrl(str, map);
        }
    }
}
