package com.qcwireless.smart.ui.friends.event;

import com.qcwireless.smart.base.event.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/qcwireless/smart/ui/friends/event/ChangeAccountUpCidEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "clearCid", "", "uid", "", "(ZLjava/lang/String;)V", "getClearCid", "()Z", "setClearCid", "(Z)V", "getUid", "()Ljava/lang/String;", "setUid", "(Ljava/lang/String;)V", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ChangeAccountUpCidEvent extends MessageEvent {
    private boolean clearCid;

    @NotNull
    private String uid;

    public ChangeAccountUpCidEvent() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public final boolean getClearCid() {
        return this.clearCid;
    }

    @NotNull
    public final String getUid() {
        return this.uid;
    }

    public final void setClearCid(boolean z) {
        this.clearCid = z;
    }

    public final void setUid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    public /* synthetic */ ChangeAccountUpCidEvent(boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str);
    }

    public ChangeAccountUpCidEvent(boolean z, @NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.clearCid = z;
        this.uid = uid;
    }
}
