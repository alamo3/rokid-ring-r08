package com.zhangke.websocket;

import com.zhangke.websocket.dispatcher.DefaultResponseDispatcher;
import com.zhangke.websocket.dispatcher.IResponseDispatcher;
import com.zhangke.websocket.dispatcher.ResponseDelivery;
import java.net.Proxy;
import java.util.Map;
import org.java_websocket.drafts.Draft;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocketSetting {
    public String a;
    public IResponseDispatcher b;
    public boolean c;
    public Proxy f;
    public Draft g;
    public Map h;
    public ResponseDelivery k;
    public boolean d = true;
    public int e = 60;
    public int i = 0;
    public int j = 10;

    public int getConnectTimeout() {
        return this.i;
    }

    public String getConnectUrl() {
        return this.a;
    }

    public int getConnectionLostTimeout() {
        return this.e;
    }

    public Draft getDraft() {
        return this.g;
    }

    public Map<String, String> getHttpHeaders() {
        return this.h;
    }

    public Proxy getProxy() {
        return this.f;
    }

    public int getReconnectFrequency() {
        return this.j;
    }

    public ResponseDelivery getResponseDelivery() {
        return this.k;
    }

    public IResponseDispatcher getResponseDispatcher() {
        if (this.b == null) {
            this.b = new DefaultResponseDispatcher();
        }
        return this.b;
    }

    public boolean processDataOnBackground() {
        return this.c;
    }

    public boolean reconnectWithNetworkChanged() {
        return this.d;
    }

    public void setConnectTimeout(int i) {
        this.i = i;
    }

    public void setConnectUrl(String str) {
        this.a = str;
    }

    public void setConnectionLostTimeout(int i) {
        this.e = i;
    }

    public void setDraft(Draft draft) {
        this.g = draft;
    }

    public void setHttpHeaders(Map<String, String> map) {
        this.h = map;
    }

    public void setProcessDataOnBackground(boolean z) {
        this.c = z;
    }

    public void setProxy(Proxy proxy) {
        this.f = proxy;
    }

    public void setReconnectFrequency(int i) {
        this.j = i;
    }

    public void setReconnectWithNetworkChanged(boolean z) {
        this.d = z;
    }

    public void setResponseDelivery(ResponseDelivery responseDelivery) {
        this.k = responseDelivery;
    }

    public void setResponseProcessDispatcher(IResponseDispatcher iResponseDispatcher) {
        this.b = iResponseDispatcher;
    }
}
