package com.zhangke.websocket.request;

import org.java_websocket.client.WebSocketClient;

/* JADX INFO: loaded from: classes4.dex */
public class ByteArrayRequest implements Request<byte[]> {
    public byte[] a;

    @Override // com.zhangke.websocket.request.Request
    public void release() {
        RequestFactory.releaseByteArrayRequest(this);
    }

    @Override // com.zhangke.websocket.request.Request
    public void send(WebSocketClient webSocketClient) {
        webSocketClient.send(this.a);
    }

    public String toString() {
        String str;
        Integer numValueOf = Integer.valueOf(hashCode());
        if (this.a == null) {
            str = "data:null";
        } else {
            str = "data.length:" + this.a.length;
        }
        return String.format("[@ByteArrayRequest%s,%s]", numValueOf, str);
    }

    @Override // com.zhangke.websocket.request.Request
    public byte[] getRequestData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.request.Request
    public void setRequestData(byte[] bArr) {
        this.a = bArr;
    }
}
