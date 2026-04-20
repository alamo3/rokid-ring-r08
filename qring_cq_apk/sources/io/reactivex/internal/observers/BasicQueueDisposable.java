package io.reactivex.internal.observers;

import io.reactivex.annotations.Nullable;
import io.reactivex.internal.fuseable.QueueDisposable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BasicQueueDisposable<T> implements QueueDisposable<T> {
    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    public abstract /* synthetic */ void clear();

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.disposables.Disposable
    public abstract /* synthetic */ void dispose();

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.disposables.Disposable
    public abstract /* synthetic */ boolean isDisposed();

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    public abstract /* synthetic */ boolean isEmpty();

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    public abstract /* synthetic */ Object poll() throws Exception;

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.internal.fuseable.QueueFuseable
    public abstract /* synthetic */ int requestFusion(int i);

    @Override // io.reactivex.internal.fuseable.QueueDisposable, io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called");
    }
}
