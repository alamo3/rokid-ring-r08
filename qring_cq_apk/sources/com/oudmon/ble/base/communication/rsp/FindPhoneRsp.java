package com.oudmon.ble.base.communication.rsp;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class FindPhoneRsp extends BaseRspCmd {
    public int c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        XLog.i(ByteUtil.byteArrayToString(bArr));
        return false;
    }

    public int getSwitchStatue() {
        return this.c;
    }
}
