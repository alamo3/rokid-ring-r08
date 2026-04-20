package com.zhangke.websocket.dispatcher;

import android.os.Process;
import com.zhangke.websocket.dispatcher.ResponseProcessEngine;
import com.zhangke.websocket.util.LogUtil;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public class EngineThread extends Thread {
    public String a = "WSEngineThread";
    public ArrayBlockingQueue b = new ArrayBlockingQueue(10);
    public ExecutorService c;
    public boolean d;

    public void add(final ResponseProcessEngine.EngineEntity engineEntity) {
        if (this.b.offer(engineEntity)) {
            return;
        }
        LogUtil.e(this.a, "Offer response to Engine failed!start an thread to put.");
        if (this.c == null) {
            this.c = Executors.newCachedThreadPool();
        }
        this.c.execute(new Runnable() { // from class: com.zhangke.websocket.dispatcher.EngineThread.1
            @Override // java.lang.Runnable
            public void run() {
                if (EngineThread.this.d) {
                    return;
                }
                try {
                    EngineThread.this.b.put(engineEntity);
                } catch (Exception e) {
                    if (EngineThread.this.d) {
                        LogUtil.e(EngineThread.this.a, "put response failed!", e);
                    } else {
                        EngineThread.this.interrupt();
                    }
                }
            }
        });
    }

    public void quit() {
        this.d = true;
        this.b.clear();
        interrupt();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        super.run();
        Process.setThreadPriority(10);
        while (!this.d) {
            try {
                ResponseProcessEngine.EngineEntity engineEntity = (ResponseProcessEngine.EngineEntity) this.b.take();
                if (engineEntity.a) {
                    engineEntity.d.onSendDataError(engineEntity.c, engineEntity.e);
                } else {
                    engineEntity.b.onResponse(engineEntity.d, engineEntity.e);
                }
                ResponseProcessEngine.EngineEntity.release(engineEntity);
            } catch (InterruptedException unused) {
                if (this.d) {
                    return;
                }
            } catch (Exception e) {
                LogUtil.e(this.a, "run()->Exception", e);
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        this.d = false;
        super.start();
    }
}
