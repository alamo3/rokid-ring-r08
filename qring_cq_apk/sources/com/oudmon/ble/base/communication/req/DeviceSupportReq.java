package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceSupportReq extends MixtureReq {
    private DeviceSupportReq() {
        super(Mmi.AU_MMI_AV_REWIND_RELEASE);
    }

    public static DeviceSupportReq getReadInstance() {
        return new DeviceSupportReq();
    }
}
