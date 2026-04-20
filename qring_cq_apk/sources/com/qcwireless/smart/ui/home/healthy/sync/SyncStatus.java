package com.qcwireless.smart.ui.home.healthy.sync;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0012"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/sync/SyncStatus;", "", "<init>", "()V", "", "a", "Z", "getSync", "()Z", "setSync", "(Z)V", "sync", "b", "getSyncSportPlus", "setSyncSportPlus", "syncSportPlus", "c", "Companion", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SyncStatus {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Lazy d = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<SyncStatus>() { // from class: com.qcwireless.smart.ui.home.healthy.sync.SyncStatus$Companion$getInstance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final SyncStatus invoke() {
            return new SyncStatus();
        }
    });

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean sync;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public boolean syncSportPlus;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/qcwireless/smart/ui/home/healthy/sync/SyncStatus$Companion;", "", "()V", "getInstance", "Lcom/qcwireless/smart/ui/home/healthy/sync/SyncStatus;", "getGetInstance", "()Lcom/qcwireless/smart/ui/home/healthy/sync/SyncStatus;", "getInstance$delegate", "Lkotlin/Lazy;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SyncStatus getGetInstance() {
            return (SyncStatus) SyncStatus.d.getValue();
        }

        private Companion() {
        }
    }

    public final boolean getSync() {
        return this.sync;
    }

    public final boolean getSyncSportPlus() {
        return this.syncSportPlus;
    }

    public final void setSync(boolean z) {
        this.sync = z;
    }

    public final void setSyncSportPlus(boolean z) {
        this.syncSportPlus = z;
    }
}
