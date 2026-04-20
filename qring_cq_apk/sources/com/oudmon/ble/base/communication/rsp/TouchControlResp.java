package com.oudmon.ble.base.communication.rsp;

/* JADX INFO: loaded from: classes4.dex */
public class TouchControlResp extends BaseRspCmd {
    public int c;
    public int d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;

    @Override // com.oudmon.ble.base.communication.rsp.BaseRspCmd
    public boolean acceptData(byte[] bArr) {
        byte b = bArr[0];
        this.h = b == 1;
        if (b == 1) {
            boolean z = bArr[1] == 0;
            this.e = z;
            this.c = bArr[2];
            if (z) {
                this.g = bArr[3];
                this.f = bArr[4] == 1;
            } else {
                this.d = bArr[3];
            }
        }
        return false;
    }

    public int getAppType() {
        return this.c;
    }

    public int getSleepTime() {
        return this.g;
    }

    public int getStrength() {
        return this.d;
    }

    public boolean isRead() {
        return this.h;
    }

    public boolean isTouch() {
        return this.e;
    }

    public boolean isTouchSleep() {
        return this.f;
    }
}
