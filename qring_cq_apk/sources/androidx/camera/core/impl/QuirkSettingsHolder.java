package androidx.camera.core.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Observable;
import androidx.core.util.Consumer;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class QuirkSettingsHolder {
    public static final QuirkSettings b = QuirkSettings.withDefaultBehavior();
    public static final QuirkSettingsHolder c = new QuirkSettingsHolder();
    public final MutableStateObservable a = MutableStateObservable.withInitialState(b);

    public static class ObserverToConsumerAdapter<T> implements Observable.Observer<T> {
        public final Consumer a;

        public ObserverToConsumerAdapter(@NonNull Consumer<T> consumer) {
            this.a = consumer;
        }

        @Override // androidx.camera.core.impl.Observable.Observer
        public void onError(@NonNull Throwable th) {
            Logger.e("ObserverToConsumerAdapter", "Unexpected error in Observable", th);
        }

        @Override // androidx.camera.core.impl.Observable.Observer
        public void onNewData(@Nullable T t) {
            this.a.accept(t);
        }
    }

    @NonNull
    public static QuirkSettingsHolder instance() {
        return c;
    }

    @NonNull
    public QuirkSettings get() {
        try {
            return (QuirkSettings) this.a.fetchData().get();
        } catch (InterruptedException | ExecutionException e) {
            throw new AssertionError("Unexpected error in QuirkSettings StateObservable", e);
        }
    }

    public void observe(@NonNull Executor executor, @NonNull Consumer<QuirkSettings> consumer) {
        this.a.addObserver(executor, new ObserverToConsumerAdapter(consumer));
    }

    @VisibleForTesting
    public void reset() {
        this.a.removeObservers();
        this.a.setState(b);
    }

    public void set(@NonNull QuirkSettings quirkSettings) {
        this.a.setState(quirkSettings);
    }
}
