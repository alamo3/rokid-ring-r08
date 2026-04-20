package androidx.health.platform.client.impl.ipc.internal;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes2.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class ListenerKey {
    public final Object a;

    public ListenerKey(Object obj) {
        this.a = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ListenerKey)) {
            return false;
        }
        return this.a.equals((ListenerKey) obj);
    }

    public int hashCode() {
        return System.identityHashCode(this.a);
    }

    public String toString() {
        return String.valueOf(this.a);
    }
}
