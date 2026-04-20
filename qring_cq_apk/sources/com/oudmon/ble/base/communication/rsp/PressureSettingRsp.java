package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class PressureSettingRsp extends MixtureRsp {
    public boolean d;

    public boolean isEnable() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
    }
}
