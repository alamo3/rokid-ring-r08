package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class DialIndexReq extends MixtureReq {
    public DialIndexReq() {
        super(Mmi.AU_MMI_RWS_BUNDLE_PAIRING);
        this.b = new byte[]{0};
    }

    public static DialIndexReq getReadInstance() {
        return new DialIndexReq();
    }

    public static DialIndexReq getWriteInstance(int i) {
        return new DialIndexReq(i);
    }

    private DialIndexReq(int i) {
        super(Mmi.AU_MMI_RWS_BUNDLE_PAIRING);
        this.b = new byte[]{1, (byte) i};
    }
}
