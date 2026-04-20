package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ListCompositeDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.EndConsumerHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ResourceObserver<T> implements Observer<T>, Disposable {
    public final AtomicReference a = new AtomicReference();
    public final ListCompositeDisposable b = new ListCompositeDisposable();

    public final void add(@NonNull Disposable disposable) {
        ObjectHelper.requireNonNull(disposable, "resource is null");
        this.b.add(disposable);
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        if (DisposableHelper.dispose(this.a)) {
            this.b.dispose();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed((Disposable) this.a.get());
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
    public final void onSubscribe(Disposable disposable) {
        if (EndConsumerHelper.setOnce((AtomicReference<Disposable>) this.a, disposable, getClass())) {
            onStart();
        }
    }
}
