package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.entity.BleStepDetails;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ReadDetailSportDataRsp extends BaseRspCmd {
    public ArrayList c = new ArrayList();
    public int d = 0;
    public boolean e = false;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        int i = this.d;
        if (i == 0 && (b & 255) == 255) {
            this.c.clear();
            return false;
        }
        if (i == 0 && (b & 255) == 240) {
            if (bArr[2] == 1) {
                this.e = true;
            }
            this.d = i + 1;
            this.c.clear();
        } else {
            BleStepDetails bleStepDetails = new BleStepDetails();
            bleStepDetails.setYear(BLEDataFormatUtils.BCDToDecimal(bArr[0]) + 2000);
            bleStepDetails.setMonth(BLEDataFormatUtils.BCDToDecimal(bArr[1]));
            bleStepDetails.setDay(BLEDataFormatUtils.BCDToDecimal(bArr[2]));
            bleStepDetails.setTimeIndex(bArr[3]);
            int iBytes2Int = BLEDataFormatUtils.bytes2Int(new byte[]{bArr[7], bArr[6]});
            if (this.e) {
                iBytes2Int *= 10;
            }
            bleStepDetails.setCalorie(iBytes2Int);
            bleStepDetails.setWalkSteps(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[9], bArr[8]}));
            bleStepDetails.setDistance(BLEDataFormatUtils.bytes2Int(new byte[]{bArr[11], bArr[10]}));
            this.c.add(bleStepDetails);
            this.d++;
            if (bArr[4] == bArr[5] - 1) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<BleStepDetails> getBleStepDetailses() {
        return this.c;
    }
}
