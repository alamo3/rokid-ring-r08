package com.androidnetworking.core;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultExecutorSupplier implements ExecutorSupplier {
    public static final int d = (Runtime.getRuntime().availableProcessors() * 2) + 1;
    public final ANExecutor a;
    public final ANExecutor b;
    public final Executor c;

    public DefaultExecutorSupplier() {
        PriorityThreadFactory priorityThreadFactory = new PriorityThreadFactory(10);
        this.a = new ANExecutor(d, priorityThreadFactory);
        this.b = new ANExecutor(2, priorityThreadFactory);
        this.c = new MainThreadExecutor();
    }

    @Override // com.androidnetworking.core.ExecutorSupplier
    public ANExecutor forImmediateNetworkTasks() {
        return this.b;
    }

    @Override // com.androidnetworking.core.ExecutorSupplier
    public Executor forMainThreadTasks() {
        return this.c;
    }

    @Override // com.androidnetworking.core.ExecutorSupplier
    public ANExecutor forNetworkTasks() {
        return this.a;
    }
}
