package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class MusicSwitchRsp extends BaseRspCmd {
    public int c;
    public boolean d;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = bArr[1] == 1;
        return false;
    }

    public int getAction() {
        return this.c;
    }

    public boolean isEnable() {
        return this.d;
    }
}
