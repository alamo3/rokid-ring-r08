package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class SetMessagePushReq extends BaseReqCmd {
    public SetMessagePushReq() {
        super(Mmi.AU_MMI_AUDIO_EQ_PREVIOUS);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return null;
    }
}
