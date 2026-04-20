package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class RealTimeHeartRateRsp extends BaseRspCmd {
    public int c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        return false;
    }

    public int getHeart() {
        return this.c;
    }
}
