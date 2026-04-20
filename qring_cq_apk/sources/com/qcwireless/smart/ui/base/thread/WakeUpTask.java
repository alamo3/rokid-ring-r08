package com.qcwireless.smart.ui.base.thread;

/* JADX INFO: loaded from: classes4.dex */
public class WakeUpTask implements IDo {
    public WorkThread a;
    public boolean b;

    public WakeUpTask(WorkThread workThread) {
        this.a = workThread;
    }

    @Override // com.qcwireless.smart.ui.base.thread.IDo
    public void iDo() {
        if (this.b) {
            this.a.wakeUpNoSleep();
        } else {
            this.a.wakeUp();
        }
    }

    public boolean isNoWait() {
        return this.b;
    }

    public void setNoWait(boolean z) {
        this.b = z;
    }
}
