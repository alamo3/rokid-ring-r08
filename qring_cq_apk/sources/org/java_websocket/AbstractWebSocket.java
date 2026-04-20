package org.java_websocket;

import com.google.android.gms.common.ConnectionResult;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import org.java_websocket.handshake.Handshakedata;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractWebSocket extends WebSocketAdapter {
    public static final Logger h = LoggerFactory.getLogger((Class<?>) AbstractWebSocket.class);
    public boolean a;
    public boolean b;
    public Timer c;
    public TimerTask d;
    public int e = 60;
    public boolean f = false;
    public final Object g = new Object();

    private void cancelConnectionLostTimer() {
        Timer timer = this.c;
        if (timer != null) {
            timer.cancel();
            this.c = null;
        }
        TimerTask timerTask = this.d;
        if (timerTask != null) {
            timerTask.cancel();
            this.d = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void executeConnectionLostDetection(WebSocket webSocket, long j) {
        if (webSocket instanceof WebSocketImpl) {
            WebSocketImpl webSocketImpl = (WebSocketImpl) webSocket;
            if (webSocketImpl.getLastPong() < j) {
                h.trace("Closing connection due to no pong received: {}", webSocketImpl);
                webSocketImpl.closeConnection(1006, "The connection was closed because the other endpoint did not respond with a pong in time. For more information check: https://github.com/TooTallNate/Java-WebSocket/wiki/Lost-connection-detection");
            } else if (webSocketImpl.isOpen()) {
                webSocketImpl.sendPing();
            } else {
                h.trace("Trying to ping a non open connection: {}", webSocketImpl);
            }
        }
    }

    private void restartConnectionLostTimer() {
        cancelConnectionLostTimer();
        this.c = new Timer("WebSocketTimer");
        TimerTask timerTask = new TimerTask() { // from class: org.java_websocket.AbstractWebSocket.1
            public ArrayList a = new ArrayList();

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                this.a.clear();
                try {
                    this.a.addAll(AbstractWebSocket.this.getConnections());
                    long jCurrentTimeMillis = System.currentTimeMillis() - ((long) (AbstractWebSocket.this.e * ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED));
                    Iterator it = this.a.iterator();
                    while (it.hasNext()) {
                        AbstractWebSocket.this.executeConnectionLostDetection((WebSocket) it.next(), jCurrentTimeMillis);
                    }
                } catch (Exception unused) {
                }
                this.a.clear();
            }
        };
        this.d = timerTask;
        Timer timer = this.c;
        int i = this.e;
        timer.scheduleAtFixedRate(timerTask, ((long) i) * 1000, 1000 * ((long) i));
    }

    public int getConnectionLostTimeout() {
        int i;
        synchronized (this.g) {
            i = this.e;
        }
        return i;
    }

    public abstract Collection<WebSocket> getConnections();

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ InetSocketAddress getLocalSocketAddress(WebSocket webSocket);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ InetSocketAddress getRemoteSocketAddress(WebSocket webSocket);

    public boolean isReuseAddr() {
        return this.b;
    }

    public boolean isTcpNoDelay() {
        return this.a;
    }

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketClose(WebSocket webSocket, int i, String str, boolean z);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketCloseInitiated(WebSocket webSocket, int i, String str);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketClosing(WebSocket webSocket, int i, String str, boolean z);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketError(WebSocket webSocket, Exception exc);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketMessage(WebSocket webSocket, String str);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketMessage(WebSocket webSocket, ByteBuffer byteBuffer);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWebsocketOpen(WebSocket webSocket, Handshakedata handshakedata);

    @Override // org.java_websocket.WebSocketAdapter, org.java_websocket.WebSocketListener
    public abstract /* synthetic */ void onWriteDemand(WebSocket webSocket);

    public void setConnectionLostTimeout(int i) {
        synchronized (this.g) {
            try {
                this.e = i;
                if (i <= 0) {
                    h.trace("Connection lost timer stopped");
                    cancelConnectionLostTimer();
                    return;
                }
                if (this.f) {
                    h.trace("Connection lost timer restarted");
                    try {
                        for (WebSocket webSocket : new ArrayList(getConnections())) {
                            if (webSocket instanceof WebSocketImpl) {
                                ((WebSocketImpl) webSocket).updateLastPong();
                            }
                        }
                    } catch (Exception e) {
                        h.error("Exception during connection lost restart", (Throwable) e);
                    }
                    restartConnectionLostTimer();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setReuseAddr(boolean z) {
        this.b = z;
    }

    public void setTcpNoDelay(boolean z) {
        this.a = z;
    }

    public void startConnectionLostTimer() {
        synchronized (this.g) {
            try {
                if (this.e <= 0) {
                    h.trace("Connection lost timer deactivated");
                    return;
                }
                h.trace("Connection lost timer started");
                this.f = true;
                restartConnectionLostTimer();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stopConnectionLostTimer() {
        synchronized (this.g) {
            try {
                if (this.c != null || this.d != null) {
                    this.f = false;
                    h.trace("Connection lost timer stopped");
                    cancelConnectionLostTimer();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
