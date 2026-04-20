package org.java_websocket;

import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import org.java_websocket.drafts.Draft;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.PingFrame;
import org.java_websocket.framing.PongFrame;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.HandshakeImpl1Server;
import org.java_websocket.handshake.Handshakedata;
import org.java_websocket.handshake.ServerHandshake;
import org.java_websocket.handshake.ServerHandshakeBuilder;

/* JADX INFO: loaded from: classes5.dex */
public abstract class WebSocketAdapter implements WebSocketListener {
    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ InetSocketAddress getLocalSocketAddress(WebSocket webSocket);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ InetSocketAddress getRemoteSocketAddress(WebSocket webSocket);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketClose(WebSocket webSocket, int i, String str, boolean z);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketCloseInitiated(WebSocket webSocket, int i, String str);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketClosing(WebSocket webSocket, int i, String str, boolean z);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketError(WebSocket webSocket, Exception exc);

    @Override // org.java_websocket.WebSocketListener
    public void onWebsocketHandshakeReceivedAsClient(WebSocket webSocket, ClientHandshake clientHandshake, ServerHandshake serverHandshake) throws InvalidDataException {
    }

    @Override // org.java_websocket.WebSocketListener
    public ServerHandshakeBuilder onWebsocketHandshakeReceivedAsServer(WebSocket webSocket, Draft draft, ClientHandshake clientHandshake) throws InvalidDataException {
        return new HandshakeImpl1Server();
    }

    @Override // org.java_websocket.WebSocketListener
    public void onWebsocketHandshakeSentAsClient(WebSocket webSocket, ClientHandshake clientHandshake) throws InvalidDataException {
    }

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketMessage(WebSocket webSocket, String str);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketMessage(WebSocket webSocket, ByteBuffer byteBuffer);

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketOpen(WebSocket webSocket, Handshakedata handshakedata);

    @Override // org.java_websocket.WebSocketListener
    public void onWebsocketPing(WebSocket webSocket, Framedata framedata) {
        webSocket.sendFrame(new PongFrame((PingFrame) framedata));
    }

    @Override // org.java_websocket.WebSocketListener
    public void onWebsocketPong(WebSocket webSocket, Framedata framedata) {
    }

    @Override // org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWriteDemand(WebSocket webSocket);
}
