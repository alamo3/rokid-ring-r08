package com.zhangke.websocket;

import android.text.TextUtils;
import com.zhangke.websocket.ReconnectManager;
import com.zhangke.websocket.dispatcher.MainThreadResponseDelivery;
import com.zhangke.websocket.dispatcher.ResponseDelivery;
import com.zhangke.websocket.dispatcher.ResponseProcessEngine;
import com.zhangke.websocket.request.Request;
import com.zhangke.websocket.request.RequestFactory;
import com.zhangke.websocket.response.ErrorResponse;
import com.zhangke.websocket.response.Response;
import com.zhangke.websocket.response.ResponseFactory;
import com.zhangke.websocket.util.LogUtil;
import java.nio.ByteBuffer;
import java.util.Collection;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.PingFrame;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocketManager {
    public WebSocketSetting a;
    public WebSocketWrapper b;
    public ResponseDelivery c;
    public ReconnectManager d;
    public SocketWrapperListener e;
    public boolean f = false;
    public boolean g = false;
    public WebSocketEngine h;
    public ResponseProcessEngine i;

    public WebSocketManager(WebSocketSetting webSocketSetting, WebSocketEngine webSocketEngine, ResponseProcessEngine responseProcessEngine) {
        this.a = webSocketSetting;
        this.h = webSocketEngine;
        this.i = responseProcessEngine;
        ResponseDelivery responseDelivery = webSocketSetting.getResponseDelivery();
        this.c = responseDelivery;
        if (responseDelivery == null) {
            this.c = new MainThreadResponseDelivery();
        }
        SocketWrapperListener socketWrapperListener = getSocketWrapperListener();
        this.e = socketWrapperListener;
        if (this.b == null) {
            this.b = new WebSocketWrapper(this.a, socketWrapperListener);
        }
        start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ReconnectManager getDefaultReconnectManager() {
        return new DefaultReconnectManager(this, new ReconnectManager.OnConnectListener() { // from class: com.zhangke.websocket.WebSocketManager.1
            @Override // com.zhangke.websocket.ReconnectManager.OnConnectListener
            public void onConnected() {
                LogUtil.i("WSManager", "重连成功");
            }

            @Override // com.zhangke.websocket.ReconnectManager.OnConnectListener
            public void onDisconnect() {
                LogUtil.i("WSManager", "重连失败");
                WebSocketManager.this.a.getResponseDispatcher().onDisconnect(WebSocketManager.this.c);
            }
        });
    }

    private SocketWrapperListener getSocketWrapperListener() {
        return new SocketWrapperListener() { // from class: com.zhangke.websocket.WebSocketManager.2
            @Override // com.zhangke.websocket.SocketWrapperListener
            public void onConnectFailed(Throwable th) {
                if (WebSocketManager.this.d != null && WebSocketManager.this.d.reconnecting()) {
                    WebSocketManager.this.d.onConnectError(th);
                }
                WebSocketManager.this.a.getResponseDispatcher().onConnectFailed(th, WebSocketManager.this.c);
            }

            @Override // com.zhangke.websocket.SocketWrapperListener
            public void onConnected() {
                if (WebSocketManager.this.d != null) {
                    WebSocketManager.this.d.onConnected();
                }
                WebSocketManager.this.a.getResponseDispatcher().onConnected(WebSocketManager.this.c);
            }

            @Override // com.zhangke.websocket.SocketWrapperListener
            public void onDisconnect() {
                WebSocketManager.this.a.getResponseDispatcher().onDisconnect(WebSocketManager.this.c);
                if (WebSocketManager.this.d != null && WebSocketManager.this.d.reconnecting()) {
                    if (WebSocketManager.this.g) {
                        WebSocketManager.this.a.getResponseDispatcher().onDisconnect(WebSocketManager.this.c);
                        return;
                    } else {
                        WebSocketManager.this.d.onConnectError(null);
                        return;
                    }
                }
                if (WebSocketManager.this.g) {
                    return;
                }
                if (WebSocketManager.this.d == null) {
                    WebSocketManager webSocketManager = WebSocketManager.this;
                    webSocketManager.d = webSocketManager.getDefaultReconnectManager();
                }
                WebSocketManager.this.d.onConnectError(null);
                WebSocketManager.this.d.startReconnect();
            }

            @Override // com.zhangke.websocket.SocketWrapperListener
            public void onMessage(Response response) {
                if (WebSocketManager.this.a.processDataOnBackground()) {
                    WebSocketManager.this.i.onMessageReceive(response, WebSocketManager.this.a.getResponseDispatcher(), WebSocketManager.this.c);
                } else {
                    response.onResponse(WebSocketManager.this.a.getResponseDispatcher(), WebSocketManager.this.c);
                }
            }

            @Override // com.zhangke.websocket.SocketWrapperListener
            public void onSendDataError(Request request, int i, Throwable th) {
                ErrorResponse errorResponseCreateErrorResponse = ResponseFactory.createErrorResponse();
                errorResponseCreateErrorResponse.init(request, i, th);
                if (WebSocketManager.this.a.processDataOnBackground()) {
                    WebSocketManager.this.i.onSendDataError(errorResponseCreateErrorResponse, WebSocketManager.this.a.getResponseDispatcher(), WebSocketManager.this.c);
                } else {
                    WebSocketManager.this.a.getResponseDispatcher().onSendDataError(errorResponseCreateErrorResponse, WebSocketManager.this.c);
                }
                if (WebSocketManager.this.g || i != 0) {
                    return;
                }
                LogUtil.e("WSManager", "数据发送失败，网络未连接，开始重连。。。");
                WebSocketManager.this.reconnect();
            }
        };
    }

    private void sendRequest(Request request) {
        if (this.f) {
            LogUtil.e("WSManager", "This WebSocketManager is destroyed!");
        } else {
            this.h.sendRequest(this.b, request, this.e);
        }
    }

    public WebSocketManager addListener(SocketListener socketListener) {
        this.c.addListener(socketListener);
        return this;
    }

    public void destroy() {
        this.f = true;
        WebSocketWrapper webSocketWrapper = this.b;
        if (webSocketWrapper != null) {
            this.h.destroyWebSocket(webSocketWrapper);
            this.h = null;
            this.b = null;
        }
        ResponseDelivery responseDelivery = this.c;
        if (responseDelivery != null) {
            if (!responseDelivery.isEmpty()) {
                this.c.clear();
            }
            this.c = null;
        }
        ReconnectManager reconnectManager = this.d;
        if (reconnectManager != null) {
            if (reconnectManager.reconnecting()) {
                this.d.stopReconnect();
            }
            this.d = null;
        }
    }

    public WebSocketManager disConnect() {
        this.g = true;
        if (this.f) {
            LogUtil.e("WSManager", "This WebSocketManager is destroyed!");
            return this;
        }
        if (this.b.getConnectState() != 0) {
            this.h.disConnect(this.b, this.e);
        }
        return this;
    }

    public WebSocketSetting getSetting() {
        return this.a;
    }

    public boolean isConnect() {
        WebSocketWrapper webSocketWrapper = this.b;
        return webSocketWrapper != null && webSocketWrapper.getConnectState() == 2;
    }

    public WebSocketManager reconnect() {
        this.g = false;
        if (this.d == null) {
            this.d = getDefaultReconnectManager();
        }
        if (!this.d.reconnecting()) {
            this.d.startReconnect();
        }
        return this;
    }

    public void reconnectOnce() {
        if (this.f) {
            LogUtil.e("WSManager", "This WebSocketManager is destroyed!");
            return;
        }
        if (this.b.getConnectState() == 0) {
            this.h.connect(this.b, this.e);
            return;
        }
        ReconnectManager reconnectManager = this.d;
        if (reconnectManager != null) {
            reconnectManager.onConnected();
        }
        LogUtil.e("WSManager", "WebSocket 已连接，请勿重试。");
    }

    public WebSocketManager removeListener(SocketListener socketListener) {
        this.c.removeListener(socketListener);
        return this;
    }

    public void send(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Request<String> requestCreateStringRequest = RequestFactory.createStringRequest();
        requestCreateStringRequest.setRequestData(str);
        sendRequest(requestCreateStringRequest);
    }

    public void sendFrame(Framedata framedata) {
        if (framedata == null) {
            return;
        }
        Request<Framedata> requestCreateFrameDataRequest = RequestFactory.createFrameDataRequest();
        requestCreateFrameDataRequest.setRequestData(framedata);
        sendRequest(requestCreateFrameDataRequest);
    }

    public void sendPing() {
        sendRequest(RequestFactory.createPingRequest());
    }

    public void sendPong() {
        sendRequest(RequestFactory.createPongRequest());
    }

    public void setReconnectManager(ReconnectManager reconnectManager) {
        this.d = reconnectManager;
    }

    public WebSocketManager start() {
        if (this.b == null) {
            this.b = new WebSocketWrapper(this.a, this.e);
        }
        if (this.b.getConnectState() == 0) {
            reconnect();
        }
        return this;
    }

    public void sendPong(PingFrame pingFrame) {
        if (pingFrame == null) {
            return;
        }
        Request<PingFrame> requestCreatePongRequest = RequestFactory.createPongRequest();
        requestCreatePongRequest.setRequestData(pingFrame);
        sendRequest(requestCreatePongRequest);
    }

    public void sendFrame(Collection<Framedata> collection) {
        if (collection == null) {
            return;
        }
        Request<Collection<Framedata>> requestCreateCollectionFrameRequest = RequestFactory.createCollectionFrameRequest();
        requestCreateCollectionFrameRequest.setRequestData(collection);
        sendRequest(requestCreateCollectionFrameRequest);
    }

    public void send(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return;
        }
        Request<byte[]> requestCreateByteArrayRequest = RequestFactory.createByteArrayRequest();
        requestCreateByteArrayRequest.setRequestData(bArr);
        sendRequest(requestCreateByteArrayRequest);
    }

    public WebSocketManager reconnect(WebSocketSetting webSocketSetting) {
        this.g = false;
        if (this.f) {
            LogUtil.e("WSManager", "This WebSocketManager is destroyed!");
            return this;
        }
        this.a = webSocketSetting;
        WebSocketWrapper webSocketWrapper = this.b;
        if (webSocketWrapper != null) {
            webSocketWrapper.destroy();
            this.b = null;
        }
        start();
        return this;
    }

    public void send(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return;
        }
        Request<ByteBuffer> requestCreateByteBufferRequest = RequestFactory.createByteBufferRequest();
        requestCreateByteBufferRequest.setRequestData(byteBuffer);
        sendRequest(requestCreateByteBufferRequest);
    }
}
