package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class MuslimReq extends MixtureReq {
    public MuslimReq(byte b) {
        super(Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS);
        this.b = new byte[]{1, b};
    }

    public static MuslimReq getWriteInstance(boolean z) {
        return new MuslimReq(z);
    }

    public MuslimReq(boolean z) {
        super(Mmi.AU_MMI_ENTER_PAIRING_MODE_LONG_PRESS);
        this.b = new byte[]{2, 1};
    }
}
