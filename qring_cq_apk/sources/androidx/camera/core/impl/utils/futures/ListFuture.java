package androidx.camera.core.impl.utils.futures;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
class ListFuture<V> implements ListenableFuture<List<V>> {
    public List a;
    public List b;
    public final boolean c;
    public final AtomicInteger d;
    public final ListenableFuture e = CallbackToFutureAdapter.getFuture(new CallbackToFutureAdapter.Resolver<List<V>>() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.1
        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(@NonNull CallbackToFutureAdapter.Completer<List<V>> completer) {
            Preconditions.checkState(ListFuture.this.f == null, "The result can only set once!");
            ListFuture.this.f = completer;
            return "ListFuture[" + this + "]";
        }
    });
    public CallbackToFutureAdapter.Completer f;

    public ListFuture(@NonNull List<? extends ListenableFuture<? extends V>> list, boolean z, @NonNull Executor executor) {
        this.a = (List) Preconditions.checkNotNull(list);
        this.b = new ArrayList(list.size());
        this.c = z;
        this.d = new AtomicInteger(list.size());
        init(executor);
    }

    private void callAllGets() throws InterruptedException {
        List<ListenableFuture> list = this.a;
        if (list == null || isDone()) {
            return;
        }
        for (ListenableFuture listenableFuture : list) {
            while (!listenableFuture.isDone()) {
                try {
                    listenableFuture.get();
                } catch (Error e) {
                    throw e;
                } catch (InterruptedException e2) {
                    throw e2;
                } catch (Throwable unused) {
                    if (this.c) {
                        return;
                    }
                }
            }
        }
    }

    private void init(@NonNull Executor executor) {
        addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.2
            @Override // java.lang.Runnable
            public void run() {
                ListFuture listFuture = ListFuture.this;
                listFuture.b = null;
                listFuture.a = null;
            }
        }, CameraXExecutors.directExecutor());
        if (this.a.isEmpty()) {
            this.f.set(new ArrayList(this.b));
            return;
        }
        for (int i = 0; i < this.a.size(); i++) {
            this.b.add(null);
        }
        List list = this.a;
        for (final int i2 = 0; i2 < list.size(); i2++) {
            final ListenableFuture listenableFuture = (ListenableFuture) list.get(i2);
            listenableFuture.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ListFuture.3
                @Override // java.lang.Runnable
                public void run() {
                    ListFuture.this.setOneValue(i2, listenableFuture);
                }
            }, executor);
        }
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(@NonNull Runnable runnable, @NonNull Executor executor) {
        this.e.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        List list = this.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((ListenableFuture) it.next()).cancel(z);
            }
        }
        return this.e.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.e.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.e.isDone();
    }

    public void setOneValue(int i, @NonNull Future<? extends V> future) {
        CallbackToFutureAdapter.Completer completer;
        ArrayList arrayList;
        int iDecrementAndGet;
        List list = this.b;
        if (isDone() || list == null) {
            Preconditions.checkState(this.c, "Future was done before all dependencies completed");
            return;
        }
        try {
            try {
                try {
                    try {
                        Preconditions.checkState(future.isDone(), "Tried to set value from future which is not done");
                        list.set(i, Futures.getUninterruptibly(future));
                        iDecrementAndGet = this.d.decrementAndGet();
                        Preconditions.checkState(iDecrementAndGet >= 0, "Less than 0 remaining futures");
                    } catch (Error e) {
                        this.f.setException(e);
                        int iDecrementAndGet2 = this.d.decrementAndGet();
                        Preconditions.checkState(iDecrementAndGet2 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet2 == 0) {
                            List list2 = this.b;
                            if (list2 != null) {
                                completer = this.f;
                                arrayList = new ArrayList(list2);
                            }
                            Preconditions.checkState(isDone());
                        }
                        return;
                    } catch (CancellationException unused) {
                        if (this.c) {
                            cancel(false);
                        }
                        int iDecrementAndGet3 = this.d.decrementAndGet();
                        Preconditions.checkState(iDecrementAndGet3 >= 0, "Less than 0 remaining futures");
                        if (iDecrementAndGet3 == 0) {
                            List list3 = this.b;
                            if (list3 != null) {
                                completer = this.f;
                                arrayList = new ArrayList(list3);
                            }
                            Preconditions.checkState(isDone());
                        }
                        return;
                    }
                } catch (ExecutionException e2) {
                    if (this.c) {
                        this.f.setException(e2.getCause());
                    }
                    int iDecrementAndGet4 = this.d.decrementAndGet();
                    Preconditions.checkState(iDecrementAndGet4 >= 0, "Less than 0 remaining futures");
                    if (iDecrementAndGet4 == 0) {
                        List list4 = this.b;
                        if (list4 != null) {
                            completer = this.f;
                            arrayList = new ArrayList(list4);
                        }
                        Preconditions.checkState(isDone());
                    }
                    return;
                }
            } catch (RuntimeException e3) {
                if (this.c) {
                    this.f.setException(e3);
                }
                int iDecrementAndGet5 = this.d.decrementAndGet();
                Preconditions.checkState(iDecrementAndGet5 >= 0, "Less than 0 remaining futures");
                if (iDecrementAndGet5 == 0) {
                    List list5 = this.b;
                    if (list5 != null) {
                        completer = this.f;
                        arrayList = new ArrayList(list5);
                    }
                    Preconditions.checkState(isDone());
                }
                return;
            }
            if (iDecrementAndGet == 0) {
                List list6 = this.b;
                if (list6 != null) {
                    completer = this.f;
                    arrayList = new ArrayList(list6);
                    completer.set(arrayList);
                    return;
                }
                Preconditions.checkState(isDone());
            }
        } catch (Throwable th) {
            int iDecrementAndGet6 = this.d.decrementAndGet();
            Preconditions.checkState(iDecrementAndGet6 >= 0, "Less than 0 remaining futures");
            if (iDecrementAndGet6 == 0) {
                List list7 = this.b;
                if (list7 != null) {
                    this.f.set(new ArrayList(list7));
                } else {
                    Preconditions.checkState(isDone());
                }
            }
            throw th;
        }
    }

    @Override // java.util.concurrent.Future
    @Nullable
    public List<V> get() throws ExecutionException, InterruptedException {
        callAllGets();
        return (List) this.e.get();
    }

    @Override // java.util.concurrent.Future
    public List<V> get(long j, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (List) this.e.get(j, timeUnit);
    }
}
