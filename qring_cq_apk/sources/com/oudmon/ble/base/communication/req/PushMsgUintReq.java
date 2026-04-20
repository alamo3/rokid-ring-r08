package com.oudmon.ble.base.communication.req;

import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PushMsgUintReq extends BaseReqCmd {
    public byte[] b;

    public PushMsgUintReq(byte b, int i, int i2, byte[] bArr) {
        super(Mmi.AU_MMI_RWS_CANCEL_PAIRING);
        byte[] bArr2 = new byte[bArr.length + 3];
        this.b = bArr2;
        bArr2[0] = b;
        bArr2[1] = (byte) i;
        bArr2[2] = (byte) i2;
        System.arraycopy(bArr, 0, bArr2, 3, bArr.length);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
