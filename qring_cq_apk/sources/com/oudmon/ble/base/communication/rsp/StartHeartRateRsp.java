package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class StartHeartRateRsp extends BaseRspCmd {
    public byte c;
    public byte d;
    public int e;
    public int f;
    public int g;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = bArr[1];
        this.e = bArr[2] & 255;
        if (bArr.length >= 5) {
            byte b = bArr[3];
            this.f = b;
            if (b < 0) {
                this.f = b & 255;
            }
            byte b2 = bArr[4];
            this.g = b2;
            if (b2 < 0) {
                this.g = b2 & 255;
            }
        }
        return false;
    }

    public int getDbp() {
        return Math.abs(this.g);
    }

    public byte getErrCode() {
        return this.d;
    }

    public int getSbp() {
        return Math.abs(this.f);
    }

    public byte getType() {
        return this.c;
    }

    public int getValue() {
        return this.e;
    }
}
