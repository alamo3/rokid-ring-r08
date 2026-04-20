package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayStyleReq extends MixtureReq {
    private DisplayStyleReq() {
        super((byte) 42);
        this.b = new byte[]{1};
    }

    public static DisplayStyleReq getReadInstance() {
        return new DisplayStyleReq();
    }

    public static DisplayStyleReq getWriteInstance(int i) {
        return new DisplayStyleReq(i);
    }

    private DisplayStyleReq(int i) {
        super((byte) 42);
        this.b = new byte[]{2, (byte) i};
    }
}
