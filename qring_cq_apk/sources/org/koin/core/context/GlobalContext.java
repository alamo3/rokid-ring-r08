package org.koin.core.context;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.koin.core.KoinApplication;
import org.koin.core.error.KoinAppAlreadyStartedException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\u0003R$\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0006\"\u0004\b\u0010\u0010\u000b¨\u0006\u0012"}, d2 = {"Lorg/koin/core/context/GlobalContext;", "", "<init>", "()V", "Lorg/koin/core/KoinApplication;", "get", "()Lorg/koin/core/KoinApplication;", "getOrNull", "koinApplication", "", "start", "(Lorg/koin/core/KoinApplication;)V", "stop", "a", "Lorg/koin/core/KoinApplication;", "getApp$koin_core", "setApp$koin_core", "app", "koin-core"}, k = 1, mv = {1, 4, 0})
public final class GlobalContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static KoinApplication app;
    public static final GlobalContext b = new GlobalContext();

    private GlobalContext() {
    }

    @JvmStatic
    @NotNull
    public static final KoinApplication get() {
        KoinApplication koinApplication = app;
        if (koinApplication != null) {
            return koinApplication;
        }
        throw new IllegalStateException("KoinApplication has not been started");
    }

    @JvmStatic
    @Nullable
    public static final KoinApplication getOrNull() {
        return app;
    }

    @JvmStatic
    public static final void start(@NotNull KoinApplication koinApplication) throws KoinAppAlreadyStartedException {
        Intrinsics.checkParameterIsNotNull(koinApplication, "koinApplication");
        if (app != null) {
            throw new KoinAppAlreadyStartedException("A Koin Application has already been started");
        }
        app = koinApplication;
    }

    @JvmStatic
    public static final void stop() {
        synchronized (b) {
            try {
                KoinApplication koinApplication = app;
                if (koinApplication != null) {
                    koinApplication.close();
                }
                app = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Nullable
    public final KoinApplication getApp$koin_core() {
        return app;
    }

    public final void setApp$koin_core(@Nullable KoinApplication koinApplication) {
        app = koinApplication;
    }
}
