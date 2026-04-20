package com.qcwireless.smart.base.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R(\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/base/event/RefreshEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "Ljava/lang/Class;", "activityClass", "<init>", "(Ljava/lang/Class;)V", "a", "Ljava/lang/Class;", "getActivityClass", "()Ljava/lang/Class;", "setActivityClass", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class RefreshEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Class activityClass;

    public RefreshEvent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Nullable
    public final Class<?> getActivityClass() {
        return this.activityClass;
    }

    public final void setActivityClass(@Nullable Class<?> cls) {
        this.activityClass = cls;
    }

    public RefreshEvent(@Nullable Class<?> cls) {
        this.activityClass = cls;
    }

    public /* synthetic */ RefreshEvent(Class cls, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cls);
    }
}
