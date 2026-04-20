package io.reactivex.observables;

import io.reactivex.Observable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GroupedObservable<K, T> extends Observable<T> {
    public final Object a;

    public GroupedObservable(@Nullable K k) {
        this.a = k;
    }

    @Nullable
    public K getKey() {
        return (K) this.a;
    }
}
