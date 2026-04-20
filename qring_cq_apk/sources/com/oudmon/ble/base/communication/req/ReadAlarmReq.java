package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class ReadAlarmReq extends BaseReqCmd {
    public int b;

    public ReadAlarmReq(int i) {
        super((byte) 36);
        if (i > 4) {
            throw new IllegalArgumentException("闹钟索引只能0 到 4");
        }
        this.b = i;
    }

    @Override // com.oudmon.ble.base.communication.req.BaseReqCmd
    public byte[] getSubData() {
        return new byte[]{(byte) this.b};
    }
}
