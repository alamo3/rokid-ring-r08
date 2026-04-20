package com.qcwireless.smart.base.jsbridge;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.collection.ArrayMap;
import com.google.gson.Gson;
import com.qcwireless.smart.base.jsbridge.BridgeWebViewClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class BridgeWebView extends WebView implements WebViewJavascriptBridge, BridgeWebViewClient.OnLoadJSListener {
    public final int a;
    public Map b;
    public List c;
    public BridgeWebViewClient d;
    public long e;
    public boolean f;
    public Gson g;

    public static abstract class BaseJavascriptInterface {
        public Map a;

        public BaseJavascriptInterface(Map<String, OnBridgeCallback> map) {
            this.a = map;
        }

        @JavascriptInterface
        public void response(String str, String str2) {
            OnBridgeCallback onBridgeCallback;
            Log.d("BaseJavascriptInterface", str + ", responseId: " + str2 + " " + Thread.currentThread().getName());
            if (TextUtils.isEmpty(str2) || (onBridgeCallback = (OnBridgeCallback) this.a.remove(str2)) == null) {
                return;
            }
            onBridgeCallback.onCallBack(str);
        }

        public abstract String send(String str);

        @JavascriptInterface
        public String send(String str, String str2) {
            Log.d("BaseJavascriptInterface", str + ", callbackId: " + str2 + " " + Thread.currentThread().getName());
            return send(str);
        }
    }

    public BridgeWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 2097152;
        this.b = new ArrayMap();
        this.c = new ArrayList();
        this.e = 0L;
        this.f = false;
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchMessage(Object obj) {
        Gson gson = this.g;
        if (gson == null) {
            return;
        }
        String str = String.format("javascript:WebViewJavascriptBridge._handleMessageFromNative(%s);", JSONObject.quote(gson.toJson(obj)));
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            if (str.length() >= 2097152) {
                evaluateJavascript(str, null);
            } else {
                loadUrl(str);
            }
        }
    }

    private void doSend(String str, Object obj, OnBridgeCallback onBridgeCallback) {
        if ((obj instanceof String) || this.g != null) {
            JSRequest jSRequest = new JSRequest();
            if (obj != null) {
                jSRequest.b = obj instanceof String ? (String) obj : this.g.toJson(obj);
            }
            if (onBridgeCallback != null) {
                StringBuilder sb = new StringBuilder();
                long j = this.e + 1;
                this.e = j;
                sb.append(j);
                sb.append("_");
                sb.append(SystemClock.currentThreadTimeMillis());
                String str2 = String.format("JAVA_CB_%s", sb.toString());
                this.b.put(str2, onBridgeCallback);
                jSRequest.a = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                jSRequest.c = str;
            }
            queueMessage(jSRequest);
        }
    }

    private void init() {
        clearCache(true);
        getSettings().setUseWideViewPort(true);
        getSettings().setCacheMode(2);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setJavaScriptCanOpenWindowsAutomatically(true);
        BridgeWebViewClient bridgeWebViewClient = new BridgeWebViewClient(this);
        this.d = bridgeWebViewClient;
        super.setWebViewClient(bridgeWebViewClient);
    }

    private void queueMessage(Object obj) {
        List list = this.c;
        if (list != null) {
            list.add(obj);
        } else {
            dispatchMessage(obj);
        }
    }

    public void callHandler(String str, String str2, OnBridgeCallback onBridgeCallback) {
        doSend(str, str2, onBridgeCallback);
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.b.clear();
    }

    public Map<String, OnBridgeCallback> getCallbacks() {
        return this.b;
    }

    public boolean isJSLoaded() {
        return this.f;
    }

    @Override // com.qcwireless.smart.base.jsbridge.BridgeWebViewClient.OnLoadJSListener
    public void onLoadFinished() {
        this.f = true;
        List list = this.c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                dispatchMessage(it.next());
            }
            this.c = null;
        }
    }

    @Override // com.qcwireless.smart.base.jsbridge.BridgeWebViewClient.OnLoadJSListener
    public void onLoadStart() {
        this.f = false;
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void responseFromWeb(String str, String str2) {
        sendResponse(str, str2);
    }

    public void sendResponse(Object obj, String str) {
        boolean z = obj instanceof String;
        if ((z || this.g != null) && !TextUtils.isEmpty(str)) {
            final JSResponse jSResponse = new JSResponse();
            jSResponse.a = str;
            jSResponse.b = z ? (String) obj : this.g.toJson(obj);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                dispatchMessage(jSResponse);
            } else {
                post(new Runnable() { // from class: com.qcwireless.smart.base.jsbridge.BridgeWebView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        BridgeWebView.this.dispatchMessage(jSResponse);
                    }
                });
            }
        }
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str) {
        sendToWeb(str, (OnBridgeCallback) null);
    }

    public void setGson(Gson gson) {
        this.g = gson;
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        this.d.setWebViewClient(webViewClient);
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str, OnBridgeCallback onBridgeCallback) {
        doSend(null, str, onBridgeCallback);
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str, Object... objArr) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            loadUrl(String.format("javascript:%s", String.format(str, objArr)));
        }
    }

    public BridgeWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = 2097152;
        this.b = new ArrayMap();
        this.c = new ArrayList();
        this.e = 0L;
        this.f = false;
        init();
    }

    public BridgeWebView(Context context) {
        super(context);
        this.a = 2097152;
        this.b = new ArrayMap();
        this.c = new ArrayList();
        this.e = 0L;
        this.f = false;
        init();
    }
}
