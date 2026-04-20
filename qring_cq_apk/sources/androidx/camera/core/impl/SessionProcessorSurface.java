package androidx.camera.core.impl;

import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.utils.futures.Futures;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public final class SessionProcessorSurface extends DeferrableSurface {
    public final Surface o;
    public final int p;

    public SessionProcessorSurface(@NonNull Surface surface, int i) {
        this.o = surface;
        this.p = i;
    }

    public int getOutputConfigId() {
        return this.p;
    }

    @Override // androidx.camera.core.impl.DeferrableSurface
    @NonNull
    public ListenableFuture<Surface> provideSurface() {
        return Futures.immediateFuture(this.o);
    }
}
