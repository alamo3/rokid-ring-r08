package io.reactivex.internal.fuseable;

import io.reactivex.FlowableSubscriber;
import io.reactivex.annotations.NonNull;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes3.dex */
public interface ConditionalSubscriber<T> extends FlowableSubscriber<T> {
    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* synthetic */ void onComplete();

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* synthetic */ void onError(Throwable th);

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* synthetic */ void onNext(Object obj);

    @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
    /* synthetic */ void onSubscribe(@NonNull Subscription subscription);

    boolean tryOnNext(T t);
}
