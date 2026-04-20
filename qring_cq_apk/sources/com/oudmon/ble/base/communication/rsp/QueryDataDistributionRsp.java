package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;

/* JADX INFO: loaded from: classes4.dex */
public class QueryDataDistributionRsp extends BaseRspCmd {
    public int c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = BLEDataFormatUtils.bytes2Int(new byte[]{bArr[0], bArr[1], bArr[2], bArr[3]});
        return false;
    }

    public boolean isTheDayHasData(int i) {
        return ((this.c >> i) & 1) != 0;
    }
}
