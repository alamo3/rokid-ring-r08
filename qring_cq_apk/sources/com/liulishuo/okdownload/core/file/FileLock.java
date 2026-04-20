package com.liulishuo.okdownload.core.file;

import androidx.annotation.NonNull;
import com.liulishuo.okdownload.core.Util;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes4.dex */
public class FileLock {
    public static final long c = TimeUnit.MILLISECONDS.toNanos(100);
    public final Map a;
    public final Map b;

    public FileLock(@NonNull Map<String, AtomicInteger> map, @NonNull Map<String, Thread> map2) {
        this.a = map;
        this.b = map2;
    }

    public void decreaseLock(@NonNull String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (this.a) {
            atomicInteger = (AtomicInteger) this.a.get(str);
        }
        if (atomicInteger == null || atomicInteger.decrementAndGet() != 0) {
            return;
        }
        Util.d("FileLock", "decreaseLock decrease lock-count to 0 " + str);
        synchronized (this.b) {
            try {
                thread = (Thread) this.b.get(str);
                if (thread != null) {
                    this.b.remove(str);
                }
            } finally {
            }
        }
        if (thread != null) {
            Util.d("FileLock", "decreaseLock " + str + " unpark locked thread " + atomicInteger);
            unpark(thread);
        }
        synchronized (this.a) {
            this.a.remove(str);
        }
    }

    public void increaseLock(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.a) {
            atomicInteger = (AtomicInteger) this.a.get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (this.a) {
                this.a.put(str, atomicInteger);
            }
        }
        Util.d("FileLock", "increaseLock increase lock-count to " + atomicInteger.incrementAndGet() + str);
    }

    public boolean isNotLocked(AtomicInteger atomicInteger) {
        return atomicInteger.get() <= 0;
    }

    public void park() {
        LockSupport.park(Long.valueOf(c));
    }

    public void unpark(@NonNull Thread thread) {
        LockSupport.unpark(thread);
    }

    public void waitForRelease(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.a) {
            atomicInteger = (AtomicInteger) this.a.get(str);
        }
        if (atomicInteger == null || atomicInteger.get() <= 0) {
            return;
        }
        synchronized (this.b) {
            this.b.put(str, Thread.currentThread());
        }
        Util.d("FileLock", "waitForRelease start " + str);
        while (!isNotLocked(atomicInteger)) {
            park();
        }
        Util.d("FileLock", "waitForRelease finish " + str);
    }

    public FileLock() {
        this(new HashMap(), new HashMap());
    }
}
