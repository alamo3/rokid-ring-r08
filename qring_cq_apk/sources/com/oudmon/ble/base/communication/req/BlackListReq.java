package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class BlackListReq extends BaseReqCmd {
    public BlackListReq() {
        super((byte) 45);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{1};
    }
}
