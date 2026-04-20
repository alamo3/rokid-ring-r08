package com.oudmon.ble.base.communication.rsp;

import com.oudmon.qc_utils.bytes.DataTransferUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ReadMessagePushRsp extends BaseRspCmd {
    public int c = 0;
    public int d = 0;
    public int e = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = DataTransferUtils.bytesToInt(bArr, 2);
        this.d = DataTransferUtils.bytesToInt(bArr, 4);
        this.e = DataTransferUtils.bytesToInt(bArr, 6);
        return false;
    }

    public int getDeviceSupport1() {
        return this.c;
    }

    public int getDeviceSupport2() {
        return this.d;
    }

    public int getDeviceSupport3() {
        return this.e;
    }
}
