package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PressureReq extends MixtureReq {
    public PressureReq(byte b) {
        super(Mmi.AU_MMI_AV_REWIND);
        this.b = new byte[]{b};
    }
}
