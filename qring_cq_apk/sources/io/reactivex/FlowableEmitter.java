package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Cancellable;

/* JADX INFO: loaded from: classes4.dex */
public interface FlowableEmitter<T> extends Emitter<T> {
    boolean isCancelled();

    @Override // io.reactivex.Emitter
    /* synthetic */ void onComplete();

    @Override // io.reactivex.Emitter
    /* synthetic */ void onError(@NonNull Throwable th);

    @Override // io.reactivex.Emitter
    /* synthetic */ void onNext(@NonNull Object obj);

    long requested();

    @NonNull
    FlowableEmitter<T> serialize();

    void setCancellable(@Nullable Cancellable cancellable);

    void setDisposable(@Nullable Disposable disposable);

    boolean tryOnError(@NonNull Throwable th);
}
