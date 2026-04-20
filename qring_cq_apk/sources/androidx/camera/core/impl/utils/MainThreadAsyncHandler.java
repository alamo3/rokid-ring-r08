package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.core.os.HandlerCompat;

/* JADX INFO: loaded from: classes.dex */
public final class MainThreadAsyncHandler {
    public static volatile Handler a;

    private MainThreadAsyncHandler() {
    }

    @NonNull
    public static Handler getInstance() {
        if (a != null) {
            return a;
        }
        synchronized (MainThreadAsyncHandler.class) {
            try {
                if (a == null) {
                    a = HandlerCompat.createAsync(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return a;
    }
}
