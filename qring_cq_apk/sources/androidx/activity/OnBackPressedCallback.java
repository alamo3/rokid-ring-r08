package androidx.activity;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class OnBackPressedCallback {
    public boolean a;
    public CopyOnWriteArrayList b = new CopyOnWriteArrayList();

    public OnBackPressedCallback(boolean z) {
        this.a = z;
    }

    public void addCancellable(@NonNull Cancellable cancellable) {
        this.b.add(cancellable);
    }

    @MainThread
    public abstract void handleOnBackPressed();

    @MainThread
    public final boolean isEnabled() {
        return this.a;
    }

    @MainThread
    public final void remove() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((Cancellable) it.next()).cancel();
        }
    }

    public void removeCancellable(@NonNull Cancellable cancellable) {
        this.b.remove(cancellable);
    }

    @MainThread
    public final void setEnabled(boolean z) {
        this.a = z;
    }
}
