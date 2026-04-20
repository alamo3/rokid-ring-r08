package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class StopHeartRateRsp extends BaseRspCmd {
    public byte c;
    public byte d;
    public byte e;
    public byte f;
    public byte g;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = bArr[1];
        this.e = bArr[2];
        if (bArr.length >= 5) {
            this.f = bArr[3];
            this.g = bArr[4];
        }
        return false;
    }

    public byte getDbp() {
        return this.g;
    }

    public byte getErrCode() {
        return this.d;
    }

    public byte getSbp() {
        return this.f;
    }

    public byte getType() {
        return this.c;
    }

    public byte getValue() {
        return this.e;
    }
}
