package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class BpReadConformReq extends BaseReqCmd {
    public boolean b;

    public BpReadConformReq(boolean z) {
        super((byte) 14);
        this.b = z;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{(byte) (this.b ? 0 : 255)};
    }
}
