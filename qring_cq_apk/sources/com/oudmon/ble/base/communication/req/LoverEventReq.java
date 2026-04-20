package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class LoverEventReq extends BaseReqCmd {
    public LoverEventReq() {
        super((byte) 81);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{1};
    }
}
