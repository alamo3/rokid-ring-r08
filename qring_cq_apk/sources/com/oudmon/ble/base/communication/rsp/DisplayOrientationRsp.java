package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayOrientationRsp extends MixtureRsp {
    public boolean d;
    public boolean e;

    public boolean isLeft() {
        return this.e;
    }

    public boolean isPortrait() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
        this.e = bArr[2] == 1;
    }

    public void setLeft(boolean z) {
        this.e = z;
    }

    public void setPortrait(boolean z) {
        this.d = z;
    }
}
