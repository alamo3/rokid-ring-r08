package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.DownloadListener2;
import com.liulishuo.okdownload.core.listener.DownloadListenerBunch;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadSerialQueue extends DownloadListener2 implements Runnable {
    public static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), Util.threadFactory("OkDownload DynamicSerial", false));
    public volatile boolean a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile DownloadTask d;
    public final ArrayList e;
    public DownloadListenerBunch f;

    public DownloadSerialQueue() {
        this(null);
    }

    public synchronized void enqueue(DownloadTask downloadTask) {
        this.e.add(downloadTask);
        Collections.sort(this.e);
        if (!this.c && !this.b) {
            this.b = true;
            startNewLooper();
        }
    }

    public int getWaitingTaskCount() {
        return this.e.size();
    }

    public int getWorkingTaskId() {
        if (this.d != null) {
            return this.d.getId();
        }
        return 0;
    }

    public synchronized void pause() {
        if (this.c) {
            Util.w("DownloadSerialQueue", "require pause this queue(remain " + this.e.size() + "), butit has already been paused");
            return;
        }
        this.c = true;
        if (this.d != null) {
            this.d.cancel();
            this.e.add(0, this.d);
            this.d = null;
        }
    }

    public synchronized void resume() {
        if (this.c) {
            this.c = false;
            if (!this.e.isEmpty() && !this.b) {
                this.b = true;
                startNewLooper();
            }
            return;
        }
        Util.w("DownloadSerialQueue", "require resume this queue(remain " + this.e.size() + "), but it is still running");
    }

    @Override // java.lang.Runnable
    public void run() {
        DownloadTask downloadTask;
        while (!this.a) {
            synchronized (this) {
                if (!this.e.isEmpty() && !this.c) {
                    downloadTask = (DownloadTask) this.e.remove(0);
                }
                this.d = null;
                this.b = false;
                return;
            }
            downloadTask.execute(this.f);
        }
    }

    public void setListener(DownloadListener downloadListener) {
        this.f = new DownloadListenerBunch.Builder().append(this).append(downloadListener).build();
    }

    public synchronized DownloadTask[] shutdown() {
        DownloadTask[] downloadTaskArr;
        try {
            this.a = true;
            if (this.d != null) {
                this.d.cancel();
            }
            downloadTaskArr = new DownloadTask[this.e.size()];
            this.e.toArray(downloadTaskArr);
            this.e.clear();
        } catch (Throwable th) {
            throw th;
        }
        return downloadTaskArr;
    }

    public void startNewLooper() {
        g.execute(this);
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener2, com.liulishuo.okdownload.DownloadListener
    public synchronized void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause != EndCause.CANCELED && downloadTask == this.d) {
            this.d = null;
        }
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener2, com.liulishuo.okdownload.DownloadListener
    public void taskStart(@NonNull DownloadTask downloadTask) {
        this.d = downloadTask;
    }

    public DownloadSerialQueue(DownloadListener downloadListener, ArrayList<DownloadTask> arrayList) {
        this.a = false;
        this.b = false;
        this.c = false;
        this.f = new DownloadListenerBunch.Builder().append(this).append(downloadListener).build();
        this.e = arrayList;
    }

    public DownloadSerialQueue(DownloadListener downloadListener) {
        this(downloadListener, new ArrayList());
    }
}
