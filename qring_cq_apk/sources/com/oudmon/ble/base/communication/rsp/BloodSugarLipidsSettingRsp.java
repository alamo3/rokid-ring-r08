package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class BloodSugarLipidsSettingRsp extends BaseRspCmd {
    public boolean c;
    public byte d;
    public boolean e;
    public int f;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[1];
        this.c = b == 1;
        if (b == 1) {
            this.d = bArr[0];
            this.e = bArr[2] == 1;
            this.f = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 3, 5));
        }
        return false;
    }

    public byte getType() {
        return this.d;
    }

    public int getValue() {
        return this.f;
    }

    public boolean isEnable() {
        return this.e;
    }
}
