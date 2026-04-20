package androidx.camera.core.processing;

import androidx.camera.core.processing.SurfaceEdge;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements Runnable {
    public final /* synthetic */ SurfaceEdge.SettableSurface a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.close();
    }
}
