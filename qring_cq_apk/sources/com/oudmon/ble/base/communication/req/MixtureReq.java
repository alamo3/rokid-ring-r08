package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MixtureReq extends BaseReqCmd {
    public byte[] b;

    public MixtureReq(byte b) {
        super(b);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
