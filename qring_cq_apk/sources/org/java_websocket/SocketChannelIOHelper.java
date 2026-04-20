package org.java_websocket;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import org.java_websocket.enums.Role;

/* JADX INFO: loaded from: classes5.dex */
public class SocketChannelIOHelper {
    private SocketChannelIOHelper() {
        throw new IllegalStateException("Utility class");
    }

    public static boolean batch(WebSocketImpl webSocketImpl, ByteChannel byteChannel) throws IOException {
        WrappedByteChannel wrappedByteChannel;
        if (webSocketImpl == null) {
            return false;
        }
        ByteBuffer byteBuffer = (ByteBuffer) webSocketImpl.a.peek();
        if (byteBuffer == null) {
            if (byteChannel instanceof WrappedByteChannel) {
                wrappedByteChannel = (WrappedByteChannel) byteChannel;
                if (wrappedByteChannel.isNeedWrite()) {
                    wrappedByteChannel.writeMore();
                }
            }
            if (webSocketImpl.a.isEmpty() && webSocketImpl.isFlushAndClose() && webSocketImpl.getDraft() != null && webSocketImpl.getDraft().getRole() != null && webSocketImpl.getDraft().getRole() == Role.SERVER) {
                webSocketImpl.closeConnection();
            }
            return (wrappedByteChannel == null && ((WrappedByteChannel) byteChannel).isNeedWrite()) ? false : true;
        }
        do {
            byteChannel.write(byteBuffer);
            if (byteBuffer.remaining() > 0) {
                return false;
            }
            webSocketImpl.a.poll();
            byteBuffer = (ByteBuffer) webSocketImpl.a.peek();
        } while (byteBuffer != null);
        wrappedByteChannel = null;
        if (webSocketImpl.a.isEmpty()) {
            webSocketImpl.closeConnection();
        }
        if (wrappedByteChannel == null) {
        }
    }

    public static boolean read(ByteBuffer byteBuffer, WebSocketImpl webSocketImpl, ByteChannel byteChannel) throws IOException {
        byteBuffer.clear();
        int i = byteChannel.read(byteBuffer);
        byteBuffer.flip();
        if (i != -1) {
            return i != 0;
        }
        webSocketImpl.eot();
        return false;
    }

    public static boolean readMore(ByteBuffer byteBuffer, WebSocketImpl webSocketImpl, WrappedByteChannel wrappedByteChannel) throws IOException {
        byteBuffer.clear();
        int more = wrappedByteChannel.readMore(byteBuffer);
        byteBuffer.flip();
        if (more != -1) {
            return wrappedByteChannel.isNeedRead();
        }
        webSocketImpl.eot();
        return false;
    }
}
