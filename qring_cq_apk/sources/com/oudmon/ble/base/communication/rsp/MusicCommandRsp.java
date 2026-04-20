package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class MusicCommandRsp extends BaseRspCmd {
    public int c = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0] & 255;
        return false;
    }

    public int getAction() {
        return this.c;
    }

    public String toString() {
        return "MusicCommandRsp{action=" + this.c + ", status=" + this.a + '}';
    }
}
