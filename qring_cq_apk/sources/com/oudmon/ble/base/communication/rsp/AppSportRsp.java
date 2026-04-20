package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AppSportRsp extends BaseRspCmd {
    public int c;
    public int d = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        this.c = b;
        if (b == 6) {
            this.d = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 2, 6));
        }
        return false;
    }

    public int getGpsStatus() {
        return this.c;
    }

    public int getTimeStamp() {
        return this.d;
    }
}
