package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class DisplayClockRsp extends MixtureRsp {
    public boolean d;

    public boolean isClock() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
    }

    public void setClock(boolean z) {
        this.d = z;
    }
}
