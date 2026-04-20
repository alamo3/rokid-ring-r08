package com.zhangke.websocket.dispatcher;

import com.zhangke.websocket.SocketListener;
import com.zhangke.websocket.response.ErrorResponse;
import java.nio.ByteBuffer;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes4.dex */
public interface ResponseDelivery extends SocketListener {
    void addListener(SocketListener socketListener);

    void clear();

    boolean isEmpty();

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onConnectFailed(Throwable th);

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onConnected();

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onDisconnect();

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onMessage(String str, Object obj);

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onMessage(ByteBuffer byteBuffer, Object obj);

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onPing(Framedata framedata);

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onPong(Framedata framedata);

    @Override // com.zhangke.websocket.SocketListener
    /* synthetic */ void onSendDataError(ErrorResponse errorResponse);

    void removeListener(SocketListener socketListener);
}
