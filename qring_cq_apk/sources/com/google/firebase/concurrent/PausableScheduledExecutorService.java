package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public interface PausableScheduledExecutorService extends ScheduledExecutorService, PausableExecutorService {
    @Override // com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    /* synthetic */ boolean isPaused();

    @Override // com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    /* synthetic */ void pause();

    @Override // com.google.firebase.concurrent.PausableExecutorService, com.google.firebase.concurrent.PausableExecutor
    /* synthetic */ void resume();
}
