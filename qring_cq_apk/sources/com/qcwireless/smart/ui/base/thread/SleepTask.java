package com.qcwireless.smart.ui.base.thread;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes4.dex */
public class SleepTask implements IDo {
    public Lock a;
    public Condition b;

    public SleepTask(Lock lock, Condition condition) {
        this.a = lock;
        this.b = condition;
    }

    @Override // com.qcwireless.smart.ui.base.thread.IDo
    public void iDo() {
        Lock lock = this.a;
        if (lock == null || this.b == null) {
            return;
        }
        lock.lock();
        try {
            try {
                this.b.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } finally {
            this.a.unlock();
        }
    }
}
