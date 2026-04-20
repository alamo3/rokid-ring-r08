package org.java_websocket;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.java_websocket.drafts.Draft;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.enums.CloseHandshakeType;
import org.java_websocket.enums.HandshakeState;
import org.java_websocket.enums.Opcode;
import org.java_websocket.enums.ReadyState;
import org.java_websocket.enums.Role;
import org.java_websocket.exceptions.IncompleteHandshakeException;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidHandshakeException;
import org.java_websocket.exceptions.LimitExceededException;
import org.java_websocket.exceptions.WebsocketNotConnectedException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.PingFrame;
import org.java_websocket.handshake.ClientHandshake;
import org.java_websocket.handshake.ClientHandshakeBuilder;
import org.java_websocket.handshake.Handshakedata;
import org.java_websocket.handshake.ServerHandshake;
import org.java_websocket.server.WebSocketServer;
import org.java_websocket.util.Charsetfunctions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes5.dex */
public class WebSocketImpl implements WebSocket {
    public static final Logger v = LoggerFactory.getLogger((Class<?>) WebSocketImpl.class);
    public final BlockingQueue a;
    public final BlockingQueue b;
    public final WebSocketListener c;
    public SelectionKey d;
    public ByteChannel e;
    public WebSocketServer.WebSocketWorker f;
    public boolean g;
    public volatile ReadyState h;
    public List i;
    public Draft j;
    public Role k;
    public ByteBuffer l;
    public ClientHandshake m;
    public String n;
    public Integer o;
    public Boolean p;
    public String q;
    public long r;
    public final Object s;
    public PingFrame t;
    public Object u;

