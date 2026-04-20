package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class BrightnessSettingsRsp extends MixtureRsp {
    public int d = 0;

    public int getLevel() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1];
    }
}
