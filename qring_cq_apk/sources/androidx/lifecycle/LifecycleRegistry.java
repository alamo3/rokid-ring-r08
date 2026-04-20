package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.Lifecycle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class LifecycleRegistry extends Lifecycle {
    public FastSafeIterableMap b;
    public Lifecycle.State c;
    public final WeakReference d;
    public int e;
    public boolean f;
    public boolean g;
    public ArrayList h;
    public final boolean i;

    public static class ObserverWithState {
        public Lifecycle.State a;
        public LifecycleEventObserver b;

        public ObserverWithState(LifecycleObserver lifecycleObserver, Lifecycle.State state) {
            this.b = Lifecycling.lifecycleEventObserver(lifecycleObserver);
            this.a = state;
        }

        public void dispatchEvent(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            this.a = LifecycleRegistry.min(this.a, targetState);
            this.b.onStateChanged(lifecycleOwner, event);
            this.a = targetState;
        }
    }

    public LifecycleRegistry(@NonNull LifecycleOwner lifecycleOwner) {
        this(lifecycleOwner, true);
    }

    private void backwardPass(LifecycleOwner lifecycleOwner) {
        Iterator<Map.Entry<K, V>> itDescendingIterator = this.b.descendingIterator();
        while (itDescendingIterator.hasNext() && !this.g) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            ObserverWithState observerWithState = (ObserverWithState) entry.getValue();
            while (observerWithState.a.compareTo(this.c) > 0 && !this.g && this.b.contains((LifecycleObserver) entry.getKey())) {
                Lifecycle.Event eventDownFrom = Lifecycle.Event.downFrom(observerWithState.a);
                if (eventDownFrom == null) {
                    throw new IllegalStateException("no event down from " + observerWithState.a);
                }
                pushParentState(eventDownFrom.getTargetState());
                observerWithState.dispatchEvent(lifecycleOwner, eventDownFrom);
                popParentState();
            }
        }
    }

    private Lifecycle.State calculateTargetState(LifecycleObserver lifecycleObserver) {
        Map.Entry entryCeil = this.b.ceil(lifecycleObserver);
        Lifecycle.State state = null;
        Lifecycle.State state2 = entryCeil != null ? ((ObserverWithState) entryCeil.getValue()).a : null;
        if (!this.h.isEmpty()) {
            state = (Lifecycle.State) this.h.get(r0.size() - 1);
        }
        return min(min(this.c, state2), state);
    }

    @NonNull
    @VisibleForTesting
    public static LifecycleRegistry createUnsafe(@NonNull LifecycleOwner lifecycleOwner) {
        return new LifecycleRegistry(lifecycleOwner, false);
    }

    @SuppressLint({"RestrictedApi"})
    private void enforceMainThreadIfNeeded(String str) {
        if (!this.i || ArchTaskExecutor.getInstance().isMainThread()) {
            return;
        }
        throw new IllegalStateException("Method " + str + " must be called on the main thread");
    }

    private void forwardPass(LifecycleOwner lifecycleOwner) {
        SafeIterableMap<K, V>.IteratorWithAdditions iteratorWithAdditions = this.b.iteratorWithAdditions();
        while (iteratorWithAdditions.hasNext() && !this.g) {
            Map.Entry next = iteratorWithAdditions.next();
            ObserverWithState observerWithState = (ObserverWithState) next.getValue();
            while (observerWithState.a.compareTo(this.c) < 0 && !this.g && this.b.contains((LifecycleObserver) next.getKey())) {
                pushParentState(observerWithState.a);
                Lifecycle.Event eventUpFrom = Lifecycle.Event.upFrom(observerWithState.a);
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + observerWithState.a);
                }
                observerWithState.dispatchEvent(lifecycleOwner, eventUpFrom);
                popParentState();
            }
        }
    }

    private boolean isSynced() {
        if (this.b.size() == 0) {
            return true;
        }
        Lifecycle.State state = ((ObserverWithState) this.b.eldest().getValue()).a;
        Lifecycle.State state2 = ((ObserverWithState) this.b.newest().getValue()).a;
        return state == state2 && this.c == state2;
    }

    public static Lifecycle.State min(@NonNull Lifecycle.State state, @Nullable Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    private void moveToState(Lifecycle.State state) {
        Lifecycle.State state2 = this.c;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            throw new IllegalStateException("no event down from " + this.c);
        }
        this.c = state;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        sync();
        this.f = false;
        if (this.c == Lifecycle.State.DESTROYED) {
            this.b = new FastSafeIterableMap();
        }
    }

    private void popParentState() {
        this.h.remove(r0.size() - 1);
    }

    private void pushParentState(Lifecycle.State state) {
        this.h.add(state);
    }

    private void sync() {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.d.get();
        if (lifecycleOwner == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!isSynced()) {
            this.g = false;
            if (this.c.compareTo(((ObserverWithState) this.b.eldest().getValue()).a) < 0) {
                backwardPass(lifecycleOwner);
            }
            Map.Entry<K, V> entryNewest = this.b.newest();
            if (!this.g && entryNewest != 0 && this.c.compareTo(((ObserverWithState) entryNewest.getValue()).a) > 0) {
                forwardPass(lifecycleOwner);
            }
        }
        this.g = false;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void addObserver(@NonNull LifecycleObserver lifecycleObserver) {
        LifecycleOwner lifecycleOwner;
        enforceMainThreadIfNeeded("addObserver");
        Lifecycle.State state = this.c;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        ObserverWithState observerWithState = new ObserverWithState(lifecycleObserver, state2);
        if (((ObserverWithState) this.b.putIfAbsent(lifecycleObserver, observerWithState)) == null && (lifecycleOwner = (LifecycleOwner) this.d.get()) != null) {
            boolean z = this.e != 0 || this.f;
            Lifecycle.State stateCalculateTargetState = calculateTargetState(lifecycleObserver);
            this.e++;
            while (observerWithState.a.compareTo(stateCalculateTargetState) < 0 && this.b.contains(lifecycleObserver)) {
                pushParentState(observerWithState.a);
                Lifecycle.Event eventUpFrom = Lifecycle.Event.upFrom(observerWithState.a);
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + observerWithState.a);
                }
                observerWithState.dispatchEvent(lifecycleOwner, eventUpFrom);
                popParentState();
                stateCalculateTargetState = calculateTargetState(lifecycleObserver);
            }
            if (!z) {
                sync();
            }
            this.e--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    @NonNull
    public Lifecycle.State getCurrentState() {
        return this.c;
    }

    public int getObserverCount() {
        enforceMainThreadIfNeeded("getObserverCount");
        return this.b.size();
    }

    public void handleLifecycleEvent(@NonNull Lifecycle.Event event) {
        enforceMainThreadIfNeeded("handleLifecycleEvent");
        moveToState(event.getTargetState());
    }

    @MainThread
    @Deprecated
    public void markState(@NonNull Lifecycle.State state) {
        enforceMainThreadIfNeeded("markState");
        setCurrentState(state);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void removeObserver(@NonNull LifecycleObserver lifecycleObserver) {
        enforceMainThreadIfNeeded("removeObserver");
        this.b.remove(lifecycleObserver);
    }

    @MainThread
    public void setCurrentState(@NonNull Lifecycle.State state) {
        enforceMainThreadIfNeeded("setCurrentState");
        moveToState(state);
    }

    private LifecycleRegistry(@NonNull LifecycleOwner lifecycleOwner, boolean z) {
        this.b = new FastSafeIterableMap();
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = new ArrayList();
        this.d = new WeakReference(lifecycleOwner);
        this.c = Lifecycle.State.INITIALIZED;
        this.i = z;
    }
}
