package com.realsil.sdk.bbpro.internal;

import com.realsil.sdk.core.RtkCore;
import com.realsil.sdk.core.logger.ZLogger;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class UserTask implements Runnable {
    public boolean a;
    public boolean b;
    public boolean c;
    public int d;
    public UUID e;
    public boolean f;
    public boolean g;
    public boolean h;
    public final Object i;
    public byte j;

    public UserTask(int i) {
        this(i, UUID.randomUUID());
    }

    public void cancel() {
        this.f = true;
    }

    public String getName() {
        return this.e.toString();
    }

    public int getOpcode() {
        return this.d;
    }

    public byte getTaskStatus() {
        return this.j;
    }

    public UUID getUuid() {
        return this.e;
    }

    public boolean isLastAction() {
        return this.h;
    }

    public boolean isProcessing() {
        return this.g;
    }

    public void notifyTaskUpdate(byte b) {
        synchronized (this.i) {
            this.g = false;
            this.j = b;
            this.i.notifyAll();
            ZLogger.v(this.c, String.format("task %s update", getName()));
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        ZLogger.v(this.b, String.format("task:%s is running", getName()));
        this.f = false;
    }

    public void startSubTask(boolean z) {
        this.g = true;
        this.h = z;
        ZLogger.v(this.b, String.format("task %s start", getName()));
    }

    public void stopSubTask() {
        this.g = false;
        ZLogger.v(this.b, String.format("task %s stop", getName()));
    }

    public void waitTaskComplete() {
        waitTaskComplete(3000L);
    }

    public UserTask(int i, UUID uuid) {
        this.a = RtkCore.DEBUG;
        this.b = RtkCore.VDBG;
        this.c = RtkCore.TDBG;
        this.f = true;
        this.g = false;
        this.h = false;
        this.i = new Object();
        this.j = (byte) 0;
        this.d = i;
        this.e = uuid;
    }

    public void waitTaskComplete(long j) {
        synchronized (this.i) {
            if (this.g) {
                ZLogger.v(this.c, String.format(Locale.US, "task %s wait %d ms", getName(), Long.valueOf(j)));
                try {
                    this.i.wait(j);
                } catch (InterruptedException unused) {
                }
                ZLogger.v(this.c, String.format("task %s resume(%b)", getName(), Boolean.valueOf(this.g)));
            } else {
                ZLogger.v(this.b, "task not processing");
            }
        }
    }
}
