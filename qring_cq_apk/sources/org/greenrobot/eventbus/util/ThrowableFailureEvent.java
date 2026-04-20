package org.greenrobot.eventbus.util;

/* JADX INFO: loaded from: classes5.dex */
public class ThrowableFailureEvent implements HasExecutionScope {
    public final Throwable a;
    public final boolean b;
    public Object c;

    public ThrowableFailureEvent(Throwable th) {
        this.a = th;
        this.b = false;
    }

    @Override // org.greenrobot.eventbus.util.HasExecutionScope
    public Object getExecutionScope() {
        return this.c;
    }

    public Throwable getThrowable() {
        return this.a;
    }

    public boolean isSuppressErrorUi() {
        return this.b;
    }

    @Override // org.greenrobot.eventbus.util.HasExecutionScope
    public void setExecutionScope(Object obj) {
        this.c = obj;
    }

    public ThrowableFailureEvent(Throwable th, boolean z) {
        this.a = th;
        this.b = z;
    }
}
