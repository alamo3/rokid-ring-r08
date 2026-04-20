package com.qcwireless.smart.ui.config.agentweb;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebStorage;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.qcwireless.smart.ui.config.agentweb.AgentActionFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultChromeClient extends MiddlewareWebChromeBase {
    public WeakReference c;
    public String d;
    public android.webkit.WebChromeClient e;
    public boolean f;
    public IVideo g;
    public PermissionInterceptor h;
    public WebView i;
    public String j;
    public GeolocationPermissions.Callback k;
    public WeakReference l;
    public IndicatorController m;
    public AgentActionFragment.PermissionListener n;

    public DefaultChromeClient(Activity activity, IndicatorController indicatorController, android.webkit.WebChromeClient webChromeClient, @Nullable IVideo iVideo, PermissionInterceptor permissionInterceptor, WebView webView) {
        super(webChromeClient);
        this.c = null;
        this.d = DefaultChromeClient.class.getSimpleName();
        this.f = false;
        this.j = null;
        this.k = null;
        this.l = null;
        this.n = new AgentActionFragment.PermissionListener() { // from class: com.qcwireless.smart.ui.config.agentweb.DefaultChromeClient.1
            @Override // com.qcwireless.smart.ui.config.agentweb.AgentActionFragment.PermissionListener
            public void onRequestPermissionsResult(@NonNull String[] strArr, @NonNull int[] iArr, Bundle bundle) {
                if (bundle.getInt("KEY_FROM_INTENTION") == 96) {
                    boolean zHasPermission = AgentWebUtils.hasPermission((Context) DefaultChromeClient.this.c.get(), strArr);
                    if (DefaultChromeClient.this.k != null) {
                        if (zHasPermission) {
                            DefaultChromeClient.this.k.invoke(DefaultChromeClient.this.j, true, false);
                        } else {
                            DefaultChromeClient.this.k.invoke(DefaultChromeClient.this.j, false, false);
                        }
                        DefaultChromeClient.this.k = null;
                        DefaultChromeClient.this.j = null;
                    }
                    if (zHasPermission || DefaultChromeClient.this.l.get() == null) {
                        return;
                    }
                    ((AbsAgentWebUIController) DefaultChromeClient.this.l.get()).onPermissionsDeny(AgentWebPermissions.b, "Location", "Location");
                }
            }
        };
        this.m = indicatorController;
        this.f = webChromeClient != null;
        this.e = webChromeClient;
        this.c = new WeakReference(activity);
        this.g = iVideo;
        this.h = permissionInterceptor;
        this.i = webView;
        this.l = new WeakReference(AgentWebUtils.getAgentWebUIControllerByWebView(webView));
    }

    private void createAndOpenCommonFileChooser(ValueCallback valueCallback, String str) {
        if (valueCallback == null) {
            return;
        }
        Activity activity = (Activity) this.c.get();
        if (activity == null || activity.isFinishing()) {
            valueCallback.onReceiveValue(new Object());
        } else {
            AgentWebUtils.showFileChooserCompat(activity, this.i, null, null, this.h, valueCallback, str, null);
        }
    }

    private void onGeolocationPermissionsShowPromptInternal(String str, GeolocationPermissions.Callback callback) {
        PermissionInterceptor permissionInterceptor = this.h;
        if (permissionInterceptor != null && permissionInterceptor.intercept(this.i.getUrl(), AgentWebPermissions.b, "location")) {
            callback.invoke(str, false, false);
            return;
        }
        Activity activity = (Activity) this.c.get();
        if (activity == null) {
            callback.invoke(str, false, false);
            return;
        }
        List<String> deniedPermissions = AgentWebUtils.getDeniedPermissions(activity, AgentWebPermissions.b);
        if (deniedPermissions.isEmpty()) {
            LogUtils.i(this.d, "onGeolocationPermissionsShowPromptInternal:true");
            callback.invoke(str, true, false);
            return;
        }
        Action actionCreatePermissionsAction = Action.createPermissionsAction((String[]) deniedPermissions.toArray(new String[0]));
        actionCreatePermissionsAction.setFromIntention(96);
        actionCreatePermissionsAction.setPermissionListener(this.n);
        this.k = callback;
        this.j = str;
        AgentActionFragment.start(activity, actionCreatePermissionsAction);
    }

    @RequiresApi(api = 21)
    private boolean openFileChooserAboveL(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        Activity activity;
        if (valueCallback == null || (activity = (Activity) this.c.get()) == null || activity.isFinishing()) {
            return false;
        }
        return AgentWebUtils.showFileChooserCompat(activity, this.i, valueCallback, fileChooserParams, this.h, null, null, null);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        super.onConsoleMessage(consoleMessage);
        return true;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j, long j2, long j3, WebStorage.QuotaUpdater quotaUpdater) {
        quotaUpdater.updateQuota(j3 * 2);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onGeolocationPermissionsHidePrompt() {
        super.onGeolocationPermissionsHidePrompt();
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        onGeolocationPermissionsShowPromptInternal(str, callback);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onHideCustomView() {
        IVideo iVideo = this.g;
        if (iVideo != null) {
            iVideo.onHideCustomView();
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        if (this.l.get() != null) {
            ((AbsAgentWebUIController) this.l.get()).onJsAlert(webView, str, str2);
        }
        jsResult.confirm();
        return true;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        if (this.l.get() == null) {
            return true;
        }
        ((AbsAgentWebUIController) this.l.get()).onJsConfirm(webView, str, str2, jsResult);
        return true;
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            if (this.l.get() == null) {
                return true;
            }
            ((AbsAgentWebUIController) this.l.get()).onJsPrompt(this.i, str, str2, str3, jsPromptResult);
            return true;
        } catch (Exception e) {
            if (!LogUtils.isDebug()) {
                return true;
            }
            e.printStackTrace();
            return true;
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    @RequiresApi(api = 21)
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        if (permissionRequest == null) {
            return;
        }
        String[] resources = permissionRequest.getResources();
        if (resources == null || resources.length <= 0) {
            permissionRequest.deny();
            return;
        }
        HashSet hashSet = new HashSet(Arrays.asList(resources));
        ArrayList arrayList = new ArrayList(hashSet.size());
        if (hashSet.contains("android.webkit.resource.VIDEO_CAPTURE")) {
            arrayList.add("android.permission.CAMERA");
        }
        if (hashSet.contains("android.webkit.resource.AUDIO_CAPTURE")) {
            arrayList.add("android.permission.RECORD_AUDIO");
        }
        PermissionInterceptor permissionInterceptor = this.h;
        if ((permissionInterceptor == null || !permissionInterceptor.intercept(this.i.getUrl(), (String[]) arrayList.toArray(new String[0]), "onPermissionRequest")) && this.l.get() != null) {
            ((AbsAgentWebUIController) this.l.get()).onPermissionRequest(permissionRequest);
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    @RequiresApi(api = 21)
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        super.onPermissionRequestCanceled(permissionRequest);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        IndicatorController indicatorController = this.m;
        if (indicatorController != null) {
            indicatorController.progress(webView, i);
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) {
        if (this.f) {
            super.onReceivedTitle(webView, str);
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        IVideo iVideo = this.g;
        if (iVideo != null) {
            iVideo.onShowCustomView(view, customViewCallback);
        }
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate, android.webkit.WebChromeClient
    @RequiresApi(api = 21)
    public boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        LogUtils.i(this.d, "openFileChooser>=5.0");
        return openFileChooserAboveL(webView, valueCallback, fileChooserParams);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        LogUtils.i(this.d, "openFileChooser>=4.1");
        createAndOpenCommonFileChooser(valueCallback, str);
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate
    public void openFileChooser(ValueCallback<Uri> valueCallback) {
        Log.i(this.d, "openFileChooser<3.0");
        createAndOpenCommonFileChooser(valueCallback, "*/*");
    }

    @Override // com.qcwireless.smart.ui.config.agentweb.WebChromeClientDelegate
    public void openFileChooser(ValueCallback valueCallback, String str) {
        Log.i(this.d, "openFileChooser>3.0");
        createAndOpenCommonFileChooser(valueCallback, str);
    }
}
