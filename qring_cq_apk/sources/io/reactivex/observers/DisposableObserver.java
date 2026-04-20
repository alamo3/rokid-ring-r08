package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DisposableObserver<T> implements Observer<T>, Disposable {
    public final AtomicReference a = new AtomicReference();

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.dispose(this.a);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.get() == DisposableHelper.DISPOSED;
    }

    @Override // io.reactivex.Observer
    public abstract /* synthetic */ void onComplete();

    @Override // io.reactivex.Observer
    public abstract /* synthetic */ void onError(@NonNull Throwable th);

    @Override // io.reactivex.Observer
    public abstract /* synthetic */ void onNext(@NonNull Object obj);

    public void onStart() {
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(@NonNull Disposable disposable) {
        if (EndConsumerHelper.setOnce((AtomicReference<Disposable>) this.a, disposable, getClass())) {
            onStart();
        }
    }
}
