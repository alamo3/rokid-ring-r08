package com.oudmon.ble.base.util;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadUtils {
    public static final ScheduledExecutorService a = Executors.newSingleThreadScheduledExecutor();
    public static final HashMap b = new HashMap();
    public static final Object c = new Object();

    public static abstract class TimeTask implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            task();
            ThreadUtils.b.remove(this);
        }

        public abstract void task();
    }

    public static void cancel(TimeTask timeTask) {
        cancel(timeTask, false);
    }

    public static void postDelay(TimeTask timeTask, long j) {
        synchronized (c) {
            cancel(timeTask);
            b.put(timeTask, a.schedule(timeTask, j, TimeUnit.MILLISECONDS));
        }
    }

    public static void cancel(TimeTask timeTask, boolean z) {
        synchronized (c) {
            try {
                HashMap map = b;
                ScheduledFuture scheduledFuture = (ScheduledFuture) map.get(timeTask);
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(z);
                    map.remove(timeTask);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
