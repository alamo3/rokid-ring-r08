package com.oudmon.ble.base.communication.rsp;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class AppRevisionResp extends BaseRspCmd {
    public int c;
    public int d;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        XLog.i(ByteUtil.byteArrayToString(bArr));
        this.c = bArr[0];
        this.d = bArr[9];
        return false;
    }

    public int getDataType() {
        return this.c;
    }

    public int getResult() {
        return this.d;
    }
}
