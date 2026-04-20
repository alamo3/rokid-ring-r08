package com.oudmon.ble.base.bluetooth.queue;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.bluetooth.BleOperateManager;
import java.util.Random;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: loaded from: classes4.dex */
public class BleThreadManager {
    public static BleThreadManager c;
    public BlockingDeque a = new LinkedBlockingDeque(20);
    public BleConsumer b;

    private BleThreadManager() {
        if (this.b == null) {
            BleConsumer bleConsumer = new BleConsumer("bleConsumer-" + new Random().nextInt(), this.a);
            this.b = bleConsumer;
            bleConsumer.start();
        }
    }

    public static BleThreadManager getInstance() {
        BleThreadManager bleThreadManager;
        BleThreadManager bleThreadManager2 = c;
        if (bleThreadManager2 != null) {
            return bleThreadManager2;
        }
        synchronized (BleThreadManager.class) {
            try {
                if (c == null) {
                    c = new BleThreadManager();
                }
                bleThreadManager = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bleThreadManager;
    }

    public void addData(BleDataBean bleDataBean) {
        try {
            if (BleOperateManager.getInstance().isConnected()) {
                this.a.putLast(bleDataBean);
            } else {
                XLog.i("设备断开");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clean() {
        this.a.clear();
    }
}
