package androidx.health.platform.client.impl.ipc.internal;

import androidx.annotation.RestrictTo;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class ConnectionConfiguration {
    public final String a;
    public final String b;
    public final String c;
    public final QueueOperation d;

    public ConnectionConfiguration(String str, String str2, String str3, QueueOperation queueOperation) {
        this.a = (String) Preconditions.checkNotNull(str);
        this.b = (String) Preconditions.checkNotNull(str2);
        this.c = (String) Preconditions.checkNotNull(str3);
        this.d = (QueueOperation) Preconditions.checkNotNull(queueOperation);
    }

    public String getBindAction() {
        return this.c;
    }

    public String getClientName() {
        return this.b;
    }

    public String getKey() {
        return String.format("%s#%s#%s", this.b, this.a, this.c);
    }

    public String getPackageName() {
        return this.a;
    }

    public QueueOperation getRefreshVersionOperation() {
        return this.d;
    }
}
