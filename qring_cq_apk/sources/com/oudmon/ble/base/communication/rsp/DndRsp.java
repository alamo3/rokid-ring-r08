package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.entity.StartEndTimeEntity;

/* JADX INFO: loaded from: classes4.dex */
public class DndRsp extends MixtureRsp {
    public boolean d;
    public StartEndTimeEntity e;
    public boolean f;

    public StartEndTimeEntity getDndEntity() {
        return this.e;
    }

    public boolean isEnable() {
        return this.d;
    }

    public boolean isManualDND() {
        return this.f;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = bArr[1] == 1;
        this.f = bArr[6] == 1;
        this.e = new StartEndTimeEntity(bArr[2], bArr[3], bArr[4], bArr[5]);
    }

    public void setEnable(boolean z) {
        this.d = z;
    }
}
