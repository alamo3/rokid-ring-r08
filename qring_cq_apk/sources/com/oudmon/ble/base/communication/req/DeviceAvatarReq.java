package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceAvatarReq extends BaseReqCmd {
    public DeviceAvatarReq() {
        super(Mmi.AU_MMI_AV_PLAY_PAUSE);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[0];
    }
}
