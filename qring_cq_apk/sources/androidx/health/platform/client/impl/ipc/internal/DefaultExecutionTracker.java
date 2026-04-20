package androidx.health.platform.client.impl.ipc.internal;

import androidx.annotation.RestrictTo;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class DefaultExecutionTracker implements ExecutionTracker {
    public final Set a = new HashSet();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$track$0(SettableFuture settableFuture) {
        synchronized (this.a) {
            this.a.remove(settableFuture);
        }
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ExecutionTracker
    public void cancelPendingFutures(Throwable th) {
        HashSet hashSet;
        synchronized (this.a) {
            hashSet = new HashSet(this.a);
            this.a.clear();
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((SettableFuture) it.next()).setException(th);
        }
    }

    @Override // androidx.health.platform.client.impl.ipc.internal.ExecutionTracker
    public void track(final SettableFuture<?> settableFuture) {
        synchronized (this.a) {
            this.a.add(settableFuture);
            settableFuture.addListener(new Runnable() { // from class: com.realsil.sdk.bbpro.b2.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$track$0(settableFuture);
                }
            }, MoreExecutors.directExecutor());
        }
    }
}
