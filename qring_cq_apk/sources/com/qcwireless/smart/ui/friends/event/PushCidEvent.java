package com.qcwireless.smart.ui.friends.event;

import com.qcwireless.smart.base.event.MessageEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/qcwireless/smart/ui/friends/event/PushCidEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "cid", "", "(Ljava/lang/String;)V", "getCid", "()Ljava/lang/String;", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PushCidEvent extends MessageEvent {

    @NotNull
    private final String cid;

    public PushCidEvent(@NotNull String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.cid = cid;
    }

    @NotNull
    public final String getCid() {
        return this.cid;
    }
}
