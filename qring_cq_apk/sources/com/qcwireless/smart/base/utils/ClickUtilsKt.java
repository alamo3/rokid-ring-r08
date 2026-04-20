package com.qcwireless.smart.base.utils;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u0016\u0010\u0006\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"", "isNotFastClick", "()Z", "", "a", "J", "lastClickTime", "app_QRingRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ClickUtilsKt {
    public static long a;

    public static final boolean isNotFastClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - a < 3000) {
            return false;
        }
        a = jCurrentTimeMillis;
        return true;
    }
}
