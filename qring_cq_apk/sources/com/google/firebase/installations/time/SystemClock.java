package com.google.firebase.installations.time;

/* JADX INFO: loaded from: classes.dex */
public class SystemClock implements Clock {
    public static SystemClock a;

    private SystemClock() {
    }

    public static SystemClock getInstance() {
        if (a == null) {
            a = new SystemClock();
        }
        return a;
    }

    @Override // com.google.firebase.installations.time.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
