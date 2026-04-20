package androidx.camera.view;

import android.content.Context;
import android.view.OrientationEventListener;
import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class RotationProvider {
    public final OrientationEventListener b;
    public final Object a = new Object();
    public final Map c = new HashMap();
    public boolean d = false;

    public interface Listener {
        void onRotationChanged(int i);
    }

    public static class ListenerWrapper {
        public final Listener a;
        public final Executor b;
        public final AtomicBoolean c = new AtomicBoolean(true);

        public ListenerWrapper(Listener listener, Executor executor) {
            this.a = listener;
            this.b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRotationChanged$0(int i) {
            if (this.c.get()) {
                this.a.onRotationChanged(i);
            }
        }

        public void disable() {
            this.c.set(false);
        }

        public void onRotationChanged(final int i) {
            this.b.execute(new Runnable() { // from class: androidx.camera.view.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onRotationChanged$0(i);
                }
            });
        }
    }

    public RotationProvider(@NonNull Context context) {
        this.b = new OrientationEventListener(context) { // from class: androidx.camera.view.RotationProvider.1
            public int a = -1;

            @Override // android.view.OrientationEventListener
            public void onOrientationChanged(int i) {
                int iOrientationToSurfaceRotation;
                ArrayList arrayList;
                if (i == -1 || this.a == (iOrientationToSurfaceRotation = RotationProvider.orientationToSurfaceRotation(i))) {
                    return;
                }
                this.a = iOrientationToSurfaceRotation;
                synchronized (RotationProvider.this.a) {
                    arrayList = new ArrayList(RotationProvider.this.c.values());
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((ListenerWrapper) it.next()).onRotationChanged(iOrientationToSurfaceRotation);
                }
            }
        };
    }

    @VisibleForTesting
    public static int orientationToSurfaceRotation(int i) {
        if (i >= 315 || i < 45) {
            return 0;
        }
        if (i >= 225) {
            return 1;
        }
        return i >= 135 ? 2 : 3;
    }

    @CheckResult
    public boolean addListener(@NonNull Executor executor, @NonNull Listener listener) {
        synchronized (this.a) {
            try {
                if (!this.b.canDetectOrientation() && !this.d) {
                    return false;
                }
                this.c.put(listener, new ListenerWrapper(listener, executor));
                this.b.enable();
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeListener(@NonNull Listener listener) {
        synchronized (this.a) {
            try {
                ListenerWrapper listenerWrapper = (ListenerWrapper) this.c.get(listener);
                if (listenerWrapper != null) {
                    listenerWrapper.disable();
                    this.c.remove(listener);
                }
                if (this.c.isEmpty()) {
                    this.b.disable();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
