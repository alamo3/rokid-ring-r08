package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.ble.base.communication.entity.BleSleepDetails;
import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class ReadSleepDetailsRsp extends BaseRspCmd {
    public ArrayList c = new ArrayList();
    public int d = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        int i = this.d;
        if (i == 0 && (b & 255) == 255) {
            this.c.clear();
            return false;
        }
        if (i == 0 && (b & 255) == 240) {
            Log.i("Jxr35", "acceptData: init data list");
            this.c.clear();
            this.d++;
        } else {
            BleSleepDetails bleSleepDetails = new BleSleepDetails();
            bleSleepDetails.setYear(BLEDataFormatUtils.BCDToDecimal(bArr[0]) + 2000);
            bleSleepDetails.setMonth(BLEDataFormatUtils.BCDToDecimal(bArr[1]));
            bleSleepDetails.setDay(BLEDataFormatUtils.BCDToDecimal(bArr[2]));
            bleSleepDetails.setTimeIndex(bArr[3]);
            int[] iArr = new int[8];
            for (int i2 = 1; i2 < 8; i2++) {
                iArr[i2] = bArr[i2 + 5] & 255;
            }
            bleSleepDetails.setSleepQualities(iArr);
            this.c.add(bleSleepDetails);
            this.d++;
            if (bArr[4] == bArr[5] - 1) {
                return false;
            }
        }
        return true;
    }

    public ArrayList<BleSleepDetails> getBleSleepDetailses() {
        return this.c;
    }

    public String toString() {
        return "ReadSleepDetailsRsp{status=" + this.a + ", bleSleepDetailses=" + this.c + ", index=" + this.d + '}';
    }
}
