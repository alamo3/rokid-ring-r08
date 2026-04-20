package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class FindDeviceReq extends BaseReqCmd {
    public FindDeviceReq() {
        super(Mmi.AU_MMI_DISC_LINK_AND_ENTER_PAIRING_MODE);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE, -86};
    }
}
