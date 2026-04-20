package com.zhangke.websocket.response;

import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.Queue;
import org.java_websocket.framing.Framedata;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseFactory {
    public static Queue a = new ArrayDeque(7);
    public static Queue b = new ArrayDeque(7);
    public static Queue c = new ArrayDeque(7);
    public static Queue d = new ArrayDeque(7);
    public static Queue e = new ArrayDeque(7);

    public static Response<ByteBuffer> createByteBufferResponse() {
        Response<ByteBuffer> response = (Response) c.poll();
        return response == null ? new ByteBufferResponse() : response;
    }

    public static ErrorResponse createErrorResponse() {
        ErrorResponse errorResponse = (ErrorResponse) a.poll();
        return errorResponse == null ? new ErrorResponse() : errorResponse;
    }

    public static Response<Framedata> createPingResponse() {
        Response<Framedata> response = (Response) d.poll();
        return response == null ? new PingResponse() : response;
    }

    public static Response<Framedata> createPongResponse() {
        Response<Framedata> response = (Response) e.poll();
        return response == null ? new PongResponse() : response;
    }

    public static Response<String> createTextResponse() {
        Response<String> response = (Response) b.poll();
        return response == null ? new TextResponse() : response;
    }

    public static void releaseByteBufferResponse(ByteBufferResponse byteBufferResponse) {
        c.offer(byteBufferResponse);
    }

    public static void releaseErrorResponse(ErrorResponse errorResponse) {
        a.offer(errorResponse);
    }

    public static void releasePingResponse(PingResponse pingResponse) {
        d.offer(pingResponse);
    }

    public static void releasePongResponse(PongResponse pongResponse) {
        e.offer(pongResponse);
    }

    public static void releaseTextResponse(TextResponse textResponse) {
        b.offer(textResponse);
    }
}
