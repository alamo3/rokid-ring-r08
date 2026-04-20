package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayClockReq extends MixtureReq {
    private DisplayClockReq() {
        super((byte) 18);
        this.b = new byte[]{1};
    }

    public static DisplayClockReq getReadInstance() {
        return new DisplayClockReq();
    }

    public static DisplayClockReq getWriteInstance(boolean z) {
        return new DisplayClockReq(z);
    }

    private DisplayClockReq(boolean z) {
        super((byte) 18);
        this.b = new byte[]{2, (byte) (z ? 1 : 2)};
    }
}
