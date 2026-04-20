package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class PalmScreenReq extends MixtureReq {
    private PalmScreenReq() {
        super((byte) 5);
        this.b = new byte[]{1};
    }

    public static PalmScreenReq getReadInstance() {
        return new PalmScreenReq();
    }

    public static PalmScreenReq getRingReadInstance() {
        return new PalmScreenReq((byte) 3);
    }

    public static PalmScreenReq getWriteInstance(boolean z, boolean z2) {
        return new PalmScreenReq(z, z2, true);
    }

    private PalmScreenReq(byte b) {
        super((byte) 5);
        this.b = new byte[]{b};
    }

    private PalmScreenReq(boolean z, boolean z2, boolean z3) {
        super((byte) 5);
        this.b = new byte[]{2, (byte) (z ? 1 : 2), (byte) ((z2 ? 1 : 2) | (z3 ? 4 : 0))};
    }

    public PalmScreenReq(boolean z, boolean z2, int i, int i2, boolean z3, int i3, int i4) {
        super((byte) 5);
        this.b = new byte[]{4, (byte) (z ? 1 : 2), (byte) (z2 ? 1 : 2), (byte) i, (byte) i2, (byte) (z3 ? 2 : 1), (byte) (i3 / 60), (byte) (i3 % 60), (byte) (i4 / 60), (byte) (i4 % 60)};
    }
}
