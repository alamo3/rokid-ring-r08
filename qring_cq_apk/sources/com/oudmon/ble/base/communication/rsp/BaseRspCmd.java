package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BaseRspCmd {
    public int a;
    public int b;

    public abstract boolean acceptData(byte[] bArr);

    public int getCmdType() {
        return this.b;
    }

    public int getStatus() {
        return this.a;
    }

    public void setCmdType(int i) {
        this.b = i;
    }

    public void setStatus(int i) {
        this.a = i;
    }
}
