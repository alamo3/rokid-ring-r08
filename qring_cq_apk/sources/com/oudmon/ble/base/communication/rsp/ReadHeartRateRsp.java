package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.qc_utils.bytes.DataTransferUtils;
import com.oudmon.qc_utils.date.DateUtil;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class ReadHeartRateRsp extends BaseRspCmd {
    public int e;
    public byte[] f;
    public int c = 0;
    public int d = 0;
    public boolean g = false;
    public int h = 5;

    public static float getTimeZone() {
        return TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3600000.0f;
    }

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        try {
            byte b = bArr[0];
            int i = b & 255;
            if (i != 255 && (!new DateUtil(getmUtcTime(), true).isToday() || b != 23)) {
                if (i == 0) {
                    this.g = false;
                    int i2 = bArr[1];
                    this.c = i2;
                    this.h = bArr[2];
                    this.f = new byte[i2 * 13];
                    Log.i("Jxr35", "0x00.. size: " + this.c);
                } else if (i == 1) {
                    this.e = DataTransferUtils.bytesToInt(new byte[]{bArr[1], bArr[2], bArr[3], bArr[4]}, 0);
                    this.e -= (int) (getTimeZone() * 3600.0f);
                    System.arraycopy(bArr, 5, this.f, 0, bArr.length - 5);
                    this.d += bArr.length - 5;
                } else if (getCmdType() == 21) {
                    System.arraycopy(bArr, 1, this.f, this.d, bArr.length - 1);
                    this.d += 13;
                    if (b == this.c - 1) {
                        this.g = true;
                        return false;
                    }
                }
                return true;
            }
            this.g = true;
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            this.f = new byte[this.c * 13];
            Log.i("Jxr35", "0x00.. size: " + this.c);
            return false;
        }
    }

    public int getRange() {
        return this.h;
    }

    public byte[] getmHeartRateArray() {
        byte[] bArr = this.f;
        if (bArr != null) {
            byte[] bArr2 = new byte[288];
            if (bArr.length > 288) {
                System.arraycopy(bArr, 0, bArr2, 0, 288);
                return bArr2;
            }
            if (bArr.length < 288) {
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                return bArr2;
            }
            DateUtil dateUtil = new DateUtil(this.e, true);
            if (dateUtil.isToday()) {
                int todayMin = dateUtil.getTodayMin() / 5;
                int i = 0;
                while (true) {
                    byte[] bArr3 = this.f;
                    if (i >= bArr3.length) {
                        break;
                    }
                    if (i > todayMin) {
                        bArr3[i] = 0;
                    }
                    i++;
                }
            }
        }
        byte[] bArr4 = this.f;
        return bArr4 == null ? new byte[0] : bArr4;
    }

    public int getmUtcTime() {
        return this.e;
    }

    public boolean isEndFlag() {
        return this.g;
    }
}
