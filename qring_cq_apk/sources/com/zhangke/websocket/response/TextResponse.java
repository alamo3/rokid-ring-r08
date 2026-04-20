package com.zhangke.websocket.response;

import android.text.TextUtils;
import com.zhangke.websocket.dispatcher.IResponseDispatcher;
import com.zhangke.websocket.dispatcher.ResponseDelivery;

/* JADX INFO: loaded from: classes4.dex */
public class TextResponse implements Response<String> {
    public String a;

    @Override // com.zhangke.websocket.response.Response
    public void onResponse(IResponseDispatcher iResponseDispatcher, ResponseDelivery responseDelivery) {
        iResponseDispatcher.onMessage(this.a, responseDelivery);
        release();
    }

    @Override // com.zhangke.websocket.response.Response
    public void release() {
        ResponseFactory.releaseTextResponse(this);
    }

    public String toString() {
        return String.format("[@TextResponse%s->responseText:%s]", Integer.valueOf(hashCode()), TextUtils.isEmpty(this.a) ? "null" : this.a);
    }

    @Override // com.zhangke.websocket.response.Response
    public String getResponseData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.response.Response
    public void setResponseData(String str) {
        this.a = str;
    }
}
