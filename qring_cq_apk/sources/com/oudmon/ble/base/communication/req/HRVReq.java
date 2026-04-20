package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class HRVReq extends MixtureReq {
    public HRVReq(byte b) {
        super(Mmi.AU_MMI_AV_EQ_MODE_DOWN);
        this.b = new byte[]{b};
    }
}
