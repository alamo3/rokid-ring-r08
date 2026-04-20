package com.oudmon.ble.base.communication.req;

/* JADX INFO: loaded from: classes4.dex */
public class AppRevisionReq extends MixtureReq {
    private AppRevisionReq(int i) {
        super((byte) -95);
        this.b = new byte[]{(byte) i};
    }

    public static AppRevisionReq getWriteInstance(int i) {
        return new AppRevisionReq(i);
    }
}
