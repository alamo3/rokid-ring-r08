package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class SetANCSReq extends BaseReqCmd {
    public SetANCSReq() {
        super(Mmi.AU_MMI_AUDIO_EQ_NEXT);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{-1, -97};
    }
}
