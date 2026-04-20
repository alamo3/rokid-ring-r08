package androidx.camera.view;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.arch.core.util.Function;
import androidx.camera.core.impl.utils.Threads;
import androidx.camera.core.impl.utils.futures.Futures;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Pair;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
class PendingValue<T> {
    public Pair a;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$setValue$0(Object obj, CallbackToFutureAdapter.Completer completer) throws Exception {
        Pair pair = this.a;
        if (pair != null) {
            CallbackToFutureAdapter.Completer completer2 = (CallbackToFutureAdapter.Completer) pair.a;
            Objects.requireNonNull(completer2);
            completer2.setCancelled();
        }
        this.a = new Pair(completer, obj);
        return "PendingValue " + obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @MainThread
    public void propagateIfHasValue(Function<T, ListenableFuture<Void>> function) {
        Threads.checkMainThread();
        Pair pair = this.a;
        if (pair != null) {
            ListenableFuture listenableFuture = (ListenableFuture) function.apply(pair.b);
            CallbackToFutureAdapter.Completer completer = (CallbackToFutureAdapter.Completer) this.a.a;
            Objects.requireNonNull(completer);
            Futures.propagate(listenableFuture, completer);
            this.a = null;
        }
    }

    @MainThread
    public ListenableFuture<Void> setValue(@NonNull final T t) {
        Threads.checkMainThread();
        return CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.view.e
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return this.a.lambda$setValue$0(t, completer);
            }
        });
    }
}
