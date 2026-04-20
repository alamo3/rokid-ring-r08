package io.reactivex.observers;

import io.reactivex.MaybeObserver;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DisposableMaybeObserver<T> implements MaybeObserver<T>, Disposable {
    public final AtomicReference a = new AtomicReference();

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.dispose(this.a);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.MaybeObserver
    public abstract /* synthetic */ void onComplete();

    @Override // io.reactivex.MaybeObserver
    public abstract /* synthetic */ void onError(@NonNull Throwable th);

    public void onStart() {
    }

    @Override // io.reactivex.MaybeObserver
    public final void onSubscribe(@NonNull Disposable disposable) {
        if (EndConsumerHelper.setOnce((AtomicReference<Disposable>) this.a, disposable, getClass())) {
            onStart();
        }
    }

    @Override // io.reactivex.MaybeObserver
    public abstract /* synthetic */ void onSuccess(@NonNull Object obj);
}
