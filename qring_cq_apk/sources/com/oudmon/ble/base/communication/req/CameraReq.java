package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class CameraReq extends BaseReqCmd {
    public byte b;

    public CameraReq(byte b) {
        super((byte) 2);
        this.b = (byte) 0;
        if (b > 6 || b < 4) {
            throw new IllegalArgumentException("action 范围出错");
        }
        this.b = b;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{this.b};
    }
}
