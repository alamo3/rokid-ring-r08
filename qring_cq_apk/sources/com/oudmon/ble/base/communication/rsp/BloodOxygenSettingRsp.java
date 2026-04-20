package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class BloodOxygenSettingRsp extends MixtureRsp {
    public boolean d;
    public byte e;

    public byte getInterval() {
        return this.e;
    }

    public boolean isEnable() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
        this.e = bArr[2];
    }
}
