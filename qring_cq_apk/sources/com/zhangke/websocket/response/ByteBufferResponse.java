package com.zhangke.websocket.response;

import com.zhangke.websocket.dispatcher.IResponseDispatcher;
import com.zhangke.websocket.dispatcher.ResponseDelivery;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferResponse implements Response<ByteBuffer> {
    public ByteBuffer a;

    @Override // com.zhangke.websocket.response.Response
    public void onResponse(IResponseDispatcher iResponseDispatcher, ResponseDelivery responseDelivery) {
        iResponseDispatcher.onMessage(this.a, responseDelivery);
        release();
    }

    @Override // com.zhangke.websocket.response.Response
    public void release() {
        ResponseFactory.releaseByteBufferResponse(this);
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(hashCode());
        ByteBuffer byteBuffer = this.a;
        return String.format("[@ByteBufferResponse%s->ByteBuffer:%s]", numValueOf, byteBuffer == null ? "null" : byteBuffer.toString());
    }

    @Override // com.zhangke.websocket.response.Response
    public ByteBuffer getResponseData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.response.Response
    public void setResponseData(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }
}
