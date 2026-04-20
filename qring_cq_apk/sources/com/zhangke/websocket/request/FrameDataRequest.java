package com.zhangke.websocket.request;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes4.dex */
public class FrameDataRequest implements Request<Framedata> {
    public Framedata a;

    @Override // com.zhangke.websocket.request.Request
    public void release() {
        RequestFactory.releaseFrameDataRequest(this);
    }

    @Override // com.zhangke.websocket.request.Request
    public void send(WebSocketClient webSocketClient) {
        webSocketClient.sendFrame(this.a);
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(hashCode());
        Framedata framedata = this.a;
        return String.format("[@FrameDataRequest%s,Framedata:%s]", numValueOf, framedata == null ? "null" : framedata.toString());
    }

    @Override // com.zhangke.websocket.request.Request
    public Framedata getRequestData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.request.Request
    public void setRequestData(Framedata framedata) {
        this.a = framedata;
    }
}
