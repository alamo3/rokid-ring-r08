package com.liulishuo.okdownload.core.breakpoint;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.breakpoint.RemitSyncExecutor;

/* JADX INFO: loaded from: classes4.dex */
class RemitSyncToDBHelper {
    public final RemitSyncExecutor a;
    public long b;

    public RemitSyncToDBHelper(@NonNull RemitSyncExecutor.RemitAgent remitAgent) {
        this(new RemitSyncExecutor(remitAgent));
    }

    public void discard(int i) {
        this.a.removePostWithId(i);
        this.a.postRemoveInfo(i);
    }

    public void endAndEnsureToDB(int i) {
        this.a.removePostWithId(i);
        try {
            if (this.a.isFreeToDatabase(i)) {
                return;
            }
            this.a.postSync(i);
        } finally {
            this.a.postRemoveFreeId(i);
        }
    }

    public boolean isNotFreeToDatabase(int i) {
        return !this.a.isFreeToDatabase(i);
    }

    public void onTaskStart(int i) {
        this.a.removePostWithId(i);
        this.a.postSyncInfoDelay(i, this.b);
    }

    public void shutdown() {
        this.a.shutdown();
    }

    public RemitSyncToDBHelper(@NonNull RemitSyncExecutor remitSyncExecutor) {
        this.a = remitSyncExecutor;
        this.b = 1500L;
    }
}
