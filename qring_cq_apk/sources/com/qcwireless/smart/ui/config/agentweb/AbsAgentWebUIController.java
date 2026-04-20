package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.app.Dialog;
import android.net.http.SslError;
import android.os.Handler;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.snackbar.Snackbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbsAgentWebUIController {
    public static boolean f = false;
    public Activity a;
    public WebParentLayout b;
    public AbsAgentWebUIController d;
    public volatile boolean c = false;
    public String e = getClass().getSimpleName();

    static {
        try {
            int[] iArr = Snackbar.A;
            int i = BottomSheetDialog.n;
            f = true;
        } catch (Throwable th) {
            f = false;
            if (LogUtils.isDebug()) {
                th.printStackTrace();
            }
        }
    }

    public abstract void bindSupportWebParent(WebParentLayout webParentLayout, Activity activity);

    public final synchronized void bindWebParent(WebParentLayout webParentLayout, Activity activity) {
        if (!this.c) {
            this.c = true;
            this.b = webParentLayout;
            this.a = activity;
            bindSupportWebParent(webParentLayout, activity);
        }
    }

    public AbsAgentWebUIController create() {
        return f ? new DefaultDesignUIController() : new DefaultUIController();
    }

    public AbsAgentWebUIController getDelegate() {
        AbsAgentWebUIController absAgentWebUIController = this.d;
        if (absAgentWebUIController != null) {
            return absAgentWebUIController;
        }
        AbsAgentWebUIController absAgentWebUIControllerCreate = create();
        this.d = absAgentWebUIControllerCreate;
        return absAgentWebUIControllerCreate;
    }

    public abstract void onCancelLoading();

    public abstract void onForceDownloadAlert(String str, Handler.Callback callback);

    public abstract void onJsAlert(WebView webView, String str, String str2);

    public abstract void onJsConfirm(WebView webView, String str, String str2, JsResult jsResult);

    public abstract void onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult);

    public abstract void onLoading(String str);

    public abstract void onMainFrameError(WebView webView, int i, String str, String str2);

    public abstract void onOpenPagePrompt(WebView webView, String str, Handler.Callback callback);

    public abstract void onPermissionRequest(PermissionRequest permissionRequest);

    public abstract void onPermissionsDeny(String[] strArr, String str, String str2);

    public abstract void onSelectItemsPrompt(WebView webView, String str, String[] strArr, Handler.Callback callback);

    public abstract void onShowMainFrame();

    public abstract void onShowMessage(String str, String str2);

    public abstract void onShowSslCertificateErrorDialog(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError);

    public void toDismissDialog(Dialog dialog) {
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        dialog.dismiss();
    }

    public void toShowDialog(Dialog dialog) {
        if (dialog == null || dialog.isShowing()) {
            return;
        }
        dialog.show();
    }
}
