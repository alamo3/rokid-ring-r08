package com.oudmon.ble.base.communication.rsp;

import com.oudmon.ble.base.communication.utils.ByteUtil;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class TargetSettingRsp extends MixtureRsp {
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;

    public int getCalorie() {
        return this.e;
    }

    public int getDistance() {
        return this.f;
    }

    public int getStep() {
        return this.d;
    }

    public int getmSleep() {
        return this.h;
    }

    public int getmSport() {
        return this.g;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        this.d = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 1, 4));
        this.e = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 4, 7));
        this.f = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 7, 10));
        this.g = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 10, 12));
        this.h = ByteUtil.bytesToInt(Arrays.copyOfRange(bArr, 12, 14));
    }
}
