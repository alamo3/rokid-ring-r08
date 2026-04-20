package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayOrientationReq extends MixtureReq {
    private DisplayOrientationReq() {
        super((byte) 41);
        this.b = new byte[]{1};
    }

    public static DisplayOrientationReq getReadInstance() {
        return new DisplayOrientationReq();
    }

    public static DisplayOrientationReq getWriteInstance(boolean z, boolean z2) {
        return new DisplayOrientationReq(z, z2);
    }

    private DisplayOrientationReq(boolean z, boolean z2) {
        super((byte) 41);
        this.b = new byte[]{2, (byte) (z ? 1 : 2), (byte) (z ? 0 : z2 ? 1 : 2)};
    }
}
