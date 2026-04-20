package com.oudmon.ble.base.communication.rsp;

import com.oudmon.qc_utils.bytes.DataTransferUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SwitchOTARsp extends BaseRspCmd {
    public short c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = DataTransferUtils.bytesToShort(bArr, 0);
        return false;
    }

    public short getStateMask() {
        return this.c;
    }

    public void setStateMask(short s) {
        this.c = s;
    }
}
