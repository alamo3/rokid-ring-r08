package com.oudmon.ble.base.communication.rsp;

import com.elvishew.xlog.XLog;
import com.oudmon.ble.base.communication.utils.ByteUtil;
import com.realsil.sdk.bbpro.params.Mmi;

/* JADX INFO: loaded from: classes4.dex */
public class PalmScreenRsp extends MixtureRsp {
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public int k;

    public int getEnd() {
        return this.k;
    }

    public int getMaxLight() {
        return this.h;
    }

    public int getScreenLight() {
        return this.g;
    }

    public int getStart() {
        return this.j;
    }

    public boolean isDnd() {
        return this.i;
    }

    public boolean isEnable() {
        return this.d;
    }

    public boolean isLeft() {
        return this.e;
    }

    public boolean isNeedPalm() {
        return this.f;
    }

    @Override // com.oudmon.ble.base.communication.rsp.MixtureRsp
    public void readSubData(byte[] bArr) {
        XLog.i(ByteUtil.byteArrayToString(bArr));
        byte b = bArr[0];
        if (b == 1) {
            this.d = bArr[1] == 1;
            byte b2 = bArr[2];
            this.e = (b2 & 1) == 1;
            this.f = (b2 & 4) == 4;
            return;
        }
        if (b == 3) {
            this.d = bArr[1] == 1;
            this.e = bArr[2] == 1;
            this.g = bArr[3];
            this.h = bArr[4];
            this.i = bArr[5] != 1;
            this.j = (bArr[6] * Mmi.AU_MMI_AV_REWIND_RELEASE) + bArr[7];
            this.k = (bArr[8] * Mmi.AU_MMI_AV_REWIND_RELEASE) + bArr[9];
        }
    }

    public void setEnable(boolean z) {
        this.d = z;
    }

    public void setLeft(boolean z) {
        this.e = z;
    }
}
