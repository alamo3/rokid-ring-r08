package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.DataParseUtils;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class ReadHeartRateReq extends BaseReqCmd {
    public byte[] b;

    public ReadHeartRateReq(long j) {
        super(Mmi.AU_MMI_DEV_MIC_VOL_UP);
        this.b = DataParseUtils.intToByteArray((int) j);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
