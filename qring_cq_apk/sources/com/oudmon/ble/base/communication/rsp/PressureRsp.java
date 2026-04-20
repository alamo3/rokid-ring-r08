package com.oudmon.ble.base.communication.rsp;

import android.util.Log;
import com.oudmon.qc_utils.date.DateUtil;

/* JADX INFO: loaded from: classes4.dex */
public class PressureRsp extends BaseRspCmd {
    public byte[] e;
    public DateUtil h;
    public int c = 0;
    public int d = 0;
    public boolean f = false;
    public int g = 30;
    public int i = -1;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        try {
            byte b = bArr[0];
            int i = b & 255;
            if (i == 255) {
                this.f = true;
                return false;
            }
            if (i == 0) {
                this.f = false;
                int i2 = bArr[1];
                this.c = i2;
                this.g = bArr[2];
                this.e = new byte[i2 * 13];
                Log.i("Jxr35", "0x00.. size: " + this.c);
            } else if (i == 1) {
                byte b2 = bArr[1];
                this.i = b2;
                DateUtil dateUtil = new DateUtil();
                this.h = dateUtil;
                dateUtil.addDay(-b2);
                System.arraycopy(bArr, 2, this.e, 0, bArr.length - 2);
                this.d += bArr.length - 2;
            } else {
                System.arraycopy(bArr, 1, this.e, this.d, bArr.length - 1);
                this.d += 13;
                if (b == this.c - 1) {
                    this.f = true;
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getOffset() {
        return this.i;
    }

    public byte[] getPressureArray() {
        if (this.e == null) {
            this.e = new byte[0];
        }
        return this.e;
    }

    public int getRange() {
        return this.g;
    }

    public DateUtil getToday() {
        return this.h;
    }

    public boolean isEndFlag() {
        return this.f;
    }
}
