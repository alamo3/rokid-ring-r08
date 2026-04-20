package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class TouchControlReq extends MixtureReq {
    public boolean c;

    public TouchControlReq(int i) {
        super(Mmi.AU_MMI_AV_FASTFORWARD_RELEASE);
        this.c = false;
        this.b = new byte[]{1, (byte) i};
    }

    public static TouchControlReq getReadInstance(boolean z) {
        return new TouchControlReq(z);
    }

    public static TouchControlReq getReadTouchInstance() {
        return new TouchControlReq(2);
    }

    public static TouchControlReq getWriteInstance(int i, boolean z, int i2, int i3) {
        return new TouchControlReq(i, z, i2, i3);
    }

    public static TouchControlReq getWriteTpSleepInstance(int i, int i2) {
        return new TouchControlReq(i, i2);
    }

    public TouchControlReq(boolean z) {
        super(Mmi.AU_MMI_AV_FASTFORWARD_RELEASE);
        this.c = false;
        if (z) {
            this.b = new byte[]{1, 0};
        } else {
            this.b = new byte[]{1, 1};
        }
    }

    private TouchControlReq(int i, boolean z, int i2, int i3) {
        super(Mmi.AU_MMI_AV_FASTFORWARD_RELEASE);
        this.c = false;
        if (z) {
            this.b = new byte[]{2, 0, (byte) i, (byte) i3};
        } else {
            this.b = new byte[]{2, 1, (byte) i, (byte) i2};
        }
    }

    private TouchControlReq(int i, int i2) {
        super(Mmi.AU_MMI_AV_FASTFORWARD_RELEASE);
        this.c = false;
        this.b = new byte[]{2, 2, (byte) i, (byte) i2};
    }
}
