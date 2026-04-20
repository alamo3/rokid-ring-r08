package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class ReadDetailSportDataReq extends BaseReqCmd {
    public byte[] b;

    public ReadDetailSportDataReq(int i, int i2, int i3) {
        super((byte) 67);
        if (i > 29) {
            throw new IllegalArgumentException("dayOffset 最大只到29");
        }
        if (i2 > i3 || i3 > 95) {
            throw new IllegalArgumentException("数据段索引值异常");
        }
        this.b = new byte[]{(byte) i, 15, (byte) i2, (byte) i3, 1};
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return this.b;
    }
}
