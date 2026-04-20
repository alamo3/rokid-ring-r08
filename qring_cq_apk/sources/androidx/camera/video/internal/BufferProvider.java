package androidx.camera.video.internal;

import androidx.annotation.NonNull;
import androidx.camera.core.impl.Observable;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface BufferProvider<T> extends Observable<State> {

    public enum State {
        ACTIVE,
        INACTIVE
    }

    @NonNull
    ListenableFuture<T> acquireBuffer();

    @Override // androidx.camera.core.impl.Observable
    /* synthetic */ void addObserver(@NonNull Executor executor, @NonNull Observable.Observer<? super State> observer);

    @Override // androidx.camera.core.impl.Observable
    @NonNull
    /* synthetic */ ListenableFuture<State> fetchData();

    @Override // androidx.camera.core.impl.Observable
    /* synthetic */ void removeObserver(@NonNull Observable.Observer<? super State> observer);
}
