package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DegreeSwitchRsp extends MixtureRsp {
    public boolean d = false;
    public boolean e = false;

    public boolean isCelsius() {
        return this.e;
    }

    public boolean isEnable() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
        this.e = bArr[2] == 1;
    }

    public void setCelsius(boolean z) {
        this.e = z;
    }

    public void setEnable(boolean z) {
        this.d = z;
    }

    public String toString() {
        return "DegreeSwitchRsp{isEnable=" + this.d + ", isCelsius=" + this.e + '}';
    }
}
