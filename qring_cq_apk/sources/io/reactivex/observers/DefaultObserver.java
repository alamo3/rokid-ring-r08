package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.EndConsumerHelper;

/* JADX INFO: loaded from: classes5.dex */
public abstract class DefaultObserver<T> implements Observer<T> {
    public Disposable a;

    public final void cancel() {
        Disposable disposable = this.a;
        this.a = DisposableHelper.DISPOSED;
        disposable.dispose();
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
        if (EndConsumerHelper.validate(this.a, disposable, getClass())) {
            this.a = disposable;
            onStart();
        }
    }
}
