package org.java_websocket.handshake;

import org.slf4j.Marker;

/* JADX INFO: loaded from: classes5.dex */
public class HandshakeImpl1Client extends HandshakedataImpl1 implements ClientHandshakeBuilder {
    public String c = Marker.ANY_MARKER;

    @Override // org.java_websocket.handshake.ClientHandshakeBuilder, org.java_websocket.handshake.ClientHandshake
    public String getResourceDescriptor() {
        return this.c;
    }

    @Override // org.java_websocket.handshake.ClientHandshakeBuilder
    public void setResourceDescriptor(String str) {
        if (str == null) {
            throw new IllegalArgumentException("http resource descriptor must not be null");
        }
        this.c = str;
    }
}
