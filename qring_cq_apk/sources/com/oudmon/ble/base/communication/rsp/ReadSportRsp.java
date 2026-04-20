package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.ble.base.communication.entity.BleSport;
import com.oudmon.ble.base.communication.utils.DataParseUtils;
import com.oudmon.qc_utils.bytes.DataTransferUtils;

/* JADX INFO: loaded from: classes4.dex */
public class ReadSportRsp extends BaseRspCmd {
    public byte[] e;
    public int c = 0;
    public int d = 0;
    public BleSport f = new BleSport();
    public boolean g = false;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        int i = b & 255;
        if (i == 255) {
            this.g = true;
            return false;
        }
        if (i == 0) {
            this.g = false;
            int i2 = bArr[1];
            this.c = i2;
            this.e = new byte[i2 * 13];
            Log.i("Jxr35", "0x00.. size: " + this.c + ", valueData: " + this.e);
        } else {
            for (int i3 = 1; i3 < bArr.length; i3++) {
                this.e[(this.d + i3) - 1] = bArr[i3];
            }
            Log.e("Jxr35", "valueData = " + DataTransferUtils.getHexString(this.e));
            Log.i("Jxr35", "0x00.. size: " + this.c + ", valueData: " + this.e);
            this.d = this.d + 13;
            if (b == this.c - 1) {
                byte[] bArr2 = new byte[4];
                int iByteArrayToInt = 0;
                for (int i4 = 0; i4 < 7; i4++) {
                    for (int i5 = 0; i5 < 4; i5++) {
                        bArr2[i5] = this.e[(i4 * 4) + i5];
                    }
                    switch (i4) {
                        case 0:
                            this.f.setStartTime(DataParseUtils.byteArrayToInt(bArr2));
                            break;
                        case 1:
                            this.f.setDuration(DataParseUtils.byteArrayToInt(bArr2));
                            break;
                        case 2:
                            this.f.setSportType(DataParseUtils.byteArrayToInt(bArr2));
                            break;
                        case 3:
                            this.f.setStepCount(DataParseUtils.byteArrayToInt(bArr2));
                            break;
                        case 4:
                            this.f.setDistance(DataParseUtils.byteArrayToInt(bArr2));
                            break;
                        case 5:
                            this.f.setCalories(DataParseUtils.byteArrayToInt(bArr2));
                            break;
                        case 6:
                            iByteArrayToInt = DataParseUtils.byteArrayToInt(bArr2);
                            break;
                    }
                }
                Log.e("Jxr35", "rateCount = " + iByteArrayToInt);
                int[] iArr = new int[iByteArrayToInt];
                int i6 = 0;
                for (int i7 = 28; i7 < iByteArrayToInt + 28; i7++) {
                    iArr[i6] = this.e[i7] & 255;
                    i6++;
                }
                this.f.setRateValue(iArr);
                return false;
            }
        }
        return true;
    }

    public BleSport getBleSport() {
        return this.f;
    }

    public boolean isEndFlag() {
        return this.g;
    }
}
