package com.qcwireless.smart.base.jsbridge;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.load.Key;
import com.google.gson.Gson;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class BridgeHelper implements WebViewJavascriptBridge {
    public Map a = new HashMap();
    public Map b = new HashMap();
    public BridgeHandler c = new DefaultHandler();
    public List d = new ArrayList();
    public long e = 0;
    public IWebView f;

    public BridgeHelper(IWebView iWebView) {
        this.f = iWebView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchMessage(Message message) {
        String str = String.format("javascript:WebViewJavascriptBridge._handleMessageFromNative(%s);", JSONObject.quote(message.toJson()));
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            loadUrl(str);
        }
    }

    private void doSend(String str, String str2, OnBridgeCallback onBridgeCallback) {
        Message message = new Message();
        if (!TextUtils.isEmpty(str2)) {
            message.setData(str2);
        }
        if (onBridgeCallback != null) {
            StringBuilder sb = new StringBuilder();
            long j = this.e + 1;
            this.e = j;
            sb.append(j);
            sb.append("_");
            sb.append(SystemClock.currentThreadTimeMillis());
            String str3 = String.format("JAVA_CB_%s", sb.toString());
            this.a.put(str3, onBridgeCallback);
            message.setCallbackId(str3);
        }
        if (!TextUtils.isEmpty(str)) {
            message.setHandlerName(str);
        }
        queueMessage(message);
    }

    private void flushMessageQueue() {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            loadUrl("javascript:WebViewJavascriptBridge._fetchQueue();", new OnBridgeCallback() { // from class: com.qcwireless.smart.base.jsbridge.BridgeHelper.1
                @Override // com.qcwireless.smart.base.jsbridge.OnBridgeCallback
                public void onCallBack(String str) {
                    try {
                        List<Message> arrayList = Message.toArrayList(str);
                        if (arrayList == null || arrayList.isEmpty()) {
                            return;
                        }
                        for (int i = 0; i < arrayList.size(); i++) {
                            Message message = arrayList.get(i);
                            String responseId = message.getResponseId();
                            if (TextUtils.isEmpty(responseId)) {
                                final String callbackId = message.getCallbackId();
                                OnBridgeCallback onBridgeCallback = !TextUtils.isEmpty(callbackId) ? new OnBridgeCallback() { // from class: com.qcwireless.smart.base.jsbridge.BridgeHelper.1.1
                                    @Override // com.qcwireless.smart.base.jsbridge.OnBridgeCallback
                                    public void onCallBack(String str2) {
                                        Message message2 = new Message();
                                        message2.setResponseId(callbackId);
                                        message2.setResponseData(str2);
                                        BridgeHelper.this.queueMessage(message2);
                                    }
                                } : new OnBridgeCallback() { // from class: com.qcwireless.smart.base.jsbridge.BridgeHelper.1.2
                                    @Override // com.qcwireless.smart.base.jsbridge.OnBridgeCallback
                                    public void onCallBack(String str2) {
                                    }
                                };
                                BridgeHandler bridgeHandler = !TextUtils.isEmpty(message.getHandlerName()) ? (BridgeHandler) BridgeHelper.this.b.get(message.getHandlerName()) : BridgeHelper.this.c;
                                if (bridgeHandler != null) {
                                    bridgeHandler.handler(message.getData(), onBridgeCallback);
                                }
                            } else {
                                ((OnBridgeCallback) BridgeHelper.this.a.get(responseId)).onCallBack(message.getResponseData());
                                BridgeHelper.this.a.remove(responseId);
                            }
                        }
                    } catch (Exception e) {
                        Log.w("BridgeHelper", e);
                    }
                }
            });
        }
    }

    private List<Message> getStartupMessage() {
        return this.d;
    }

    private void handlerReturnData(String str) {
        String functionFromReturnUrl = BridgeUtil.getFunctionFromReturnUrl(str);
        OnBridgeCallback onBridgeCallback = (OnBridgeCallback) this.a.get(functionFromReturnUrl);
        String dataFromReturnUrl = BridgeUtil.getDataFromReturnUrl(str);
        if (onBridgeCallback != null) {
            onBridgeCallback.onCallBack(dataFromReturnUrl);
            this.a.remove(functionFromReturnUrl);
        }
    }

    private void loadUrl(String str, OnBridgeCallback onBridgeCallback) {
        loadUrl(str);
        this.a.put(BridgeUtil.parseFunctionName(str), onBridgeCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void queueMessage(Message message) {
        List list = this.d;
        if (list != null) {
            list.add(message);
        } else {
            dispatchMessage(message);
        }
    }

    private void setStartupMessage(List<Message> list) {
        this.d = list;
    }

    private void webViewLoadLocalJs() throws Throwable {
        loadUrl("javascript:" + BridgeUtil.assetFile2Str(this.f.getContext(), "WebViewJavascriptBridge.js"));
    }

    public void callHandler(String str, String str2, OnBridgeCallback onBridgeCallback) {
        doSend(str, str2, onBridgeCallback);
    }

    public Map<String, OnBridgeCallback> getCallbacks() {
        return this.a;
    }

    public void onPageFinished() throws Throwable {
        webViewLoadLocalJs();
        if (getStartupMessage() != null) {
            Iterator<Message> it = getStartupMessage().iterator();
            while (it.hasNext()) {
                dispatchMessage(it.next());
            }
            setStartupMessage(null);
        }
    }

    public void registerHandler(String str, BridgeHandler bridgeHandler) {
        if (bridgeHandler != null) {
            this.b.put(str, bridgeHandler);
        }
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void responseFromWeb(String str, String str2) {
        sendResponse(str, str2);
    }

    public void sendResponse(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        final Message message = new Message();
        message.a = str;
        message.b = obj instanceof String ? (String) obj : new Gson().toJson(obj);
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            dispatchMessage(message);
        } else {
            this.f.getWebView().post(new Runnable() { // from class: com.qcwireless.smart.base.jsbridge.BridgeHelper.2
                @Override // java.lang.Runnable
                public void run() {
                    BridgeHelper.this.dispatchMessage(message);
                }
            });
        }
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str) {
        sendToWeb(str, (OnBridgeCallback) null);
    }

    public void setDefaultHandler(BridgeHandler bridgeHandler) {
        this.c = bridgeHandler;
    }

    public boolean shouldOverrideUrlLoading(String str) {
        try {
            str = URLDecoder.decode(str.replaceAll("%(?![0-9a-fA-F]{2})", "%25").replaceAll("\\+", "%2B"), Key.STRING_CHARSET_NAME);
        } catch (UnsupportedEncodingException e) {
            Log.w("BridgeHelper", e);
        }
        if (str.startsWith("yy://return/")) {
            handlerReturnData(str);
            return true;
        }
        if (!str.startsWith("yy://")) {
            return false;
        }
        flushMessageQueue();
        return true;
    }

    public void unregisterHandler(String str) {
        if (str != null) {
            this.b.remove(str);
        }
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str, OnBridgeCallback onBridgeCallback) {
        doSend(null, str, onBridgeCallback);
    }

    private void loadUrl(String str) {
        this.f.loadUrl(str);
    }

    @Override // com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge
    public void sendToWeb(String str, Object... objArr) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            loadUrl(String.format("javascript:%s", String.format(str, objArr)));
        }
    }
}
