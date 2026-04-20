package com.zhangke.websocket.response;

import com.zhangke.websocket.dispatcher.IResponseDispatcher;
import com.zhangke.websocket.dispatcher.ResponseDelivery;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes4.dex */
public class PingResponse implements Response<Framedata> {
    public Framedata a;

    @Override // com.zhangke.websocket.response.Response
    public void onResponse(IResponseDispatcher iResponseDispatcher, ResponseDelivery responseDelivery) {
        iResponseDispatcher.onPing(this.a, responseDelivery);
    }

    @Override // com.zhangke.websocket.response.Response
    public void release() {
        this.a = null;
        ResponseFactory.releasePingResponse(this);
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(hashCode());
        Framedata framedata = this.a;
        return String.format("[@PingResponse%s->Framedata:%s]", numValueOf, framedata == null ? "null" : framedata.toString());
    }

    @Override // com.zhangke.websocket.response.Response
    public Framedata getResponseData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.response.Response
    public void setResponseData(Framedata framedata) {
        this.a = framedata;
    }
}
