package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class RealTimeHeartRate extends BaseReqCmd {
    public int b;
    public byte[] c;

    public RealTimeHeartRate(int i) {
        super((byte) 30);
        this.c = new byte[]{(byte) i};
        this.b = i;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.c;
    }

    public int getType() {
        return this.b;
    }

    public void setType(int i) {
        this.b = i;
    }
}
