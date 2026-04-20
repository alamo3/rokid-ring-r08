package com.qcwireless.smart.ui.base.thread;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class WakeupThread extends Thread {
    public Queue a;
    public Lock b;
    public final Condition c;

    public WakeupThread(String str, Queue<IDo> queue) {
        super(str);
        this.a = queue;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.b = reentrantLock;
        this.c = reentrantLock.newCondition();
    }

    private void lockThread() {
        Lock lock = this.b;
        if (lock == null || this.c == null) {
            return;
        }
        lock.lock();
        try {
            try {
                this.c.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } finally {
            this.b.unlock();
        }
    }

    private void needWait(long j) {
        if (j > 0) {
            this.b.lock();
            try {
                try {
                    this.c.await(j, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    public Condition getCondition() {
        return this.c;
    }

    public Lock getLock() {
        return this.b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                if (!Thread.interrupted()) {
                    IDo iDo = (IDo) this.a.remove();
                    if (iDo == null) {
                        lockThread();
                    } else {
                        iDo.iDo();
                        needWait(6L);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
    }

    public void setLock(Lock lock) {
        this.b = lock;
    }

    public void wakeUp() {
        this.b.lock();
        try {
            this.c.signalAll();
        } finally {
            this.b.unlock();
        }
    }
}
