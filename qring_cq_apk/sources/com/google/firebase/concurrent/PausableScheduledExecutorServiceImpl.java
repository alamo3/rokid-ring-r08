package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class PausableScheduledExecutorServiceImpl extends DelegatingScheduledExecutorService implements PausableScheduledExecutorService {
    public final PausableExecutorService c;

    public PausableScheduledExecutorServiceImpl(PausableExecutorService pausableExecutorService, ScheduledExecutorService scheduledExecutorService) {
        super(pausableExecutorService, scheduledExecutorService);
        this.c = pausableExecutorService;
    }

    @Override // com.google.firebase.concurrent.PausableScheduledExecutorService, com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    public boolean isPaused() {
        return this.c.isPaused();
    }

    @Override // com.google.firebase.concurrent.PausableScheduledExecutorService, com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    public void pause() {
        this.c.pause();
    }

    @Override // com.google.firebase.concurrent.PausableScheduledExecutorService, com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    public void resume() {
        this.c.resume();
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledExecutorService, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.firebase.concurrent.DelegatingScheduledExecutorService, java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }
}
