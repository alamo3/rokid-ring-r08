package com.qcwireless.smart.ui.newy.router;

/* JADX INFO: loaded from: classes4.dex */
public enum RouteStatus {
    PROCESSING,
    SUCCEED,
    INTERCEPTED,
    NOT_FOUND,
    FAILED;

    public boolean isSuccessful() {
        return this == SUCCEED;
    }
}
