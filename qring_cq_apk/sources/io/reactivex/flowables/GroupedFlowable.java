package io.reactivex.flowables;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public abstract class GroupedFlowable<K, T> extends Flowable<T> {
    public final Object b;

    public GroupedFlowable(@Nullable K k) {
        this.b = k;
    }

    @Nullable
    public K getKey() {
        return (K) this.b;
    }
}
