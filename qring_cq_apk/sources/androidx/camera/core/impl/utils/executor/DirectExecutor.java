package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class DirectExecutor implements Executor {
    public static volatile DirectExecutor a;

    public static Executor getInstance() {
        if (a != null) {
            return a;
        }
        synchronized (DirectExecutor.class) {
            try {
                if (a == null) {
                    a = new DirectExecutor();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
