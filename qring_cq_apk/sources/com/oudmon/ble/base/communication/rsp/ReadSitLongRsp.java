package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ReadSitLongRsp extends BaseRspCmd {
    public StartEndTimeEntity c;
    public byte d;
    public int e;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = new StartEndTimeEntity(BLEDataFormatUtils.BCDToDecimal(bArr[0]), BLEDataFormatUtils.BCDToDecimal(bArr[1]), BLEDataFormatUtils.BCDToDecimal(bArr[2]), BLEDataFormatUtils.BCDToDecimal(bArr[3]));
        this.d = bArr[4];
        this.e = bArr[5];
        return false;
    }

    public ReadSitLongRsp cloneMySelf() {
        ReadSitLongRsp readSitLongRsp = new ReadSitLongRsp();
        readSitLongRsp.d = this.d;
        readSitLongRsp.e = this.e;
        readSitLongRsp.c = new StartEndTimeEntity(this.c.getStartHour(), this.c.getStartMinute(), this.c.getEndHour(), this.c.getEndMinute());
        return readSitLongRsp;
    }

    public void enableTheWeek(int i, boolean z) {
        int i2 = 1 << i;
        byte b = (byte) ((~i2) & this.d);
        this.d = b;
        if (z) {
            this.d = (byte) (i2 | b);
        }
    }

    public int getCycle() {
        return this.e;
    }

    public StartEndTimeEntity getStartEndTimeEntity() {
        return this.c;
    }

    public byte getWeekMask() {
        return this.d;
    }

    public boolean isEnable() {
        return this.d != 0;
    }

    public void setCycle(int i) {
        this.e = i;
    }

    public void setEnableAll(boolean z) {
        this.d = (byte) (z ? 127 : 0);
    }
}
