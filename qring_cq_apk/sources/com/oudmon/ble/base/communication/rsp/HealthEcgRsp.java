package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class HealthEcgRsp extends BaseRspCmd {
    public int c;
    public int d;
    public int e;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        if (bArr.length >= 3) {
            this.c = bArr[0];
            this.d = bArr[1];
            this.e = bArr[2];
        }
        return false;
    }
}
