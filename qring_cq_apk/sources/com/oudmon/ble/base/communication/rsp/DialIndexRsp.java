package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DialIndexRsp extends BaseRspCmd {
    public int c = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[1];
        return false;
    }

    public int getIndex() {
        return this.c;
    }
}
