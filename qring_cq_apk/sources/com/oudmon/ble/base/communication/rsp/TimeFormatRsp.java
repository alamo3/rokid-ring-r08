package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.ByteUtil;

/* JADX INFO: loaded from: classes4.dex */
public class TimeFormatRsp extends MixtureRsp {
    public boolean d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m = 2;

    public boolean is24() {
        return this.d;
    }

    public boolean isMetric() {
        return this.e;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 0;
        this.e = bArr[2] == 0;
        this.f = bArr[3];
        this.g = bArr[4];
        this.h = bArr[5];
        this.i = bArr[6];
        this.j = bArr[7];
        this.k = bArr[8];
        this.l = ByteUtil.byteToInt(bArr[9]);
        this.m = bArr[10];
    }

    public String toString() {
        return "TimeFormatRsp{is24=" + this.d + '}';
    }
}
