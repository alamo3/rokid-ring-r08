package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class ReadTotalSportDataReq extends BaseReqCmd {
    public int b;

    public ReadTotalSportDataReq(int i) {
        super((byte) 7);
        this.b = i;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{(byte) (this.b & 255)};
    }
}