    public WebSocketImpl(WebSocketListener webSocketListener, List<Draft> list) {
        this(webSocketListener, (Draft) null);
        this.k = Role.SERVER;
        if (list != null && !list.isEmpty()) {
            this.i = list;
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        arrayList.add(new Draft_6455());
    }

    private void closeConnectionDueToInternalServerError(RuntimeException runtimeException) {
        write(generateHttpResponseDueToError(500));
        flushAndClose(-1, runtimeException.getMessage(), false);
    }

    private void closeConnectionDueToWrongHandshake(InvalidDataException invalidDataException) {
        write(generateHttpResponseDueToError(404));
        flushAndClose(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    private void decodeFrames(ByteBuffer byteBuffer) {
        try {
            for (Framedata framedata : this.j.translateFrame(byteBuffer)) {
                v.trace("matched frame: {}", framedata);
                this.j.processFrame(this, framedata);
            }
        } catch (LimitExceededException e) {
            if (e.getLimit() == Integer.MAX_VALUE) {
                v.error("Closing due to invalid size of frame", (Throwable) e);
                this.c.onWebsocketError(this, e);
            }
            close(e);
        } catch (InvalidDataException e2) {
            v.error("Closing due to invalid data in frame", (Throwable) e2);
            this.c.onWebsocketError(this, e2);
            close(e2);
        }
    }

    private boolean decodeHandshake(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        Role role;
        Handshakedata handshakedataTranslateHandshake;
        if (this.l.capacity() == 0) {
            byteBuffer2 = byteBuffer;
        } else {
            if (this.l.remaining() < byteBuffer.remaining()) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.l.capacity() + byteBuffer.remaining());
                this.l.flip();
                byteBufferAllocate.put(this.l);
                this.l = byteBufferAllocate;
            }
            this.l.put(byteBuffer);
            this.l.flip();
            byteBuffer2 = this.l;
        }
        byteBuffer2.mark();
        try {
            try {
                role = this.k;
            } catch (InvalidHandshakeException e) {
                v.trace("Closing due to invalid handshake", (Throwable) e);
                close(e);
            }
        } catch (IncompleteHandshakeException e2) {
            if (this.l.capacity() == 0) {
                byteBuffer2.reset();
                int preferredSize = e2.getPreferredSize();
                if (preferredSize == 0) {
                    preferredSize = byteBuffer2.capacity() + 16;
                }
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(preferredSize);
                this.l = byteBufferAllocate2;
                byteBufferAllocate2.put(byteBuffer);
            } else {
                ByteBuffer byteBuffer3 = this.l;
                byteBuffer3.position(byteBuffer3.limit());
                ByteBuffer byteBuffer4 = this.l;
                byteBuffer4.limit(byteBuffer4.capacity());
            }
        }
        if (role != Role.SERVER) {
            if (role == Role.CLIENT) {
                this.j.setParseMode(role);
                Handshakedata handshakedataTranslateHandshake2 = this.j.translateHandshake(byteBuffer2);
                if (!(handshakedataTranslateHandshake2 instanceof ServerHandshake)) {
                    v.trace("Closing due to protocol error: wrong http function");
                    flushAndClose(1002, "wrong http function", false);
                    return false;
                }
                ServerHandshake serverHandshake = (ServerHandshake) handshakedataTranslateHandshake2;
                if (this.j.acceptHandshakeAsClient(this.m, serverHandshake) == HandshakeState.MATCHED) {
                    try {
                        this.c.onWebsocketHandshakeReceivedAsClient(this, this.m, serverHandshake);
                        open(serverHandshake);
                        return true;
                    } catch (RuntimeException e3) {
                        v.error("Closing since client was never connected", (Throwable) e3);
                        this.c.onWebsocketError(this, e3);
                        flushAndClose(-1, e3.getMessage(), false);
                        return false;
                    } catch (InvalidDataException e4) {
                        v.trace("Closing due to invalid data exception. Possible handshake rejection", (Throwable) e4);
                        flushAndClose(e4.getCloseCode(), e4.getMessage(), false);
                        return false;
                    }
                }
                v.trace("Closing due to protocol error: draft {} refuses handshake", this.j);
                close(1002, "draft " + this.j + " refuses handshake");
            }
            return false;
        }
        Draft draft = this.j;
        if (draft != null) {
            Handshakedata handshakedataTranslateHandshake3 = draft.translateHandshake(byteBuffer2);
            if (!(handshakedataTranslateHandshake3 instanceof ClientHandshake)) {
                v.trace("Closing due to protocol error: wrong http function");
                flushAndClose(1002, "wrong http function", false);
                return false;
            }
            ClientHandshake clientHandshake = (ClientHandshake) handshakedataTranslateHandshake3;
            if (this.j.acceptHandshakeAsServer(clientHandshake) == HandshakeState.MATCHED) {
                open(clientHandshake);
                return true;
            }
            v.trace("Closing due to protocol error: the handshake did finally not match");
            close(1002, "the handshake did finally not match");
            return false;
        }
        Iterator it = this.i.iterator();
        while (it.hasNext()) {
            Draft draftCopyInstance = ((Draft) it.next()).copyInstance();
            try {
                draftCopyInstance.setParseMode(this.k);
                byteBuffer2.reset();
                handshakedataTranslateHandshake = draftCopyInstance.translateHandshake(byteBuffer2);
            } catch (InvalidHandshakeException unused) {
            }
            if (!(handshakedataTranslateHandshake instanceof ClientHandshake)) {
                v.trace("Closing due to wrong handshake");
                closeConnectionDueToWrongHandshake(new InvalidDataException(1002, "wrong http function"));
                return false;
            }
            ClientHandshake clientHandshake2 = (ClientHandshake) handshakedataTranslateHandshake;
            if (draftCopyInstance.acceptHandshakeAsServer(clientHandshake2) == HandshakeState.MATCHED) {
                this.q = clientHandshake2.getResourceDescriptor();
                try {
                    write(draftCopyInstance.createHandshake(draftCopyInstance.postProcessHandshakeResponseAsServer(clientHandshake2, this.c.onWebsocketHandshakeReceivedAsServer(this, draftCopyInstance, clientHandshake2))));
                    this.j = draftCopyInstance;
                    open(clientHandshake2);
                    return true;
                } catch (RuntimeException e5) {
                    v.error("Closing due to internal server error", (Throwable) e5);
                    this.c.onWebsocketError(this, e5);
                    closeConnectionDueToInternalServerError(e5);
                    return false;
                } catch (InvalidDataException e6) {
                    v.trace("Closing due to wrong handshake. Possible handshake rejection", (Throwable) e6);
                    closeConnectionDueToWrongHandshake(e6);
                    return false;
                }
            }
        }
        if (this.j == null) {
            v.trace("Closing due to protocol error: no draft matches");
            closeConnectionDueToWrongHandshake(new InvalidDataException(1002, "no draft matches"));
        }
        return false;
    }

    private ByteBuffer generateHttpResponseDueToError(int i) {
        String str = i != 404 ? "500 Internal Server Error" : "404 WebSocket Upgrade Failure";
        return ByteBuffer.wrap(Charsetfunctions.asciiBytes("HTTP/1.1 " + str + "\r\nContent-Type: text/html\nServer: TooTallNate Java-WebSocket\r\nContent-Length: " + (str.length() + 48) + "\r\n\r\n<html><head></head><body><h1>" + str + "</h1></body></html>"));
    }

    private void open(Handshakedata handshakedata) {
        v.trace("open using draft: {}", this.j);
        this.h = ReadyState.OPEN;
        try {
            this.c.onWebsocketOpen(this, handshakedata);
        } catch (RuntimeException e) {
            this.c.onWebsocketError(this, e);
        }
    }

    private void write(ByteBuffer byteBuffer) {
        v.trace("write({}): {}", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array()));
        this.a.add(byteBuffer);
        this.c.onWriteDemand(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0041 A[Catch: all -> 0x001f, InvalidDataException -> 0x0033, TRY_LEAVE, TryCatch #1 {InvalidDataException -> 0x0033, blocks: (B:19:0x002d, B:25:0x003b, B:27:0x0041, B:24:0x0036), top: B:45:0x002d, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized void close(int r6, java.lang.String r7, boolean r8) {
        /*
            r5 = this;
            monitor-enter(r5)
            org.java_websocket.enums.ReadyState r0 = r5.h     // Catch: java.lang.Throwable -> L1f
            org.java_websocket.enums.ReadyState r1 = org.java_websocket.enums.ReadyState.CLOSING     // Catch: java.lang.Throwable -> L1f
            if (r0 == r1) goto L85
            org.java_websocket.enums.ReadyState r0 = r5.h     // Catch: java.lang.Throwable -> L1f
            org.java_websocket.enums.ReadyState r2 = org.java_websocket.enums.ReadyState.CLOSED     // Catch: java.lang.Throwable -> L1f
            if (r0 == r2) goto L85
            org.java_websocket.enums.ReadyState r0 = r5.h     // Catch: java.lang.Throwable -> L1f
            org.java_websocket.enums.ReadyState r2 = org.java_websocket.enums.ReadyState.OPEN     // Catch: java.lang.Throwable -> L1f
            r3 = 0
            if (r0 != r2) goto L68
            r0 = 1006(0x3ee, float:1.41E-42)
            if (r6 != r0) goto L21
            r5.h = r1     // Catch: java.lang.Throwable -> L1f
            r5.flushAndClose(r6, r7, r3)     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return
        L1f:
            r6 = move-exception
            goto L87
        L21:
            org.java_websocket.drafts.Draft r1 = r5.j     // Catch: java.lang.Throwable -> L1f
            org.java_websocket.enums.CloseHandshakeType r1 = r1.getCloseHandshakeType()     // Catch: java.lang.Throwable -> L1f
            org.java_websocket.enums.CloseHandshakeType r2 = org.java_websocket.enums.CloseHandshakeType.NONE     // Catch: java.lang.Throwable -> L1f
            if (r1 == r2) goto L64
            if (r8 != 0) goto L3b
            org.java_websocket.WebSocketListener r1 = r5.c     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33 java.lang.RuntimeException -> L35
            r1.onWebsocketCloseInitiated(r5, r6, r7)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33 java.lang.RuntimeException -> L35
            goto L3b
        L33:
            r1 = move-exception
            goto L53
        L35:
            r1 = move-exception
            org.java_websocket.WebSocketListener r2 = r5.c     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r2.onWebsocketError(r5, r1)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
        L3b:
            boolean r1 = r5.isOpen()     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            if (r1 == 0) goto L64
            org.java_websocket.framing.CloseFrame r1 = new org.java_websocket.framing.CloseFrame     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.<init>()     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.setReason(r7)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.setCode(r6)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r1.isValid()     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            r5.sendFrame(r1)     // Catch: java.lang.Throwable -> L1f org.java_websocket.exceptions.InvalidDataException -> L33
            goto L64
        L53:
            org.slf4j.Logger r2 = org.java_websocket.WebSocketImpl.v     // Catch: java.lang.Throwable -> L1f
            java.lang.String r4 = "generated frame is invalid"
            r2.error(r4, r1)     // Catch: java.lang.Throwable -> L1f
            org.java_websocket.WebSocketListener r2 = r5.c     // Catch: java.lang.Throwable -> L1f
            r2.onWebsocketError(r5, r1)     // Catch: java.lang.Throwable -> L1f
            java.lang.String r1 = "generated frame is invalid"
            r5.flushAndClose(r0, r1, r3)     // Catch: java.lang.Throwable -> L1f
        L64:
            r5.flushAndClose(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L68:
            r0 = -3
            if (r6 != r0) goto L70
            r6 = 1
            r5.flushAndClose(r0, r7, r6)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L70:
            r0 = 1002(0x3ea, float:1.404E-42)
            if (r6 != r0) goto L78
            r5.flushAndClose(r6, r7, r8)     // Catch: java.lang.Throwable -> L1f
            goto L7c
        L78:
            r6 = -1
            r5.flushAndClose(r6, r7, r3)     // Catch: java.lang.Throwable -> L1f
        L7c:
            org.java_websocket.enums.ReadyState r6 = org.java_websocket.enums.ReadyState.CLOSING     // Catch: java.lang.Throwable -> L1f
            r5.h = r6     // Catch: java.lang.Throwable -> L1f
            r6 = 0
            r5.l = r6     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r5)
            return
        L85:
            monitor-exit(r5)
            return
        L87:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L1f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.java_websocket.WebSocketImpl.close(int, java.lang.String, boolean):void");
    }

    public synchronized void closeConnection(int i, String str, boolean z) {
        try {
            if (this.h == ReadyState.CLOSED) {
                return;
            }
            if (this.h == ReadyState.OPEN && i == 1006) {
                this.h = ReadyState.CLOSING;
            }
            SelectionKey selectionKey = this.d;
            if (selectionKey != null) {
                selectionKey.cancel();
            }
            ByteChannel byteChannel = this.e;
            if (byteChannel != null) {
                try {
                    byteChannel.close();
                } catch (IOException e) {
                    if (e.getMessage().equals("Broken pipe")) {
                        v.trace("Caught IOException: Broken pipe during closeConnection()", (Throwable) e);
                    } else {
                        v.error("Exception during channel.close()", (Throwable) e);
                        this.c.onWebsocketError(this, e);
                    }
                }
            }
            try {
                this.c.onWebsocketClose(this, i, str, z);
            } catch (RuntimeException e2) {
                this.c.onWebsocketError(this, e2);
            }
            Draft draft = this.j;
            if (draft != null) {
                draft.reset();
            }
            this.m = null;
            this.h = ReadyState.CLOSED;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void decode(ByteBuffer byteBuffer) {
        v.trace("process({}): ({})", Integer.valueOf(byteBuffer.remaining()), byteBuffer.remaining() > 1000 ? "too big to display" : new String(byteBuffer.array(), byteBuffer.position(), byteBuffer.remaining()));
        if (this.h != ReadyState.NOT_YET_CONNECTED) {
            if (this.h == ReadyState.OPEN) {
                decodeFrames(byteBuffer);
            }
        } else {
            if (!decodeHandshake(byteBuffer) || isClosing() || isClosed()) {
                return;
            }
            if (byteBuffer.hasRemaining()) {
                decodeFrames(byteBuffer);
            } else if (this.l.hasRemaining()) {
                decodeFrames(this.l);
            }
        }
    }

    public void eot() {
        if (this.h == ReadyState.NOT_YET_CONNECTED) {
            closeConnection(-1, true);
            return;
        }
        if (this.g) {
            closeConnection(this.o.intValue(), this.n, this.p.booleanValue());
            return;
        }
        if (this.j.getCloseHandshakeType() == CloseHandshakeType.NONE) {
            closeConnection(1000, true);
            return;
        }
        if (this.j.getCloseHandshakeType() != CloseHandshakeType.ONEWAY) {
            closeConnection(1006, true);
        } else if (this.k == Role.SERVER) {
            closeConnection(1006, true);
        } else {
            closeConnection(1000, true);
        }
    }

    public synchronized void flushAndClose(int i, String str, boolean z) {
        if (this.g) {
            return;
        }
        this.o = Integer.valueOf(i);
        this.n = str;
        this.p = Boolean.valueOf(z);
        this.g = true;
        this.c.onWriteDemand(this);
        try {
            this.c.onWebsocketClosing(this, i, str, z);
        } catch (RuntimeException e) {
            v.error("Exception in onWebsocketClosing", (Throwable) e);
            this.c.onWebsocketError(this, e);
        }
        Draft draft = this.j;
        if (draft != null) {
            draft.reset();
        }
        this.m = null;
    }

    @Override // org.java_websocket.WebSocket
    public <T> T getAttachment() {
        return (T) this.u;
    }

    public ByteChannel getChannel() {
        return this.e;
    }

    @Override // org.java_websocket.WebSocket
    public Draft getDraft() {
        return this.j;
    }

    public long getLastPong() {
        return this.r;
    }

    @Override // org.java_websocket.WebSocket
    public InetSocketAddress getLocalSocketAddress() {
        return this.c.getLocalSocketAddress(this);
    }

    @Override // org.java_websocket.WebSocket
    public ReadyState getReadyState() {
        return this.h;
    }

    @Override // org.java_websocket.WebSocket
    public InetSocketAddress getRemoteSocketAddress() {
        return this.c.getRemoteSocketAddress(this);
    }

    @Override // org.java_websocket.WebSocket
    public String getResourceDescriptor() {
        return this.q;
    }

    public SelectionKey getSelectionKey() {
        return this.d;
    }

    public WebSocketListener getWebSocketListener() {
        return this.c;
    }

    public WebSocketServer.WebSocketWorker getWorkerThread() {
        return this.f;
    }

    @Override // org.java_websocket.WebSocket
    public boolean hasBufferedData() {
        return !this.a.isEmpty();
    }

    @Override // org.java_websocket.WebSocket
    public boolean isClosed() {
        return this.h == ReadyState.CLOSED;
    }

    @Override // org.java_websocket.WebSocket
    public boolean isClosing() {
        return this.h == ReadyState.CLOSING;
    }

    @Override // org.java_websocket.WebSocket
    public boolean isFlushAndClose() {
        return this.g;
    }

    @Override // org.java_websocket.WebSocket
    public boolean isOpen() {
        return this.h == ReadyState.OPEN;
    }

    @Override // org.java_websocket.WebSocket
    public void send(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        send(this.j.createFrames(str, this.k == Role.CLIENT));
    }

    @Override // org.java_websocket.WebSocket
    public void sendFragmentedFrame(Opcode opcode, ByteBuffer byteBuffer, boolean z) {
        send(this.j.continuousFrame(opcode, byteBuffer, z));
    }

    @Override // org.java_websocket.WebSocket
    public void sendFrame(Collection<Framedata> collection) {
        send(collection);
    }

    @Override // org.java_websocket.WebSocket
    public void sendPing() {
        if (this.t == null) {
            this.t = new PingFrame();
        }
        sendFrame(this.t);
    }

    @Override // org.java_websocket.WebSocket
    public <T> void setAttachment(T t) {
        this.u = t;
    }

    public void setChannel(ByteChannel byteChannel) {
        this.e = byteChannel;
    }

    public void setSelectionKey(SelectionKey selectionKey) {
        this.d = selectionKey;
    }

    public void setWorkerThread(WebSocketServer.WebSocketWorker webSocketWorker) {
        this.f = webSocketWorker;
    }

    public void startHandshake(ClientHandshakeBuilder clientHandshakeBuilder) throws InvalidHandshakeException {
        this.m = this.j.postProcessHandshakeRequestAsClient(clientHandshakeBuilder);
        this.q = clientHandshakeBuilder.getResourceDescriptor();
        try {
            this.c.onWebsocketHandshakeSentAsClient(this, this.m);
            write(this.j.createHandshake(this.m));
        } catch (RuntimeException e) {
            v.error("Exception in startHandshake", (Throwable) e);
            this.c.onWebsocketError(this, e);
            throw new InvalidHandshakeException("rejected because of " + e);
        } catch (InvalidDataException unused) {
            throw new InvalidHandshakeException("Handshake data rejected by client.");
        }
    }

    public String toString() {
        return super.toString();
    }

    public void updateLastPong() {
        this.r = System.currentTimeMillis();
    }

    @Override // org.java_websocket.WebSocket
    public void sendFrame(Framedata framedata) {
        send(Collections.singletonList(framedata));
    }

    @Override // org.java_websocket.WebSocket
    public void send(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("Cannot send 'null' data to a WebSocketImpl.");
        }
        send(this.j.createFrames(byteBuffer, this.k == Role.CLIENT));
    }

    private void write(List<ByteBuffer> list) {
        synchronized (this.s) {
            try {
                Iterator<ByteBuffer> it = list.iterator();
                while (it.hasNext()) {
                    write(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.java_websocket.WebSocket
    public void send(byte[] bArr) {
        send(ByteBuffer.wrap(bArr));
    }

    private void send(Collection<Framedata> collection) {
        if (!isOpen()) {
            throw new WebsocketNotConnectedException();
        }
        if (collection != null) {
            ArrayList arrayList = new ArrayList();
            for (Framedata framedata : collection) {
                v.trace("send frame: {}", framedata);
                arrayList.add(this.j.createBinaryFrame(framedata));
            }
            write(arrayList);
            return;
        }
        throw new IllegalArgumentException();
    }

    public WebSocketImpl(WebSocketListener webSocketListener, Draft draft) {
        this.g = false;
        this.h = ReadyState.NOT_YET_CONNECTED;
        this.j = null;
        this.l = ByteBuffer.allocate(0);
        this.m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = System.currentTimeMillis();
        this.s = new Object();
        if (webSocketListener != null && (draft != null || this.k != Role.SERVER)) {
            this.a = new LinkedBlockingQueue();
            this.b = new LinkedBlockingQueue();
            this.c = webSocketListener;
            this.k = Role.CLIENT;
            if (draft != null) {
                this.j = draft.copyInstance();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("parameters must not be null");
    }

    public void closeConnection(int i, boolean z) {
        closeConnection(i, "", z);
    }

    public void closeConnection() {
        if (this.p != null) {
            closeConnection(this.o.intValue(), this.n, this.p.booleanValue());
            return;
        }
        throw new IllegalStateException("this method must be used in conjunction with flushAndClose");
    }

    @Override // org.java_websocket.WebSocket
    public void closeConnection(int i, String str) {
        closeConnection(i, str, false);
    }

    @Override // org.java_websocket.WebSocket
    public void close(int i, String str) {
        close(i, str, false);
    }

    @Override // org.java_websocket.WebSocket
    public void close(int i) {
        close(i, "", false);
    }

    public void close(InvalidDataException invalidDataException) {
        close(invalidDataException.getCloseCode(), invalidDataException.getMessage(), false);
    }

    @Override // org.java_websocket.WebSocket
    public void close() {
        close(1000);
    }
}
