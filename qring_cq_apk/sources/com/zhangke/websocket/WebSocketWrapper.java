package com.zhangke.websocket;

import android.text.TextUtils;
import com.zhangke.websocket.request.Request;
import com.zhangke.websocket.response.Response;
import com.zhangke.websocket.response.ResponseFactory;
import com.zhangke.websocket.util.LogUtil;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.Map;
import org.java_websocket.WebSocket;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.handshake.ServerHandshake;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocketWrapper {
    public WebSocketSetting a;
    public SocketWrapperListener b;
    public WebSocketClient c;
    public int d = 0;
    public boolean e = false;
    public boolean f = false;

    public class MyWebSocketClient extends WebSocketClient {
        public MyWebSocketClient(URI uri) {
            super(uri);
        }

        @Override // org.java_websocket.client.WebSocketClient
        public void onClose(int i, String str, boolean z) {
            WebSocketWrapper.this.onWSCallbackClose(i, str, z);
        }

        @Override // org.java_websocket.client.WebSocketClient
        public void onError(Exception exc) {
            WebSocketWrapper.this.onWSCallbackError(exc);
        }

        @Override // org.java_websocket.client.WebSocketClient
        public void onMessage(String str) {
            WebSocketWrapper.this.onWSCallbackMessage(str);
        }

        @Override // org.java_websocket.client.WebSocketClient
        public void onOpen(ServerHandshake serverHandshake) {
            WebSocketWrapper.this.onWSCallbackOpen(serverHandshake);
        }

        @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
        public void onWebsocketPing(WebSocket webSocket, Framedata framedata) {
            super.onWebsocketPing(webSocket, framedata);
            WebSocketWrapper.this.onWSCallbackWebsocketPing(framedata);
        }

        @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
        public void onWebsocketPong(WebSocket webSocket, Framedata framedata) {
            super.onWebsocketPong(webSocket, framedata);
            WebSocketWrapper.this.onWSCallbackWebsocketPong(framedata);
        }

        @Override // org.java_websocket.client.WebSocketClient
        public void onMessage(ByteBuffer byteBuffer) {
            WebSocketWrapper.this.onWSCallbackMessage(byteBuffer);
        }

        public MyWebSocketClient(URI uri, Draft draft) {
            super(uri, draft);
        }

        public MyWebSocketClient(URI uri, Map<String, String> map) {
            super(uri, map);
        }

        public MyWebSocketClient(URI uri, Draft draft, Map<String, String> map) {
            super(uri, draft, map);
        }

        public MyWebSocketClient(URI uri, Draft draft, Map<String, String> map, int i) {
            super(uri, draft, map, i);
        }
    }

    public WebSocketWrapper(WebSocketSetting webSocketSetting, SocketWrapperListener socketWrapperListener) {
        this.a = webSocketSetting;
        this.b = socketWrapperListener;
    }

    private void checkDestroy() {
        if (this.f) {
            try {
                WebSocketClient webSocketClient = this.c;
                if (webSocketClient != null && !webSocketClient.isClosed()) {
                    this.c.close();
                }
                releaseResource();
                this.d = 0;
            } catch (Throwable th) {
                LogUtil.e("WSWrapper", "checkDestroy(WebSocketClient)", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackClose(int i, String str, boolean z) {
        this.d = 0;
        LogUtil.d("WSWrapper", String.format("WebSocket closed!code=%s,reason:%s,remote:%s", Integer.valueOf(i), str, Boolean.valueOf(z)));
        SocketWrapperListener socketWrapperListener = this.b;
        if (socketWrapperListener != null) {
            socketWrapperListener.onDisconnect();
        }
        checkDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackError(Exception exc) {
        if (this.f) {
            checkDestroy();
        } else {
            LogUtil.e("WSWrapper", "WebSocketClient#onError(Exception)", exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackMessage(String str) {
        if (this.f) {
            checkDestroy();
            return;
        }
        this.d = 2;
        if (this.b != null) {
            Response<String> responseCreateTextResponse = ResponseFactory.createTextResponse();
            responseCreateTextResponse.setResponseData(str);
            LogUtil.i("WSWrapper", "WebSocket received message:" + responseCreateTextResponse.toString());
            this.b.onMessage(responseCreateTextResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackOpen(ServerHandshake serverHandshake) {
        if (this.f) {
            checkDestroy();
            return;
        }
        this.d = 2;
        LogUtil.i("WSWrapper", "WebSocket connect success");
        if (this.e) {
            disConnect();
            return;
        }
        SocketWrapperListener socketWrapperListener = this.b;
        if (socketWrapperListener != null) {
            socketWrapperListener.onConnected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackWebsocketPing(Framedata framedata) {
        if (this.f) {
            checkDestroy();
            return;
        }
        this.d = 2;
        if (this.b != null) {
            Response<Framedata> responseCreatePingResponse = ResponseFactory.createPingResponse();
            responseCreatePingResponse.setResponseData(framedata);
            LogUtil.i("WSWrapper", "WebSocket received ping:" + responseCreatePingResponse.toString());
            this.b.onMessage(responseCreatePingResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackWebsocketPong(Framedata framedata) {
        if (this.f) {
            checkDestroy();
            return;
        }
        this.d = 2;
        if (this.b != null) {
            Response<Framedata> responseCreatePongResponse = ResponseFactory.createPongResponse();
            responseCreatePongResponse.setResponseData(framedata);
            LogUtil.i("WSWrapper", "WebSocket received pong:" + responseCreatePongResponse.toString());
            this.b.onMessage(responseCreatePongResponse);
        }
    }

    private void releaseResource() {
        if (this.b != null) {
            this.b = null;
        }
    }

    public void connect() {
        if (this.f) {
            return;
        }
        this.e = false;
        if (this.d == 0) {
            this.d = 1;
            try {
                if (this.c != null) {
                    LogUtil.i("WSWrapper", "WebSocket reconnecting...");
                    this.c.reconnect();
                    if (this.e) {
                        disConnect();
                    }
                    checkDestroy();
                    return;
                }
                if (TextUtils.isEmpty(this.a.getConnectUrl())) {
                    throw new RuntimeException("WebSocket connect url is empty!");
                }
                Draft draft = this.a.getDraft();
                if (draft == null) {
                    draft = new Draft_6455();
                }
                Draft draft2 = draft;
                int connectTimeout = this.a.getConnectTimeout();
                this.c = new MyWebSocketClient(new URI(this.a.getConnectUrl()), draft2, this.a.getHttpHeaders(), connectTimeout <= 0 ? 0 : connectTimeout);
                LogUtil.i("WSWrapper", "WebSocket start connect...");
                if (this.a.getProxy() != null) {
                    this.c.setProxy(this.a.getProxy());
                }
                this.c.connect();
                this.c.setConnectionLostTimeout(this.a.getConnectionLostTimeout());
                if (this.e) {
                    disConnect();
                }
                checkDestroy();
            } catch (Throwable th) {
                this.d = 0;
                LogUtil.e("WSWrapper", "WebSocket connect failed:", th);
                SocketWrapperListener socketWrapperListener = this.b;
                if (socketWrapperListener != null) {
                    socketWrapperListener.onConnectFailed(th);
                }
            }
        }
    }

    public void destroy() {
        this.f = true;
        disConnect();
        if (this.d == 0) {
            this.c = null;
        }
        releaseResource();
    }

    public void disConnect() {
        this.e = true;
        if (this.d == 2) {
            LogUtil.i("WSWrapper", "WebSocket disconnecting...");
            WebSocketClient webSocketClient = this.c;
            if (webSocketClient != null) {
                webSocketClient.close();
            }
            LogUtil.i("WSWrapper", "WebSocket disconnected");
        }
    }

    public int getConnectState() {
        return this.d;
    }

    public void reconnect() {
        this.e = false;
        if (this.d == 0) {
            connect();
        }
    }

    public void send(Request request) {
        WebSocketClient webSocketClient = this.c;
        if (webSocketClient == null) {
            return;
        }
        if (request == null) {
            LogUtil.e("WSWrapper", "send data is null!");
            return;
        }
        try {
            if (this.d != 2) {
                LogUtil.e("WSWrapper", "WebSocket not connect,send failed:" + request.toString());
                SocketWrapperListener socketWrapperListener = this.b;
                if (socketWrapperListener != null) {
                    socketWrapperListener.onSendDataError(request, 0, null);
                    return;
                }
                return;
            }
            try {
                request.send(webSocketClient);
                LogUtil.i("WSWrapper", "send success:" + request.toString());
            } catch (WebsocketNotConnectedException e) {
                this.d = 0;
                LogUtil.e("WSWrapper", "ws is disconnected, send failed:" + request.toString(), e);
                SocketWrapperListener socketWrapperListener2 = this.b;
                if (socketWrapperListener2 != null) {
                    socketWrapperListener2.onSendDataError(request, 0, e);
                    this.b.onDisconnect();
                }
            } catch (Throwable th) {
                this.d = 0;
                LogUtil.e("WSWrapper", "Exception,send failed:" + request.toString(), th);
                SocketWrapperListener socketWrapperListener3 = this.b;
                if (socketWrapperListener3 != null) {
                    socketWrapperListener3.onSendDataError(request, 1, th);
                }
            }
            request.release();
        } catch (Throwable th2) {
            request.release();
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWSCallbackMessage(ByteBuffer byteBuffer) {
        if (this.f) {
            checkDestroy();
            return;
        }
        this.d = 2;
        if (this.b != null) {
            Response<ByteBuffer> responseCreateByteBufferResponse = ResponseFactory.createByteBufferResponse();
            responseCreateByteBufferResponse.setResponseData(byteBuffer);
            LogUtil.i("WSWrapper", "WebSocket received message:" + responseCreateByteBufferResponse.toString());
            this.b.onMessage(responseCreateByteBufferResponse);
        }
    }
}
