package com.qcwireless.smart.ui.base.thread;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadManager {
    public static ThreadManager f;
    public WorkThread a;
    public WakeupThread b;
    public Queue c;
    public Lock d;
    public Condition e;

    private ThreadManager() {
        try {
            this.c = new Queue();
            ReentrantLock reentrantLock = new ReentrantLock();
            this.d = reentrantLock;
            this.e = reentrantLock.newCondition();
            if (this.a == null) {
                WorkThread workThread = new WorkThread("ble-background-thread-1", this.d, this.e);
                this.a = workThread;
                workThread.start();
            }
            if (this.b == null) {
                WakeupThread wakeupThread = new WakeupThread("ble-background-wakeup-thread-1", this.c);
                this.b = wakeupThread;
                wakeupThread.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ThreadManager getInstance() {
        ThreadManager threadManager;
        ThreadManager threadManager2 = f;
        if (threadManager2 != null) {
            return threadManager2;
        }
        synchronized (ThreadManager.class) {
            try {
                if (f == null) {
                    f = new ThreadManager();
                }
                threadManager = f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return threadManager;
    }

    private void wakeupThreadWakeUp() {
        this.b.wakeUp();
    }

    public void addTask(IDo iDo) {
        this.c.addTail(iDo);
    }

    public void needWait() {
        if (this.c.size() <= 0) {
            this.c.addFirst(new SleepTask(this.b.getLock(), this.b.getCondition()));
        } else {
            if (((IDo) this.c.get()) instanceof SleepTask) {
                return;
            }
            this.c.addFirst(new SleepTask(this.b.getLock(), this.b.getCondition()));
        }
    }

    public void reSetLastConnectTime(int i) {
        this.a.setLastConnectTime(i);
    }

    public void removeAllWait() {
        LinkedList<IDo> allTask = this.c.getAllTask();
        if (allTask == null || allTask.size() == 0) {
            return;
        }
        synchronized (allTask) {
            try {
                if (allTask.size() == 0) {
                    return;
                }
                LinkedList linkedList = new LinkedList();
                for (IDo iDo : allTask) {
                    if (iDo instanceof SleepTask) {
                        linkedList.add(iDo);
                    }
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    this.c.remove((IDo) it.next());
                }
            } finally {
            }
        }
    }

    public void setSleepMin() {
        this.a.setSleepTimeMin();
    }

    public void wakeUp() {
        if (BleOperateManager.getInstance().isConnected()) {
            this.c.clear();
            needWait();
            XLog.i("已经连接上，清除队列里的唤醒重连操作");
        } else {
            removeAllWait();
            addTask(new WakeUpTask(this.a));
            wakeupThreadWakeUp();
        }
    }

    public void wakeUpNotWait() {
        if (BleOperateManager.getInstance().isConnected()) {
            this.c.clear();
            needWait();
            XLog.i("已经连接上，清除队列里的唤醒重连操作");
        } else {
            removeAllWait();
            WakeUpTask wakeUpTask = new WakeUpTask(this.a);
            wakeUpTask.setNoWait(true);
            addTask(wakeUpTask);
            wakeupThreadWakeUp();
        }
    }
}
