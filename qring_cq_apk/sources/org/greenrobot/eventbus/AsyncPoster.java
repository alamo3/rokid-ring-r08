package org.greenrobot.eventbus;

/* JADX INFO: loaded from: classes5.dex */
class AsyncPoster implements Runnable, Poster {
    public final PendingPostQueue a = new PendingPostQueue();
    public final EventBus b;

    public AsyncPoster(EventBus eventBus) {
        this.b = eventBus;
    }

    @Override // org.greenrobot.eventbus.Poster
    public void enqueue(Subscription subscription, Object obj) {
        this.a.enqueue(PendingPost.obtainPendingPost(subscription, obj));
        this.b.getExecutorService().execute(this);
    }

    @Override // java.lang.Runnable
    public void run() {
        PendingPost pendingPostPoll = this.a.poll();
        if (pendingPostPoll == null) {
            throw new IllegalStateException("No pending post available");
        }
        this.b.invokeSubscriber(pendingPostPoll);
    }
}
