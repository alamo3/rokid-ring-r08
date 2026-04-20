package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
final class PausableExecutorImpl implements PausableExecutor {
    public volatile boolean a;
    public final Executor b;
    public final LinkedBlockingQueue c = new LinkedBlockingQueue();

    public PausableExecutorImpl(boolean z, Executor executor) {
        this.a = z;
        this.b = executor;
    }

    private void maybeEnqueueNext() {
        if (this.a) {
            return;
        }
        Runnable runnable = (Runnable) this.c.poll();
        while (runnable != null) {
            this.b.execute(runnable);
            runnable = !this.a ? (Runnable) this.c.poll() : null;
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.c.offer(runnable);
        maybeEnqueueNext();
    }

    @Override // com.google.firebase.concurrent.PausableExecutor
    public boolean isPaused() {
        return this.a;
    }

    @Override // com.google.firebase.concurrent.PausableExecutor
    public void pause() {
        this.a = true;
    }

    @Override // com.google.firebase.concurrent.PausableExecutor
    public void resume() {
        this.a = false;
        maybeEnqueueNext();
    }
}
