package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.BLEDataFormatUtils;
import com.oudmon.ble.base.communication.utils.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class MuslimRemindRsp extends BaseRspCmd {
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public int p;
    public int o = 128;
    public int q = 0;
    public int r = 0;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        ByteUtil.byteArrayToString(bArr);
        byte b = bArr[1];
        this.c = b;
        if (b == 1) {
            this.d = bArr[2];
            this.e = bArr[3];
            this.f = BLEDataFormatUtils.BCDToDecimal(bArr[4]);
            this.g = BLEDataFormatUtils.BCDToDecimal(bArr[5]);
            this.h = bArr[6] & 255;
            this.i = bArr[7] & 255;
        } else if (b == 2) {
            this.j = BLEDataFormatUtils.BCDToDecimal(bArr[2]);
            this.k = BLEDataFormatUtils.BCDToDecimal(bArr[3]);
            this.l = BLEDataFormatUtils.BCDToDecimal(bArr[4]);
            this.m = BLEDataFormatUtils.BCDToDecimal(bArr[5]);
            this.n = bArr[6] == 1;
            this.o = bArr[7];
            this.p = bArr[8] & 255;
        } else {
            this.q = bArr[2];
            this.r = bArr[3];
        }
        return false;
    }

    public int getAdvanceTime() {
        return this.i;
    }

    public int getAlgorithmIndex() {
        return this.q;
    }

    public int getAsrAlgorithmIndex() {
        return this.r;
    }

    public int getCycleTime() {
        return this.p;
    }

    public int getDataType() {
        return this.c;
    }

    public int getEndHour() {
        return this.l;
    }

    public int getEndMinute() {
        return this.m;
    }

    public int getOffsetTime() {
        return this.h;
    }

    public int getStartHour() {
        return this.j;
    }

    public int getStartMinute() {
        return this.k;
    }

    public int getTimerEnable() {
        return this.e;
    }

    public int getTimerHour() {
        return this.f;
    }

    public int getTimerIndex() {
        return this.d;
    }

    public int getTimerMinute() {
        return this.g;
    }

    public int getWeekDay() {
        return this.o;
    }

    public boolean isSwitchOpen() {
        return this.n;
    }

    public void setAdvanceTime(int i) {
        this.i = i;
    }

    public void setAlgorithmIndex(int i) {
        this.q = i;
    }

    public void setAsrAlgorithmIndex(int i) {
        this.r = i;
    }

    public void setCycleTime(int i) {
        this.p = i;
    }

    public void setDataType(int i) {
        this.c = i;
    }

    public void setEndHour(int i) {
        this.l = i;
    }

    public void setEndMinute(int i) {
        this.m = i;
    }

    public void setOffsetTime(int i) {
        this.h = i;
    }

    public void setStartHour(int i) {
        this.j = i;
    }

    public void setStartMinute(int i) {
        this.k = i;
    }

    public void setSwitchOpen(boolean z) {
        this.n = z;
    }

    public void setTimerEnable(int i) {
        this.e = i;
    }

    public void setTimerHour(int i) {
        this.f = i;
    }

    public void setTimerIndex(int i) {
        this.d = i;
    }

    public void setTimerMinute(int i) {
        this.g = i;
    }

    public void setWeekDay(int i) {
        this.o = i;
    }

    public String toString() {
        return "MuslimRemindRsp{dataType=" + this.c + ", timerIndex=" + this.d + ", timerEnable=" + this.e + ", timerHour=" + this.f + ", timerMinute=" + this.g + ", startHour=" + this.j + ", startMinute=" + this.k + ", endHour=" + this.l + ", endMinute=" + this.m + ", switchOpen=" + this.n + ", weekDay=" + this.o + ", cycleTime=" + this.p + '}';
    }
}
