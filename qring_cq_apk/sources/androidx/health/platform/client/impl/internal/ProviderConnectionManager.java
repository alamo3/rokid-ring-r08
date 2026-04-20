package androidx.health.platform.client.impl.internal;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import androidx.health.platform.client.impl.ipc.internal.ConnectionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/health/platform/client/impl/internal/ProviderConnectionManager;", "", "<init>", "()V", "Landroid/os/Looper;", "startHandlerThread", "()Landroid/os/Looper;", "Landroid/content/Context;", "context", "Landroidx/health/platform/client/impl/ipc/internal/ConnectionManager;", "getInstance", "(Landroid/content/Context;)Landroidx/health/platform/client/impl/ipc/internal/ConnectionManager;", "b", "Landroidx/health/platform/client/impl/ipc/internal/ConnectionManager;", "instance", "connect-client_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProviderConnectionManager {
    public static final ProviderConnectionManager a = new ProviderConnectionManager();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static ConnectionManager instance;

    private ProviderConnectionManager() {
    }

    private final Looper startHandlerThread() {
        HandlerThread handlerThread = new HandlerThread("ProviderConnectionManager", 9);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "handlerThread.getLooper()");
        return looper;
    }

    @NotNull
    public final ConnectionManager getInstance(@NotNull Context context) {
        ConnectionManager connectionManager;
        Intrinsics.checkNotNullParameter(context, "context");
        synchronized (this) {
            try {
                if (instance == null) {
                    instance = new ConnectionManager(context.getApplicationContext(), a.startHandlerThread());
                }
                connectionManager = instance;
                Intrinsics.checkNotNull(connectionManager);
            } catch (Throwable th) {
                throw th;
            }
        }
        return connectionManager;
    }
}
