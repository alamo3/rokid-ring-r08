package com.qcwireless.smart.base.event;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, d2 = {"Lcom/qcwireless/smart/base/event/LoginSuccessEvent;", "Lcom/qcwireless/smart/base/event/MessageEvent;", "", "loginType", "<init>", "(I)V", "a", "I", "getLoginType", "()I", "setLoginType", "app_QRingRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class LoginSuccessEvent extends MessageEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public int loginType;

    public LoginSuccessEvent(int i) {
        this.loginType = i;
    }

    public final int getLoginType() {
        return this.loginType;
    }

    public final void setLoginType(int i) {
        this.loginType = i;
    }
}
