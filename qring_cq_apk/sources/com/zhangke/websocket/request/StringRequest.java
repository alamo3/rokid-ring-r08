package com.zhangke.websocket.request;

import android.text.TextUtils;
import org.java_websocket.client.WebSocketClient;

/* JADX INFO: loaded from: classes4.dex */
public class StringRequest implements Request<String> {
    public String a;

    @Override // com.zhangke.websocket.request.Request
    public void release() {
        RequestFactory.releaseStringRequest(this);
    }

    @Override // com.zhangke.websocket.request.Request
    public void send(WebSocketClient webSocketClient) {
        webSocketClient.send(this.a);
    }

    public String toString() {
        return String.format("@StringRequest%s,requestText:%s", Integer.valueOf(hashCode()), TextUtils.isEmpty(this.a) ? "null" : this.a);
    }

    @Override // com.zhangke.websocket.request.Request
    public String getRequestData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.request.Request
    public void setRequestData(String str) {
        this.a = str;
    }
}
