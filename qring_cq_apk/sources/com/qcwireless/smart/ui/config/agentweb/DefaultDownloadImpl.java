package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.webkit.DownloadListener;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultDownloadImpl implements DownloadListener {
    public static final String f = "DefaultDownloadImpl";
    public static Handler g = new Handler(Looper.getMainLooper());
    public Context a;
    public WeakReference b;
    public PermissionInterceptor c;
    public WeakReference d;
    public boolean e;

    public DefaultDownloadImpl(Activity activity, WebView webView, PermissionInterceptor permissionInterceptor) {
        this.b = null;
        this.c = null;
        this.a = activity.getApplicationContext();
        this.b = new WeakReference(activity);
        this.c = permissionInterceptor;
        this.d = new WeakReference(AgentWebUtils.getAgentWebUIControllerByWebView(webView));
        try {
            this.e = true;
        } catch (Throwable th) {
            LogUtils.e(f, "implementation 'com.download.library:Downloader:x.x.x'");
            if (LogUtils.isDebug()) {
                th.printStackTrace();
            }
            this.e = false;
        }
    }

    public static DefaultDownloadImpl create(@NonNull Activity activity, @NonNull WebView webView, @Nullable PermissionInterceptor permissionInterceptor) {
        return new DefaultDownloadImpl(activity, webView, permissionInterceptor);
    }

    public Handler.Callback createCallback(final String str) {
        return new Handler.Callback() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultDownloadImpl.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                DefaultDownloadImpl.this.forceDownload(str);
                return true;
            }
        };
    }

    public void forceDownload(String str) {
        performDownload(str);
    }

    public boolean isForceRequest(String str) {
        return false;
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(final String str, final String str2, final String str3, final String str4, final long j) {
        if (this.e) {
            g.post(new Runnable() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultDownloadImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    DefaultDownloadImpl.this.onDownloadStartInternal(str, str2, str3, str4, j);
                }
            });
            return;
        }
        LogUtils.e(f, "unable start download " + str + "; implementation 'com.download.library:Downloader:x.x.x'");
    }

    public void onDownloadStartInternal(String str, String str2, String str3, String str4, long j) {
        if (this.b.get() == null || ((Activity) this.b.get()).isFinishing()) {
            return;
        }
        PermissionInterceptor permissionInterceptor = this.c;
        if (permissionInterceptor == null || !permissionInterceptor.intercept(str, new String[0], "download")) {
            preDownload(str);
        }
    }

    public void performDownload(String str) {
    }

    public void preDownload(String str) {
        if (isForceRequest(str) || AgentWebUtils.checkNetworkType(this.a) <= 1) {
            performDownload(str);
        } else {
            showDialog(str);
        }
    }

    public void showDialog(String str) {
        AbsAgentWebUIController absAgentWebUIController;
        Activity activity = (Activity) this.b.get();
        if (activity == null || activity.isFinishing() || (absAgentWebUIController = (AbsAgentWebUIController) this.d.get()) == null) {
            return;
        }
        absAgentWebUIController.onForceDownloadAlert(str, createCallback(str));
    }
}
