package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class HrvSettingReq extends MixtureReq {
    private HrvSettingReq() {
        super(Mmi.AU_MMI_AV_EQ_MODE_UP);
        this.b = new byte[]{1};
    }

    public static HrvSettingReq getReadInstance() {
        return new HrvSettingReq();
    }

    public HrvSettingReq(boolean z) {
        super(Mmi.AU_MMI_AV_EQ_MODE_UP);
        this.b = new byte[]{2, z ? (byte) 1 : (byte) 0};
    }
}
