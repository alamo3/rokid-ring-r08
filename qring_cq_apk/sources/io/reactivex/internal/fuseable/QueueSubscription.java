package io.reactivex.internal.fuseable;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public interface QueueSubscription<T> extends QueueFuseable<T>, Subscription {
    @Override // org.reactivestreams.Subscription
    /* synthetic */ void cancel();

    @Override // io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ void clear();

    @Override // io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ boolean isEmpty();

    @Override // io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ boolean offer(@NonNull Object obj);

    @Override // io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    /* synthetic */ boolean offer(@NonNull Object obj, @NonNull Object obj2);

    @Override // io.reactivex.internal.fuseable.QueueFuseable, io.reactivex.internal.fuseable.SimpleQueue
    @Nullable
    /* synthetic */ Object poll() throws Exception;

    @Override // org.reactivestreams.Subscription
    /* synthetic */ void request(long j);

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    /* synthetic */ int requestFusion(int i);
}
