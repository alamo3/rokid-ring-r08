package com.oudmon.ble.base.communication.rsp;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class HeartRateSettingRsp extends MixtureRsp {
    public boolean d;
    public int e;
    public int f;
    public int g = 0;
    public int h = 0;

    public int getHeartInterval() {
        return this.e;
    }

    public int getStartInterval() {
        return this.f;
    }

    public int getTooHighReminder() {
        return this.h;
    }

    public int getTooLowReminder() {
        return this.g;
    }

    public boolean isEnable() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        XLog.tag("HeartRateSettingRspTest").d("readSubData  subData[1]:" + ((int) bArr[1]));
        this.d = bArr[1] == 1;
        this.e = ByteUtil.byteToInt(bArr[2]);
        XLog.tag("HeartRateSettingRspTest").d("readSubData heartInterval:" + this.e);
        XLog.tag("HeartRateSettingRspTest").d("readSubData isEnable:" + this.d);
        int iByteToInt = ByteUtil.byteToInt(bArr[3]);
        if (iByteToInt == 0) {
            this.f = 5;
        } else {
            this.f = iByteToInt;
        }
        if (bArr.length <= 5) {
            XLog.tag("HeartRateSettingRspTest").d("tooLowReminder:low:null");
            return;
        }
        int iByteToInt2 = ByteUtil.byteToInt(bArr[4]);
        int iByteToInt3 = ByteUtil.byteToInt(bArr[5]);
        XLog.tag("HeartRateSettingRspTest").d("tooLowReminder:low" + iByteToInt2);
        XLog.tag("HeartRateSettingRspTest").d("tooLowReminder:high" + iByteToInt3);
        if (iByteToInt2 > 0) {
            this.g = iByteToInt2;
        }
        if (iByteToInt3 > 0) {
            this.h = iByteToInt3;
        }
    }

    public void setStartInterval(int i) {
        this.f = i;
    }

    public void setTooHighReminder(int i) {
        this.h = i;
    }

    public void setTooLowReminder(int i) {
        this.g = i;
    }
}
