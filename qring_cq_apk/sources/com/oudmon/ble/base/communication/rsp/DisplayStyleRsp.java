package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayStyleRsp extends MixtureRsp {
    public int d;

    public int getStyleIndex() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1];
    }

    public void setStyleIndex(int i) {
        this.d = i;
    }
}
