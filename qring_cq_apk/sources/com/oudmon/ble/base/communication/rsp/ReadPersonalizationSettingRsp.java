package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class ReadPersonalizationSettingRsp extends BaseRspCmd {
    public int c;
    public int d;
    public int e;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        this.c = bArr[0];
        this.d = bArr[1];
        this.e = bArr[2];
        return false;
    }

    public int getClockSetting() {
        return this.c;
    }

    public int getPowerOffSetting() {
        return this.e;
    }

    public int getPowerOnSetting() {
        return this.d;
    }

    public String toString() {
        return "ReadPersonalizationSettingRsp{status=" + this.a + ", mClockSetting=" + this.c + ", mPowerOnSetting=" + this.d + ", mPowerOffSetting=" + this.e + '}';
    }
}
