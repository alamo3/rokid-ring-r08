package org.greenrobot.eventbus;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
final class BackgroundPoster implements Runnable, Poster {
    public final PendingPostQueue a = new PendingPostQueue();
    public final EventBus b;
    public volatile boolean c;

    public BackgroundPoster(EventBus eventBus) {
        this.b = eventBus;
    }

    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(Subscription subscription, Object obj) {
        PendingPost pendingPostObtainPendingPost = PendingPost.obtainPendingPost(subscription, obj);
        synchronized (this) {
            try {
                this.a.enqueue(pendingPostObtainPendingPost);
                if (!this.c) {
                    this.c = true;
                    this.b.getExecutorService().execute(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostPoll;
        while (true) {
            try {
                try {
                    pendingPostPoll = this.a.poll(1000);
                } catch (InterruptedException e) {
                    this.b.getLogger().log(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                    this.c = false;
                    return;
                }
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
            if (pendingPostPoll == null) {
                synchronized (this) {
                    pendingPostPoll = this.a.poll();
                    if (pendingPostPoll == null) {
                        this.c = false;
                        this.c = false;
                        return;
                    }
                    this.c = false;
                    throw th;
                }
            }
            this.b.invokeSubscriber(pendingPostPoll);
        }
    }
}
