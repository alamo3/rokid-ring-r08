package io.reactivex.internal.observers;

/* JADX INFO: loaded from: classes5.dex */
public final class BlockingLastObserver<T> extends BlockingBaseObserver<T> {
    @Override // io.reactivex.internal.observers.BlockingBaseObserver, io.reactivex.Observer
    public void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }

    @Override // io.reactivex.internal.observers.BlockingBaseObserver, io.reactivex.Observer
    public void onNext(T t) {
        this.a = t;
    }
}
