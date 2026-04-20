package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;

/* JADX INFO: loaded from: classes4.dex */
public class BpSettingRsp extends MixtureRsp {
    public boolean d;
    public StartEndTimeEntity e;
    public int f;

    public int getMultiple() {
        return this.f;
    }

    public StartEndTimeEntity getStartEndTimeEntity() {
        return this.e;
    }

    public boolean isEnable() {
        return this.d;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
        this.e = new StartEndTimeEntity(bArr[2], bArr[3], bArr[4], bArr[5]);
        this.f = bArr[6];
    }

    public void setEnable(boolean z) {
        this.d = z;
    }
}
