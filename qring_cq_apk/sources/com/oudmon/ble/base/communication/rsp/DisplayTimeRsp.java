package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayTimeRsp extends MixtureRsp {
    public int d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public int getAlpha() {
        return this.f;
    }

    public int getAlwaysOn() {
        return this.m;
    }

    public int getDisplayTime() {
        return this.d;
    }

    public int getDisplayType() {
        return this.e;
    }

    public int getMax() {
        return this.k;
    }

    public int getMin() {
        return this.j;
    }

    public int getStep() {
        return this.l;
    }

    public int getSupportAlwaysOn() {
        return this.n;
    }

    public int getTotal() {
        return this.h;
    }

    public int getType() {
        return this.i;
    }

    public boolean isCustom() {
        return this.g;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1];
        this.e = bArr[2];
        this.f = bArr[3];
        this.g = bArr[4] != 0;
        this.h = bArr[5];
        this.i = bArr[6];
        this.j = bArr[7];
        this.k = bArr[8];
        this.l = bArr[9];
        this.m = bArr[10];
        this.n = bArr[11];
    }
}
