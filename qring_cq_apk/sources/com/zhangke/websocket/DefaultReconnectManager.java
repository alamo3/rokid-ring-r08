package com.zhangke.websocket;

import com.zhangke.websocket.ReconnectManager;
import com.zhangke.websocket.util.LogUtil;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes4.dex */
public class DefaultReconnectManager implements ReconnectManager {
    public WebSocketManager b;
    public ReconnectManager.OnConnectListener c;
    public final Object a = new Object();
    public volatile boolean f = false;
    public volatile boolean g = false;
    public final ExecutorService h = Executors.newSingleThreadExecutor();
    public int i = 1;
    public int j = 1;
    public volatile boolean d = false;
    public volatile boolean e = false;

    public DefaultReconnectManager(WebSocketManager webSocketManager, ReconnectManager.OnConnectListener onConnectListener) {
        this.b = webSocketManager;
        this.c = onConnectListener;
    }

    public static /* synthetic */ int access$308(DefaultReconnectManager defaultReconnectManager) {
        int i = defaultReconnectManager.i;
        defaultReconnectManager.i = i + 1;
        return i;
    }

    public static /* synthetic */ int access$808(DefaultReconnectManager defaultReconnectManager) {
        int i = defaultReconnectManager.j;
        defaultReconnectManager.j = i + 1;
        return i;
    }

    private Runnable getReconnectRunnable() {
        return new Runnable() { // from class: com.zhangke.websocket.DefaultReconnectManager.1
            @Override // java.lang.Runnable
            public void run() {
                if (DefaultReconnectManager.this.e || DefaultReconnectManager.this.f) {
                    DefaultReconnectManager.this.d = false;
                    return;
                }
                LogUtil.d("WSDefaultRM", "开始重连:" + DefaultReconnectManager.this.i);
                DefaultReconnectManager.access$308(DefaultReconnectManager.this);
                DefaultReconnectManager.this.d = true;
                DefaultReconnectManager.this.g = false;
                try {
                    int reconnectFrequency = DefaultReconnectManager.this.b.getSetting().getReconnectFrequency();
                    int i = 0;
                    while (true) {
                        if (i >= reconnectFrequency) {
                            break;
                        }
                        i++;
                        LogUtil.i("WSDefaultRM", String.format("第%s次重连", Integer.valueOf(i)));
                        DefaultReconnectManager.this.b.reconnectOnce();
                        synchronized (DefaultReconnectManager.this.a) {
                            try {
                                DefaultReconnectManager.this.a.wait(DefaultReconnectManager.this.b.getSetting().getConnectTimeout());
                                if (DefaultReconnectManager.this.g) {
                                    LogUtil.i("WSDefaultRM", "reconnectOnce success!");
                                    DefaultReconnectManager.this.c.onConnected();
                                    LogUtil.d("WSDefaultRM", "重连结束:" + DefaultReconnectManager.this.j);
                                    DefaultReconnectManager.access$808(DefaultReconnectManager.this);
                                    DefaultReconnectManager.this.d = false;
                                    LogUtil.i("WSDefaultRM", "reconnecting = false");
                                    return;
                                }
                                if (DefaultReconnectManager.this.f) {
                                }
                            } catch (InterruptedException unused) {
                            }
                        }
                        break;
                    }
                } catch (Throwable th) {
                    LogUtil.d("WSDefaultRM", "重连结束:" + DefaultReconnectManager.this.j);
                    DefaultReconnectManager.access$808(DefaultReconnectManager.this);
                    DefaultReconnectManager.this.d = false;
                    LogUtil.i("WSDefaultRM", "reconnecting = false");
                    throw th;
                }
                LogUtil.i("WSDefaultRM", "reconnectOnce failed!");
                DefaultReconnectManager.this.c.onDisconnect();
                LogUtil.d("WSDefaultRM", "重连结束:" + DefaultReconnectManager.this.j);
                DefaultReconnectManager.access$808(DefaultReconnectManager.this);
                DefaultReconnectManager.this.d = false;
                LogUtil.i("WSDefaultRM", "reconnecting = false");
            }
        };
    }

    @Override // com.zhangke.websocket.ReconnectManager
    public void destroy() {
        this.e = true;
        stopReconnect();
        this.b = null;
    }

    @Override // com.zhangke.websocket.ReconnectManager
    public void onConnectError(Throwable th) {
        this.g = false;
        synchronized (this.a) {
            LogUtil.i("WSDefaultRM", "onConnectError(Throwable)->BLOCK.notifyAll()");
            this.a.notifyAll();
        }
    }

    @Override // com.zhangke.websocket.ReconnectManager
    public void onConnected() {
        this.g = true;
        synchronized (this.a) {
            LogUtil.i("WSDefaultRM", "onConnected()->BLOCK.notifyAll()");
            this.a.notifyAll();
        }
    }

    @Override // com.zhangke.websocket.ReconnectManager
    public boolean reconnecting() {
        return this.d;
    }

    @Override // com.zhangke.websocket.ReconnectManager
    public void startReconnect() {
        if (this.d) {
            LogUtil.i("WSDefaultRM", "Reconnecting, do not call again.");
            return;
        }
        if (this.e) {
            LogUtil.e("WSDefaultRM", "ReconnectManager is destroyed!!!");
            return;
        }
        this.f = false;
        this.d = true;
        try {
            this.h.execute(getReconnectRunnable());
        } catch (RejectedExecutionException e) {
            LogUtil.e("WSDefaultRM", "线程队列已满，无法执行此次任务。", e);
            this.d = false;
        }
    }

    @Override // com.zhangke.websocket.ReconnectManager
    public void stopReconnect() {
        this.f = true;
        ExecutorService executorService = this.h;
        if (executorService != null) {
            executorService.shutdownNow();
        }
    }
}
