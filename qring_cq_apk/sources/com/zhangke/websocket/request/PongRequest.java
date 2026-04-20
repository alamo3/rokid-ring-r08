package com.zhangke.websocket.request;

import java.util.ArrayDeque;
import java.util.Queue;
import org.java_websocket.client.WebSocketClient;
import org.java_websocket.framing.PingFrame;
import org.java_websocket.framing.PongFrame;

/* JADX INFO: loaded from: classes4.dex */
public class PongRequest implements Request<PingFrame> {
    public static Queue b = new ArrayDeque(7);
    public PingFrame a;

    private PongFrame getPongFrame() {
        PongFrame pongFrame = (PongFrame) b.poll();
        return pongFrame == null ? new PongFrame() : pongFrame;
    }

    private void offerPongFrame(PongFrame pongFrame) {
        this.a = null;
        b.offer(pongFrame);
    }

    @Override // com.zhangke.websocket.request.Request
    public void release() {
        RequestFactory.releasePongRequest(this);
    }

    @Override // com.zhangke.websocket.request.Request
    public void send(WebSocketClient webSocketClient) {
        PongFrame pongFrame = getPongFrame();
        PingFrame pingFrame = this.a;
        if (pingFrame != null) {
            pongFrame.setPayload(pingFrame.getPayloadData());
            this.a = null;
        } else {
            pongFrame.setPayload(null);
        }
        webSocketClient.sendFrame(pongFrame);
        offerPongFrame(pongFrame);
    }

    public String toString() {
        Integer numValueOf = Integer.valueOf(hashCode());
        PingFrame pingFrame = this.a;
        return String.format("[@PongRequest%s,PingFrame:%s]", numValueOf, pingFrame == null ? "null" : pingFrame.toString());
    }

    @Override // com.zhangke.websocket.request.Request
    public PingFrame getRequestData() {
        return this.a;
    }

    @Override // com.zhangke.websocket.request.Request
    public void setRequestData(PingFrame pingFrame) {
        this.a = pingFrame;
    }
}
