package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.entity.BleStepTotal;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import java.util.Calendar;

/* JADX INFO: loaded from: classes4.dex */
public class TodaySportDataRsp extends BaseRspCmd {
    public BleStepTotal c;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        BleStepTotal bleStepTotal = new BleStepTotal();
        this.c = bleStepTotal;
        bleStepTotal.setTotalSteps(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[0], bArr[1], bArr[2]}));
        this.c.setRunningSteps(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[3], bArr[4], bArr[5]}));
        this.c.setCalorie(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[6], bArr[7], bArr[8]}));
        this.c.setWalkDistance(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[9], bArr[10], bArr[11]}));
        this.c.setSportDuration(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[12], bArr[13]}) * 60);
        Calendar calendar = Calendar.getInstance();
        this.c.setDaysAgo(0);
        this.c.setYear(calendar.get(1));
        this.c.setMonth(calendar.get(2) + 1);
        this.c.setDay(calendar.get(5));
        return false;
    }

    public BleStepTotal getSportTotal() {
        return this.c;
    }
}
