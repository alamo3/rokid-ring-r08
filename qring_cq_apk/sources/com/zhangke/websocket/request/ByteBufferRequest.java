package com.zhangke.websocket.request;

import java.nio.ByteBuffer;
import org.java_websocket.client.WebSocketClient;

/* JADX INFO: loaded from: classes4.dex */
public class ByteBufferRequest implements Request<ByteBuffer> {
    public ByteBuffer a;

    @Override // com.zhangke.websocket.request.Request
    public void release() {
        RequestFactory.releaseByteBufferRequest(this);
    }

    @Override // com.zhangke.websocket.request.Request
    public void send(WebSocketClient webSocketClient) {
        webSocketClient.send(this.a);
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(hashCode());
        ByteBuffer byteBuffer = this.a;
        return String.format("[@ByteBufferRequest%s,ByteBuffer:%s]", numValueOf, byteBuffer == null ? "null" : byteBuffer.toString());
    }

    @Override // com.zhangke.websocket.request.Request
    public ByteBuffer getRequestData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.request.Request
    public void setRequestData(ByteBuffer byteBuffer) {
        this.a = byteBuffer;
    }
}
