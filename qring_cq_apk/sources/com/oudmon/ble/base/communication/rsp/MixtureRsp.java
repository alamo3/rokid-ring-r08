package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public abstract class MixtureRsp extends BaseRspCmd {
    public byte c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        this.c = b;
        if (b == 1 || b == 3) {
            readSubData(bArr);
        }
        return false;
    }

    public byte getAction() {
        return this.c;
    }

    public abstract void readSubData(byte[] bArr);
}
