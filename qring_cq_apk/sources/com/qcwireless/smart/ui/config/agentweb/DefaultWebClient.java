package com.qcwireless.smart.ui.config.agentweb;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultWebClient extends MiddlewareWebClientBase {
    public static final boolean o;
    public static final String p = "DefaultWebClient";
    public WeakReference c;
    public android.webkit.WebViewClient d;
    public boolean e;
    public int f;
    public boolean g;
    public WeakReference h;
    public WebView i;
    public Handler.Callback j;
    public Method k;
    public Object l;
    public Set m;
    public Set n;

    public static class Builder {
        public Activity a;
        public android.webkit.WebViewClient b;
        public boolean c;
        public PermissionInterceptor d;
        public WebView e;
        public boolean f = true;
        public int g;

        public DefaultWebClient build() {
            return new DefaultWebClient(this);
        }

        public Builder setActivity(Activity activity) {
            this.a = activity;
            return this;
        }

        public Builder setClient(android.webkit.WebViewClient webViewClient) {
            this.b = webViewClient;
            return this;
        }

        public Builder setInterceptUnkownUrl(boolean z) {
            this.f = z;
            return this;
        }

        public Builder setPermissionInterceptor(PermissionInterceptor permissionInterceptor) {
            this.d = permissionInterceptor;
            return this;
        }

        public Builder setUrlHandleWays(int i) {
            this.g = i;
            return this;
        }

        public Builder setWebClientHelper(boolean z) {
            this.c = z;
            return this;
        }

        public Builder setWebView(WebView webView) {
            this.e = webView;
            return this;
        }
    }

    public enum OpenOtherPageWays {
        DERECT(1001),
        ASK(250),
        DISALLOW(62);

        int code;

        OpenOtherPageWays(int i) {
            this.code = i;
        }
    }

    static {
        boolean z;
        try {
            Class.forName("com.alipay.sdk.app.PayTask");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        o = z;
        LogUtils.i(p, "HAS_ALIPAY_LIB:" + z);
    }

    public DefaultWebClient(Builder builder) {
        super(builder.b);
        this.c = null;
        this.e = true;
        this.f = 250;
        this.g = true;
        this.h = null;
        this.j = null;
        this.k = null;
        this.m = new HashSet();
        this.n = new HashSet();
        this.i = builder.e;
        this.d = builder.b;
        this.c = new WeakReference(builder.a);
        this.e = builder.c;
        this.h = new WeakReference(AgentWebUtils.getAgentWebUIControllerByWebView(builder.e));
        this.g = builder.f;
        if (builder.g <= 0) {
            this.f = 250;
        } else {
            this.f = builder.g;
        }
    }

    public static Builder createBuilder() {
        return new Builder();
    }

    private boolean deepLink(String str) {
        ResolveInfo resolveInfoLookupResolveInfo;
        int i = this.f;
        if (i != 250) {
            if (i != 1001) {
                return false;
            }
            lookup(str);
            return true;
        }
        Activity activity = (Activity) this.c.get();
        if (activity == null || (resolveInfoLookupResolveInfo = lookupResolveInfo(str)) == null) {
            return false;
        }
        ActivityInfo activityInfo = resolveInfoLookupResolveInfo.activityInfo;
        LogUtils.e(p, "resolve package:" + resolveInfoLookupResolveInfo.activityInfo.packageName + " app package:" + activity.getPackageName());
        if (activityInfo != null && !TextUtils.isEmpty(activityInfo.packageName) && activityInfo.packageName.equals(activity.getPackageName())) {
            return lookup(str);
        }
        if (this.h.get() != null) {
            AbsAgentWebUIController absAgentWebUIController = (AbsAgentWebUIController) this.h.get();
            WebView webView = this.i;
            absAgentWebUIController.onOpenPagePrompt(webView, webView.getUrl(), getCallback(str));
        }
        return true;
    }

    private Handler.Callback getCallback(final String str) {
        Handler.Callback callback = this.j;
        if (callback != null) {
            return callback;
        }
        Handler.Callback callback2 = new Handler.Callback() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultWebClient.1
            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what != 1) {
                    return true;
                }
                DefaultWebClient.this.lookup(str);
                return true;
            }
        };
        this.j = callback2;
        return callback2;
    }

    private boolean handleCommonLink(String str) {
        if (!str.startsWith("tel:") && !str.startsWith("sms:") && !str.startsWith("mailto:") && !str.startsWith("geo:0,0?q=")) {
            return false;
        }
        try {
            Activity activity = (Activity) this.c.get();
            if (activity == null) {
                return false;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException e) {
            if (!AgentWebConfig.c) {
                return true;
            }
            e.printStackTrace();
            return true;
        }
    }

    private void handleIntentUrl(String str) {
        try {
            if (!TextUtils.isEmpty(str) && str.startsWith("intent://")) {
                lookup(str);
            }
        } catch (Throwable th) {
            if (LogUtils.isDebug()) {
                th.printStackTrace();
            }
        }
    }

    private boolean isAlipay(WebView webView, String str) {
        try {
            Activity activity = (Activity) this.c.get();
            if (activity != null && this.l == null) {
                this.l = Class.forName("com.alipay.sdk.app.PayTask").getConstructor(Activity.class).newInstance(activity);
            }
        } catch (Throwable unused) {
            String str2 = AgentWebConfig.a;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lookup(String str) {
        try {
            Activity activity = (Activity) this.c.get();
            if (activity == null) {
                return true;
            }
            PackageManager packageManager = activity.getPackageManager();
            Intent uri = Intent.parseUri(str, 1);
            if (packageManager.resolveActivity(uri, ArrayPool.STANDARD_BUFFER_SIZE_BYTES) == null) {
                return false;
            }
            activity.startActivity(uri);
            return true;
        } catch (Throwable th) {
            if (!LogUtils.isDebug()) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private ResolveInfo lookupResolveInfo(String str) {
        try {
            Activity activity = (Activity) this.c.get();
            if (activity == null) {
                return null;
            }
            return activity.getPackageManager().resolveActivity(Intent.parseUri(str, 1), ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
        } catch (Throwable th) {
            if (LogUtils.isDebug()) {
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        if (r1 != null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void onMainFrameError(android.webkit.WebView r6, int r7, java.lang.String r8, java.lang.String r9) {
        /*
            r5 = this;
            java.util.Set r0 = r5.m
            r0.add(r9)
            android.webkit.WebViewClient r0 = r5.d
            if (r0 == 0) goto L46
            boolean r1 = r5.e
            if (r1 == 0) goto L46
            java.lang.reflect.Method r1 = r5.k
            if (r1 != 0) goto L27
            java.lang.Class<android.webkit.WebView> r1 = android.webkit.WebView.class
            java.lang.Class r2 = java.lang.Integer.TYPE
            java.lang.Class<com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController> r3 = com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController.class
            java.lang.Class<java.lang.String> r4 = java.lang.String.class
            java.lang.Class[] r1 = new java.lang.Class[]{r3, r1, r2, r4, r4}
            java.lang.String r2 = "onMainFrameError"
            java.lang.reflect.Method r1 = com.qcwireless.smart.ui.config.agentweb.AgentWebUtils.isExistMethod(r0, r2, r1)
            r5.k = r1
            if (r1 == 0) goto L46
        L27:
            android.webkit.WebViewClient r0 = r5.d     // Catch: java.lang.Throwable -> L3b
            java.lang.ref.WeakReference r2 = r5.h     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r2 = r2.get()     // Catch: java.lang.Throwable -> L3b
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Throwable -> L3b
            java.lang.Object[] r6 = new java.lang.Object[]{r2, r6, r7, r8, r9}     // Catch: java.lang.Throwable -> L3b
            r1.invoke(r0, r6)     // Catch: java.lang.Throwable -> L3b
            goto L45
        L3b:
            r6 = move-exception
            boolean r7 = com.qcwireless.smart.ui.config.agentweb.LogUtils.isDebug()
            if (r7 == 0) goto L45
            r6.printStackTrace()
        L45:
            return
        L46:
            java.lang.ref.WeakReference r0 = r5.h
            java.lang.Object r0 = r0.get()
            if (r0 == 0) goto L59
            java.lang.ref.WeakReference r0 = r5.h
            java.lang.Object r0 = r0.get()
            com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController r0 = (com.qcwireless.smart.ui.config.agentweb.AbsAgentWebUIController) r0
            r0.onMainFrameError(r6, r7, r8, r9)
        L59:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qcwireless.smart.ui.config.agentweb.DefaultWebClient.onMainFrameError(android.webkit.WebView, int, java.lang.String, java.lang.String):void");
    }

    private int queryActiviesNumber(String str) {
        try {
            if (this.c.get() == null) {
                return 0;
            }
            List<ResolveInfo> listQueryIntentActivities = ((Activity) this.c.get()).getPackageManager().queryIntentActivities(Intent.parseUri(str, 1), ArrayPool.STANDARD_BUFFER_SIZE_BYTES);
            if (listQueryIntentActivities == null) {
                return 0;
            }
            return listQueryIntentActivities.size();
        } catch (URISyntaxException e) {
            if (LogUtils.isDebug()) {
                e.printStackTrace();
            }
            return 0;
        }
    }

    private void startActivity(String str) {
        try {
            if (this.c.get() == null) {
                return;
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            ((Activity) this.c.get()).startActivity(intent);
        } catch (Exception e) {
            if (LogUtils.isDebug()) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        if (!this.n.contains(str)) {
            this.n.add(str);
        }
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        if (this.m.contains(str) || !this.n.contains(str)) {
            webView.setVisibility(0);
        } else if (this.h.get() != null) {
            ((AbsAgentWebUIController) this.h.get()).onShowMainFrame();
        }
        if (this.n.contains(str)) {
            this.n.remove(str);
        }
        if (!this.m.isEmpty()) {
            this.m.clear();
        }
        super.onPageFinished(webView, str);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (!this.n.contains(str)) {
            this.n.add(str);
        }
        super.onPageStarted(webView, str, bitmap);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        LogUtils.i(p, "onReceivedError：" + str + "  CODE:" + i);
        if ((str2 != null || i == -12) && i != -1) {
            if (i == -2 || str2 == null || str2.equals(webView.getUrl()) || str2.equals(webView.getOriginalUrl())) {
                onMainFrameError(webView, i, str, str2);
            }
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (this.h.get() != null) {
            ((AbsAgentWebUIController) this.h.get()).onShowSslCertificateErrorDialog(webView, sslErrorHandler, sslError);
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f2) {
        LogUtils.i(p, "onScaleChanged:" + f + "   n:" + f2);
        if (f2 - f > 7.0f) {
            webView.setInitialScale((int) ((f / f2) * 100.0f));
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    @RequiresApi(api = 21)
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        String string = webResourceRequest.getUrl().toString();
        if (string.startsWith("http://") || string.startsWith("https://")) {
            return this.e && o && isAlipay(webView, string);
        }
        if (!this.e) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        if (handleCommonLink(string)) {
            return true;
        }
        if (string.startsWith("intent://")) {
            handleIntentUrl(string);
            LogUtils.i(p, "intent url ");
            return true;
        }
        if (string.startsWith("weixin://wap/pay?")) {
            LogUtils.i(p, "lookup wechat to pay ~~");
            startActivity(string);
            return true;
        }
        if (string.startsWith("alipays://") && lookup(string)) {
            LogUtils.i(p, "alipays url lookup alipay ~~ ");
            return true;
        }
        if (queryActiviesNumber(string) > 0 && deepLink(string)) {
            LogUtils.i(p, "intercept url:" + string);
            return true;
        }
        if (!this.g) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        LogUtils.i(p, "intercept UnkownUrl :" + webResourceRequest.getUrl());
        return true;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    @RequiresApi(api = 21)
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String string = webResourceRequest.getUrl().toString();
        int errorCode = webResourceError.getErrorCode();
        if (webResourceRequest.isForMainFrame()) {
            if ((string != null || errorCode == -12) && errorCode != -1) {
                LogUtils.i(p, "onReceivedError:" + ((Object) webResourceError.getDescription()) + " code:" + webResourceError.getErrorCode() + " failingUrl:" + string + " getUrl:" + webView.getUrl() + " getOriginalUrl:" + webView.getOriginalUrl());
                if (errorCode == -2 || string == null || string.equals(webView.getUrl()) || string.equals(webView.getOriginalUrl())) {
                    onMainFrameError(webView, webResourceError.getErrorCode(), webResourceError.getDescription().toString(), webResourceRequest.getUrl().toString());
                }
            }
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebViewClientDelegate, android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (str.startsWith("http://") || str.startsWith("https://")) {
            return this.e && o && isAlipay(webView, str);
        }
        if (!this.e) {
            return false;
        }
        if (handleCommonLink(str)) {
            return true;
        }
        if (str.startsWith("intent://")) {
            handleIntentUrl(str);
            return true;
        }
        if (str.startsWith("weixin://wap/pay?")) {
            startActivity(str);
            return true;
        }
        if (str.startsWith("alipays://") && lookup(str)) {
            return true;
        }
        if (queryActiviesNumber(str) > 0 && deepLink(str)) {
            LogUtils.i(p, "intercept OtherAppScheme");
            return true;
        }
        if (this.g) {
            LogUtils.i(p, "intercept InterceptUnkownScheme : " + str);
            return true;
        }
        return super.shouldOverrideUrlLoading(webView, str);
    }
}
