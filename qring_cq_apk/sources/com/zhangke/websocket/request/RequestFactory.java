package com.zhangke.websocket.request;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;
import org.java_websocket.framing.Framedata;
import org.java_websocket.framing.PingFrame;

/* JADX INFO: loaded from: classes4.dex */
public class RequestFactory {
    public static Queue a = new ArrayDeque(7);
    public static Queue b = new ArrayDeque(7);
    public static Queue c = new ArrayDeque(7);
    public static Queue d = new ArrayDeque(7);
    public static Queue e = new ArrayDeque(7);
    public static Queue f = new ArrayDeque(7);
    public static Queue g = new ArrayDeque(7);

    public static Request<byte[]> createByteArrayRequest() {
        Request<byte[]> request = (Request) a.poll();
        return request == null ? new ByteArrayRequest() : request;
    }

    public static Request<ByteBuffer> createByteBufferRequest() {
        Request<ByteBuffer> request = (Request) b.poll();
        return request == null ? new ByteBufferRequest() : request;
    }

    public static Request<Collection<Framedata>> createCollectionFrameRequest() {
        Request<Collection<Framedata>> request = (Request) g.poll();
        return request == null ? new CollectionFrameDataRequest() : request;
    }

    public static Request<Framedata> createFrameDataRequest() {
        Request<Framedata> request = (Request) f.poll();
        return request == null ? new FrameDataRequest() : request;
    }

    public static Request createPingRequest() {
        Request request = (Request) d.poll();
        return request == null ? new PingRequest() : request;
    }

    public static Request<PingFrame> createPongRequest() {
        Request<PingFrame> request = (Request) e.poll();
        return request == null ? new PongRequest() : request;
    }

    public static Request<String> createStringRequest() {
        Request<String> request = (Request) c.poll();
        return request == null ? new StringRequest() : request;
    }

    public static void releaseByteArrayRequest(ByteArrayRequest byteArrayRequest) {
        a.offer(byteArrayRequest);
    }

    public static void releaseByteBufferRequest(ByteBufferRequest byteBufferRequest) {
        b.offer(byteBufferRequest);
    }

    public static void releaseCollectionFrameRequest(CollectionFrameDataRequest collectionFrameDataRequest) {
        g.offer(collectionFrameDataRequest);
    }

    public static void releaseFrameDataRequest(FrameDataRequest frameDataRequest) {
        f.offer(frameDataRequest);
    }

    public static void releasePingRequest(PingRequest pingRequest) {
        d.offer(pingRequest);
    }

    public static void releasePongRequest(PongRequest pongRequest) {
        e.offer(pongRequest);
    }

    public static void releaseStringRequest(StringRequest stringRequest) {
        c.offer(stringRequest);
    }
}
