package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.ble.base.communication.entity.BleStepTotal;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;

/* JADX INFO: loaded from: classes4.dex */
public class TotalSportDataRsp extends BaseRspCmd {
    public int c = 2;
    public int d = 0;
    public BleStepTotal e;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        int i = this.d;
        if (b != i || b >= this.c) {
            Log.e("Jxr35", "acceptData: index 错误 need=" + this.d + " received=" + ((int) b));
            this.e = null;
            return false;
        }
        if (bArr[2] == 0 && bArr[3] == 0 && bArr[4] == 0) {
            Log.d("Jxr35", "没有存储数据");
            this.e = null;
            return false;
        }
        if (i == 0) {
            BleStepTotal bleStepTotal = new BleStepTotal();
            this.e = bleStepTotal;
            bleStepTotal.setDaysAgo(BLEDataFormatUtils.BCDToDecimal(bArr[1]));
            this.e.setYear(BLEDataFormatUtils.BCDToDecimal(bArr[2]) + 2000);
            this.e.setMonth(BLEDataFormatUtils.BCDToDecimal(bArr[3]));
            this.e.setDay(BLEDataFormatUtils.BCDToDecimal(bArr[4]));
            this.e.setTotalSteps(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[5], bArr[6], bArr[7]}));
            this.e.setRunningSteps(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[8], bArr[9], bArr[10]}));
            this.e.setCalorie(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[11], bArr[12], bArr[13]}));
        } else if (i == 1) {
            int iBCDToDecimal = BLEDataFormatUtils.BCDToDecimal(bArr[1]);
            int iBCDToDecimal2 = BLEDataFormatUtils.BCDToDecimal(bArr[2]) + 2000;
            int iBCDToDecimal3 = BLEDataFormatUtils.BCDToDecimal(bArr[3]);
            int iBCDToDecimal4 = BLEDataFormatUtils.BCDToDecimal(bArr[4]);
            BleStepTotal bleStepTotal2 = this.e;
            if (bleStepTotal2 != null && bleStepTotal2.getDaysAgo() == iBCDToDecimal && this.e.getYear() == iBCDToDecimal2 && this.e.getMonth() == iBCDToDecimal3 && this.e.getDay() == iBCDToDecimal4) {
                this.e.setWalkDistance(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[5], bArr[6], bArr[7]}));
                this.e.setSportDuration(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[8], bArr[9]}) * 60);
                this.e.setSleepDuration(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[10], bArr[11]}) * 60);
            }
        }
        int i2 = this.d + 1;
        this.d = i2;
        return i2 != this.c;
    }

    public BleStepTotal getBleStepTotal() {
        return this.e;
    }
}
