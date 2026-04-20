package com.qcwireless.smart.ui.device.game;

import android.util.Log;
import android.webkit.JavascriptInterface;
import com.elvishew.xlog.XLog;
import com.qcwireless.smart.base.event.StartGameHintEvent;
import com.qcwireless.smart.base.jsbridge.BridgeWebView;
import com.qcwireless.smart.base.jsbridge.OnBridgeCallback;
import com.qcwireless.smart.base.jsbridge.WebViewJavascriptBridge;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes4.dex */
public class MainJavascriptInterface extends BridgeWebView.BaseJavascriptInterface {
    public WebViewJavascriptBridge b;

    public MainJavascriptInterface(Map<String, OnBridgeCallback> map, WebViewJavascriptBridge webViewJavascriptBridge) {
        super(map);
        this.b = webViewJavascriptBridge;
    }

    @Override // com.qcwireless.smart.base.jsbridge.BridgeWebView.BaseJavascriptInterface
    public String send(String str) {
        return "it is default response";
    }

    @JavascriptInterface
    public void showStartHint() {
        XLog.i("点击开始游戏，提示语");
        EventBus.getDefault().post(new StartGameHintEvent());
    }

    @JavascriptInterface
    public void submitFromWeb(String str, String str2) {
        Log.d("MainJavascriptInterface", str + ", callbackId: " + str2 + " " + Thread.currentThread().getName());
        this.b.responseFromWeb("submitFromWeb response", str2);
    }

    public MainJavascriptInterface(Map<String, OnBridgeCallback> map) {
        super(map);
    }
}
