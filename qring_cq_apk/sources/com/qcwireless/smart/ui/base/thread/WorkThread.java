package com.qcwireless.smart.ui.base.thread;

import android.os.SystemClock;
import android.text.TextUtils;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import com.oudmon.qc_utils.bluetooth.BluetoothUtils;
import com.oudmon.qc_utils.date.DateUtil;
import com.qcwireless.smart.QJavaApplication;
import com.qcwireless.smart.base.pref.PreUtil;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes4.dex */
public class WorkThread extends Thread {
    public AtomicInteger a;
    public long b;
    public Lock c;
    public Condition d;

    public WorkThread(String str, Lock lock, Condition condition) {
        super(str);
        this.a = new AtomicInteger(30);
        this.c = lock;
        this.d = condition;
    }

    private void needLock() {
        if (this.d == null) {
            return;
        }
        this.c.lock();
        try {
            try {
                this.d.await();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        } finally {
            this.c.unlock();
        }
    }

    private void needWait(long j) {
        if (j > 0) {
            this.c.lock();
            try {
                try {
                    this.d.await(j, TimeUnit.SECONDS);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } finally {
                this.c.unlock();
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        while (true) {
            try {
                if (!BluetoothUtils.isEnabledBluetooth(QJavaApplication.getInstance().getApplication()) || TextUtils.isEmpty(PreUtil.getSharedString("com.qc.Action_Device_Address", null))) {
                    needLock();
                }
                if (BleOperateManager.getInstance().isConnected()) {
                    this.a.getAndSet(30);
                    this.b = 0L;
                    needLock();
                } else if (this.a.get() <= 120) {
                    SystemClock.sleep(this.a.get() * 1000);
                    if (BleOperateManager.getInstance().isConnected()) {
                        this.a.getAndSet(30);
                        this.b = 0L;
                        needLock();
                    }
                    this.a.incrementAndGet();
                    BleOperateManager.getInstance().setReConnectMac(PreUtil.getSharedString("com.qc.Action_Device_Address", null));
                    BleOperateManager.getInstance().connectWithScan(PreUtil.getSharedString("com.qc.Action_Device_Address", null));
                } else {
                    long unixTimestamp = new DateUtil().getUnixTimestamp();
                    if (this.b <= unixTimestamp) {
                        SystemClock.sleep(300000L);
                        this.b = unixTimestamp + 300;
                        BleOperateManager.getInstance().setReConnectMac(PreUtil.getSharedString("com.qc.Action_Device_Address", null));
                        BleOperateManager.getInstance().connectWithScan(PreUtil.getSharedString("com.qc.Action_Device_Address", null));
                    }
                    needLock();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setLastConnectTime(long j) {
        this.b = j;
    }

    public void setSleepTimeMin() {
        this.a.getAndSet(30);
    }

    public void wakeUp() {
        try {
            if (BleOperateManager.getInstance().isConnected()) {
                this.a.getAndSet(30);
                return;
            }
            try {
                this.c.lock();
                this.d.signalAll();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.c.unlock();
        }
    }

    public void wakeUpNoSleep() {
        try {
            this.a.getAndSet(0);
            this.c.lock();
            this.d.signalAll();
        } finally {
            this.c.unlock();
        }
    }
}
