package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PressureSettingReq extends MixtureReq {
    private PressureSettingReq(boolean z) {
        super(Mmi.AU_MMI_AV_FASTFORWARD);
        this.b = new byte[]{2, z ? (byte) 1 : (byte) 0};
    }

    public static PressureSettingReq getReadInstance() {
        return new PressureSettingReq();
    }

    public static PressureSettingReq getWriteInstance(boolean z) {
        return new PressureSettingReq(z);
    }

    private PressureSettingReq() {
        super(Mmi.AU_MMI_AV_FASTFORWARD);
        this.b = new byte[]{1};
    }
}
