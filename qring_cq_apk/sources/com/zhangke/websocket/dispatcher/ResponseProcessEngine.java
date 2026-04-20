package com.zhangke.websocket.dispatcher;

import com.zhangke.websocket.response.ErrorResponse;
import com.zhangke.websocket.response.Response;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class ResponseProcessEngine {
    public EngineThread a;

    public static class EngineEntity {
        public static Queue f = new ArrayDeque(10);
        public boolean a;
        public Response b;
        public ErrorResponse c;
        public IResponseDispatcher d;
        public ResponseDelivery e;

        public static EngineEntity obtain() {
            EngineEntity engineEntity = (EngineEntity) f.poll();
            return engineEntity == null ? new EngineEntity() : engineEntity;
        }

        public static void release(EngineEntity engineEntity) {
            f.offer(engineEntity);
        }
    }

    public ResponseProcessEngine() {
        EngineThread engineThread = new EngineThread();
        this.a = engineThread;
        engineThread.start();
    }

    public void onMessageReceive(Response response, IResponseDispatcher iResponseDispatcher, ResponseDelivery responseDelivery) {
        if (response == null || iResponseDispatcher == null || responseDelivery == null) {
            return;
        }
        EngineEntity engineEntityObtain = EngineEntity.obtain();
        engineEntityObtain.d = iResponseDispatcher;
        engineEntityObtain.e = responseDelivery;
        engineEntityObtain.a = false;
        engineEntityObtain.b = response;
        engineEntityObtain.c = null;
        this.a.add(engineEntityObtain);
    }

    public void onSendDataError(ErrorResponse errorResponse, IResponseDispatcher iResponseDispatcher, ResponseDelivery responseDelivery) {
        if (errorResponse == null || iResponseDispatcher == null || responseDelivery == null) {
            return;
        }
        EngineEntity engineEntityObtain = EngineEntity.obtain();
        engineEntityObtain.d = iResponseDispatcher;
        engineEntityObtain.e = responseDelivery;
        engineEntityObtain.a = true;
        engineEntityObtain.c = errorResponse;
        engineEntityObtain.b = null;
        this.a.add(engineEntityObtain);
    }
}
