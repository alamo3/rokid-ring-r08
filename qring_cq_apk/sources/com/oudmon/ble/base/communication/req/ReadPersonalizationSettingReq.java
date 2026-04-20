package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class ReadPersonalizationSettingReq extends BaseReqCmd {
    public byte[] b;

    private ReadPersonalizationSettingReq() {
        super((byte) 23);
        this.b = new byte[]{1, 2, 3};
    }

    public static ReadPersonalizationSettingReq getReadInstance() {
        return new ReadPersonalizationSettingReq();
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
