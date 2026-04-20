package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class IntellReq extends MixtureReq {
    private IntellReq() {
        super((byte) 9);
        this.b = new byte[]{1};
    }

    public static IntellReq getReadInstance() {
        return new IntellReq();
    }

    public static IntellReq getWriteInstance(boolean z, byte b) {
        return new IntellReq(z, b);
    }

    private IntellReq(boolean z, byte b) {
        super((byte) 9);
        this.b = new byte[]{2, (byte) (z ? 1 : 2), b};
    }
}
