package com.zhangke.websocket.request;

import java.util.Collection;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes4.dex */
public class CollectionFrameDataRequest implements Request<Collection<Framedata>> {
    public Collection a;

    @Override // com.zhangke.websocket.request.Request
    public void release() {
        RequestFactory.releaseCollectionFrameRequest(this);
    }

    @Override // com.zhangke.websocket.request.Request
    public void send(WebSocketClient webSocketClient) {
        webSocketClient.sendFrame(this.a);
    }

    public String toString() {
        String str;
        Integer numValueOf = Integer.valueOf(hashCode());
        if (this.a == null) {
            str = "null";
        } else {
            str = this.a.size() + " length";
        }
        return String.format("[@CollectionFrameDataRequest%s,Collection<Framedata>:%s]", numValueOf, str);
    }

    @Override // com.zhangke.websocket.request.Request
    public Collection<Framedata> getRequestData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.request.Request
    public void setRequestData(Collection<Framedata> collection) {
        this.a = collection;
    }
}
