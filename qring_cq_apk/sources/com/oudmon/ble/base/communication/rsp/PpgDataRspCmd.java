package com.oudmon.ble.base.communication.rsp;

import com.oudmon.qc_utils.bytes.DataTransferUtils;

/* JADX INFO: loaded from: classes4.dex */
public class PpgDataRspCmd extends BaseRspCmd {
    public int c;
    public int d;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = DataTransferUtils.bytesToInt(bArr, 1);
        return false;
    }
}
