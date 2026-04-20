package com.oudmon.ble.base.bluetooth.queue;

/* JADX INFO: loaded from: classes4.dex */
public class BleDataBean {
    public byte[] a;
    public int b;

    public BleDataBean(byte[] bArr, int i) {
        this.a = bArr;
        this.b = i;
    }

    public byte[] getData() {
        return this.a;
    }

    public int getSubLength() {
        return this.b;
    }

    public void setData(byte[] bArr) {
        this.a = bArr;
    }

    public void setSubLength(int i) {
        this.b = i;
    }
}
