package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PhoneStillTime extends MixtureReq {
    public byte[] c;

    public PhoneStillTime(boolean z, int i) {
        super(Mmi.AU_MMI_RWS_SYNC_LK_SEC);
        byte[] bArr = new byte[4];
        this.c = bArr;
        bArr[0] = 2;
        if (z) {
            bArr[1] = 1;
        }
        bArr[2] = (byte) ByteUtil.loword(i);
        this.c[3] = (byte) ByteUtil.hiword(i);
    }

    @Override // com.oudmon.ble.base.communication.req.MixtureReq, com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.c;
    }
}
