package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class MainThreadExecutor {
    public static volatile ScheduledExecutorService a;

    private MainThreadExecutor() {
    }

    public static ScheduledExecutorService getInstance() {
        if (a != null) {
            return a;
        }
        synchronized (MainThreadExecutor.class) {
            try {
                if (a == null) {
                    a = new HandlerScheduledExecutorService(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }
}
