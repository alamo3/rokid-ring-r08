package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class BatterySavingRsp extends BaseRspCmd {
    public boolean c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[1] == 1;
        return false;
    }

    public boolean isOpen() {
        return this.c;
    }
}
