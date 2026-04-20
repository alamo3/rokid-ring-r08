package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class ReadDrinkAlarmReq extends BaseReqCmd {
    public int b;

    public ReadDrinkAlarmReq(int i) {
        super((byte) 40);
        if (i > 7) {
            throw new IllegalArgumentException("闹钟索引只能0 到 7");
        }
        this.b = i;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{(byte) this.b};
    }
}
