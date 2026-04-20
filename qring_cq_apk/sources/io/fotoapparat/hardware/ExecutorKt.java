package io.fotoapparat.hardware;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u001c\u0010\f\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\"\u0010\u0014\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\u0013\"\"\u0010\u0017\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0016\u0010\u0013¨\u0006\u0018"}, d2 = {"Lkotlin/Function0;", "", "function", "executeLoggingThread", "(Lkotlin/jvm/functions/Function0;)V", "", "executeMainThread", "(Lkotlin/jvm/functions/Function0;)Z", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "a", "Ljava/util/concurrent/ExecutorService;", "loggingExecutor", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "mainThreadHandler", "c", "getPendingResultExecutor", "()Ljava/util/concurrent/ExecutorService;", "pendingResultExecutor", "d", "getFrameProcessingExecutor", "frameProcessingExecutor", "fotoapparat_release"}, k = 2, mv = {1, 4, 0})
public final class ExecutorKt {
    public static final ExecutorService a = Executors.newSingleThreadExecutor();
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final ExecutorService c = Executors.newSingleThreadExecutor();
    public static final ExecutorService d = Executors.newSingleThreadExecutor();

    public static final void executeLoggingThread(@NotNull final Function0<Unit> function) {
        Intrinsics.checkParameterIsNotNull(function, "function");
        a.execute(new Runnable() { // from class: io.fotoapparat.hardware.ExecutorKt.executeLoggingThread.1
            @Override // java.lang.Runnable
            public final void run() {
                function.invoke();
            }
        });
    }

    public static final boolean executeMainThread(@NotNull final Function0<Unit> function) {
        Intrinsics.checkParameterIsNotNull(function, "function");
        return b.post(new Runnable() { // from class: io.fotoapparat.hardware.ExecutorKt.executeMainThread.1
            @Override // java.lang.Runnable
            public final void run() {
                function.invoke();
            }
        });
    }

    public static final ExecutorService getFrameProcessingExecutor() {
        return d;
    }

    public static final ExecutorService getPendingResultExecutor() {
        return c;
    }
}
