package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class HeartRateSettingReq extends MixtureReq {
    private HeartRateSettingReq() {
        super(Mmi.AU_MMI_DEV_MIC_VOL_DOWN);
        this.b = new byte[]{1};
    }

    public static HeartRateSettingReq getReadInstance() {
        return new HeartRateSettingReq();
    }

    public static HeartRateSettingReq getWriteInstance(boolean z, int i, int i2, int i3, int i4) {
        return new HeartRateSettingReq(z, i, i2, i3, i4);
    }

    private HeartRateSettingReq(boolean z, int i) {
        super(Mmi.AU_MMI_DEV_MIC_VOL_DOWN);
        this.b = new byte[]{2, (byte) (z ? 1 : 2), (byte) i};
    }

    private HeartRateSettingReq(boolean z, int i, int i2, int i3, int i4) {
        super(Mmi.AU_MMI_DEV_MIC_VOL_DOWN);
        this.b = new byte[]{2, (byte) (z ? 1 : 2), (byte) i, (byte) i2, (byte) i3, (byte) i4};
    }
}
