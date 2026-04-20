package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.DataParseUtils;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class ReadPressureReq extends BaseReqCmd {
    public byte[] b;

    public ReadPressureReq(long j) {
        super((byte) 20);
        byte[] bArrIntToByteArray = DataParseUtils.intToByteArray((int) j);
        byte[] bArr = new byte[bArrIntToByteArray.length + 2];
        this.b = bArr;
        System.arraycopy(bArrIntToByteArray, 0, bArr, 0, bArrIntToByteArray.length);
        byte[] bArr2 = this.b;
        bArr2[4] = 0;
        bArr2[5] = Mmi.AU_MMI_AV_PLAY_PAUSE;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
