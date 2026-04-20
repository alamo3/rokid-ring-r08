package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceNotifyRsp extends BaseRspCmd {
    public int c;
    public byte[] d;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = bArr;
        return false;
    }

    public int getDataType() {
        return this.c;
    }

    public byte[] getLoadData() {
        return this.d;
    }
}
