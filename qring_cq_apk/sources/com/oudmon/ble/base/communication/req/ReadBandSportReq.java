package com.oudmon.ble.base.communication.req;

import com.oudmon.ble.base.communication.utils.DataParseUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ReadBandSportReq extends BaseReqCmd {
    public byte[] b;

    public ReadBandSportReq(long j) {
        super((byte) 19);
        this.b = DataParseUtils.intToByteArray((int) j);
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
