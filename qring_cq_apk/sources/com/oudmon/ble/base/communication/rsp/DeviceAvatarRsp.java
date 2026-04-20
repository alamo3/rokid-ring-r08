package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceAvatarRsp extends BaseRspCmd {
    public int c;
    public int d;
    public int e;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 1, 3));
        this.e = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 3, 5));
        return false;
    }

    public int getAvatarHeight() {
        return this.e;
    }

    public int getAvatarWidth() {
        return this.d;
    }

    public int getScreenType() {
        return this.c;
    }
}
