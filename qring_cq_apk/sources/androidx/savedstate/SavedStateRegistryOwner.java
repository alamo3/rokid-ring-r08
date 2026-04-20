package androidx.savedstate;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes2.dex */
public interface SavedStateRegistryOwner extends LifecycleOwner {
    @NonNull
    /* synthetic */ Lifecycle getLifecycle();

    @NonNull
    SavedStateRegistry getSavedStateRegistry();
}
