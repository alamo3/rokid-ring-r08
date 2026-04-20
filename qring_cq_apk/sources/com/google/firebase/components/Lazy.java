package com.google.firebase.components;

import androidx.annotation.VisibleForTesting;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public class Lazy<T> implements Provider<T> {
    public static final Object c = new Object();
    public volatile Object a;
    public volatile Provider b;

    public Lazy(T t) {
        this.a = c;
        this.a = t;
    }

    @Override // com.google.firebase.inject.Provider
    public T get() {
        Object obj = (T) this.a;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.a;
                    if (obj == obj2) {
                        obj = (T) this.b.get();
                        this.a = obj;
                        this.b = null;
                    }
                } finally {
                }
            }
        }
        return (T) obj;
    }

    @VisibleForTesting
    public boolean isInitialized() {
        return this.a != c;
    }

    public Lazy(Provider<T> provider) {
        this.a = c;
        this.b = provider;
    }
}
