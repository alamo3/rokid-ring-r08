package com.zhangke.websocket;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.zhangke.websocket.request.Request;
import com.zhangke.websocket.util.LogUtil;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public class WebSocketEngine {
    public OptionThread a;

    public static class OptionHandler extends Handler {
        private OptionHandler() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
        }
    }

    public class OptionThread extends Thread {
        public OptionHandler a;

        private OptionThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            Looper.prepare();
            this.a = new OptionHandler();
            Looper.loop();
        }
    }

    public static class ReRunnable implements Runnable {
        public static Queue d = new ArrayDeque(10);
        public int a;
        public WebSocketWrapper b;
        public Request c;

        private ReRunnable() {
        }

        public static ReRunnable obtain() {
            ReRunnable reRunnable = (ReRunnable) d.poll();
            return reRunnable == null ? new ReRunnable() : reRunnable;
        }

        public void release() {
            d.offer(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            try {
                WebSocketWrapper webSocketWrapper = this.b;
                if (webSocketWrapper != null && ((i = this.a) != 0 || this.c != null)) {
                    if (i == 0) {
                        webSocketWrapper.send(this.c);
                    } else if (i == 1) {
                        webSocketWrapper.reconnect();
                    } else if (i == 2) {
                        webSocketWrapper.disConnect();
                    } else if (i == 3) {
                        webSocketWrapper.destroy();
                    }
                    this.b = null;
                    this.c = null;
                    release();
                }
            } finally {
                this.b = null;
                this.c = null;
                release();
            }
        }
    }

    public WebSocketEngine() {
        OptionThread optionThread = new OptionThread();
        this.a = optionThread;
        optionThread.start();
    }

    public void connect(WebSocketWrapper webSocketWrapper, SocketWrapperListener socketWrapperListener) {
        if (this.a.a == null) {
            socketWrapperListener.onConnectFailed(new Exception("WebSocketEngine not start!"));
            return;
        }
        ReRunnable reRunnableObtain = ReRunnable.obtain();
        reRunnableObtain.a = 1;
        reRunnableObtain.b = webSocketWrapper;
        this.a.a.post(reRunnableObtain);
    }

    public void destroy() {
        OptionThread optionThread = this.a;
        if (optionThread == null || optionThread.a == null) {
            return;
        }
        this.a.a.sendEmptyMessage(1);
    }

    public void destroyWebSocket(WebSocketWrapper webSocketWrapper) {
        if (this.a.a == null) {
            LogUtil.e("WSWebSocketEngine", "WebSocketEngine not start!");
            return;
        }
        ReRunnable reRunnableObtain = ReRunnable.obtain();
        reRunnableObtain.a = 3;
        reRunnableObtain.b = webSocketWrapper;
        this.a.a.post(reRunnableObtain);
    }

    public void disConnect(WebSocketWrapper webSocketWrapper, SocketWrapperListener socketWrapperListener) {
        if (this.a.a == null) {
            LogUtil.e("WSWebSocketEngine", "WebSocketEngine not start!");
            return;
        }
        ReRunnable reRunnableObtain = ReRunnable.obtain();
        reRunnableObtain.a = 2;
        reRunnableObtain.b = webSocketWrapper;
        this.a.a.post(reRunnableObtain);
    }

    public void sendRequest(WebSocketWrapper webSocketWrapper, Request request, SocketWrapperListener socketWrapperListener) {
        if (this.a.a == null) {
            socketWrapperListener.onSendDataError(request, 2, null);
            return;
        }
        ReRunnable reRunnableObtain = ReRunnable.obtain();
        reRunnableObtain.a = 0;
        reRunnableObtain.c = request;
        reRunnableObtain.b = webSocketWrapper;
        this.a.a.post(reRunnableObtain);
    }
}
