package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class BatterySavingReq extends MixtureReq {
    public BatterySavingReq() {
        super(Mmi.AU_MMI_RWS_RESET_TO_DEFAULT);
        this.b = new byte[]{0};
    }

    public static BatterySavingReq getReadInstance() {
        return new BatterySavingReq();
    }

    public static BatterySavingReq getWriteInstance(boolean z) {
        return new BatterySavingReq(z);
    }

    private BatterySavingReq(boolean z) {
        super(Mmi.AU_MMI_RWS_RESET_TO_DEFAULT);
        this.b = new byte[]{1, z ? (byte) 1 : (byte) 0};
    }
}
