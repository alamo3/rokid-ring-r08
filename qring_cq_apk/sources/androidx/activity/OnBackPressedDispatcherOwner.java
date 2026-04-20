package androidx.activity;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: loaded from: classes.dex */
public interface OnBackPressedDispatcherOwner extends LifecycleOwner {
    @NonNull
    /* synthetic */ Lifecycle getLifecycle();

    @NonNull
    OnBackPressedDispatcher getOnBackPressedDispatcher();
}
